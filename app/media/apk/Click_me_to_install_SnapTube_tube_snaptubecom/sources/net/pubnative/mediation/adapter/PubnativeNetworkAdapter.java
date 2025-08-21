package net.pubnative.mediation.adapter;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.ads_log_v2.ResourcesType;
import com.snaptube.ads_log_v2.b;
import com.snaptube.base.ktx.AdFrequencyControlException;
import com.snaptube.base.ktx.AdFrequencyControlService;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ThreadPool;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.pubnative.mediation.config.AdBlockManager;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.AdSourceType;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import net.pubnative.mediation.test.TestableAdapter;
import net.pubnative.mediation.utils.AdFormFilterUtils;
import o.lc5;
import o.w52;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class PubnativeNetworkAdapter extends TestableAdapter {
    public static final String KEY_PLACEMENT_ID = "placement_id";
    private static String TAG = w52.a("PubnativeAdapter");
    protected float expectedPrice;
    protected String mConfigId;
    protected Map mData;
    protected Map<String, String> mExtras;
    protected long mFilledTimestamp;
    protected Listener mListener;
    private String mNetworkCode;
    private String mPlacementAlias;
    protected Map<String, Object> mReportParameters;
    protected long mRequestTimestamp;
    protected final String placementId;
    protected AdRequestType requestType;
    protected String waterfallConfig;
    private int mPriority = 1;
    private AtomicInteger mAdFilledOrder = new AtomicInteger(1);
    protected volatile boolean isVirtualRequest = false;

    /* loaded from: classes5.dex */
    public interface Listener {
        void onPubnativeNetworkAdapterRequestFailed(PubnativeNetworkAdapter pubnativeNetworkAdapter, AdException adException);

        void onPubnativeNetworkAdapterRequestLoaded(PubnativeNetworkAdapter pubnativeNetworkAdapter, PubnativeAdModel pubnativeAdModel);

        void onPubnativeNetworkAdapterRequestStarted(PubnativeNetworkAdapter pubnativeNetworkAdapter);
    }

    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public final /* synthetic */ Map a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ long c;

        public a(Map map, boolean z, long j) {
            this.a = map;
            this.b = z;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLogV2Action adLogV2Action;
            HashMap hashMap = new HashMap(8);
            hashMap.put("waterfall_config_id", PubnativeNetworkAdapter.this.mConfigId);
            hashMap.put("client_request_time", Long.valueOf(PubnativeNetworkAdapter.this.mRequestTimestamp));
            Map map = this.a;
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(this.a);
            }
            Map<String, String> map2 = PubnativeNetworkAdapter.this.mExtras;
            if (map2 != null) {
                hashMap.put("ad_request_id", map2.get("ad_request_id"));
            }
            Map<String, Object> map3 = PubnativeNetworkAdapter.this.mReportParameters;
            if (map3 != null) {
                hashMap.putAll(map3);
            }
            if (this.b) {
                adLogV2Action = AdLogV2Action.AD_VIRTUAL_REQUEST;
            } else {
                adLogV2Action = AdLogV2Action.AD_REQUEST;
            }
            b.g().j(AdLogV2Event.a.b(adLogV2Action).m(PubnativeNetworkAdapter.this.getProvider()).g(PubnativeNetworkAdapter.this.getAdForm()).j(PubnativeNetworkAdapter.this.getPlacementId()).k(PubnativeNetworkAdapter.this.getPlacementAlias()).l(AdLogDataFromAdModel.adPosToParent(PubnativeNetworkAdapter.this.getPlacementAlias())).E(Boolean.valueOf(PubnativeNetworkAdapter.this.isFirstRequest())).M(ResourcesType.AD).n(PubnativeNetworkAdapter.this.getRequestType()).i(Integer.valueOf(PubnativeNetworkAdapter.this.getPriority())).Q(PubnativeNetworkAdapter.this.getWaterfallConfig()).v(this.c).s(PubnativeNetworkAdapter.this.expectedPrice).x(hashMap).a());
        }
    }

    public PubnativeNetworkAdapter(Map map) {
        this.mData = map;
        if (isTestMode() && !TextUtils.isEmpty(getTestPlacementId())) {
            this.placementId = getTestPlacementId();
        } else {
            this.placementId = (String) this.mData.get("placement_id");
        }
    }

    private AdSingleRequestException appendAdBlockDimensionInfo(@NotNull AdSingleRequestException adSingleRequestException, @NotNull PubnativeAdModel pubnativeAdModel) {
        adSingleRequestException.putExtra("arg3", pubnativeAdModel.getBlockDimensionInfoJsonString());
        return adSingleRequestException;
    }

    private AdSingleRequestException getPosSizeIllegalException(PubnativeAdModel pubnativeAdModel) {
        AdSingleRequestException adSingleRequestException = new AdSingleRequestException(AdSingleExceptionMessage.POS_SIZE_ILLEGAL, 13);
        adSingleRequestException.setAdPos(getPlacementAlias());
        adSingleRequestException.putExtra("ad_placement_id", getPlacementId());
        adSingleRequestException.putExtra("ad_provider", getProvider());
        if (pubnativeAdModel != null && !TextUtils.isEmpty(pubnativeAdModel.getAdxBannerHtml())) {
            adSingleRequestException.putExtra("width", Integer.valueOf(pubnativeAdModel.getAdxBannerWidth()));
            adSingleRequestException.putExtra("height", Integer.valueOf(pubnativeAdModel.getAdxBannerHeight()));
        }
        AdForm adForm = getAdForm();
        if (adForm != null) {
            adSingleRequestException.putExtra("ad_form", adForm.name);
        }
        return adSingleRequestException;
    }

    public Map<String, Object> buildReportMap() {
        boolean z;
        ProductionEnv.d(TAG, "buildReportMap: ");
        this.mFilledTimestamp = System.currentTimeMillis();
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new HashMap());
        synchronizedMap.put("waterfall_config_id", getWaterfallConfigId());
        synchronizedMap.put("client_request_time", Long.valueOf(this.mRequestTimestamp));
        synchronizedMap.put("client_fill_time", Long.valueOf(this.mFilledTimestamp));
        Map<String, String> extras = getExtras();
        if (extras != null) {
            synchronizedMap.put("expired_client_fill_time", extras.get("client_fill_time"));
            String str = extras.get("card_pos");
            String str2 = extras.get("trigger_pos");
            String str3 = extras.get("ad_sub_form");
            if (!TextUtils.isEmpty(str)) {
                synchronizedMap.put("card_pos", Integer.valueOf(lc5.c(str)));
            }
            synchronizedMap.put("trigger_pos", str2);
            synchronizedMap.put("ad_sub_form", str3);
            synchronizedMap.put("ad_request_id", extras.get("ad_request_id"));
            String str4 = extras.get("ad_load_timeout_millis");
            if (!TextUtils.isEmpty(str4)) {
                if (System.currentTimeMillis() - this.mRequestTimestamp <= lc5.e(str4)) {
                    z = true;
                } else {
                    z = false;
                }
                synchronizedMap.put("is_effective_fill", Boolean.valueOf(z));
            }
        }
        return synchronizedMap;
    }

    public void doRequest(Context context, AtomicInteger atomicInteger, Listener listener) {
        ProductionEnv.v(TAG, "doRequest");
        if (listener == null) {
            ProductionEnv.errorLog(TAG, "doRequest - context not specified, dropping the call");
            return;
        }
        this.mAdFilledOrder = atomicInteger;
        this.mListener = listener;
        invokeStart();
        if (context == null) {
            invokeFailed(getRequestException("pos_info_illegal", 3));
        } else if (isAllowByFrequencyControl()) {
            if (TextUtils.isEmpty(this.placementId)) {
                invokeFailed(getRequestException("pos_no_config", 3));
            } else if (AdFormFilterUtils.INSTANCE.isValidAdFormOfAdapter(this)) {
                request(context);
            } else {
                invokeFailed(getPosSizeIllegalException(null));
            }
        }
    }

    public abstract AdForm getAdForm();

    public int getAndIncrementFilledOrder() {
        AtomicInteger atomicInteger = this.mAdFilledOrder;
        if (atomicInteger != null) {
            return atomicInteger.getAndIncrement();
        }
        return 1;
    }

    public CommonAdParams getCommonParams() {
        String name;
        AdForm adForm;
        String str;
        String str2;
        String str3 = this.mPlacementAlias;
        String str4 = this.placementId;
        if (getProvider() != null) {
            name = getProvider();
        } else {
            name = getClass().getName();
        }
        String str5 = name;
        if (getAdForm() != null) {
            adForm = getAdForm();
        } else {
            adForm = AdForm.NATIVE;
        }
        AdForm adForm2 = adForm;
        String str6 = this.waterfallConfig;
        if (str6 == null) {
            str = "";
        } else {
            str = str6;
        }
        if (getNetworkName() == null) {
            str2 = "";
        } else {
            str2 = getNetworkName();
        }
        return new CommonAdParams(str3, str4, str5, adForm2, str, str2, this.mPriority, this.mRequestTimestamp, getAndIncrementFilledOrder(), this.requestType, buildReportMap());
    }

    public Map<String, String> getExtras() {
        ProductionEnv.v(TAG, "getExtras");
        return this.mExtras;
    }

    public abstract /* synthetic */ String getNetworkName();

    public final String getPlacementAlias() {
        return this.mPlacementAlias;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public abstract String getProvider();

    public AdSingleRequestException getRequestException(String str, int i) {
        return getRequestException(str, i, (Throwable) null);
    }

    public long getRequestTimestamp() {
        return this.mRequestTimestamp;
    }

    public AdRequestType getRequestType() {
        return this.requestType;
    }

    public String getWaterfallConfig() {
        return this.waterfallConfig;
    }

    public String getWaterfallConfigId() {
        return this.mConfigId;
    }

    public void invokeFailed(AdException adException) {
        String str = TAG;
        ProductionEnv.v(str, "invokeFailed: " + adException);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeNetworkAdapterRequestFailed(this, adException);
        }
        this.mListener = null;
    }

    public void invokeLoaded(PubnativeAdModel pubnativeAdModel) {
        String placementId;
        if (pubnativeAdModel != null) {
            if (AdBlockManager.INSTANCE.checkAndNotifyIfAdBlocked(pubnativeAdModel)) {
                invokeFailed(appendAdBlockDimensionInfo(getRequestException(AdSingleExceptionMessage.AD_BLOCK, 17), pubnativeAdModel));
                return;
            }
            if (pubnativeAdModel.getPrice() <= 0.0f) {
                pubnativeAdModel.setPrice(this.expectedPrice);
            } else {
                pubnativeAdModel.setSourceType(AdSourceType.BIDDING);
            }
            pubnativeAdModel.setPriority(this.mPriority);
            pubnativeAdModel.logAdFillInternalEvent();
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("invokeLoaded ");
        if (pubnativeAdModel == null) {
            placementId = null;
        } else {
            placementId = pubnativeAdModel.getPlacementId();
        }
        sb.append(placementId);
        ProductionEnv.v(str, sb.toString());
        if (!AdFormFilterUtils.INSTANCE.isValidAdFormOfAdModel(pubnativeAdModel)) {
            invokeFailed(getPosSizeIllegalException(pubnativeAdModel));
            return;
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeNetworkAdapterRequestLoaded(this, pubnativeAdModel);
            this.mListener = null;
        }
    }

    public void invokeStart() {
        String str = TAG;
        ProductionEnv.v(str, "invokeStart " + getPlacementId());
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onPubnativeNetworkAdapterRequestStarted(this);
        }
    }

    public boolean isAllowByFrequencyControl() {
        try {
            AdFrequencyControlService.f.a().b(getPlacementAlias(), this.mNetworkCode);
            return true;
        } catch (AdFrequencyControlException e) {
            invokeFailed(getRequestException(AdSingleExceptionMessage.FREQUENCY_CONTROL, 7, e));
            return false;
        }
    }

    public boolean isFirstRequest() {
        if (this.mPriority == 1) {
            return true;
        }
        return false;
    }

    public void logAdRequestEvent(Context context) {
        logAdRequestEvent(context, null);
    }

    public void logAdVirtualRequestEvent() {
        logAdRequestEvent(null, null, true);
    }

    public abstract void request(@NotNull Context context);

    public void setExpectedPrice(float f) {
        this.expectedPrice = f;
    }

    public void setExtras(Map<String, String> map) {
        ProductionEnv.v(TAG, "setExtras");
        this.mExtras = map;
    }

    public void setNetworkCode(String str) {
        this.mNetworkCode = str;
    }

    public void setPlacementAlias(String str) {
        this.mPlacementAlias = str;
    }

    public void setPriority(int i) {
        this.mPriority = i;
    }

    public void setReportParameters(Map<String, Object> map) {
        this.mReportParameters = map;
    }

    public void setRequestType(AdRequestType adRequestType) {
        this.requestType = adRequestType;
    }

    public void setWaterfallConfig(String str) {
        this.waterfallConfig = str;
    }

    public void setWaterfallConfigId(String str) {
        this.mConfigId = str;
    }

    public AdSingleRequestException getRequestException(String str, String str2, int i) {
        AdSingleRequestException adSingleRequestException = new AdSingleRequestException(str, str2, i);
        adSingleRequestException.setAdPos(getPlacementAlias());
        adSingleRequestException.putExtra("ad_placement_id", getPlacementId());
        adSingleRequestException.putExtra("ad_provider", getProvider());
        return adSingleRequestException;
    }

    public void logAdRequestEvent(Context context, Map<String, Object> map) {
        logAdRequestEvent(context, map, false);
    }

    public void logAdRequestEvent(Context context, Map<String, Object> map, boolean z) {
        this.mRequestTimestamp = System.currentTimeMillis();
        ThreadPool.a(new a(map, z, SystemClock.elapsedRealtime()));
    }

    public AdSingleRequestException getRequestException(String str, int i, @Nullable Throwable th) {
        AdSingleRequestException adSingleRequestException = new AdSingleRequestException(str, th, i);
        adSingleRequestException.setAdPos(getPlacementAlias());
        adSingleRequestException.putExtra("ad_placement_id", getPlacementId());
        adSingleRequestException.putExtra("ad_provider", getProvider());
        return adSingleRequestException;
    }
}
