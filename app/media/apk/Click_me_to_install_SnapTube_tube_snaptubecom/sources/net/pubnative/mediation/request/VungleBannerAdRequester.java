package net.pubnative.mediation.request;

import android.content.Context;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.VungleError;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.model.VungleBannerAdModel;
import net.pubnative.mediation.adapter.model.VungleMRECAdModel;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.VungleBannerAdRequester;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.nf1;
import o.o18;
import o.w52;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lnet/pubnative/mediation/request/VungleBannerAdRequester;", "Lnet/pubnative/mediation/request/VungleAdRequest;", "<init>", "()V", "Landroid/content/Context;", "context", "", "placementId", "adm", "Lnet/pubnative/mediation/request/CommonAdParams;", "commonAdParams", "Lnet/pubnative/mediation/request/CommonAdListener;", "commonAdListener", "Lo/dd8;", "requestAd", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lnet/pubnative/mediation/request/CommonAdParams;Lnet/pubnative/mediation/request/CommonAdListener;)V", "Companion", "a", "ads_vungle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public class VungleBannerAdRequester implements VungleAdRequest {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String TAG = w52.a("VungleBannerAdRequest");

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/pubnative/mediation/request/VungleBannerAdRequester$Companion;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "ads_vungle_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getTAG() {
            return VungleBannerAdRequester.TAG;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class a implements BannerAdListener {
        public final VungleBannerView a;
        public final String b;
        public final CommonAdParams c;
        public final CommonAdListener d;
        public PubnativeAdModel e;

        public a(VungleBannerView vungleBannerView, String str, CommonAdParams commonAdParams, CommonAdListener commonAdListener) {
            cr3.f(vungleBannerView, "bannerAd");
            cr3.f(str, "placementId");
            cr3.f(commonAdParams, "commonAdParams");
            cr3.f(commonAdListener, "commonAdListener");
            this.a = vungleBannerView;
            this.b = str;
            this.c = commonAdParams;
            this.d = commonAdListener;
        }

        public static final void b(PubnativeAdModel pubnativeAdModel) {
            cr3.f(pubnativeAdModel, "$this_apply");
            pubnativeAdModel.invokeOnAdClick();
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdClicked(BaseAd baseAd) {
            cr3.f(baseAd, "baseAd");
            String tag = VungleBannerAdRequester.Companion.getTAG();
            String str = this.b;
            String creativeId = baseAd.getCreativeId();
            ProductionEnv.debugLog(tag, "onAdClicked vungle banner ad " + str + ", creativeId " + creativeId);
            final PubnativeAdModel pubnativeAdModel = this.e;
            if (pubnativeAdModel != null) {
                o18.k(new Runnable() { // from class: o.hw8
                    @Override // java.lang.Runnable
                    public final void run() {
                        VungleBannerAdRequester.a.b(PubnativeAdModel.this);
                    }
                });
                this.d.onAdClick(pubnativeAdModel);
            }
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdEnd(BaseAd baseAd) {
            cr3.f(baseAd, "baseAd");
            String tag = VungleBannerAdRequester.Companion.getTAG();
            String str = this.b;
            String creativeId = baseAd.getCreativeId();
            ProductionEnv.debugLog(tag, "onAdEnd vungle banner ad " + str + ", creativeId " + creativeId);
            PubnativeAdModel pubnativeAdModel = this.e;
            if (pubnativeAdModel != null) {
                pubnativeAdModel.invokeOnAdClose();
                this.d.onAdClose(pubnativeAdModel);
            }
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
            cr3.f(baseAd, "baseAd");
            cr3.f(vungleError, "adError");
            String tag = VungleBannerAdRequester.Companion.getTAG();
            String str = this.b;
            String creativeId = baseAd.getCreativeId();
            String errorMessage = vungleError.getErrorMessage();
            ProductionEnv.debugLog(tag, "onAdFailedToLoad vungle banner ad " + str + ", creativeId " + creativeId + ", msg " + errorMessage);
            AdSingleRequestException adSingleRequestException = new AdSingleRequestException("no_fill", vungleError, 6);
            AdExceptionExtKt.attachBaseInfo(adSingleRequestException, this.c.getAdPos(), this.b);
            this.d.onAdLoadFail(adSingleRequestException);
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
            cr3.f(baseAd, "baseAd");
            cr3.f(vungleError, "adError");
            String creativeId = baseAd.getCreativeId();
            ProductionEnv.logException("onAdFailedToPlay vungle banner ad " + creativeId, vungleError);
            PubnativeAdModel pubnativeAdModel = this.e;
            if (pubnativeAdModel != null) {
                this.d.onAdShowError(pubnativeAdModel);
            }
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdImpression(BaseAd baseAd) {
            VungleBannerAdModel vungleBannerAdModel;
            cr3.f(baseAd, "baseAd");
            String tag = VungleBannerAdRequester.Companion.getTAG();
            String str = this.b;
            String creativeId = baseAd.getCreativeId();
            ProductionEnv.debugLog(tag, "onAdImpression vungle banner ad " + str + ", creativeId " + creativeId);
            PubnativeAdModel pubnativeAdModel = this.e;
            if (pubnativeAdModel != null) {
                if (pubnativeAdModel instanceof VungleBannerAdModel) {
                    vungleBannerAdModel = (VungleBannerAdModel) pubnativeAdModel;
                } else {
                    vungleBannerAdModel = null;
                }
                if (vungleBannerAdModel != null) {
                    vungleBannerAdModel.onAdImpression();
                }
                this.d.onAdShow(pubnativeAdModel);
            }
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdLeftApplication(BaseAd baseAd) {
            cr3.f(baseAd, "baseAd");
            String tag = VungleBannerAdRequester.Companion.getTAG();
            String str = this.b;
            String creativeId = baseAd.getCreativeId();
            ProductionEnv.debugLog(tag, "onAdLeftApplication vungle banner ad " + str + ", creativeId " + creativeId);
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdLoaded(BaseAd baseAd) {
            PubnativeAdModel vungleBannerAdModel;
            cr3.f(baseAd, "baseAd");
            String tag = VungleBannerAdRequester.Companion.getTAG();
            String str = this.b;
            String creativeId = baseAd.getCreativeId();
            ProductionEnv.debugLog(tag, "onAdLoaded vungle banner ad " + str + ", creativeId " + creativeId);
            if (this.c.getAdForm() == AdForm.MREC) {
                vungleBannerAdModel = new VungleMRECAdModel(this.a, baseAd, this.c);
            } else {
                vungleBannerAdModel = new VungleBannerAdModel(this.a, baseAd, this.c);
            }
            this.d.onAdLoaded(vungleBannerAdModel);
            this.e = vungleBannerAdModel;
        }

        @Override // com.vungle.ads.BaseAdListener
        public void onAdStart(BaseAd baseAd) {
            cr3.f(baseAd, "baseAd");
            String tag = VungleBannerAdRequester.Companion.getTAG();
            String str = this.b;
            String creativeId = baseAd.getCreativeId();
            ProductionEnv.debugLog(tag, "onAdStart vungle banner ad " + str + ", creativeId " + creativeId);
        }
    }

    @Override // net.pubnative.mediation.request.VungleAdRequest
    public void requestAd(@NotNull Context context, @NotNull String str, @Nullable String str2, @NotNull CommonAdParams commonAdParams, @NotNull CommonAdListener commonAdListener) {
        VungleAdSize vungleAdSize;
        cr3.f(context, "context");
        cr3.f(str, "placementId");
        cr3.f(commonAdParams, "commonAdParams");
        cr3.f(commonAdListener, "commonAdListener");
        String str3 = TAG;
        String adPos = commonAdParams.getAdPos();
        ProductionEnv.debugLog(str3, "doRequest placementAlias = " + adPos + " placementId= " + str);
        if (commonAdParams.getAdForm() == AdForm.MREC) {
            vungleAdSize = VungleAdSize.MREC;
        } else {
            vungleAdSize = VungleAdSize.BANNER;
        }
        VungleBannerView vungleBannerView = new VungleBannerView(context, str, vungleAdSize);
        vungleBannerView.setAdListener(new a(vungleBannerView, str, commonAdParams, commonAdListener));
        vungleBannerView.load(str2);
    }
}
