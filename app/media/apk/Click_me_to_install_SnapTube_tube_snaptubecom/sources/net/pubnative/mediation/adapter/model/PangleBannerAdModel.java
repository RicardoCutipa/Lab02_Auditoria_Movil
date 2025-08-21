package net.pubnative.mediation.adapter.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.adLog.model.AdStatus;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.base.PriceType;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.d61;
import o.nf1;
import o.nn1;
import o.q83;
import o.sl5;
import o.tl5;
import o.ul5;
import o.w52;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 H2\u00020\u0001:\u0002HIB_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001b\u001a\u00020\u001a*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b#\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b$\u0010\"J\u0011\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b%\u0010\"J\u0011\u0010&\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b&\u0010\"J\u0011\u0010'\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b'\u0010\"J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u001b\u00100\u001a\u0004\u0018\u00010\u00182\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J#\u00103\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00102\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\"J\u000f\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\"J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020+H\u0016¢\u0006\u0004\b<\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010?R\u0016\u0010D\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lnet/pubnative/mediation/adapter/model/PangleBannerAdModel;", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerAd;", "pagBannerAd", "Lcom/snaptube/ads_log_v2/AdForm;", AdFbPostKey.AD_FORM, "", "netWorkName", "placementId", AdFbPostKey.AD_POS, "", "requestTimestamp", "", "adFilledOrder", "", "", "reportParams", "Lcom/snaptube/ads/base/PriceType;", "priceType", "<init>", "(Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerAd;Lcom/snaptube/ads_log_v2/AdForm;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/util/Map;Lcom/snaptube/ads/base/PriceType;)V", "Lcom/snaptube/base/view/AdxBannerContainer;", "Landroid/view/ViewGroup;", "parentContainer", "Landroid/view/View;", "banner", "Lo/dd8;", "bindBannerView", "(Lcom/snaptube/base/view/AdxBannerContainer;Landroid/view/ViewGroup;Landroid/view/View;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "bindAdxBanner", "(Landroid/view/ViewGroup;)Z", "getTitle", "()Ljava/lang/String;", "getDescription", "getIconUrl", "getBannerUrl", "getCallToAction", "getPackageName", "Lcom/snaptube/adLog/model/SnapDataMap;", "getDataMap", "()Lcom/snaptube/adLog/model/SnapDataMap;", "", "getStarRating", "()F", "Landroid/content/Context;", "context", "getAdvertisingDisclosureView", "(Landroid/content/Context;)Landroid/view/View;", "adView", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "getProvider", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "getNetworkName", "Lcom/snaptube/adLog/model/AdStatus;", "getAdStatus", "()Lcom/snaptube/adLog/model/AdStatus;", "getPrice", "Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerAd;", "Lcom/snaptube/ads_log_v2/AdForm;", "Ljava/lang/String;", "Lcom/snaptube/ads/base/PriceType;", "getPriceType", "()Lcom/snaptube/ads/base/PriceType;", "TAG", "nativeBannerView", "Landroid/view/View;", "status", "Lcom/snaptube/adLog/model/AdStatus;", "Companion", "PangleBanner", "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class PangleBannerAdModel extends PubnativeAdModel {
    @NotNull
    private static final String BANNER_TAG = "pangle_banner_tag";
    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int NO_SHOW_FEEDBACK_DIALOG = 1;
    @NotNull
    private final String TAG;
    @NotNull
    private final AdForm adForm;
    private View nativeBannerView;
    @NotNull
    private final String netWorkName;
    @NotNull
    private final PAGBannerAd pagBannerAd;
    @NotNull
    private final PriceType priceType;
    @NotNull
    private AdStatus status;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lnet/pubnative/mediation/adapter/model/PangleBannerAdModel$Companion;", "", "()V", "BANNER_TAG", "", "NO_SHOW_FEEDBACK_DIALOG", "", "ads_pangle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/pubnative/mediation/adapter/model/PangleBannerAdModel$PangleBanner;", "Lo/q83;", "Landroid/view/View;", "bannerView", "Lcom/snaptube/base/view/AdxBannerContainer;", "container", "<init>", "(Lnet/pubnative/mediation/adapter/model/PangleBannerAdModel;Landroid/view/View;Lcom/snaptube/base/view/AdxBannerContainer;)V", "Landroid/view/ViewGroup;", "bannerContainer", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "Lo/dd8;", "bind", "(Landroid/view/ViewGroup;Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "unbind", "()V", "destroy", "getView", "()Landroid/view/View;", "asInterstitial", "Landroid/view/View;", "getBannerView", "Lcom/snaptube/base/view/AdxBannerContainer;", "getContainer", "()Lcom/snaptube/base/view/AdxBannerContainer;", "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes5.dex */
    public final class PangleBanner implements q83 {
        @NotNull
        private final View bannerView;
        @NotNull
        private final AdxBannerContainer container;
        final /* synthetic */ PangleBannerAdModel this$0;

        public PangleBanner(@NotNull PangleBannerAdModel pangleBannerAdModel, @NotNull View view, AdxBannerContainer adxBannerContainer) {
            cr3.f(view, "bannerView");
            cr3.f(adxBannerContainer, "container");
            this.this$0 = pangleBannerAdModel;
            this.bannerView = view;
            this.container = adxBannerContainer;
        }

        @Override // o.q83
        public void asInterstitial() {
        }

        @Override // o.q83
        public void bind(@Nullable ViewGroup viewGroup, @Nullable PubnativeAdModel pubnativeAdModel) {
        }

        @Override // o.q83
        public void destroy() {
            ViewGroup viewGroup;
            ViewParent parent = this.bannerView.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(this.bannerView);
            }
            this.this$0.status = AdStatus.EXPIRED;
            zd0.d(d61.a(nn1.c()), null, null, new PangleBannerAdModel$PangleBanner$destroy$1(this.this$0, null), 3, null);
        }

        @NotNull
        public final View getBannerView() {
            return this.bannerView;
        }

        @NotNull
        public final AdxBannerContainer getContainer() {
            return this.container;
        }

        @Override // o.q83
        @NotNull
        public View getView() {
            return this.bannerView;
        }

        @Override // o.q83
        public void unbind() {
        }
    }

    public PangleBannerAdModel(@NotNull PAGBannerAd pAGBannerAd, @NotNull AdForm adForm, @NotNull String str, @Nullable String str2, @Nullable String str3, long j, int i, @NotNull Map<String, ? extends Object> map, @NotNull PriceType priceType) {
        cr3.f(pAGBannerAd, "pagBannerAd");
        cr3.f(adForm, AdFbPostKey.AD_FORM);
        cr3.f(str, "netWorkName");
        cr3.f(map, "reportParams");
        cr3.f(priceType, "priceType");
        this.pagBannerAd = pAGBannerAd;
        this.adForm = adForm;
        this.netWorkName = str;
        this.priceType = priceType;
        this.TAG = w52.a("PgBannerAdModel");
        this.status = AdStatus.READY;
        this.mPlacementId = str2;
        this.mAdPos = str3;
        this.mRequestTimestamp = j;
        setFilledOrder(i);
        sl5.a.a(pAGBannerAd, map);
        putExtras(map);
        if (priceType == PriceType.CLIENT_BIDDING) {
            setAuctionResultReceiverDelegate(new tl5(getPrice(), pAGBannerAd));
        }
    }

    private final void bindBannerView(AdxBannerContainer adxBannerContainer, ViewGroup viewGroup, View view) {
        View findViewWithTag = adxBannerContainer.findViewWithTag(BANNER_TAG);
        if (findViewWithTag != null) {
            adxBannerContainer.removeView(findViewWithTag);
            adxBannerContainer.invalidate();
        }
        adxBannerContainer.setBanner(new PangleBanner(this, view, adxBannerContainer));
        adxBannerContainer.bind(viewGroup, this);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean bindAdxBanner(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null) {
            AdxBannerContainer prepareAdxContainer = prepareAdxContainer(viewGroup);
            if (prepareAdxContainer != null) {
                cr3.e(prepareAdxContainer, "prepareAdxContainer(it)");
                View view = this.nativeBannerView;
                View view2 = null;
                if (view == null) {
                    View bannerView = this.pagBannerAd.getBannerView();
                    cr3.e(bannerView, "pagBannerAd.bannerView");
                    this.nativeBannerView = bannerView;
                    this.pagBannerAd.setAdInteractionCallback(new PAGBannerAdInteractionCallback() { // from class: net.pubnative.mediation.adapter.model.PangleBannerAdModel$bindAdxBanner$1$1$2
                        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                        public void onAdClicked() {
                            String str;
                            str = PangleBannerAdModel.this.TAG;
                            String placementId = PangleBannerAdModel.this.getPlacementId();
                            ProductionEnv.d(str, placementId + " onAdClicked");
                            zd0.d(d61.a(nn1.c()), null, null, new PangleBannerAdModel$bindAdxBanner$1$1$2$onAdClicked$1(PangleBannerAdModel.this, null), 3, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                        public void onAdDismissed() {
                            String str;
                            String str2;
                            str = PangleBannerAdModel.this.TAG;
                            String placementId = PangleBannerAdModel.this.getPlacementId();
                            ProductionEnv.d(str, placementId + " onAdDismissed");
                            RxBus d = RxBus.d();
                            str2 = ((PubnativeAdModel) PangleBannerAdModel.this).mAdPos;
                            d.i(new RxBus.d(1052, 1, str2, PangleBannerAdModel.this));
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
                        public void onAdShowFailed(@NotNull PAGErrorModel pAGErrorModel) {
                            String str;
                            cr3.f(pAGErrorModel, "pagErrorModel");
                            str = PangleBannerAdModel.this.TAG;
                            String placementId = PangleBannerAdModel.this.getPlacementId();
                            ProductionEnv.d(str, placementId + " onAdShowFailed");
                            String placementId2 = PangleBannerAdModel.this.getPlacementId();
                            int errorCode = pAGErrorModel.getErrorCode();
                            String errorMessage = pAGErrorModel.getErrorMessage();
                            ProductionEnv.logException("AdPangleAdvertiserException", new Exception(placementId2 + " onAdShowFailed " + errorCode + " " + errorMessage));
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                        public void onAdShowed() {
                            String str;
                            View view3;
                            str = PangleBannerAdModel.this.TAG;
                            String placementId = PangleBannerAdModel.this.getPlacementId();
                            ProductionEnv.d(str, placementId + " onAdShow");
                            PangleBannerAdModel pangleBannerAdModel = PangleBannerAdModel.this;
                            view3 = pangleBannerAdModel.nativeBannerView;
                            if (view3 == null) {
                                cr3.w("nativeBannerView");
                                view3 = null;
                            }
                            pangleBannerAdModel.invokeOnBannerAdImpressionSDKConfirmed(view3);
                            PangleBannerAdModel.this.invokeOnAdImpressionConfirmed();
                        }
                    });
                    View view3 = this.nativeBannerView;
                    if (view3 == null) {
                        cr3.w("nativeBannerView");
                    } else {
                        view2 = view3;
                    }
                    bindBannerView(prepareAdxContainer, viewGroup, view2);
                    return true;
                }
                if (view == null) {
                    cr3.w("nativeBannerView");
                    view = null;
                }
                bindBannerView(prepareAdxContainer, viewGroup, view);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdForm getAdForm() {
        return this.adForm;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdStatus getAdStatus() {
        return this.status;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @Nullable
    public View getAdvertisingDisclosureView(@Nullable Context context) {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getBannerUrl() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getCallToAction() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public SnapDataMap getDataMap() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getDescription() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getIconUrl() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getNetworkName() {
        return this.netWorkName;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getPackageName() {
        Object obj;
        Map<String, Object> extras = getExtras();
        if (extras != null) {
            obj = extras.get("arg3");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public float getPrice() {
        Float a = ul5.a(this.pagBannerAd, this.priceType);
        if (a != null) {
            return a.floatValue();
        }
        return super.getPrice();
    }

    @NotNull
    public final PriceType getPriceType() {
        return this.priceType;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public String getProvider() {
        return "pangle";
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public float getStarRating() {
        return 0.0f;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getTitle() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
    }
}
