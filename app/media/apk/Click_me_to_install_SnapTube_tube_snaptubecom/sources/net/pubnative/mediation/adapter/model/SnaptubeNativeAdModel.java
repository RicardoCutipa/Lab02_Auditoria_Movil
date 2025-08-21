package net.pubnative.mediation.adapter.model;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.base.AdMediaType;
import com.snaptube.ads.base.CommonAdSize;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1AdModel;
import com.snaptube.ads.view.AdBanner;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.base.BaseApplication;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.request.BiddingWinnerInfo;
import net.pubnative.mediation.request.model.AdSourceType;
import net.pubnative.mediation.request.model.AuctionResultReceiver;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import net.pubnative.mediation.utils.ResourceUtils;
import o.bc0;
import o.d03;
import o.f8;
import o.h27;
import o.ib8;
import o.ir;
import o.jk1;
import o.l04;
import o.m32;
import o.w52;
import o.ya3;
/* loaded from: classes5.dex */
public class SnaptubeNativeAdModel extends PubnativeAdModel implements AdBanner.a, ya3, ir, m32 {
    public static final String AD_PLACEMENT_ID = "AD_PLACEMENT_ID";
    public static final String AD_PROVIDER = "AD_PROVIDER";
    public static final String AUCTION_PRICE = "AUCTION_PRICE";
    public static final String NETWORK_NAME = "snaptube";
    List<SnaptubeAdModel> ads;
    AdxBannerContainer container;
    long endTrackingTimestamp;
    float exposurePercentage;
    ViewGroup mAdView;
    String mDataType;
    AdForm mDisPlayType;
    private SnaptubeAdModel.f mListener = new SnaptubeAdModel.f() { // from class: o.gg7
        @Override // com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel.f
        public final boolean a(SnaptubeAdModel snaptubeAdModel, View view) {
            boolean lambda$new$0;
            lambda$new$0 = SnaptubeNativeAdModel.this.lambda$new$0(snaptubeAdModel, view);
            return lambda$new$0;
        }
    };
    private String mPlacementAlias;
    String mVastVideo;
    public SnaptubeAdModel model;
    long startTrackingTimestamp;
    private static String TAG = w52.a(SnaptubeNativeAdModel.class.getSimpleName());
    private static String BANNER_TAG = "snaptube_adx_banner";
    private static String EXTRA_PROVIDER_ADX = "MoAdx";
    private static String EXTRA_RPOVIDER_DIRECT = "MoDirect";
    private static String DEFAULT_BIDDER_NAME = "direct_63659";

    /* loaded from: classes5.dex */
    public class a implements AuctionResultReceiver {
        public a() {
        }

        @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
        public void onAuctionLoss(float f, String str, AdSourceType adSourceType) {
        }

        @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
        public void onAuctionWon(Float f, String str, AdSourceType adSourceType) {
            Context d;
            if (((PubnativeAdModel) SnaptubeNativeAdModel.this).mContext != null) {
                d = ((PubnativeAdModel) SnaptubeNativeAdModel.this).mContext.getApplicationContext();
            } else {
                d = BaseApplication.d();
            }
            HashMap hashMap = new HashMap();
            hashMap.put(SnaptubeNativeAdModel.AUCTION_PRICE, String.valueOf(SnaptubeNativeAdModel.this.getPrice()));
            hashMap.put(SnaptubeNativeAdModel.AD_PROVIDER, SnaptubeNativeAdModel.this.getProvider());
            hashMap.put(SnaptubeNativeAdModel.AD_PLACEMENT_ID, SnaptubeNativeAdModel.this.getPlacementId());
            SnaptubeNativeAdModel.this.model.confirmBeacons("auction_win", d, null, hashMap);
        }
    }

    public SnaptubeNativeAdModel(List<SnaptubeAdModel> list, String str, String str2, long j, int i, String str3, boolean z, Map<String, Object> map, AdRequestType adRequestType) {
        this.ads = list;
        if (list.size() > 0) {
            this.model = list.get(0);
        }
        this.mPlacementId = str;
        this.mAdPos = str2;
        this.mRequestTimestamp = j;
        this.mFilledOrder = i;
        this.mPlacementAlias = str3;
        this.mIsVirtualRequest = z;
        this.mAdRequestType = adRequestType;
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            snaptubeAdModel.setAdPos(str2);
            this.model.setPlacementId(this.mPlacementId);
            this.mImpressionCallbacks = this.model.getBeaconUrls("impression");
            this.mClickCallbacks = this.model.getBeaconUrls("click");
        }
        putExtras(map);
        setAuctionResultReceiverDelegate(new a());
    }

    private boolean isShowAdxAfterRendered() {
        if (!TextUtils.isEmpty(getAdxBannerHtml()) && getAdxBannerHtml().contains("MobiuspaceAd.onLoaded")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindAdxBanner$1(ViewGroup viewGroup, FrameLayout.LayoutParams layoutParams) {
        ib8.k(this.container);
        viewGroup.addView(this.container, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$0(SnaptubeAdModel snaptubeAdModel, View view) {
        invokeOnAdClick();
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NonNull
    public PubnativeAdModel adModelCreated() {
        if (!this.mCallCreated) {
            preLoadGif();
            preLoadAdVideo();
            preLoadImage();
        }
        this.mCallCreated = true;
        return this;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean bindAdxBanner(final ViewGroup viewGroup) {
        AdBanner adBanner;
        if (TextUtils.isEmpty(getAdxBannerHtml()) || viewGroup == null || viewGroup.getContext() == null) {
            return false;
        }
        Context context = viewGroup.getContext();
        AdxBannerContainer prepareAdxContainer = prepareAdxContainer(viewGroup);
        this.container = prepareAdxContainer;
        View findViewWithTag = prepareAdxContainer.findViewWithTag(BANNER_TAG);
        if (findViewWithTag instanceof AdBanner) {
            adBanner = (AdBanner) findViewWithTag;
            this.container.removeView(adBanner);
        } else if (findViewWithTag == null) {
            try {
                adBanner = new AdBanner(context);
                adBanner.setTag(BANNER_TAG);
                final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 17;
                layoutParams.leftMargin = jk1.b(context, this.mBannerMarginStart);
                layoutParams.topMargin = jk1.b(context, this.mBannerMarginTop);
                layoutParams.rightMargin = jk1.b(context, this.mBannerMarginEnd);
                layoutParams.bottomMargin = jk1.b(context, this.mBannerMarginBottom);
                if (isShowAdxAfterRendered()) {
                    adBanner.setDelayRenderCallback(new AdBanner.d() { // from class: o.hg7
                        @Override // com.snaptube.ads.view.AdBanner.d
                        public final void a() {
                            SnaptubeNativeAdModel.this.lambda$bindAdxBanner$1(viewGroup, layoutParams);
                        }
                    });
                } else {
                    ib8.k(this.container);
                    viewGroup.addView(this.container, layoutParams);
                }
            } catch (Exception e) {
                ProductionEnv.logException("AdBannerInitException", e);
                return false;
            }
        } else {
            throw new IllegalStateException(String.format("%s: tag view is not AdBanner", TAG));
        }
        this.container.setBanner(adBanner);
        AdxBannerContainer adxBannerContainer = this.container;
        adxBannerContainer.bind(adxBannerContainer, this);
        return true;
    }

    public void confirmBeacons(String str, Context context) {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            snaptubeAdModel.confirmBeacons(str, context, null, null);
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NonNull
    public AdLogV2Event fillClickAdLogEvent(@NonNull AdLogV2Event adLogV2Event) {
        AdLogV2Event fillClickAdLogEvent = super.fillClickAdLogEvent(adLogV2Event);
        fillClickAdLogEvent.setAppRes(this.model.getResource());
        fillClickAdLogEvent.setRenderingComplete(isRenderingComplete());
        fillClickAdLogEvent.setRenderingDuration(getRenderDurationMs());
        fillClickAdLogEvent.setExposurePercentage((int) this.exposurePercentage);
        w52.d(fillClickAdLogEvent);
        SnaptubeAPIV1AdModel data = this.model.getData();
        if (data != null) {
            fillClickAdLogEvent.setOriginalAdString(d03.h(data));
        }
        return fillClickAdLogEvent;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public AdForm getAdForm() {
        if (TextUtils.isEmpty(getAdxBannerHtml())) {
            return AdForm.NATIVE;
        }
        if (getAdxBannerHeight() == CommonAdSize.MREC.getHeight()) {
            return AdForm.MREC;
        }
        return AdForm.BANNER;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getAdGlobalId() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getAdGlobalId();
        }
        return super.getAdGlobalId();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getAdMediaType() {
        if (!isVastVideo() && TextUtils.isEmpty(getVideoUrl())) {
            if (isNative()) {
                return AdMediaType.IMAGE.getType();
            }
            return super.getAdMediaType();
        }
        return AdMediaType.VIDEO.getType();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getAdVastFile() {
        if (TextUtils.equals(getAdVastType(), SnaptubeAdModel.AD_VIDEO_FILE)) {
            return getVastVideo();
        }
        return super.getAdVastFile();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getAdVastType() {
        SnapDataMap dataMap;
        if (TextUtils.isEmpty(this.mDataType)) {
            SnaptubeAdModel snaptubeAdModel = this.model;
            if (snaptubeAdModel != null && (dataMap = snaptubeAdModel.getDataMap()) != null) {
                this.mDataType = dataMap.getStringByName(SnaptubeAdModel.KEY_EXTRA_FORMAT);
            }
            if (TextUtils.isEmpty(this.mDataType)) {
                this.mDataType = super.getAdVastType();
            }
        }
        return this.mDataType;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getAdVastUrl() {
        String adVastType = getAdVastType();
        if (TextUtils.equals(adVastType, SnaptubeAdModel.AD_VIDEO_URL)) {
            return getVastVideo();
        }
        if (TextUtils.equals(adVastType, SnaptubeAdModel.AD_VIDEO_FILE)) {
            Uri.Builder buildUpon = Uri.parse(SnaptubeAdModel.AD_CACHE_VAST_URL).buildUpon();
            buildUpon.appendQueryParameter(SnaptubeAdModel.AD_HASHCODE_KEY, String.valueOf(hashCode()));
            buildUpon.appendQueryParameter(SnaptubeAdModel.AD_PLACEMENT_KEY, this.mPlacementAlias);
            return buildUpon.build().toString();
        }
        return super.getAdVastUrl();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdVideoHeight() {
        if (this.model != null) {
            if (isVastVideo()) {
                return this.model.getAdxVideoHeight(super.getAdVideoHeight());
            }
            return this.model.getVideoHeight(super.getAdVideoHeight());
        }
        return super.getAdVideoHeight();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdVideoWidth() {
        if (this.model != null) {
            if (isVastVideo()) {
                return this.model.getAdxVideoWidth(super.getAdVideoWidth());
            }
            return this.model.getVideoWidth(super.getAdVideoWidth());
        }
        return super.getAdVideoWidth();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public View getAdvertisingDisclosureView(Context context) {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdxBannerHeight() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getAdxBannerHeight();
        }
        return super.getAdxBannerHeight();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getAdxBannerHtml() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getAdxBannerHtml();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdxBannerWidth() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getAdxBannerWidth();
        }
        return super.getAdxBannerWidth();
    }

    @Override // o.ir
    public AppRes getAppRes() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getResource();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getAvatar() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getAvatar();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getBannerUrl() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getBannerUrl();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NonNull
    public String getBidderName() {
        String extraProvider = this.model.getExtraProvider();
        if (!TextUtils.isEmpty(extraProvider) && !extraProvider.equals(EXTRA_PROVIDER_ADX) && !extraProvider.equals(EXTRA_RPOVIDER_DIRECT)) {
            return extraProvider;
        }
        return super.getBidderName();
    }

    public BiddingWinnerInfo getBiddingInfoIfValid() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getBiddingInfoIfValid();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getBrand() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getBrand();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getCallToAction() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getCtaText();
        }
        return null;
    }

    public String getClickUrl() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getClickUrl();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getCount() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getCount();
        }
        return null;
    }

    @Override // o.m32
    public long getCountDownMillis() {
        return this.model.getEndCardCountDownMillis();
    }

    public String getCreativeType() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getCreativeType();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public SnapDataMap getDataMap() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getDataMap();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getDescription() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getDescription();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public AdForm getDisplayType() {
        AdForm adForm = this.mDisPlayType;
        if (adForm != null) {
            return adForm;
        }
        return getAdForm();
    }

    public float getExposurePercentage() {
        ViewGroup viewGroup = this.mAdView;
        if (viewGroup != null) {
            return ResourceUtils.getExposurePercentage(viewGroup);
        }
        return 0.0f;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public Map<String, Object> getExtras() {
        Map<String, Object> synchronizedMap;
        Map<? extends String, ? extends Object> h = h27.h(getDataMap());
        if (h.isEmpty()) {
            return super.getExtras();
        }
        Map<String, Object> extras = super.getExtras();
        synchronized (extras) {
            synchronizedMap = Collections.synchronizedMap(new HashMap(extras));
            synchronizedMap.putAll(h);
        }
        return synchronizedMap;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getGroupId() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getGroupId();
        }
        return "";
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getGuideType() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null && snaptubeAdModel.getResource() != null && this.model.getResource().getGuideTask() != null) {
            return this.model.getResource().getGuideTask().a;
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getIconUrl() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getIconUrl();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getImageUrl() {
        return getBannerUrl();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getNetworkName() {
        return NETWORK_NAME;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getPackageName() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getPackageName();
        }
        return null;
    }

    public String getPreloadResource() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getPreloadResource();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public float getPrice() {
        return this.model.getPrice();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getProvider() {
        return NETWORK_NAME;
    }

    public long getRenderDurationMs() {
        long j;
        long j2 = this.endTrackingTimestamp;
        if (j2 == 0) {
            j2 = System.currentTimeMillis();
            j = this.startTrackingTimestamp;
        } else {
            j = this.startTrackingTimestamp;
        }
        return j2 - j;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public float getStarRating() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getRating();
        }
        return 0.0f;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getTitle() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getTitle();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getVastVideo() {
        if (TextUtils.isEmpty(this.mVastVideo)) {
            SnaptubeAdModel snaptubeAdModel = this.model;
            if (snaptubeAdModel != null) {
                this.mVastVideo = snaptubeAdModel.getVastVideo();
            }
            if (TextUtils.isEmpty(this.mVastVideo)) {
                this.mVastVideo = super.getVastVideo();
            }
        }
        return this.mVastVideo;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getVideoDesc() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getVideoDesc();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getVideoDuration() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getVideoDuration();
        }
        return super.getVideoDuration();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getVideoTitle() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getVideoTitle();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getVideoUrl() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getVideoUrl();
        }
        return super.getVideoUrl();
    }

    public long getWaitTimeStart() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.getWaitTimeStart();
        }
        return -1L;
    }

    @Override // o.m32
    public boolean hasEndCard() {
        return this.model.hasEndCard();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean ifSkipRenderAndPerformClick(@NonNull ViewGroup viewGroup) {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null && snaptubeAdModel.isTriggerTypeOf(AppRes.TriggerType.auto)) {
            if (!this.model.isTargetedPackageInstalled()) {
                this.mAdView = viewGroup;
                invokeOnAdImpressionConfirmed();
                this.model.handleClick(viewGroup, null);
                invokeOnAdClick();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void invokeOnAdClick() {
        String packageName;
        super.invokeOnAdClick();
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel == null) {
            packageName = null;
        } else {
            packageName = snaptubeAdModel.getPackageName();
        }
        if (h27.k(this.mContext, packageName)) {
            l04.c(this.mContext, "internal_deep_link_start", packageName, this.mAdPos, null);
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void invokeOnAdImpressionConfirmed() {
        if (!this.mImpressionTracked) {
            f8.y().L(getAdPos(), getPlacementId(), getAdRequestType().name);
            this.model.confirmImpressionBeacons(this.mAdView);
        }
        super.invokeOnAdImpressionConfirmed();
    }

    public boolean isBiddingSuccess() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.isBiddingSuccess();
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean isNative() {
        return TextUtils.isEmpty(getAdxBannerHtml());
    }

    public boolean isRenderingComplete() {
        if (this.endTrackingTimestamp != 0) {
            return true;
        }
        return false;
    }

    public boolean isStrictClickMode() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null && snaptubeAdModel.isStrictClick()) {
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean isValid() {
        SnaptubeAdModel snaptubeAdModel;
        if (super.isValid() && (snaptubeAdModel = this.model) != null && (!snaptubeAdModel.isTriggerTypeOf(AppRes.TriggerType.auto) || !this.model.isTargetedPackageInstalled())) {
            return true;
        }
        return false;
    }

    public boolean isVastVideo() {
        String adVastType = getAdVastType();
        if (!TextUtils.equals(adVastType, SnaptubeAdModel.AD_VIDEO_URL) && !TextUtils.equals(adVastType, SnaptubeAdModel.AD_VIDEO_FILE)) {
            return false;
        }
        return true;
    }

    @Override // com.snaptube.ads.view.AdBanner.a
    public void onBannerClick(View view, String str) {
        if (this.model != null) {
            String str2 = TAG;
            ProductionEnv.d(str2, "onBannerClick..." + str);
            this.model.handleClick(view, str);
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public AdxBannerContainer prepareAdxContainer(ViewGroup viewGroup) {
        AdxBannerContainer adxBannerContainer = this.container;
        if (adxBannerContainer != null) {
            return adxBannerContainer;
        }
        AdxBannerContainer findAdxBanner = PubnativeAdModel.findAdxBanner(viewGroup);
        if (findAdxBanner == null) {
            return new AdxBannerContainer(viewGroup.getContext());
        }
        return findAdxBanner;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void prepareLogParam() {
        this.exposurePercentage = getExposurePercentage();
    }

    public void recordEndTrackingTime() {
        if (this.endTrackingTimestamp == 0) {
            this.endTrackingTimestamp = System.currentTimeMillis();
        }
    }

    public View.OnClickListener removeClickListener() {
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            return snaptubeAdModel.removeClickListener();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void setPrice(float f) {
    }

    public void setSnaptubeAdListener(SnaptubeAdModel.f fVar) {
        this.mListener = fVar;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(Context context, ViewGroup viewGroup) {
        this.mContext = context;
        this.mAdView = viewGroup;
        if (this.model != null) {
            if (this.startTrackingTimestamp == 0) {
                this.startTrackingTimestamp = System.currentTimeMillis();
            }
            this.model.prepareStartTracking();
            List<View> list = this.mCallToActionViews;
            if (list != null) {
                this.model.startTracking(viewGroup, (View[]) list.toArray(new View[0]), this.mListener);
            } else {
                View view = this.mCallToActionView;
                if (view != null) {
                    this.model.startTracking(viewGroup, new View[]{view}, this.mListener);
                } else {
                    this.model.startTracking(viewGroup, this.mListener);
                }
            }
            if (TextUtils.isEmpty(getBannerUrl())) {
                recordEndTrackingTime();
            }
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void stopTracking() {
        super.stopTracking();
        this.mAdView = null;
        SnaptubeAdModel snaptubeAdModel = this.model;
        if (snaptubeAdModel != null) {
            snaptubeAdModel.stopTracking();
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public PubnativeAdModel withAdCover(View view) {
        if (view instanceof AdBanner) {
            ((AdBanner) view).setOnBannerClickListener(this);
            return this;
        }
        return super.withAdCover(view);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public PubnativeAdModel withDescription(View view) {
        this.mDescriptionView = view;
        if (this.model.getDescriptionType() == SnaptubeAPIV1AdModel.BriefType.RATING_DOWNLOAD) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                Drawable drawable = ContextCompat.getDrawable(view.getContext(), R$drawable.ic_favorite_filled_gray);
                if (drawable != null) {
                    Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
                    int i = fontMetricsInt.bottom - fontMetricsInt.top;
                    drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * (i / drawable.getIntrinsicHeight())), i);
                    bc0 bc0Var = new bc0(drawable, 4, view.getContext());
                    SpannableString spannableString = new SpannableString("￼" + (this.model.getRating() + " | " + this.model.getDownloads() + " " + view.getContext().getString(R$string.ad_cta_downloads)));
                    spannableString.setSpan(bc0Var, 0, 1, 33);
                    textView.setText(spannableString);
                } else {
                    PubnativeAdModel.setText(view, this.model.getRating() + " | " + this.model.getDownloads() + " " + view.getContext().getString(R$string.ad_cta_downloads));
                }
            }
        } else {
            PubnativeAdModel.setText(view, this.model.getDescription());
        }
        return this;
    }
}
