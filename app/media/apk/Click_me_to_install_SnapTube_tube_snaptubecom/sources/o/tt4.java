package o;

import android.content.Context;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.pubnative.mediation.adapter.model.MintegralBannerAdModel;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.BiddingAdRequest;
import net.pubnative.mediation.request.BiddingAdRequestParams;
import net.pubnative.mediation.request.CommonAdListener;
import net.pubnative.mediation.request.NormalAdRequest;
import net.pubnative.mediation.request.NormalAdRequestParams;
/* loaded from: classes3.dex */
public final class tt4 implements NormalAdRequest, BiddingAdRequest {
    public final String a = w52.a("MintegralBannerAdRequest");

    /* loaded from: classes3.dex */
    public static final class a implements BannerAdListener {
        public final /* synthetic */ NormalAdRequestParams b;
        public final /* synthetic */ Ref$ObjectRef c;
        public final /* synthetic */ CommonAdListener d;
        public final /* synthetic */ MBBannerView e;

        public a(NormalAdRequestParams normalAdRequestParams, Ref$ObjectRef ref$ObjectRef, CommonAdListener commonAdListener, MBBannerView mBBannerView) {
            this.b = normalAdRequestParams;
            this.c = ref$ObjectRef;
            this.d = commonAdListener;
            this.e = mBBannerView;
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void closeFullScreen(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            ProductionEnv.debugLog(b, adPos + " closeFullScreen");
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onClick(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            ProductionEnv.debugLog(b, adPos + " onAdClick");
            MintegralBannerAdModel mintegralBannerAdModel = (MintegralBannerAdModel) this.c.element;
            if (mintegralBannerAdModel != null) {
                CommonAdListener commonAdListener = this.d;
                mintegralBannerAdModel.invokeOnAdClick();
                commonAdListener.onAdClick(mintegralBannerAdModel);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onCloseBanner(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            ProductionEnv.debugLog(b, adPos + " onCloseBanner");
            MintegralBannerAdModel mintegralBannerAdModel = (MintegralBannerAdModel) this.c.element;
            if (mintegralBannerAdModel != null) {
                this.d.onAdClose(mintegralBannerAdModel);
                mintegralBannerAdModel.destroy();
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLeaveApp(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            ProductionEnv.debugLog(b, adPos + " app");
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            cr3.f(mBridgeIds, "ids");
            cr3.f(str, "errorMsg");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            Object obj = this.c.element;
            ProductionEnv.debugLog(b, adPos + " on load failed " + str + " " + obj);
            CommonAdListener commonAdListener = this.d;
            StringBuilder sb = new StringBuilder();
            sb.append("mtg ad error: ");
            sb.append(str);
            commonAdListener.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException("no_fill", sb.toString(), 6), this.b.getCommonAdParams().getAdPos(), this.b.getPlacementId()));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [net.pubnative.mediation.adapter.model.MintegralBannerAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, T] */
        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLoadSuccessed(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            ProductionEnv.debugLog(b, adPos + " on load successed");
            Ref$ObjectRef ref$ObjectRef = this.c;
            ?? mintegralBannerAdModel = new MintegralBannerAdModel(this.e, this.b.getCommonAdParams());
            this.d.onAdLoaded(mintegralBannerAdModel);
            ref$ObjectRef.element = mintegralBannerAdModel;
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void onLogImpression(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            ProductionEnv.debugLog(b, adPos + " onLogImpression");
            MintegralBannerAdModel mintegralBannerAdModel = (MintegralBannerAdModel) this.c.element;
            if (mintegralBannerAdModel != null) {
                CommonAdListener commonAdListener = this.d;
                mintegralBannerAdModel.onImpression();
                commonAdListener.onAdShow(mintegralBannerAdModel);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public void showFullScreen(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String b = tt4.this.b();
            String adPos = this.b.getCommonAdParams().getAdPos();
            ProductionEnv.debugLog(b, adPos + " showFullScreen");
        }
    }

    public static final void c(Context context, NormalAdRequestParams normalAdRequestParams, tt4 tt4Var, CommonAdListener commonAdListener) {
        BannerSize bannerSize;
        cr3.f(context, "$context");
        cr3.f(normalAdRequestParams, "$requestParams");
        cr3.f(tt4Var, "this$0");
        cr3.f(commonAdListener, "$commonAdListener");
        MBBannerView mBBannerView = new MBBannerView(context);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (normalAdRequestParams.getCommonAdParams().getAdForm() == AdForm.MREC) {
            bannerSize = new BannerSize(2, 0, 0);
        } else {
            bannerSize = new BannerSize(4, 0, 0);
        }
        mBBannerView.init(bannerSize, normalAdRequestParams.getPlacementId(), normalAdRequestParams.getUnitId());
        mBBannerView.setAllowShowCloseBtn(false);
        mBBannerView.setRefreshTime(0);
        mBBannerView.setBannerAdListener(new a(normalAdRequestParams, ref$ObjectRef, commonAdListener, mBBannerView));
        if (normalAdRequestParams instanceof BiddingAdRequestParams) {
            mBBannerView.loadFromBid(((BiddingAdRequestParams) normalAdRequestParams).getBiddingId());
        } else {
            mBBannerView.load();
        }
    }

    public final String b() {
        return this.a;
    }

    @Override // net.pubnative.mediation.request.NormalAdRequest
    public void requestAd(final Context context, final NormalAdRequestParams normalAdRequestParams, final CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(normalAdRequestParams, "requestParams");
        cr3.f(commonAdListener, "commonAdListener");
        o18.k(new Runnable() { // from class: o.st4
            @Override // java.lang.Runnable
            public final void run() {
                tt4.c(context, normalAdRequestParams, this, commonAdListener);
            }
        });
    }

    @Override // net.pubnative.mediation.request.BiddingAdRequest
    public void requestBiddingAd(Context context, BiddingAdRequestParams biddingAdRequestParams, CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(biddingAdRequestParams, "biddingAdRequestParams");
        cr3.f(commonAdListener, "commonAdListener");
        requestAd(context, biddingAdRequestParams, commonAdListener);
    }
}
