package net.pubnative.mediation.adapter.model;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.base.PriceType;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.d61;
import o.nn1;
import o.sl5;
import o.tl5;
import o.ul5;
import o.uv7;
import o.vu0;
import o.w52;
import o.xg3;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b \u0010\u001bJ\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u001bJ\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u001bJ\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u000201000/H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020$H\u0016¢\u0006\u0004\b4\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00105R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b7\u00108R\u0014\u00109\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lnet/pubnative/mediation/adapter/model/PangleInterstitialAdModel;", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "Lo/xg3;", "Lcom/bytedance/sdk/openadsdk/api/interstitial/PAGInterstitialAd;", "ttFullScreenVideoAd", "", "placementId", AdFbPostKey.AD_POS, "", "requestTimestamp", "", "adFilledOrder", "", "", "reportParams", "Lcom/snaptube/ads/base/PriceType;", "priceType", "<init>", "(Lcom/bytedance/sdk/openadsdk/api/interstitial/PAGInterstitialAd;Ljava/lang/String;Ljava/lang/String;JILjava/util/Map;Lcom/snaptube/ads/base/PriceType;)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "adView", "Lo/dd8;", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getIconUrl", "getBannerUrl", "getCallToAction", "getPackageName", "Lcom/snaptube/adLog/model/SnapDataMap;", "getDataMap", "()Lcom/snaptube/adLog/model/SnapDataMap;", "", "getStarRating", "()F", "Landroid/view/View;", "getAdvertisingDisclosureView", "(Landroid/content/Context;)Landroid/view/View;", "getNetworkName", "getProvider", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "getTrackActivities", "()Ljava/util/List;", "getPrice", "Lcom/bytedance/sdk/openadsdk/api/interstitial/PAGInterstitialAd;", "Lcom/snaptube/ads/base/PriceType;", "getPriceType", "()Lcom/snaptube/ads/base/PriceType;", "TAG", "Ljava/lang/String;", "Lcom/bytedance/sdk/openadsdk/api/interstitial/PAGInterstitialAdInteractionCallback;", "adInteractionCallback", "Lcom/bytedance/sdk/openadsdk/api/interstitial/PAGInterstitialAdInteractionCallback;", "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class PangleInterstitialAdModel extends PubnativeAdModel implements xg3 {
    @NotNull
    private final String TAG;
    @NotNull
    private final PAGInterstitialAdInteractionCallback adInteractionCallback;
    @NotNull
    private final PriceType priceType;
    @NotNull
    private final PAGInterstitialAd ttFullScreenVideoAd;

    public PangleInterstitialAdModel(@NotNull PAGInterstitialAd pAGInterstitialAd, @Nullable final String str, @Nullable String str2, long j, int i, @NotNull Map<String, ? extends Object> map, @NotNull PriceType priceType) {
        cr3.f(pAGInterstitialAd, "ttFullScreenVideoAd");
        cr3.f(map, "reportParams");
        cr3.f(priceType, "priceType");
        this.ttFullScreenVideoAd = pAGInterstitialAd;
        this.priceType = priceType;
        this.TAG = w52.a("PgInterAdModel");
        PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback = new PAGInterstitialAdInteractionCallback() { // from class: net.pubnative.mediation.adapter.model.PangleInterstitialAdModel$adInteractionCallback$1
            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                String str3;
                str3 = PangleInterstitialAdModel.this.TAG;
                ProductionEnv.d(str3, "onAdVideoBarClick");
                PangleInterstitialAdModel.this.invokeOnAdClick();
            }

            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                String str3;
                str3 = PangleInterstitialAdModel.this.TAG;
                ProductionEnv.d(str3, "onAdClose");
                PangleInterstitialAdModel.this.invokeOnAdClose();
            }

            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback
            public void onAdShowFailed(@NotNull PAGErrorModel pAGErrorModel) {
                cr3.f(pAGErrorModel, "pagErrorModel");
                String str3 = str;
                int errorCode = pAGErrorModel.getErrorCode();
                String errorMessage = pAGErrorModel.getErrorMessage();
                ProductionEnv.logException("AdShowException", new Exception(str3 + " onAdShowFailed " + errorCode + " " + errorMessage));
                PangleInterstitialAdModel pangleInterstitialAdModel = PangleInterstitialAdModel.this;
                int errorCode2 = pAGErrorModel.getErrorCode();
                String errorMessage2 = pAGErrorModel.getErrorMessage();
                pangleInterstitialAdModel.putExtras("arg1", "AdShowException: pangle " + errorCode2 + " " + errorMessage2);
                PangleInterstitialAdModel.this.invokeOnAdClose();
            }

            @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                String str3;
                str3 = PangleInterstitialAdModel.this.TAG;
                ProductionEnv.d(str3, "onAdShow");
                PangleInterstitialAdModel.this.invokeOnAdImpressionConfirmed();
            }
        };
        this.adInteractionCallback = pAGInterstitialAdInteractionCallback;
        this.mPlacementId = str;
        this.mAdPos = str2;
        this.mRequestTimestamp = j;
        setFilledOrder(i);
        pAGInterstitialAd.setAdInteractionCallback(pAGInterstitialAdInteractionCallback);
        sl5.a.a(pAGInterstitialAd, map);
        putExtras(map);
        if (priceType == PriceType.CLIENT_BIDDING) {
            setAuctionResultReceiverDelegate(new tl5(getPrice(), pAGInterstitialAd));
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdForm getAdForm() {
        return AdForm.INTERSTITIAL;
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
        return "pangle_interstitial";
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
        Float a = ul5.a(this.ttFullScreenVideoAd, this.priceType);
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

    @Override // o.xg3
    @NotNull
    public List<Class<? extends Activity>> getTrackActivities() {
        return vu0.m(TTAdActivity.class, TTAppOpenAdActivity.class, TTDelegateActivity.class, TTFullScreenExpressVideoActivity.class, TTFullScreenVideoActivity.class, TTInterstitialActivity.class, TTInterstitialExpressActivity.class, TTLandingPageActivity.class, TTPlayableLandingPageActivity.class, TTRewardExpressVideoActivity.class, TTRewardVideoActivity.class, TTVideoLandingPageActivity.class, TTVideoLandingPageLink2Activity.class, TTWebsiteActivity.class);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
        Context context2;
        String str = this.TAG;
        Context context3 = null;
        if (viewGroup != null) {
            context2 = viewGroup.getContext();
        } else {
            context2 = null;
        }
        ProductionEnv.debugLog(str, "adView.context = " + context2);
        if (this.ttFullScreenVideoAd.isReady() && viewGroup != null && uv7.b(viewGroup.getContext())) {
            zd0.d(d61.a(nn1.c()), null, null, new PangleInterstitialAdModel$startTracking$1(this, null), 3, null);
            return;
        }
        boolean isReady = this.ttFullScreenVideoAd.isReady();
        if (viewGroup != null) {
            context3 = viewGroup.getContext();
        }
        putExtras("arg1", "AdShowException: pangle isReady " + isReady + " " + context3);
        invokeOnAdClose();
    }
}
