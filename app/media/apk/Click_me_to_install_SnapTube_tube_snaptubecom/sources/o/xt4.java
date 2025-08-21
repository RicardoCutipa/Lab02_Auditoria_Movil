package o;

import android.content.Context;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.snaptube.ads.mintegral.request.MintegralRequestHandleThread;
import com.snaptube.util.ProductionEnv;
import net.pubnative.mediation.adapter.model.MintegralInterstitialAdModel;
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
public final class xt4 implements NormalAdRequest, BiddingAdRequest {
    public final String a = w52.a("MintegralInterstitalAdRequest");

    public static final void c(Context context, NormalAdRequestParams normalAdRequestParams, CommonAdListener commonAdListener) {
        cr3.f(context, "$context");
        cr3.f(normalAdRequestParams, "$requestParams");
        cr3.f(commonAdListener, "$commonAdListener");
        MBNewInterstitialHandler mBNewInterstitialHandler = new MBNewInterstitialHandler(context.getApplicationContext(), normalAdRequestParams.getPlacementId(), normalAdRequestParams.getUnitId());
        mBNewInterstitialHandler.setInterstitialVideoListener(new a(null, mBNewInterstitialHandler, normalAdRequestParams.getCommonAdParams(), commonAdListener, 1, null));
        mBNewInterstitialHandler.playVideoMute(1);
        mBNewInterstitialHandler.load();
    }

    public static final void d(Context context, BiddingAdRequestParams biddingAdRequestParams, CommonAdListener commonAdListener) {
        cr3.f(context, "$context");
        cr3.f(biddingAdRequestParams, "$biddingAdRequestParams");
        cr3.f(commonAdListener, "$commonAdListener");
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = new MBBidNewInterstitialHandler(context.getApplicationContext(), biddingAdRequestParams.getPlacementId(), biddingAdRequestParams.getUnitId());
        mBBidNewInterstitialHandler.setInterstitialVideoListener(new a(mBBidNewInterstitialHandler, null, biddingAdRequestParams.getCommonAdParams(), commonAdListener, 2, null));
        mBBidNewInterstitialHandler.playVideoMute(1);
        mBBidNewInterstitialHandler.loadFromBid(biddingAdRequestParams.getBiddingId());
    }

    @Override // net.pubnative.mediation.request.NormalAdRequest
    public void requestAd(final Context context, final NormalAdRequestParams normalAdRequestParams, final CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(normalAdRequestParams, "requestParams");
        cr3.f(commonAdListener, "commonAdListener");
        String str = this.a;
        ProductionEnv.debugLog(str, "requestAd " + normalAdRequestParams);
        MintegralRequestHandleThread.a.c(new Runnable() { // from class: o.vt4
            @Override // java.lang.Runnable
            public final void run() {
                xt4.c(context, normalAdRequestParams, commonAdListener);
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
        MintegralRequestHandleThread.a.c(new Runnable() { // from class: o.wt4
            @Override // java.lang.Runnable
            public final void run() {
                xt4.d(context, biddingAdRequestParams, commonAdListener);
            }
        });
    }

    /* loaded from: classes3.dex */
    public static final class a implements NewInterstitialListener {
        public final MBBidNewInterstitialHandler a;
        public final MBNewInterstitialHandler b;
        public final CommonAdParams c;
        public final CommonAdListener d;
        public final String e;
        public PubnativeAdModel f;

        public a(MBBidNewInterstitialHandler mBBidNewInterstitialHandler, MBNewInterstitialHandler mBNewInterstitialHandler, CommonAdParams commonAdParams, CommonAdListener commonAdListener) {
            cr3.f(commonAdParams, "commonAdParams");
            cr3.f(commonAdListener, "commonAdListener");
            this.a = mBBidNewInterstitialHandler;
            this.b = mBNewInterstitialHandler;
            this.c = commonAdParams;
            this.d = commonAdListener;
            this.e = w52.a("MintegralInterstitialAdLister");
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdClicked(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String str = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str, adPos + " onAdClicked: " + mBridgeIds);
            PubnativeAdModel pubnativeAdModel = this.f;
            if (pubnativeAdModel != null) {
                pubnativeAdModel.invokeOnAdClick();
                this.d.onAdClick(pubnativeAdModel);
            }
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            cr3.f(mBridgeIds, "ids");
            cr3.f(rewardInfo, "info");
            String str = this.e;
            String adPos = this.c.getAdPos();
            boolean isCompleteView = rewardInfo.isCompleteView();
            ProductionEnv.debugLog(str, adPos + " onAdClose: isCompleteView：" + isCompleteView + " " + mBridgeIds);
            PubnativeAdModel pubnativeAdModel = this.f;
            if (pubnativeAdModel != null) {
                pubnativeAdModel.invokeOnAdClose();
                this.d.onAdClose(pubnativeAdModel);
            }
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdCloseWithNIReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            cr3.f(mBridgeIds, "ids");
            cr3.f(rewardInfo, "info");
            String str = this.e;
            ProductionEnv.debugLog(str, "onAdCloseWithNIReward: " + mBridgeIds + "  " + rewardInfo);
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onAdShow(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String str = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str, adPos + " onAdShow: " + mBridgeIds);
            PubnativeAdModel pubnativeAdModel = this.f;
            if (pubnativeAdModel != null) {
                pubnativeAdModel.invokeOnAdImpressionConfirmed();
                this.d.onAdShow(pubnativeAdModel);
            }
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onEndcardShow(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String str = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str, adPos + " onEndcardShow: " + mBridgeIds);
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onLoadCampaignSuccess(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String str = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str, adPos + " onLoadCampaignSuccess: " + mBridgeIds);
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onResourceLoadFail(MBridgeIds mBridgeIds, String str) {
            cr3.f(mBridgeIds, "ids");
            cr3.f(str, "errorMsg");
            String str2 = this.e;
            String adPos = this.c.getAdPos();
            ProductionEnv.debugLog(str2, adPos + "  onResourceLoadFail errorMsg: " + str + " " + mBridgeIds);
            CommonAdListener commonAdListener = this.d;
            StringBuilder sb = new StringBuilder();
            sb.append("mtg interstitial ad error: ");
            sb.append(str);
            commonAdListener.onAdLoadFail(new AdSingleRequestException("no_fill", sb.toString(), 6));
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onResourceLoadSuccess(MBridgeIds mBridgeIds) {
            MintegralInterstitialAdModel mintegralInterstitialAdModel;
            cr3.f(mBridgeIds, "ids");
            ProductionEnv.debugLog(this.e, this.c.getAdPos() + "  onResourceLoadSuccess: " + Thread.currentThread() + " " + mBridgeIds);
            MBNewInterstitialHandler mBNewInterstitialHandler = this.b;
            dd8 dd8Var = null;
            if (mBNewInterstitialHandler != null) {
                mintegralInterstitialAdModel = new MintegralInterstitialAdModel(mBNewInterstitialHandler, null, this.c, 2, null);
            } else {
                MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.a;
                if (mBBidNewInterstitialHandler != null) {
                    mintegralInterstitialAdModel = new MintegralInterstitialAdModel(null, mBBidNewInterstitialHandler, this.c, 1, null);
                } else {
                    mintegralInterstitialAdModel = null;
                }
            }
            this.f = mintegralInterstitialAdModel;
            if (mintegralInterstitialAdModel != null) {
                this.d.onAdLoaded(mintegralInterstitialAdModel);
                dd8Var = dd8.a;
            }
            if (dd8Var == null) {
                this.d.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "mtg interstitial ad error: no valid mtgInterstitialAdModel", 3), this.c.getAdPos(), this.c.getAdPlacementId()));
            }
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onShowFail(MBridgeIds mBridgeIds, String str) {
            cr3.f(mBridgeIds, "ids");
            cr3.f(str, "errorMsg");
            String adPos = this.c.getAdPos();
            ProductionEnv.logException("AdShowException", new Throwable(adPos + " onShowFail: " + str + " " + mBridgeIds));
            PubnativeAdModel pubnativeAdModel = this.f;
            if (pubnativeAdModel != null) {
                pubnativeAdModel.putExtras("arg1", "AdShowException: mintegral " + str + " " + mBridgeIds);
                pubnativeAdModel.invokeOnAdClose();
            }
        }

        @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
        public void onVideoComplete(MBridgeIds mBridgeIds) {
            cr3.f(mBridgeIds, "ids");
            String str = this.e;
            ProductionEnv.debugLog(str, "onVideoComplete: " + mBridgeIds);
        }

        public /* synthetic */ a(MBBidNewInterstitialHandler mBBidNewInterstitialHandler, MBNewInterstitialHandler mBNewInterstitialHandler, CommonAdParams commonAdParams, CommonAdListener commonAdListener, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? null : mBBidNewInterstitialHandler, (i & 2) != 0 ? null : mBNewInterstitialHandler, commonAdParams, commonAdListener);
        }
    }
}
