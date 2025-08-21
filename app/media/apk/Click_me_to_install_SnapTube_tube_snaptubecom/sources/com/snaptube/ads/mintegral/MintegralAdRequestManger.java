package com.snaptube.ads.mintegral;

import android.content.Context;
import com.snaptube.ads_log_v2.AdForm;
import kotlin.b;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.BiddingAdRequest;
import net.pubnative.mediation.request.BiddingAdRequestParams;
import net.pubnative.mediation.request.CommonAdListener;
import net.pubnative.mediation.request.NormalAdRequest;
import net.pubnative.mediation.request.NormalAdRequestParams;
import o.au4;
import o.cr3;
import o.dd8;
import o.i14;
import o.tt4;
import o.tu2;
import o.xt4;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class MintegralAdRequestManger implements NormalAdRequest, BiddingAdRequest {
    public static final MintegralAdRequestManger a = new MintegralAdRequestManger();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.ads.mintegral.MintegralAdRequestManger$nativeAdRequest$2
        @Override // o.tu2
        @NotNull
        public final au4 invoke() {
            return new au4();
        }
    });
    public static final i14 c = b.b(new tu2() { // from class: com.snaptube.ads.mintegral.MintegralAdRequestManger$bannerAdRequest$2
        @Override // o.tu2
        @NotNull
        public final tt4 invoke() {
            return new tt4();
        }
    });
    public static final i14 d = b.b(new tu2() { // from class: com.snaptube.ads.mintegral.MintegralAdRequestManger$interstitialRequest$2
        @Override // o.tu2
        @NotNull
        public final xt4 invoke() {
            return new xt4();
        }
    });

    /* loaded from: classes3.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdForm.values().length];
            try {
                iArr[AdForm.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdForm.MREC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdForm.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdForm.INTERSTITIAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public final tt4 a() {
        return (tt4) c.getValue();
    }

    public final xt4 b() {
        return (xt4) d.getValue();
    }

    public final au4 c() {
        return (au4) b.getValue();
    }

    @Override // net.pubnative.mediation.request.NormalAdRequest
    public void requestAd(Context context, NormalAdRequestParams normalAdRequestParams, CommonAdListener commonAdListener) {
        NormalAdRequest a2;
        cr3.f(context, "context");
        cr3.f(normalAdRequestParams, "requestParams");
        cr3.f(commonAdListener, "commonAdListener");
        int i = a.a[normalAdRequestParams.getCommonAdParams().getAdForm().ordinal()];
        dd8 dd8Var = null;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    a2 = null;
                } else {
                    a2 = b();
                }
            } else {
                a2 = c();
            }
        } else {
            a2 = a();
        }
        if (a2 != null) {
            a2.requestAd(context, normalAdRequestParams, commonAdListener);
            dd8Var = dd8.a;
        }
        if (dd8Var == null) {
            commonAdListener.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "mtg ad form: do not support " + normalAdRequestParams.getCommonAdParams().getAdForm(), 3), normalAdRequestParams.getCommonAdParams().getAdPos(), normalAdRequestParams.getPlacementId()));
        }
    }

    @Override // net.pubnative.mediation.request.BiddingAdRequest
    public void requestBiddingAd(Context context, BiddingAdRequestParams biddingAdRequestParams, CommonAdListener commonAdListener) {
        BiddingAdRequest a2;
        cr3.f(context, "context");
        cr3.f(biddingAdRequestParams, "biddingAdRequestParams");
        cr3.f(commonAdListener, "commonAdListener");
        int i = a.a[biddingAdRequestParams.getCommonAdParams().getAdForm().ordinal()];
        dd8 dd8Var = null;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    a2 = null;
                } else {
                    a2 = b();
                }
            } else {
                a2 = c();
            }
        } else {
            a2 = a();
        }
        if (a2 != null) {
            a2.requestBiddingAd(context, biddingAdRequestParams, commonAdListener);
            dd8Var = dd8.a;
        }
        if (dd8Var == null) {
            commonAdListener.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(new AdSingleRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "mtg ad form: do not support " + biddingAdRequestParams.getCommonAdParams().getAdForm(), 3), biddingAdRequestParams.getCommonAdParams().getAdPos(), biddingAdRequestParams.getPlacementId()));
        }
    }
}
