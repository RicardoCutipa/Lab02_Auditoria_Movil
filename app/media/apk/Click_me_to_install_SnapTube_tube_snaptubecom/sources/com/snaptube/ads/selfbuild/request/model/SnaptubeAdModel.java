package com.snaptube.ads.selfbuild.request.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.adLog.model.AdLogAction;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.R$id;
import com.snaptube.ads.guardian.policy.AdGuardPolicy$WhiteListPolicy;
import com.snaptube.ads.guardian.policy.AdPolicyData;
import com.snaptube.ads.nativead.AdProgressRoundTextView;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.ads.nativead.ClickReportHelper;
import com.snaptube.ads.selfbuild.AdNotificationManager;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1AdModel;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1DataModel;
import com.snaptube.ads.selfbuild.tracking.SnaptubeTrackingManager;
import com.snaptube.ads.selfbuild.tracking.model.SnaptubeTrackingURLModel;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import net.pubnative.library.request.PubnativeAsset;
import net.pubnative.library.widget.PubnativeWebView;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import net.pubnative.mediation.request.BiddingWinnerInfo;
import o.ae;
import o.at0;
import o.d03;
import o.ed1;
import o.fb1;
import o.fp;
import o.g27;
import o.go3;
import o.h27;
import o.j10;
import o.ke;
import o.n54;
import o.ta;
import o.tc;
import o.w08;
/* loaded from: classes3.dex */
public class SnaptubeAdModel implements Serializable {
    public static final String AD_CACHE_VAST_URL = "http://ad.vastvideo.com";
    public static final String AD_HASHCODE_KEY = "ad_hashcode";
    public static final String AD_PLACEMENT_KEY = "ad_placement";
    public static final String AD_VIDEO_FILE = "adx_video_file";
    public static final String AD_VIDEO_URL = "adx_video_url";
    private static final String FIELD_DRILL = "drill";
    private static final String FIELD_DURATION = "duration";
    private static final String FIELD_END_CARD_COUNT_DOWN_MILLIS = "endcard_close_time";
    private static final String FIELD_HEIGHT = "height";
    private static final String FIELD_HEIGHT_H = "h";
    private static final String FIELD_HTML = "html";
    private static final String FIELD_IS_SHOW_END_CARD = "is_endcard_show";
    private static final String FIELD_OPEN_INSIDE = "open_inside";
    private static final String FIELD_STRICT_CLICK = "strict_click";
    private static final String FIELD_VAST = "vast";
    private static final String FIELD_WIDTH = "width";
    private static final String FIELD_WIDTH_W = "w";
    private static final String GUIDE_TYPE_APK = "apk";
    private static final String GUIDE_TYPE_APK_COMMON = "apk_common";
    private static final String KEY_ADM = "adm";
    public static final String KEY_BID_ID = "bid_id";
    public static final String KEY_EXTRA_FORMAT = "ad_extra_format";
    public static final String KEY_EXTRA_GLOBAL_ID = "ad_extra_globalId";
    public static final String KEY_EXTRA_GROUP_ID = "ad_extra_groupId";
    public static final String KEY_EXTRA_PROVIDER = "ad_extra_provider";
    public static final String KEY_FORMAT = "format";
    public static final String KEY_HAS_CLICK_NOTIFIED = "has_click_notified";
    public static final String KEY_PLACEMENT_ID = "placement_id";
    private static final String KEY_SENSOR_REPORT_PARAM = "sensorReportParam";
    public static final String KEY_UNIT_ID = "unit_id";
    private static String TAG = "SnaptubeAdModel";
    transient ta mAdOnClickDelegate;
    private String mAdPos;
    @Inject
    transient ae mAdsDelegate;
    private int mAdxVideoHeight;
    private int mAdxVideoWidth;
    private at0 mClickLinksHandler;
    private transient long mMcRequestTime;
    private int mVideoHeight;
    private int mVideoWidth;
    private transient long mWaitTimeStart;
    private String placementId;
    protected transient f mListener = null;
    protected boolean mUseClickLoader = true;
    protected boolean mUseBackgroundClick = true;
    protected SnaptubeAPIV1AdModel mData = null;
    protected List<String> mUsedAssets = null;
    private transient boolean mIsImpressionConfirmed = false;
    private transient boolean mIsClickConfirmed = false;
    private transient View[] mClickableView = null;
    private transient View mAdView = null;
    private transient n54 loadingViewManager = null;
    private transient Context mAppContext = GlobalConfig.getAppContext();
    protected Map<String, Object> mExtras = Collections.synchronizedMap(new HashMap());

    /* loaded from: classes3.dex */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public String call() {
            return SnaptubeAdModel.this.l();
        }
    }

    /* loaded from: classes3.dex */
    public class b extends d {
        public final /* synthetic */ View d;
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, View view, String str) {
            super(j);
            this.d = view;
            this.e = str;
        }

        @Override // com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel.d, com.snaptube.ads.nativead.AdProgressRoundTextView.c
        public void a() {
            super.a();
            ta taVar = SnaptubeAdModel.this.mAdOnClickDelegate;
            if (taVar != null) {
                taVar.e(this.d);
            }
            SnaptubeAdModel.this.j(this.d, null);
        }

        @Override // com.snaptube.ads.nativead.AdProgressRoundTextView.c
        public boolean b() {
            return ((j10) fb1.a(SnaptubeAdModel.this.mAppContext)).M0().f(SnaptubeAdModel.this.mAppContext, this.e);
        }

        @Override // com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel.d, com.snaptube.ads.nativead.AdProgressRoundTextView.c
        public void c() {
            super.c();
            SnaptubeAdModel.this.k(this.d);
        }

        @Override // com.snaptube.ads.nativead.AdProgressRoundTextView.d
        public void d() {
            ta taVar = SnaptubeAdModel.this.mAdOnClickDelegate;
            if (taVar != null) {
                taVar.e(this.d);
            }
            SnaptubeAdModel.this.o(this.d);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SnaptubeAdModel.this.o(view);
        }
    }

    /* loaded from: classes3.dex */
    public abstract class d implements AdProgressRoundTextView.c {
        public long a = 0;
        public final long b;

        public d(long j) {
            this.b = j;
        }

        @Override // com.snaptube.ads.nativead.AdProgressRoundTextView.c
        public void a() {
            SnaptubeAdModel.this.v(this.b, System.currentTimeMillis() - this.a);
        }

        @Override // com.snaptube.ads.nativead.AdProgressRoundTextView.c
        public void c() {
            this.a = System.currentTimeMillis();
            SnaptubeAdModel.this.w();
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void M(SnaptubeAdModel snaptubeAdModel);
    }

    /* loaded from: classes3.dex */
    public interface f {
        boolean a(SnaptubeAdModel snaptubeAdModel, View view);
    }

    public static SnaptubeAdModel create(SnaptubeAPIV1AdModel snaptubeAPIV1AdModel) {
        SnaptubeAdModel snaptubeAdModel = new SnaptubeAdModel();
        snaptubeAdModel.mData = snaptubeAPIV1AdModel;
        return snaptubeAdModel;
    }

    public static SensorReportParam n(SnaptubeAPIV1DataModel snaptubeAPIV1DataModel) {
        if (snaptubeAPIV1DataModel.data.containsKey(KEY_SENSOR_REPORT_PARAM)) {
            return (SensorReportParam) d03.d(d03.j(snaptubeAPIV1DataModel.data.get(KEY_SENSOR_REPORT_PARAM)).g(), SensorReportParam.class);
        }
        return null;
    }

    public void confirmBeacons(String str, Context context, View view, Map<String, String> map) {
        boolean z;
        SensorReportParam sensorReportParam;
        String str2 = TAG;
        ProductionEnv.v(str2, "confirmBeacons: " + str);
        if (this.mData != null && context != null) {
            if ("click".equals(str)) {
                this.mExtras.put("client_click_timestamp", Long.valueOf(System.currentTimeMillis()));
            } else if ("impression".equals(str)) {
                this.mExtras.put("client_impression_timestamp", Long.valueOf(System.currentTimeMillis()));
            }
            String packageName = getPackageName();
            if (!TextUtils.isEmpty(packageName)) {
                p();
                z = this.mAdsDelegate.d(packageName);
            } else {
                z = false;
            }
            List<SnaptubeAPIV1DataModel> beacons = this.mData.getBeacons(str);
            if (beacons != null) {
                for (SnaptubeAPIV1DataModel snaptubeAPIV1DataModel : beacons) {
                    String url = snaptubeAPIV1DataModel.getURL();
                    boolean booleanFiled = snaptubeAPIV1DataModel.getBooleanFiled("needClientParams", true);
                    if (TextUtils.isEmpty(url)) {
                        String stringField = snaptubeAPIV1DataModel.getStringField("js");
                        if (!TextUtils.isEmpty(stringField)) {
                            try {
                                new PubnativeWebView(context).loadBeacon(stringField);
                            } catch (Exception e2) {
                                String str3 = TAG;
                                ProductionEnv.errorLog(str3, "confirmImpressionBeacons - JS Error: " + e2);
                            }
                        }
                    } else {
                        if ("click".equals(str)) {
                            sensorReportParam = n(snaptubeAPIV1DataModel);
                        } else {
                            sensorReportParam = null;
                        }
                        SensorReportParam sensorReportParam2 = sensorReportParam;
                        if (view != null) {
                            ClickReportHelper.a.c(this.mExtras, view);
                            url = tc.a.a(url, this.mExtras);
                        }
                        if (z) {
                            url = tc.a.b(url, "scene", "trigger_manually_install");
                        }
                        if (map != null) {
                            url = tc.a.a(url, map);
                        }
                        SnaptubeTrackingManager.o(context, tc.a.g(url), SnaptubeTrackingURLModel.Type.getTypeFromName(snaptubeAPIV1DataModel.type), sensorReportParam2, booleanFiled, getExtraProvider());
                    }
                }
                return;
            }
            return;
        }
        ProductionEnv.w(TAG, "confirmBeacons - Error: ad data not present");
    }

    public void confirmClickBeacons(View view) {
        ProductionEnv.v(TAG, "confirmClickBeacons");
        if (!this.mIsClickConfirmed && view != null) {
            this.mIsClickConfirmed = true;
            confirmBeacons("click", view.getContext().getApplicationContext(), view, null);
        }
    }

    public void confirmImpressionBeacons(View view) {
        ProductionEnv.v(TAG, "confirmImpressionBeacons...");
        if (!this.mIsImpressionConfirmed && view != null) {
            this.mIsImpressionConfirmed = true;
            List<String> list = this.mUsedAssets;
            if (list != null) {
                for (String str : list) {
                    SnaptubeTrackingManager.p(view.getContext().getApplicationContext(), str, SnaptubeTrackingURLModel.Type.ASSET_TRACKING, getExtraProvider());
                }
            }
            this.mExtras.put("client_impression_timestamp", Long.valueOf(System.currentTimeMillis()));
            confirmBeacons("impression", view.getContext().getApplicationContext(), view, null);
        }
    }

    public List<SnaptubeBeacon> createBeacons(String str) {
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel == null) {
            ProductionEnv.w(TAG, "getBeacons - Error: ad data not present");
        } else {
            List<SnaptubeAPIV1DataModel> beacons = snaptubeAPIV1AdModel.getBeacons(str);
            if (beacons != null && beacons.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (SnaptubeAPIV1DataModel snaptubeAPIV1DataModel : beacons) {
                    SnaptubeBeacon snaptubeBeacon = new SnaptubeBeacon();
                    snaptubeBeacon.js = snaptubeAPIV1DataModel.getStringField("js");
                    snaptubeBeacon.type = str;
                    snaptubeBeacon.url = snaptubeAPIV1DataModel.getURL();
                    arrayList.add(snaptubeBeacon);
                }
                return arrayList;
            }
        }
        return null;
    }

    public rx.c<String> getAdFormat() {
        return rx.c.K(new a());
    }

    public String getAdGlobalId() {
        SnapDataMap dataMap = getDataMap();
        if (dataMap != null) {
            return dataMap.getStringByName(KEY_EXTRA_GLOBAL_ID);
        }
        return null;
    }

    public AdPolicyData getAdPolicyData() {
        return (AdPolicyData) ed1.a(getAsset("protect_policy"), AdPolicyData.class);
    }

    public int getAdxBannerHeight() {
        return getAssetHeight("adx_banner", -1);
    }

    public String getAdxBannerHtml() {
        SnaptubeAPIV1DataModel asset = getAsset("adx_banner");
        if (asset != null) {
            return asset.getStringField(FIELD_HTML);
        }
        return null;
    }

    public int getAdxBannerWidth() {
        return getAssetWidth("adx_banner", -1);
    }

    public int getAdxVideoHeight(int i) {
        if (this.mAdxVideoHeight == 0) {
            this.mAdxVideoHeight = getAssetHeight("adx_video", i);
        }
        return this.mAdxVideoHeight;
    }

    public int getAdxVideoWidth(int i) {
        if (this.mAdxVideoWidth == 0) {
            this.mAdxVideoWidth = getAssetWidth("adx_video", i);
        }
        return this.mAdxVideoWidth;
    }

    public SnaptubeAPIV1DataModel getAsset(String str) {
        return getAsset(str, Boolean.TRUE);
    }

    public int getAssetHeight(String str, int i) {
        SnaptubeAPIV1DataModel asset = getAsset(str);
        if (asset != null) {
            try {
                Double numberField = asset.getNumberField("height");
                if (numberField == null) {
                    numberField = asset.getNumberField("h");
                }
                if (numberField != null) {
                    return numberField.intValue();
                }
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public int getAssetWidth(String str, int i) {
        SnaptubeAPIV1DataModel asset = getAsset(str);
        if (asset != null) {
            try {
                Double numberField = asset.getNumberField("width");
                if (numberField == null) {
                    numberField = asset.getNumberField(FIELD_WIDTH_W);
                }
                if (numberField != null) {
                    return numberField.intValue();
                }
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public String getAvatar() {
        SnaptubeAPIV1DataModel asset = getAsset("avatar");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    public String getBannerUrl() {
        SnaptubeAPIV1DataModel asset = getAsset("banner");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    @Deprecated
    public String getBeacon(String str) {
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.errorLog(TAG, "getBeacon - Error: beacon type is null or empty");
        } else {
            for (SnaptubeBeacon snaptubeBeacon : getBeacons()) {
                if (str.equalsIgnoreCase(snaptubeBeacon.type)) {
                    return snaptubeBeacon.url;
                }
            }
        }
        return null;
    }

    public List<String> getBeaconUrls(String str) {
        List<SnaptubeAPIV1DataModel> beacons = this.mData.getBeacons(str);
        if (beacons != null && beacons.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (SnaptubeAPIV1DataModel snaptubeAPIV1DataModel : beacons) {
                String url = snaptubeAPIV1DataModel.getURL();
                if (!TextUtils.isEmpty(url)) {
                    arrayList.add(url);
                }
            }
            return arrayList;
        }
        return null;
    }

    @Deprecated
    public List<SnaptubeBeacon> getBeacons() {
        ArrayList arrayList = new ArrayList();
        if (this.mData == null) {
            ProductionEnv.w(TAG, "getBeacons - Error: ad data not present");
        } else {
            arrayList.addAll(createBeacons("impression"));
            arrayList.addAll(createBeacons("click"));
        }
        return arrayList;
    }

    public BiddingWinnerInfo getBiddingInfoIfValid() {
        String str = TAG;
        ProductionEnv.debugLog(str, getPlacementAlias() + " mData.ext " + this.mData.ext);
        Map<String, String> map = this.mData.ext;
        if (map != null) {
            AdForm adForm = AdForm.getAdForm(map.get(KEY_FORMAT));
            String str2 = this.mData.ext.get(KEY_BID_ID);
            String str3 = this.mData.ext.get("placement_id");
            String str4 = this.mData.ext.get("unit_id");
            String str5 = this.mData.ext.get(KEY_ADM);
            if (adForm != null && !TextUtils.isEmpty(this.mData.source) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                return new BiddingWinnerInfo(this.mData.source, str2, str3, adForm, str4, str5);
            }
        }
        return null;
    }

    public String getBrand() {
        String str;
        SnaptubeAPIV1DataModel asset = getAsset(GuardianManager.BRAND);
        if (asset != null) {
            str = asset.getText();
        } else {
            str = null;
        }
        if (str == null) {
            return getPackageName();
        }
        return str;
    }

    public String getClickUrl() {
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel == null) {
            ProductionEnv.w(TAG, "getClickUrl - Error: ad data not present");
            return null;
        }
        return snaptubeAPIV1AdModel.link;
    }

    public String getClickUrl2() {
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel == null) {
            ProductionEnv.w(TAG, "getClickUrl2 - Error: ad data not present");
            return null;
        }
        return snaptubeAPIV1AdModel.link2;
    }

    public String getCount() {
        SnaptubeAPIV1DataModel asset = getAsset(GuardianManager.COUNT);
        if (asset != null) {
            return tc.c(asset.getText());
        }
        return null;
    }

    public String getCreativeType() {
        SnaptubeAPIV1DataModel asset = getAsset("creative_type");
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    public String getCtaText() {
        SnaptubeAPIV1DataModel asset = getAsset(PubnativeAsset.CALL_TO_ACTION);
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    public long getCtitTime() {
        SnaptubeAPIV1DataModel meta = getMeta("ctit_time");
        if (meta != null) {
            try {
                return Long.parseLong(meta.getText());
            } catch (Exception e2) {
                ProductionEnv.logException(TAG + ":getCtitTime", e2);
                return 0L;
            }
        }
        return 0L;
    }

    public SnaptubeAPIV1AdModel getData() {
        return this.mData;
    }

    public SnapDataMap getDataMap() {
        return (SnapDataMap) ed1.a(getAsset("data_map"), SnapDataMap.class);
    }

    public String getDescription() {
        SnaptubeAPIV1DataModel asset = getAsset(PubnativeAsset.DESCRIPTION);
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    public SnaptubeAPIV1AdModel.BriefType getDescriptionType() {
        String str;
        SnaptubeAPIV1DataModel asset = getAsset("brief_type");
        if (asset != null) {
            str = asset.getText();
        } else {
            str = "";
        }
        try {
            return SnaptubeAPIV1AdModel.BriefType.valueOf(str);
        } catch (IllegalArgumentException unused) {
            return SnaptubeAPIV1AdModel.BriefType.DESCRIPTION;
        }
    }

    public String getDownloads() {
        SnaptubeAPIV1DataModel asset = getAsset("downloads");
        if (asset == null) {
            return null;
        }
        return asset.getText();
    }

    public long getEndCardCountDownMillis() {
        SnaptubeAPIV1DataModel asset = getAsset("endcard_config");
        if (asset != null) {
            return asset.getNumberField(FIELD_END_CARD_COUNT_DOWN_MILLIS).longValue();
        }
        return 0L;
    }

    public String getExtraProvider() {
        if (getDataMap() != null) {
            return getDataMap().getStringByName("ad_extra_provider");
        }
        return null;
    }

    public String getGroupId() {
        SnapDataMap dataMap = getDataMap();
        if (dataMap != null) {
            return dataMap.getStringByName(KEY_EXTRA_GROUP_ID);
        }
        return "";
    }

    public String getIconUrl() {
        SnaptubeAPIV1DataModel asset = getAsset("icon");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    public long getMcRequestTime() {
        return this.mMcRequestTime;
    }

    public SnaptubeAPIV1DataModel getMeta(String str) {
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel == null) {
            ProductionEnv.w(TAG, "getMeta - Error: ad data not present");
            return null;
        }
        return snaptubeAPIV1AdModel.getMeta(str);
    }

    public String getPackageName() {
        SnaptubeAPIV1DataModel meta = getMeta("packageName");
        if (meta != null) {
            return meta.getText();
        }
        return null;
    }

    public String getPlacementAlias() {
        View view = this.mAdView;
        if (view instanceof AdView) {
            return ((AdView) view).getPlacementAlias();
        }
        return null;
    }

    @Deprecated
    public String getPortraitBannerUrl() {
        return null;
    }

    public String getPreloadResource() {
        SnaptubeAPIV1DataModel asset = getAsset("preload_resource");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    public float getPrice() {
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel != null) {
            return snaptubeAPIV1AdModel.price;
        }
        return 0.0f;
    }

    public float getRating() {
        Double number;
        SnaptubeAPIV1DataModel asset = getAsset("rating");
        if (asset != null && (number = asset.getNumber()) != null) {
            try {
                return number.floatValue();
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
            }
        }
        return 0.0f;
    }

    public AppRes getResource() {
        return this.mData.getResource();
    }

    public String getReturnPageUrl() {
        SnaptubeAPIV1DataModel meta = getMeta("return_url");
        if (meta == null) {
            return null;
        }
        return meta.getText();
    }

    public String getTitle() {
        SnaptubeAPIV1DataModel asset = getAsset("title");
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    public String getVastVideo() {
        SnaptubeAPIV1DataModel asset = getAsset("adx_video");
        if (asset != null) {
            return asset.getStringField("vast");
        }
        return null;
    }

    public String getVideoDesc() {
        SnaptubeAPIV1DataModel asset = getAsset("video");
        if (asset != null) {
            return asset.getStringField(CampaignEx.JSON_KEY_DESC);
        }
        return null;
    }

    public int getVideoDuration() {
        return getVideoSize("video", "duration", 0);
    }

    public int getVideoHeight(int i) {
        if (this.mVideoHeight == 0) {
            this.mVideoHeight = getAssetHeight("video", i);
        }
        return this.mVideoHeight;
    }

    public int getVideoSize(String str, String str2, int i) {
        SnaptubeAPIV1DataModel asset = getAsset(str);
        if (asset != null) {
            try {
                Double numberField = asset.getNumberField(str2);
                if (numberField != null) {
                    return numberField.intValue();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return i;
    }

    public String getVideoTitle() {
        SnaptubeAPIV1DataModel asset = getAsset("video");
        if (asset != null) {
            return asset.getStringField("title");
        }
        return null;
    }

    public String getVideoUrl() {
        SnaptubeAPIV1DataModel asset = getAsset("video");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    public int getVideoWidth(int i) {
        if (this.mVideoWidth == 0) {
            this.mVideoWidth = getAssetWidth("video", i);
        }
        return this.mVideoWidth;
    }

    public long getWaitTimeStart() {
        return this.mWaitTimeStart;
    }

    public void handleClick(View view, String str) {
        String str2 = TAG;
        ProductionEnv.debugLog(str2, "handleClick view=" + view.getId());
        k(view);
        j(view, str);
    }

    public boolean hasEndCard() {
        SnaptubeAPIV1DataModel asset = getAsset("endcard_config");
        if (asset == null || !asset.getBooleanFiled(FIELD_IS_SHOW_END_CARD, false)) {
            return false;
        }
        return true;
    }

    public void hideLoadingView() {
        n54 n54Var = this.loadingViewManager;
        if (n54Var != null) {
            n54Var.d();
        }
    }

    public void invokeOnClick(View view) {
        SnaptubeAPIV1DataModel meta = getMeta("packageName");
        if (meta != null) {
            String text = meta.getText();
            if (!TextUtils.isEmpty(text)) {
                AdGuardPolicy$WhiteListPolicy.a(view.getContext(), text, SnaptubeNativeAdModel.NETWORK_NAME);
            }
        }
        g27.c(AdLogAction.CLICK_INTERNAL, getDataMap(), getPackageName());
    }

    public boolean isBiddingSuccess() {
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel != null && !TextUtils.isEmpty(snaptubeAPIV1AdModel.source) && AdType.SDK.getSource().equals(this.mData.type)) {
            return true;
        }
        return false;
    }

    public boolean isDrillEnable() {
        SnaptubeAPIV1DataModel asset = getAsset("click_config");
        if (asset == null) {
            return true;
        }
        return asset.getBooleanFiled(FIELD_DRILL, true);
    }

    public boolean isOpenInside() {
        SnaptubeAPIV1DataModel asset = getAsset("click_config");
        if (asset == null) {
            return true;
        }
        return asset.getBooleanFiled(FIELD_OPEN_INSIDE, true);
    }

    public boolean isStrictClick() {
        SnaptubeAPIV1DataModel asset = getAsset("click_config");
        if (asset == null) {
            return true;
        }
        return asset.getBooleanFiled(FIELD_STRICT_CLICK, true);
    }

    public boolean isTargetedPackageInstalled() {
        if (getResource() != null && getResource().getBaseInfo() != null) {
            return go3.d(GlobalConfig.getAppContext(), getResource().getBaseInfo().a);
        }
        return false;
    }

    public boolean isTriggerTypeOf(AppRes.TriggerType triggerType) {
        if (getResource() != null && getResource().getGuideTask() != null && getResource().getGuideTask().r == triggerType) {
            String str = TAG;
            ProductionEnv.debugLog(str, "isTriggerTypeOf expected = " + triggerType + " result = " + getResource().getGuideTask().r);
            return true;
        }
        return false;
    }

    public final void j(View view, String str) {
        boolean z;
        List singletonList;
        String str2 = TAG;
        ProductionEnv.debugLog(str2, "doClickAction " + view);
        ProductionEnv.v(TAG, "invokeOnClick");
        invokeOnClick(view);
        f fVar = this.mListener;
        boolean z2 = false;
        if (fVar != null) {
            z = fVar.a(this, view);
        } else {
            z = false;
        }
        this.mAppContext = view.getContext().getApplicationContext();
        this.mWaitTimeStart = System.currentTimeMillis();
        boolean z3 = true;
        if (getResource() != null && getResource().isEnabled()) {
            HashMap hashMap = new HashMap();
            if (!ke.a(this.mAppContext).L(this.mAdPos)) {
                hashMap.put("HIDE_LOADING_TAG", "HIDE_LOADING");
            }
            hashMap.put(KEY_HAS_CLICK_NOTIFIED, String.valueOf(z));
            boolean r = ((j10) fb1.a(this.mAppContext)).M0().r(getResource(), hashMap, false);
            hideLoadingView();
            if (r || getResource().isEnabled) {
                z3 = r;
            }
            if (!r("apk") && (!r("url") || !s("inside"))) {
                z2 = z3;
            }
            RxBus.d().g(1214, Boolean.valueOf(z2));
            return;
        }
        h27.o(this.mAppContext, getReturnPageUrl());
        fp.k(this.mAppContext).f(getPackageName(), this.mData.getMD5());
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel != null && snaptubeAPIV1AdModel.getNotification() != null) {
            AdNotificationManager.d().c(getPackageName(), this.mData.getNotification());
        }
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel2 = this.mData;
        if (snaptubeAPIV1AdModel2 != null && snaptubeAPIV1AdModel2.getStrategy() != null) {
            w08.a(this.mData, view);
            return;
        }
        at0 at0Var = this.mClickLinksHandler;
        if (at0Var == null || !at0Var.j()) {
            Context context = this.mAppContext;
            if (TextUtils.isEmpty(str)) {
                singletonList = null;
            } else {
                singletonList = Collections.singletonList(str);
            }
            if (!tc.d(this.mAdPos) && !tc.e(this.mAdPos)) {
                z2 = true;
            }
            at0 at0Var2 = new at0(context, this, singletonList, z2);
            this.mClickLinksHandler = at0Var2;
            at0Var2.g();
        }
        RxBus.d().g(1214, Boolean.TRUE);
    }

    public final void k(View view) {
        ProductionEnv.v(TAG, "doReportClick....");
        confirmClickBeacons(view);
    }

    public final String l() {
        SnapDataMap dataMap = getDataMap();
        if (dataMap != null) {
            return dataMap.getStringByName(KEY_EXTRA_FORMAT);
        }
        return null;
    }

    public final AppRes.b m() {
        AppRes resource = getResource();
        if (resource == null) {
            return null;
        }
        return resource.getGuideTask();
    }

    public final void o(View view) {
        ProductionEnv.v(TAG, "handleClick....");
        handleClick(view, null);
    }

    public final void p() {
        if (this.mAdsDelegate == null) {
            ((e) fb1.a(GlobalConfig.getAppContext())).M(this);
        }
    }

    public void prepareStartTracking() {
        ProductionEnv.v(TAG, "prepareStartTracking");
        View[] viewArr = this.mClickableView;
        if (viewArr != null) {
            for (View view : viewArr) {
                view.setOnClickListener(null);
            }
        }
    }

    public final boolean q() {
        AppRes.b m = m();
        if (m != null && (TextUtils.equals("apk", m.a) || TextUtils.equals(GUIDE_TYPE_APK_COMMON, m.a))) {
            return true;
        }
        return false;
    }

    public final boolean r(String str) {
        AppRes.b m = m();
        if (m != null && TextUtils.equals(str, m.a)) {
            return true;
        }
        return false;
    }

    public void recordAsset(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.mUsedAssets == null) {
                this.mUsedAssets = new ArrayList();
            }
            if (!this.mUsedAssets.contains(str)) {
                this.mUsedAssets.add(str);
            }
        }
    }

    public View.OnClickListener removeClickListener() {
        View[] viewArr = this.mClickableView;
        if (viewArr != null) {
            for (View view : viewArr) {
                view.setOnClickListener(null);
            }
        }
        return new c();
    }

    public final boolean s(String str) {
        AppRes.b m = m();
        if (m != null && TextUtils.equals(str, m.h)) {
            return true;
        }
        return false;
    }

    public void setAdPos(String str) {
        this.mAdPos = str;
        this.mExtras.put(SnaptubeNetworkAdapter.AD_POS, str);
        this.mExtras.put("client_receive_resp_timestamp", Long.valueOf(System.currentTimeMillis()));
    }

    public void setMcRequestTime(long j) {
        this.mMcRequestTime = j;
    }

    public void setPlacementId(String str) {
        this.placementId = str;
    }

    public void setUseBackgroundClick(boolean z) {
        ProductionEnv.v(TAG, "setUseBackgroundClick");
        this.mUseBackgroundClick = z;
    }

    public void setUseClickLoader(boolean z) {
        ProductionEnv.v(TAG, "setUseClickLoader");
        this.mUseClickLoader = z;
    }

    public void showLoadingView() {
        n54 n54Var = this.loadingViewManager;
        if (n54Var != null) {
            n54Var.g();
        }
    }

    public void startTracking(View view, f fVar) {
        ProductionEnv.v(TAG, "startTracking: both ad view & clickable view are same");
        startTracking(view, new View[]{view}, fVar);
    }

    public void stopTracking() {
        ProductionEnv.v(TAG, "stopTracking");
        this.mClickableView = null;
        this.mAdView = null;
        this.mListener = null;
        n54 n54Var = this.loadingViewManager;
        if (n54Var != null) {
            n54Var.d();
        }
        this.loadingViewManager = null;
    }

    public final /* synthetic */ void t(View view) {
        ta taVar = this.mAdOnClickDelegate;
        if (taVar != null) {
            taVar.e(view);
        }
        o(view);
    }

    public String toString() {
        return "SnaptubeAdModel{mListener=" + this.mListener + ", mUseClickLoader=" + this.mUseClickLoader + ", mUseBackgroundClick=" + this.mUseBackgroundClick + ", mData=" + this.mData + ", mUsedAssets=" + this.mUsedAssets + ", mIsImpressionConfirmed=" + this.mIsImpressionConfirmed + ", mIsClickConfirmed=" + this.mIsClickConfirmed + ", mClickableView=" + Arrays.toString(this.mClickableView) + ", mAdView=" + this.mAdView + ", loadingViewManager=" + this.loadingViewManager + ", mMcRequestTime=" + this.mMcRequestTime + ", mAppContext=" + this.mAppContext + '}';
    }

    public final /* synthetic */ void u(View view) {
        ta taVar = this.mAdOnClickDelegate;
        if (taVar != null) {
            taVar.e(view);
        }
        ProductionEnv.v(TAG, "onClick detected");
        o(view);
    }

    public final void v(long j, long j2) {
        ArrayMap arrayMap = new ArrayMap();
        String str = TAG;
        ProductionEnv.debugLog(str, "logCtitEnd...duration=" + j + ",costTime=" + j2);
        arrayMap.put("time_cost", Long.toString(j2));
        arrayMap.put("duration", Long.toString(j));
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.CTIT_END).H(getPackageName()).x(arrayMap).a());
    }

    public final void w() {
        ProductionEnv.debugLog(TAG, "logCtitStart...");
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.CTIT_STRAT).H(getPackageName()).a());
    }

    public SnaptubeAPIV1DataModel getAsset(String str, Boolean bool) {
        SnaptubeAPIV1AdModel snaptubeAPIV1AdModel = this.mData;
        if (snaptubeAPIV1AdModel == null) {
            ProductionEnv.w(TAG, "getAsset - Error: ad data not present");
            return null;
        }
        SnaptubeAPIV1DataModel asset = snaptubeAPIV1AdModel.getAsset(str);
        if (asset != null) {
            recordAsset(asset.getTracking());
            return asset;
        }
        return asset;
    }

    public void startTracking(View view, View[] viewArr, f fVar) {
        View[] viewArr2;
        ProductionEnv.v(TAG, "startTracking");
        this.mListener = fVar;
        this.mAdView = view;
        if (view != null) {
            this.mAdOnClickDelegate = new ta(view.getContext());
        }
        List asList = Arrays.asList(viewArr);
        asList.remove((Object) null);
        this.mClickableView = (View[]) asList.toArray();
        n54 n54Var = new n54();
        this.loadingViewManager = n54Var;
        n54Var.f(this.mAdView);
        if (this.mAdView == null) {
            ProductionEnv.w(TAG, "startTracking - ad view is null, cannot start tracking");
        } else if (this.mIsImpressionConfirmed) {
            ProductionEnv.v(TAG, "startTracking - impression is already confirmed, dropping impression tracking");
        } else {
            ProductionEnv.v(TAG, "startTracking - use adView internal impression tracking.");
        }
        View[] viewArr3 = this.mClickableView;
        if (viewArr3 != null && viewArr3.length != 0) {
            String packageName = getPackageName();
            for (final View view2 : this.mClickableView) {
                if (view2.getId() == R$id.nativeAdCallToAction && !TextUtils.isEmpty(packageName) && q() && (view2 instanceof AdProgressRoundTextView)) {
                    AdProgressRoundTextView adProgressRoundTextView = (AdProgressRoundTextView) view2;
                    adProgressRoundTextView.setPackageName(packageName);
                    long ctitTime = getCtitTime();
                    if (ctitTime > 0) {
                        adProgressRoundTextView.setCtitButtonClickListener(ctitTime, new b(getCtitTime(), view2, packageName));
                    } else {
                        adProgressRoundTextView.setNormalButtonClickListener(new AdProgressRoundTextView.d() { // from class: o.wf7
                            @Override // com.snaptube.ads.nativead.AdProgressRoundTextView.d
                            public final void d() {
                                SnaptubeAdModel.this.t(view2);
                            }
                        });
                    }
                } else {
                    view2.setOnClickListener(new View.OnClickListener() { // from class: o.xf7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            SnaptubeAdModel.this.u(view3);
                        }
                    });
                }
            }
            return;
        }
        ProductionEnv.w(TAG, "startTracking - Error: click view is null, clicks won't be tracked");
    }
}
