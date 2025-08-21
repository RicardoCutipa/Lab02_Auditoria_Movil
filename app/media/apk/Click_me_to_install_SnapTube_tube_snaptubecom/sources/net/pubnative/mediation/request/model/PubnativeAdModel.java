package net.pubnative.mediation.request.model;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snaptube.ad.tracker.TrackManager;
import com.snaptube.ad.tracker.activity.AdActivityTracker;
import com.snaptube.ad.tracker.activity.a;
import com.snaptube.adLog.model.AdStatus;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.base.AdMediaType;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.base.BaseApplication;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.imageloader.DiskCacheStrategy;
import com.snaptube.imageloader.DownsampleStrategy;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$drawable;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.broadcast.MediationEventBus;
import net.pubnative.mediation.config.Dimension;
import net.pubnative.mediation.config.PubnativeDeliveryManager;
import net.pubnative.mediation.insights.PubnativeInsightsManager;
import net.pubnative.mediation.insights.model.PubnativeInsightDataModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import net.pubnative.mediation.utils.AdFormFilterUtils;
import net.pubnative.mediation.utils.AdQualityTracking;
import o.a7;
import o.e83;
import o.f83;
import o.hi6;
import o.jk1;
import o.kb0;
import o.lj3;
import o.og8;
import o.p93;
import o.pj3;
import o.q54;
import o.ud;
import o.ui6;
import o.v44;
import o.v68;
import o.vv7;
import o.w52;
import o.x6;
import o.xg3;
import o.xh3;
import o.ya3;
import o.yg3;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes5.dex */
public abstract class PubnativeAdModel extends BaseAdModel implements f83, yg3, yg3.a, a.b, Comparable<PubnativeAdModel> {
    public static final String PREF_NAME = "pref.fan";
    private static final int RATINGBAR_STARS_NUM = 5;
    private static final String TAG = w52.a("PubnativeAdModel");
    public static final String VALIDITY_PERIOD = "/validity_period";
    protected long endLoadingTime;
    protected int mBannerMarginBottom;
    protected int mBannerMarginEnd;
    protected int mBannerMarginStart;
    protected int mBannerMarginTop;
    private float price;
    private String realAdPos;
    protected long startLoadingTime;
    protected Context mContext = null;
    protected Listener mListener = null;
    protected PubnativeInsightDataModel mTrackingInfoModel = null;
    protected String mImpressionTrackingURL = null;
    protected String mClickTrackingURL = null;
    protected Map<String, String> mImpressionParameters = null;
    protected Map<String, String> mClickParameters = null;
    protected boolean mImpressionTracked = false;
    protected volatile boolean mImpressionSDKTracked = false;
    protected boolean mFillTracked = false;
    protected boolean mClickTracked = false;
    protected boolean mCloseTracked = false;
    protected boolean mRendered = false;
    protected String mPlacementId = null;
    protected String mAdPos = null;
    protected int mPriority = -1;
    protected long mRequestTimestamp = -1;
    protected long mImpressionTimestamp = -1;
    protected long mGeneratedTimestamp = SystemClock.elapsedRealtime();
    private final v68 trackingModel = TrackManager.c(this, this);
    protected View mTitleView = null;
    protected View mSocailContextView = null;
    protected View mBrandView = null;
    protected View mDescriptionView = null;
    protected View mIconView = null;
    protected View mCoverView = null;
    protected View mRatingView = null;
    protected View mCallToActionView = null;
    protected List<View> mCallToActionViews = null;
    protected int mFilledOrder = -1;
    protected boolean mCallCreated = false;
    protected boolean mIsVirtualRequest = false;
    protected AdRequestType mAdRequestType = null;
    protected String mWaterfallConfig = null;
    protected Map<String, Object> mExtras = Collections.synchronizedMap(new HashMap());
    protected int mBannerWidth = 328;
    protected int mBannerRadius = 0;
    protected boolean isFillExtraStandardInfo = false;
    protected List<String> mImpressionCallbacks = null;
    protected List<String> mClickCallbacks = null;
    private final AdActivityTracker adActivityTracker = new AdActivityTracker(this);
    private String packageName = null;
    private boolean isHighestPriceOfRequests = false;
    private int age = 0;

    /* loaded from: classes5.dex */
    public interface Listener {
        void onAdClick(PubnativeAdModel pubnativeAdModel);

        void onAdClose(PubnativeAdModel pubnativeAdModel);

        void onAdImpressionConfirmed(PubnativeAdModel pubnativeAdModel);

        void onAdRewarded(PubnativeAdModel pubnativeAdModel);

        void onAdSkip(PubnativeAdModel pubnativeAdModel);
    }

    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;
        public final /* synthetic */ long d;
        public final /* synthetic */ long e;
        public final /* synthetic */ long f;

        public a(long j, long j2, long j3, long j4, long j5) {
            this.b = j;
            this.c = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLogV2Event.a v = AdLogV2Event.a.b(AdLogV2Action.AD_IMPRESSION_NETWORK).R(new AdLogDataFromAdModel(PubnativeAdModel.this)).v(this.b);
            if (this.c > 0) {
                Map<String, Object> ensureExtras = PubnativeAdModel.this.ensureExtras();
                ensureExtras.put("black_screen_elapsed", Long.valueOf(this.d - this.c));
                ensureExtras.put("ad_fill_to_impression_elapsed", Long.valueOf(SystemClock.elapsedRealtime() - PubnativeAdModel.this.mGeneratedTimestamp));
                v.x(ensureExtras);
            }
            AdLogV2Event a = v.a();
            Map<String, Object> extras = a.getExtras();
            if (extras == null) {
                extras = new HashMap<>();
                a.setExtras(extras);
            }
            extras.put("fullscreen_ads_impression_interval", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(this.e)));
            extras.put("fullscreen_ads_impression_count", Long.valueOf(this.f));
            com.snaptube.ads_log_v2.b.g().j(a);
        }
    }

    /* loaded from: classes5.dex */
    public class b implements Runnable {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ PubnativeAdModel b;
        public final /* synthetic */ long c;
        public final /* synthetic */ String d;

        public b(boolean z, PubnativeAdModel pubnativeAdModel, long j, String str) {
            this.a = z;
            this.b = pubnativeAdModel;
            this.c = j;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a) {
                AdLogV2Event.a u = AdLogV2Event.a.b(AdLogV2Action.AD_CLICK_NETWORK).R(new AdLogDataFromAdModel(this.b)).v(this.c).u(Long.valueOf(this.c - this.b.mImpressionTimestamp));
                long startLoadingTime = this.b.getStartLoadingTime();
                if (startLoadingTime > 0) {
                    long endLoadingTime = this.b.getEndLoadingTime();
                    if (endLoadingTime <= 0) {
                        endLoadingTime = System.currentTimeMillis();
                    }
                    Map<String, Object> ensureExtras = this.b.ensureExtras();
                    ensureExtras.put("black_screen_elapsed", Long.valueOf(endLoadingTime - startLoadingTime));
                    u.x(ensureExtras);
                }
                AdLogV2Event a = u.a();
                this.b.fillClickAdLogEvent(a);
                com.snaptube.ads_log_v2.b.g().j(a);
                if (this.b.needUpdateAdLogAttributionCacheWhenClick()) {
                    AdLogAttributionCache.j().r(this.d, a);
                }
            }
            AdLogV2Event a2 = AdLogV2Event.a.b(AdLogV2Action.AD_CLICK_INTERNAL).R(new AdLogDataFromAdModel(this.b)).a();
            this.b.fillClickAdLogEvent(a2);
            com.snaptube.ads_log_v2.b.g().j(a2);
            if (this.b.needUpdateAdLogAttributionCacheWhenClick()) {
                AdLogAttributionCache.j().r(this.d, a2);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class c implements Runnable {
        public final /* synthetic */ PubnativeAdModel a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;

        public c(PubnativeAdModel pubnativeAdModel, long j, long j2) {
            this.a = pubnativeAdModel;
            this.b = j;
            this.c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdLogV2Action adLogV2Action;
            if (PubnativeAdModel.this.mFillTracked) {
                adLogV2Action = AdLogV2Action.AD_FILL_INTERNAL;
            } else {
                adLogV2Action = AdLogV2Action.AD_FILL;
            }
            AdLogV2Event a = AdLogV2Event.a.b(adLogV2Action).R(new AdLogDataFromAdModel(this.a)).f(Long.valueOf(this.b)).v(this.c).a();
            PubnativeAdModel.this.mFillTracked = true;
            com.snaptube.ads_log_v2.b.g().j(a);
        }
    }

    private void addAdQualityTrackingWhenActivityStartIfNeeded() {
        if (getAdForm().isFullscreenAds() && x6.c() != null && getAdQualityTrackingListener() == null) {
            setAdQualityTrackingListener(new AdQualityTracking());
        }
    }

    public static AdxBannerContainer findAdxBanner(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AdxBannerContainer) {
                return (AdxBannerContainer) childAt;
            }
        }
        return null;
    }

    private void invokeOnAdV1Impression() {
        PubnativeInsightDataModel pubnativeInsightDataModel;
        String str = TAG;
        ProductionEnv.v(str, "invokeOnAdImpressionConfirmed, pos:" + getAdPos() + ", placementId:" + getPlacementId() + ",mImpressionTrackingURL=" + this.mImpressionTrackingURL);
        if (getAdForm().isFullscreenAds()) {
            EventCounterManager.a("fullscreen_ads_interval").b();
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onAdImpressionConfirmed(this);
        }
        if (!this.mImpressionTracked) {
            this.mImpressionTracked = true;
            Context context = this.mContext;
            if (context != null && (pubnativeInsightDataModel = this.mTrackingInfoModel) != null) {
                PubnativeDeliveryManager.logImpression(context, pubnativeInsightDataModel.placement_name);
                PubnativeInsightsManager.trackData(this.mContext, this.mImpressionTrackingURL, this.mImpressionParameters, this.mTrackingInfoModel);
            }
            this.mImpressionTimestamp = SystemClock.elapsedRealtime();
            logImpression(this);
        } else if (this.trackingModel.b()) {
            logImpressionAction(AdLogV2Action.AD_IMPRESSION_INTERNAL);
        }
    }

    private static boolean isMediationClickAdGuardEnable(Context context) {
        return context.getSharedPreferences(PREF_NAME, 0).getBoolean("/adguard/mediation_click_guard", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$logAdClose$1(PubnativeAdModel pubnativeAdModel, long j) {
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_CLOSE).R(new AdLogDataFromAdModel(pubnativeAdModel)).v(j).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logAdDropped$2(long j, boolean z) {
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_DROPPED).R(new AdLogDataFromAdModel(this)).v(j).w("arg_bool", Boolean.valueOf(z)).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logImpressionAction$0(AdLogV2Action adLogV2Action, long j) {
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(adLogV2Action).R(new AdLogDataFromAdModel(this)).v(j).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLifecycleLeave$4(Map map) {
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_LEFT_APPLICATION).R(new AdLogDataFromAdModel(this)).x(map).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLifecycleNoTrack$5(Map map) {
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_ACTIVITY_NOT_TRACK).R(new AdLogDataFromAdModel(this)).x(map).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLifecycleTrack$3(Map map) {
        try {
            JSONObject adQualityTrackingInfo = getAdQualityTrackingInfo();
            if (adQualityTrackingInfo != null) {
                adQualityTrackingInfo.put("is_leave_application", map.remove("is_leave_application"));
                putExtras("arg4", adQualityTrackingInfo.toString());
            }
        } catch (Exception e) {
            ProductionEnv.logException("ToJsonException", e);
        }
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_LIFECYCLE).R(new AdLogDataFromAdModel(this)).x(map).a());
    }

    private static void logClick(PubnativeAdModel pubnativeAdModel, String str, boolean z) {
        ThreadPool.a(new b(z, pubnativeAdModel, SystemClock.elapsedRealtime(), str));
    }

    public static void logImpression(PubnativeAdModel pubnativeAdModel) {
        long endLoadingTime;
        long count = EventCounterManager.a("fullscreen_ads_interval").getCount();
        long c2 = EventCounterManager.a("fullscreen_ads_interval").c();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long startLoadingTime = pubnativeAdModel.getStartLoadingTime();
        if (pubnativeAdModel.getEndLoadingTime() < startLoadingTime) {
            endLoadingTime = System.currentTimeMillis();
        } else {
            endLoadingTime = pubnativeAdModel.getEndLoadingTime();
        }
        ThreadPool.a(new a(elapsedRealtime, startLoadingTime, endLoadingTime, c2, count));
    }

    private void logImpressionAction(final AdLogV2Action adLogV2Action) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        ThreadPool.a(new Runnable() { // from class: o.u96
            @Override // java.lang.Runnable
            public final void run() {
                PubnativeAdModel.this.lambda$logImpressionAction$0(adLogV2Action, elapsedRealtime);
            }
        });
    }

    public static void setBlurBg(View view, String str, int i, int i2) {
        Context context;
        if ((view instanceof ImageView) && (context = view.getContext()) != null) {
            if (!(context instanceof Activity) || vv7.U(context)) {
                ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(view).y(str).j()).o0(true)).r0(new kb0(i, i2))).H0((ImageView) view);
            }
        }
    }

    public static void setBlurImage(View view, Bitmap bitmap, int i, int i2) {
        Context context;
        if ((view instanceof ImageView) && (context = view.getContext()) != null) {
            if (!(context instanceof Activity) || vv7.U(context)) {
                ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(view).r(bitmap).j()).o0(true)).r0(new kb0(i, i2))).H0((ImageView) view);
            }
        }
    }

    public static void setImage(View view, String str, String str2, AdForm adForm) {
        setImage(view, str, str2, adForm, null);
    }

    public static void setRating(View view, View view2, float f) {
        int i;
        if (f > 3.5f) {
            i = 0;
        } else {
            i = 8;
        }
        if (view instanceof RatingBar) {
            view.setVisibility(i);
            RatingBar ratingBar = (RatingBar) view;
            ratingBar.setNumStars(5);
            ratingBar.setRating(f);
        }
        if (view2 instanceof TextView) {
            view2.setVisibility(i);
            ((TextView) view2).setText(String.valueOf(f));
        }
    }

    private void setSizeStandardInfo(boolean z, int i, int i2) {
        if (!this.isFillExtraStandardInfo) {
            this.isFillExtraStandardInfo = true;
            this.mExtras.put("is_standard", Boolean.valueOf(z));
            this.mExtras.put("ad_pos_width", Integer.valueOf(i));
            this.mExtras.put("ad_pos_length", Integer.valueOf(i2));
        }
    }

    public static void setText(View view, String str) {
        if (view instanceof TextView) {
            ((TextView) view).setText(str);
        }
    }

    private static boolean shouldDownSample(String str) {
        if (TextUtils.isEmpty(str) || !GlobalConfig.isEnableImageCompressForBigCard()) {
            return false;
        }
        if (!str.contains("youtube_details_banner") && !str.contains("youtube_feedstream")) {
            return false;
        }
        return true;
    }

    private static boolean shouldSkipMemory(AdForm adForm) {
        if (adForm == null) {
            return false;
        }
        if (AdForm.INTERSTITIAL != adForm && AdForm.NATIVE != adForm) {
            return false;
        }
        return true;
    }

    private void updateFillTimestamp(long j) {
        Map<String, Object> map = this.mExtras;
        if (map != null) {
            map.put("client_fill_time", Long.valueOf(j));
        }
    }

    @NonNull
    public PubnativeAdModel adModelCreated() {
        if (!this.mCallCreated) {
            preLoadGif();
        }
        this.mCallCreated = true;
        return this;
    }

    public boolean bindAdxBanner(ViewGroup viewGroup) {
        return false;
    }

    public boolean bindMediaView(View view, int i, int i2) {
        return false;
    }

    public boolean canScaling() {
        return true;
    }

    public void destroy() {
    }

    @NonNull
    public Map<String, Object> ensureExtras() {
        HashMap hashMap;
        Map<String, Object> extras = getExtras();
        try {
            if (extras == null) {
                hashMap = new HashMap();
            } else {
                hashMap = new HashMap(extras);
            }
            return hashMap;
        } catch (Exception e) {
            ProductionEnv.errorLog(TAG, "ensureExtras: error on retrieve extras", e);
            return new HashMap();
        }
    }

    @NonNull
    public AdLogV2Event fillClickAdLogEvent(@NonNull AdLogV2Event adLogV2Event) {
        return adLogV2Event;
    }

    public abstract AdForm getAdForm();

    public String getAdGlobalId() {
        return null;
    }

    public String getAdMediaType() {
        return AdMediaType.NONE.getType();
    }

    @Override // o.f83
    public String getAdPos() {
        return this.mAdPos;
    }

    public AdRequestType getAdRequestType() {
        return this.mAdRequestType;
    }

    public AdStatus getAdStatus() {
        return AdStatus.READY;
    }

    public String getAdVastFile() {
        return null;
    }

    public String getAdVastType() {
        return null;
    }

    public String getAdVastUrl() {
        return null;
    }

    public int getAdVideoHeight() {
        return -2;
    }

    public int getAdVideoWidth() {
        return -1;
    }

    public View getAdvertisingDisclosureView(Context context) {
        return null;
    }

    public int getAdxBannerHeight() {
        return -1;
    }

    public String getAdxBannerHtml() {
        return null;
    }

    public int getAdxBannerWidth() {
        return -1;
    }

    public int getAge() {
        return this.age;
    }

    public String getAvatar() {
        return null;
    }

    public int getBannerMarginStartAndEnd() {
        return this.mBannerMarginStart + this.mBannerMarginEnd;
    }

    public int getBannerRadius() {
        return this.mBannerRadius;
    }

    public String getBannerUrl() {
        return null;
    }

    public int getBannerWidth() {
        return this.mBannerWidth;
    }

    public String getBidderName() {
        if (getProvider() != null) {
            return getProvider();
        }
        return "";
    }

    public String getBlockDimensionInfoJsonString() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(getPackageName())) {
                jSONObject.put(Dimension.PACKAGE_NAME.getValue(), getPackageName());
            }
            if (!TextUtils.isEmpty(getCreativeId())) {
                jSONObject.put(Dimension.CREATIVE_ID.getValue(), getCreativeId());
            }
            if (!TextUtils.isEmpty(getImageUrl())) {
                jSONObject.put(Dimension.IMAGE_URL.getValue(), getImageUrl());
            }
            if (!TextUtils.isEmpty(getVideoUrl())) {
                jSONObject.put(Dimension.VIDEO_URL.getValue(), getVideoUrl());
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            ProductionEnv.errorLog(TAG, e);
            return "";
        }
    }

    public String getBrand() {
        return null;
    }

    public String getCallToAction() {
        return null;
    }

    public String getCount() {
        return null;
    }

    public String getCreativeId() {
        return null;
    }

    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    public String getDescription() {
        return null;
    }

    public AdForm getDisplayType() {
        return getAdForm();
    }

    public long getEndLoadingTime() {
        return this.endLoadingTime;
    }

    public Map<String, Object> getExtras() {
        return this.mExtras;
    }

    public int getFilledOrder() {
        return this.mFilledOrder;
    }

    public String getGroupId() {
        return "";
    }

    public String getGuideType() {
        return null;
    }

    public String getIconUrl() {
        return null;
    }

    public String getImageUrl() {
        return null;
    }

    public boolean getIsFillExtraStandardInfo() {
        return this.isFillExtraStandardInfo;
    }

    public boolean getIsHighestPriceOfRequests() {
        return this.isHighestPriceOfRequests;
    }

    public boolean getIsRendered() {
        return this.mRendered;
    }

    public String getNetworkCode() {
        PubnativeInsightDataModel pubnativeInsightDataModel = this.mTrackingInfoModel;
        if (pubnativeInsightDataModel != null) {
            return pubnativeInsightDataModel.network;
        }
        return null;
    }

    public abstract String getNetworkName();

    public String getPackageName() {
        return this.packageName;
    }

    public String getPlacementId() {
        return this.mPlacementId;
    }

    public float getPrice() {
        return this.price;
    }

    public final int getPriority() {
        return this.mPriority;
    }

    public abstract String getProvider();

    public String getRealAdPos() {
        if (TextUtils.isEmpty(this.realAdPos)) {
            return this.mAdPos;
        }
        return this.realAdPos;
    }

    public long getRemainLifeMills() {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(PREF_NAME, 0);
        return (sharedPreferences.getInt("/" + getProvider() + VALIDITY_PERIOD, (int) TimeUnit.HOURS.toMillis(1L)) - SystemClock.elapsedRealtime()) + this.mGeneratedTimestamp;
    }

    public String getSocialContext() {
        return null;
    }

    public float getStarRating() {
        return 0.0f;
    }

    public long getStartLoadingTime() {
        return this.startLoadingTime;
    }

    public String getTitle() {
        return null;
    }

    @Override // o.yg3
    @NonNull
    public v68 getTrackingModel() {
        return this.trackingModel;
    }

    public String getVastVideo() {
        return null;
    }

    public String getVideoDesc() {
        return null;
    }

    public int getVideoDuration() {
        return 0;
    }

    public String getVideoTitle() {
        return null;
    }

    public String getVideoUrl() {
        return null;
    }

    public String getWaterfallConfig() {
        return this.mWaterfallConfig;
    }

    public boolean ifSkipRenderAndPerformClick(@NonNull ViewGroup viewGroup) {
        return false;
    }

    @Deprecated
    public boolean interceptBindData(Context context, ViewGroup viewGroup) {
        return false;
    }

    public void invokeOnAdClick() {
        PubnativeInsightDataModel pubnativeInsightDataModel;
        String str = TAG;
        ProductionEnv.v(str, "invokeOnAdClick mClickTracked=" + this.mClickTracked + ",mClickTrackingURL=" + this.mClickTrackingURL);
        onAdClickCallback();
        boolean z = this.mClickTracked;
        boolean z2 = z ^ true;
        if (!z) {
            this.mClickTracked = true;
            Context context = this.mContext;
            if (context != null && (pubnativeInsightDataModel = this.mTrackingInfoModel) != null) {
                PubnativeInsightsManager.trackData(context, this.mClickTrackingURL, this.mClickParameters, pubnativeInsightDataModel);
            }
        }
        prepareLogParam();
        logClick(this, getPackageName(), z2);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onAdClick(this);
        }
        Context context2 = this.mContext;
        if (context2 != null && isMediationClickAdGuardEnable(context2.getApplicationContext())) {
            Bundle bundle = new Bundle();
            bundle.putString(MediationEventBus.PARAM_PROVIDER, getNetworkName());
            bundle.putString("packageName", getPackageName());
            q54.b(this.mContext).d(MediationEventBus.newAdEvent(MediationEventBus.EV_AD_CLICK, bundle));
        }
        q54.b(BaseApplication.d()).d(MediationEventBus.newAdEvent(MediationEventBus.EVENT_INTERNAL_AD_CLICK, null));
    }

    public void invokeOnAdClose() {
        if (!this.mCloseTracked) {
            this.mCloseTracked = true;
            logAdClose(this);
            Listener listener = this.mListener;
            if (listener != null) {
                listener.onAdClose(this);
            }
        }
    }

    public void invokeOnAdDropped() {
        logAdDropped(false);
    }

    public void invokeOnAdDroppedByAdBlock() {
        logAdDropped(true);
    }

    public void invokeOnAdImpressionConfirmed() {
        if (!this.trackingModel.b()) {
            invokeOnAdV1Impression();
        }
    }

    public void invokeOnAdImpressionSDKConfirmed() {
        ProductionEnv.v(TAG, "invokeOnAdImpressionSDKConfirmed");
        v68 v68Var = this.trackingModel;
        AdLogV2Action adLogV2Action = AdLogV2Action.AD_IMPRESSION_SDK;
        if (v68Var.a(adLogV2Action.getName())) {
            invokeOnAdV1Impression();
            return;
        }
        if (this.mImpressionSDKTracked) {
            adLogV2Action = AdLogV2Action.AD_IMPRESSION_SDK_REALTIME;
        }
        logImpressionAction(adLogV2Action);
        if (!this.mImpressionSDKTracked) {
            this.mImpressionSDKTracked = true;
        }
    }

    public void invokeOnAdRewarded() {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onAdRewarded(this);
        }
    }

    public void invokeOnAdSkip() {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onAdSkip(this);
        }
    }

    public void invokeOnBannerAdImpressionSDKConfirmed(View view) {
        setStandardInfoWhenBannerImpression(view);
        invokeOnAdImpressionSDKConfirmed();
    }

    public boolean isAdValidToShow() {
        if (getAdForm() != AdForm.NATIVE) {
            return true;
        }
        if (TextUtils.isEmpty(getCallToAction())) {
            return false;
        }
        if (!TextUtils.isEmpty(getSocialContext()) || !TextUtils.isEmpty(getDescription())) {
            return true;
        }
        return false;
    }

    @Override // o.f83
    public boolean isFirstFill() {
        if (getFilledOrder() <= 0) {
            return true;
        }
        return false;
    }

    public boolean isNative() {
        return false;
    }

    public boolean isThirdPartyAdModel() {
        return !(this instanceof ya3);
    }

    @CallSuper
    public boolean isValid() {
        if (getRemainLifeMills() > 0) {
            return true;
        }
        return false;
    }

    public boolean isVirtualRequest() {
        return this.mIsVirtualRequest;
    }

    public void logAdClose(final PubnativeAdModel pubnativeAdModel) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        ThreadPool.a(new Runnable() { // from class: o.v96
            @Override // java.lang.Runnable
            public final void run() {
                PubnativeAdModel.lambda$logAdClose$1(PubnativeAdModel.this, elapsedRealtime);
            }
        });
    }

    public void logAdDropped(final boolean z) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        ThreadPool.a(new Runnable() { // from class: o.w96
            @Override // java.lang.Runnable
            public final void run() {
                PubnativeAdModel.this.lambda$logAdDropped$2(elapsedRealtime, z);
            }
        });
    }

    public final void logAdFillEvent() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.mRequestTimestamp;
        long j2 = -1;
        if (j != -1) {
            j2 = currentTimeMillis - j;
        }
        updateFillTimestamp(currentTimeMillis);
        ThreadPool.a(new c(this, j2, SystemClock.elapsedRealtime()));
        if (isThirdPartyAdModel()) {
            TrackManager.a(getTrackingModel());
            TrackManager.h(getTrackingModel());
        }
    }

    @Deprecated
    public void logAdFillInternalEvent() {
        logAdFillEvent();
    }

    public boolean needUpdateAdLogAttributionCacheWhenClick() {
        return true;
    }

    @Override // o.yg3.a
    public void onBeginToRender(boolean z) {
        AdLogV2Action adLogV2Action;
        String str = TAG;
        ProductionEnv.d(str, "onBeginToRender: " + getAdPos() + ", repeat: " + z + ", model:" + getClass().getSimpleName());
        if (z) {
            adLogV2Action = AdLogV2Action.AD_IMPRESSION_BEGIN_TO_RENDER_REALTIME;
        } else {
            adLogV2Action = AdLogV2Action.AD_IMPRESSION_BEGIN_TO_RENDER;
        }
        logImpressionAction(adLogV2Action);
    }

    @Override // o.yg3.a
    public void onDisplayImpression(boolean z) {
        AdLogV2Action adLogV2Action;
        String str = TAG;
        ProductionEnv.d(str, "onDisplayImpression: " + getAdPos() + ", repeat: " + z + ", model:" + getClass().getSimpleName());
        if (z) {
            adLogV2Action = AdLogV2Action.AD_IMPRESSION_DISPLAY_REALTIME;
        } else {
            adLogV2Action = AdLogV2Action.AD_IMPRESSION_DISPLAY;
        }
        logImpressionAction(adLogV2Action);
    }

    @Override // com.snaptube.ad.tracker.activity.a.b
    public void onLifecycleLeave(@NonNull final Map<String, Object> map) {
        ThreadPool.a(new Runnable() { // from class: o.z96
            @Override // java.lang.Runnable
            public final void run() {
                PubnativeAdModel.this.lambda$onLifecycleLeave$4(map);
            }
        });
    }

    @Override // com.snaptube.ad.tracker.activity.a.b
    public void onLifecycleNoTrack(@NonNull final Map<String, Object> map) {
        ThreadPool.a(new Runnable() { // from class: o.y96
            @Override // java.lang.Runnable
            public final void run() {
                PubnativeAdModel.this.lambda$onLifecycleNoTrack$5(map);
            }
        });
    }

    @Override // com.snaptube.ad.tracker.activity.a.b
    public void onLifecycleStart() {
        addAdQualityTrackingWhenActivityStartIfNeeded();
        onAdActivityStart();
    }

    @Override // com.snaptube.ad.tracker.activity.a.b
    public void onLifecycleTrack(@NonNull final Map<String, Object> map) {
        ThreadPool.a(new Runnable() { // from class: o.x96
            @Override // java.lang.Runnable
            public final void run() {
                PubnativeAdModel.this.lambda$onLifecycleTrack$3(map);
            }
        });
    }

    @Override // o.yg3.a
    public void onMappedImpression(boolean z) {
        String str = TAG;
        ProductionEnv.d(str, "onMappedImpression: " + getAdPos() + ", repeat: " + z + ", model:" + getClass().getSimpleName());
        if (z) {
            invokeOnAdV1Impression();
        }
    }

    @Override // o.yg3.a
    public void onViewableImpression(boolean z) {
        AdLogV2Action adLogV2Action;
        String str = TAG;
        ProductionEnv.d(str, "onViewableImpression: " + getAdPos() + ", repeat: " + z + ", model:" + getClass().getSimpleName());
        if (z) {
            adLogV2Action = AdLogV2Action.AD_IMPRESSION_VIEWABLE_REALTIME;
        } else {
            adLogV2Action = AdLogV2Action.AD_IMPRESSION_VIEWABLE;
        }
        logImpressionAction(adLogV2Action);
    }

    public void preLoadAdVideo() {
        String videoUrl = getVideoUrl();
        if (!TextUtils.isEmpty(videoUrl)) {
            ud.b().e(videoUrl);
        }
    }

    public void preLoadGif() {
        String bannerUrl = getBannerUrl();
        if (og8.k(bannerUrl)) {
            ud.b().d(bannerUrl);
        }
    }

    public void preLoadImage() {
        String bannerUrl = getBannerUrl();
        if (!TextUtils.isEmpty(bannerUrl)) {
            ud.b().c(bannerUrl, getAdPos());
        }
    }

    public AdxBannerContainer prepareAdxContainer(ViewGroup viewGroup) {
        AdxBannerContainer findAdxBanner = findAdxBanner(viewGroup);
        if (findAdxBanner == null) {
            findAdxBanner = new AdxBannerContainer(viewGroup.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            Context context = viewGroup.getContext();
            if (context != null) {
                layoutParams.leftMargin = jk1.b(context, this.mBannerMarginStart);
                layoutParams.topMargin = jk1.b(context, this.mBannerMarginTop);
                layoutParams.rightMargin = jk1.b(context, this.mBannerMarginEnd);
                layoutParams.bottomMargin = jk1.b(context, this.mBannerMarginBottom);
            }
            viewGroup.addView(findAdxBanner, layoutParams);
        }
        return findAdxBanner;
    }

    public void prepareLogParam() {
    }

    public final void putExtras(Map<String, Object> map) {
        if (map != null) {
            this.mExtras.putAll(map);
        }
    }

    public void setAdRequestType(AdRequestType adRequestType) {
        this.mAdRequestType = adRequestType;
    }

    public void setAge(int i) {
        this.age = i;
    }

    public void setBannerMargin(int i, int i2, int i3, int i4) {
        this.mBannerMarginStart = i;
        this.mBannerMarginTop = i2;
        this.mBannerMarginEnd = i3;
        this.mBannerMarginBottom = i4;
    }

    public void setBannerRadius(int i) {
        if (i > 0) {
            this.mBannerRadius = i;
        }
    }

    public void setBannerWidth(int i) {
        if (i > 0) {
            this.mBannerWidth = i;
        }
    }

    public void setEndLoadingTime(long j) {
        this.endLoadingTime = j;
    }

    public void setFilledOrder(int i) {
        this.mFilledOrder = i;
    }

    public void setIsHighestPriceOfRequests(boolean z) {
        this.isHighestPriceOfRequests = z;
    }

    public boolean setIsRendered(boolean z) {
        this.mRendered = z;
        return z;
    }

    public void setListener(Listener listener) {
        ProductionEnv.v(TAG, "setListener");
        this.mListener = listener;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPrice(float f) {
        this.price = f;
    }

    public void setPriority(int i) {
        this.mPriority = i;
    }

    public void setRealAdPos(String str) {
        this.realAdPos = str;
    }

    public void setRequestTimestamp(long j) {
        this.mRequestTimestamp = j;
    }

    public void setStandardInfoWhenBannerImpression(View view) {
        boolean z;
        if (view != null) {
            if (getAdForm() == AdFormFilterUtils.INSTANCE.getRealBannerAdForm(view)) {
                z = true;
            } else {
                z = false;
            }
            setSizeStandardInfo(z, view.getWidth(), view.getHeight());
        }
    }

    public void setStartLoadingTime(long j) {
        this.startLoadingTime = j;
    }

    public void setTrackingClickData(String str, Map<String, String> map) {
        String str2 = TAG;
        ProductionEnv.v(str2, "setTrackingClickData clickURL=" + str);
        this.mClickParameters = map;
        this.mClickTrackingURL = str;
    }

    public void setTrackingImpressionData(String str, Map<String, String> map) {
        ProductionEnv.v(TAG, "setTrackingImpressionData");
        this.mImpressionParameters = map;
        this.mImpressionTrackingURL = str;
    }

    public void setTrackingInfo(PubnativeInsightDataModel pubnativeInsightDataModel) {
        ProductionEnv.v(TAG, "setTrackingInfo");
        this.mTrackingInfoModel = pubnativeInsightDataModel;
        if (pubnativeInsightDataModel != null) {
            pubnativeInsightDataModel.creative_url = getBannerUrl();
            if ("icon".equals(this.mTrackingInfoModel.ad_format_code)) {
                this.mTrackingInfoModel.creative_url = getIconUrl();
            }
        }
    }

    public void setWaterfallConfig(String str) {
        this.mWaterfallConfig = str;
    }

    public boolean showFeedbackClose(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        String provider = getProvider();
        if (sharedPreferences == null || TextUtils.isEmpty(provider)) {
            return false;
        }
        return sharedPreferences.getBoolean("/feedback/show_provider/" + provider, false);
    }

    public abstract void startTracking(Context context, ViewGroup viewGroup);

    @CallSuper
    public void stopTracking() {
        this.mContext = null;
        this.mTitleView = null;
        this.mSocailContextView = null;
        this.mDescriptionView = null;
        this.mIconView = null;
        this.mCoverView = null;
        this.mRatingView = null;
        this.mCallToActionView = null;
        this.mCallToActionViews = null;
        TrackManager.j(this);
        if (this instanceof xg3) {
            this.adActivityTracker.i();
        }
    }

    public void syncLoadImage(@NonNull v44 v44Var) {
        String bannerUrl = getBannerUrl();
        if (!TextUtils.isEmpty(bannerUrl)) {
            ui6 u = lj3.a(GlobalConfig.getAppContext()).u(bannerUrl);
            u.s(v44Var);
            u.F();
        }
    }

    public void trackLifecycle(Context context) {
        if (this instanceof xg3) {
            this.adActivityTracker.h(context, ((a7) getTrackingModel()).I());
        }
    }

    public PubnativeAdModel withAdCover(View view) {
        return withAdCover(view, null);
    }

    public PubnativeAdModel withBrand(View view) {
        ProductionEnv.v(TAG, "withBrand");
        this.mBrandView = view;
        setText(view, getBrand());
        return this;
    }

    public PubnativeAdModel withCallToAction(View view) {
        ProductionEnv.v(TAG, "withCallToAction");
        this.mCallToActionView = view;
        ArrayList arrayList = new ArrayList();
        this.mCallToActionViews = arrayList;
        arrayList.add(view);
        setText(view, getCallToAction());
        return this;
    }

    public PubnativeAdModel withCallToActions(List<View> list) {
        ProductionEnv.v(TAG, "withCallToActions");
        this.mCallToActionViews = list;
        return this;
    }

    public PubnativeAdModel withDescription(View view) {
        ProductionEnv.v(TAG, "withDescription");
        this.mDescriptionView = view;
        setText(view, getDescription());
        return this;
    }

    public PubnativeAdModel withIcon(View view) {
        ProductionEnv.v(TAG, "withIcon");
        this.mIconView = view;
        setImage(view, getIconUrl(), this.mAdPos, getAdForm());
        return this;
    }

    public PubnativeAdModel withRating(View view, View view2) {
        ProductionEnv.v(TAG, "withRating");
        this.mRatingView = view;
        setRating(view, view2, getStarRating());
        return this;
    }

    public PubnativeAdModel withSocailContext(View view) {
        ProductionEnv.v(TAG, "withSocailContext");
        this.mSocailContextView = view;
        setText(view, getSocialContext());
        return this;
    }

    public PubnativeAdModel withTitle(View view) {
        ProductionEnv.v(TAG, "withTitle");
        this.mTitleView = view;
        setText(view, getTitle());
        return this;
    }

    public static void setImage(View view, String str, String str2, AdForm adForm, @Nullable v44 v44Var) {
        if (!(view instanceof ImageView) || TextUtils.isEmpty(str)) {
            return;
        }
        ui6 m = lj3.b(view).u(str).w(R$drawable.shape_pubnative_ad_placeholder).m();
        if (og8.k(str)) {
            m.f(DiskCacheStrategy.DATA);
        }
        if (view instanceof xh3) {
            m.C(false);
        }
        if (view instanceof p93) {
            m.b();
        } else if (shouldDownSample(str2)) {
            m.h(DownsampleStrategy.CENTER_INSIDE).g();
        }
        if (v44Var != null) {
            m.s(v44Var);
        }
        if (shouldSkipMemory(adForm)) {
            m.E(true);
            String str3 = TAG;
            ProductionEnv.d(str3, "[AdLoad skip memory] adPos = " + str2 + ", adForm = " + adForm);
        }
        m.r(new pj3(str2, (ImageView) view, str));
    }

    @Override // java.lang.Comparable
    public int compareTo(PubnativeAdModel pubnativeAdModel) {
        return Double.compare(0.0d, (((getPrice() / pubnativeAdModel.getPrice()) - 1.0f) * 10.0d) + ((pubnativeAdModel.getRemainLifeMills() - getRemainLifeMills()) / TimeUnit.HOURS.toMillis(1L)));
    }

    public void putExtras(String str, Object obj) {
        this.mExtras.put(str, obj);
    }

    public PubnativeAdModel withAdCover(View view, @Nullable v44 v44Var) {
        ProductionEnv.v(TAG, "withBanner");
        this.mCoverView = view;
        setImage(view, getBannerUrl(), this.mAdPos, getAdForm(), v44Var);
        return this;
    }

    public PubnativeAdModel withIcon(View view, @Nullable v44 v44Var) {
        ProductionEnv.v(TAG, "withIcon");
        this.mIconView = view;
        setImage(view, getIconUrl(), this.mAdPos, getAdForm(), v44Var);
        return this;
    }
}
