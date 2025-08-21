package o;

import android.content.Context;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBNativeHandler;
import com.mbridge.msdk.out.NativeListener;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.adapter.model.MintegralNativeAdModel;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.BiddingAdRequest;
import net.pubnative.mediation.request.BiddingAdRequestParams;
import net.pubnative.mediation.request.CommonAdListener;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.NormalAdRequest;
import net.pubnative.mediation.request.NormalAdRequestParams;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public final class au4 implements NormalAdRequest, BiddingAdRequest {
    public final String a = "MtgNativeAdRequest";

    public static final void c(NormalAdRequestParams normalAdRequestParams, au4 au4Var, Context context, CommonAdListener commonAdListener) {
        cr3.f(normalAdRequestParams, "$requestParams");
        cr3.f(au4Var, "this$0");
        cr3.f(context, "$context");
        cr3.f(commonAdListener, "$commonAdListener");
        Map<String, Object> nativeProperties = MBNativeHandler.getNativeProperties(normalAdRequestParams.getPlacementId(), normalAdRequestParams.getUnitId());
        String str = au4Var.a;
        String placementId = normalAdRequestParams.getPlacementId();
        String unitId = normalAdRequestParams.getUnitId();
        ProductionEnv.debugLog(str, "requestAd " + placementId + " " + unitId);
        MBNativeHandler mBNativeHandler = new MBNativeHandler(nativeProperties, context);
        mBNativeHandler.setAdListener(new a(null, mBNativeHandler, normalAdRequestParams.getCommonAdParams(), commonAdListener, 1, null));
        mBNativeHandler.load();
    }

    public static final void d(BiddingAdRequestParams biddingAdRequestParams, Context context, CommonAdListener commonAdListener) {
        cr3.f(biddingAdRequestParams, "$biddingAdRequestParams");
        cr3.f(context, "$context");
        cr3.f(commonAdListener, "$commonAdListener");
        MBBidNativeHandler mBBidNativeHandler = new MBBidNativeHandler(MBBidNativeHandler.getNativeProperties(biddingAdRequestParams.getPlacementId(), biddingAdRequestParams.getUnitId()), context);
        mBBidNativeHandler.setAdListener(new a(mBBidNativeHandler, null, biddingAdRequestParams.getCommonAdParams(), commonAdListener, 2, null));
        mBBidNativeHandler.bidLoad(biddingAdRequestParams.getBiddingId());
    }

    @Override // net.pubnative.mediation.request.NormalAdRequest
    public void requestAd(final Context context, final NormalAdRequestParams normalAdRequestParams, final CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(normalAdRequestParams, "requestParams");
        cr3.f(commonAdListener, "commonAdListener");
        String str = this.a;
        ProductionEnv.debugLog(str, "requestAd " + normalAdRequestParams);
        o18.k(new Runnable() { // from class: o.zt4
            @Override // java.lang.Runnable
            public final void run() {
                au4.c(NormalAdRequestParams.this, this, context, commonAdListener);
            }
        });
    }

    @Override // net.pubnative.mediation.request.BiddingAdRequest
    public void requestBiddingAd(final Context context, final BiddingAdRequestParams biddingAdRequestParams, final CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(biddingAdRequestParams, "biddingAdRequestParams");
        cr3.f(commonAdListener, "commonAdListener");
        String str = this.a;
        ProductionEnv.debugLog(str, "requestBidAd " + biddingAdRequestParams);
        o18.k(new Runnable() { // from class: o.yt4
            @Override // java.lang.Runnable
            public final void run() {
                au4.d(BiddingAdRequestParams.this, context, commonAdListener);
            }
        });
    }

    /* loaded from: classes3.dex */
    public static final class a implements NativeListener.NativeAdListener {
        public final MBBidNativeHandler a;
        public final MBNativeHandler b;
        public final CommonAdParams c;
        public final CommonAdListener d;
        public final String e;
        public PubnativeAdModel f;

        public a(MBBidNativeHandler mBBidNativeHandler, MBNativeHandler mBNativeHandler, CommonAdParams commonAdParams, CommonAdListener commonAdListener) {
            cr3.f(commonAdParams, "commonAdParams");
            cr3.f(commonAdListener, "commonAdListener");
            this.a = mBBidNativeHandler;
            this.b = mBNativeHandler;
            this.c = commonAdParams;
            this.d = commonAdListener;
            this.e = w52.a("MtgNativeAdListener");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public void onAdClick(Campaign campaign) {
            cr3.f(campaign, "campaign");
            PubnativeAdModel pubnativeAdModel = this.f;
            if (pubnativeAdModel != null) {
                pubnativeAdModel.invokeOnAdClick();
                this.d.onAdClick(pubnativeAdModel);
            }
            String str = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str, adPos + " onAdClick");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public void onAdFramesLoaded(List list) {
            cr3.f(list, "list");
            String str = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str, adPos + " onAdFramesLoaded");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public void onAdLoadError(String str) {
            cr3.f(str, "s");
            String str2 = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str2, adPos + " onAdLoadError: " + str);
            CommonAdListener commonAdListener = this.d;
            commonAdListener.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException("no_fill", "mtg native ad error: " + str, 6), this.c.getAdPos(), this.c.getAdPlacementId()));
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public void onAdLoaded(List list, int i) {
            Campaign campaign;
            MintegralNativeAdModel mintegralNativeAdModel;
            ProductionEnv.debugLog(this.e, this.c.getAdPos() + " onAdloaded");
            dd8 dd8Var = null;
            if (list != null) {
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list != null && (campaign = (Campaign) list.get(0)) != null) {
                    if (this.a != null) {
                        mintegralNativeAdModel = new MintegralNativeAdModel(this.a, null, campaign, this.c, 2, null);
                    } else if (this.b != null) {
                        mintegralNativeAdModel = new MintegralNativeAdModel(null, this.b, campaign, this.c, 1, null);
                    } else {
                        mintegralNativeAdModel = null;
                    }
                    this.f = mintegralNativeAdModel;
                    if (mintegralNativeAdModel != null) {
                        this.d.onAdLoaded(mintegralNativeAdModel);
                        dd8Var = dd8.a;
                    }
                    if (dd8Var == null) {
                        this.d.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "mtg native ad error: no valid native ad model.", 6), this.c.getAdPos(), this.c.getAdPlacementId()));
                    }
                    dd8Var = dd8.a;
                }
            }
            if (dd8Var == null) {
                this.d.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "mtg native ad load success but ad is empty", 6), this.c.getAdPos(), this.c.getAdPlacementId()));
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public void onLoggingImpression(int i) {
            PubnativeAdModel pubnativeAdModel = this.f;
            if (pubnativeAdModel != null) {
                pubnativeAdModel.invokeOnAdImpressionConfirmed();
                this.d.onAdShow(pubnativeAdModel);
            }
            String str = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str, adPos + " onLoggingImpression");
        }

        public /* synthetic */ a(MBBidNativeHandler mBBidNativeHandler, MBNativeHandler mBNativeHandler, CommonAdParams commonAdParams, CommonAdListener commonAdListener, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? null : mBBidNativeHandler, (i & 2) != 0 ? null : mBNativeHandler, commonAdParams, commonAdListener);
        }
    }
}
