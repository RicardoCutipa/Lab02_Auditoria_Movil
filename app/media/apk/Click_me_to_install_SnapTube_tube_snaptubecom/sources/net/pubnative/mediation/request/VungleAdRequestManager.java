package net.pubnative.mediation.request;

import android.content.Context;
import com.snaptube.ads_log_v2.AdForm;
import com.vungle.ads.VungleAds;
import kotlin.Metadata;
import kotlin.b;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.VungleAdRequestManager;
import o.cr3;
import o.i14;
import o.o18;
import o.qw8;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lnet/pubnative/mediation/request/VungleAdRequestManager;", "Lnet/pubnative/mediation/request/NormalAdRequest;", "Lnet/pubnative/mediation/request/BiddingAdRequest;", "<init>", "()V", "Landroid/content/Context;", "context", "", "placementId", "adm", "Lnet/pubnative/mediation/request/CommonAdParams;", "commonAdParams", "Lnet/pubnative/mediation/request/CommonAdListener;", "commonAdListener", "Lo/dd8;", "dispatchAdRequestWhenInitialized", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lnet/pubnative/mediation/request/CommonAdParams;Lnet/pubnative/mediation/request/CommonAdListener;)V", "dispatchAdRequest", "Lnet/pubnative/mediation/request/BiddingAdRequestParams;", "biddingAdRequestParams", "requestBiddingAd", "(Landroid/content/Context;Lnet/pubnative/mediation/request/BiddingAdRequestParams;Lnet/pubnative/mediation/request/CommonAdListener;)V", "Lnet/pubnative/mediation/request/NormalAdRequestParams;", "requestParams", "requestAd", "(Landroid/content/Context;Lnet/pubnative/mediation/request/NormalAdRequestParams;Lnet/pubnative/mediation/request/CommonAdListener;)V", "Lnet/pubnative/mediation/request/VungleInterstitialAdRequester;", "interstitialAdRequester$delegate", "Lo/i14;", "getInterstitialAdRequester", "()Lnet/pubnative/mediation/request/VungleInterstitialAdRequester;", "interstitialAdRequester", "Lnet/pubnative/mediation/request/VungleRewardAdRequester;", "rewardAdRequester$delegate", "getRewardAdRequester", "()Lnet/pubnative/mediation/request/VungleRewardAdRequester;", "rewardAdRequester", "Lnet/pubnative/mediation/request/VungleBannerAdRequester;", "bannerAdRequester$delegate", "getBannerAdRequester", "()Lnet/pubnative/mediation/request/VungleBannerAdRequester;", "bannerAdRequester", "ads_vungle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class VungleAdRequestManager implements NormalAdRequest, BiddingAdRequest {
    @NotNull
    public static final VungleAdRequestManager INSTANCE = new VungleAdRequestManager();
    @NotNull
    private static final i14 interstitialAdRequester$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.request.VungleAdRequestManager$interstitialAdRequester$2
        @Override // o.tu2
        @NotNull
        public final VungleInterstitialAdRequester invoke() {
            return new VungleInterstitialAdRequester();
        }
    });
    @NotNull
    private static final i14 rewardAdRequester$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.request.VungleAdRequestManager$rewardAdRequester$2
        @Override // o.tu2
        @NotNull
        public final VungleRewardAdRequester invoke() {
            return new VungleRewardAdRequester();
        }
    });
    @NotNull
    private static final i14 bannerAdRequester$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.request.VungleAdRequestManager$bannerAdRequester$2
        @Override // o.tu2
        @NotNull
        public final VungleBannerAdRequester invoke() {
            return new VungleBannerAdRequester();
        }
    });

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdForm.values().length];
            try {
                iArr[AdForm.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdForm.REWARDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdForm.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdForm.MREC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VungleAdRequestManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchAdRequest(final Context context, final String str, final String str2, final CommonAdParams commonAdParams, final CommonAdListener commonAdListener) {
        o18.k(new Runnable() { // from class: o.aw8
            @Override // java.lang.Runnable
            public final void run() {
                VungleAdRequestManager.dispatchAdRequest$lambda$0(CommonAdParams.this, context, str, str2, commonAdListener);
            }
        });
    }

    public static /* synthetic */ void dispatchAdRequest$default(VungleAdRequestManager vungleAdRequestManager, Context context, String str, String str2, CommonAdParams commonAdParams, CommonAdListener commonAdListener, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        vungleAdRequestManager.dispatchAdRequest(context, str, str2, commonAdParams, commonAdListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void dispatchAdRequest$lambda$0(net.pubnative.mediation.request.CommonAdParams r10, android.content.Context r11, java.lang.String r12, java.lang.String r13, net.pubnative.mediation.request.CommonAdListener r14) {
        /*
            java.lang.String r0 = "$commonAdParams"
            o.cr3.f(r10, r0)
            java.lang.String r0 = "$context"
            o.cr3.f(r11, r0)
            java.lang.String r0 = "$placementId"
            o.cr3.f(r12, r0)
            java.lang.String r0 = "$commonAdListener"
            o.cr3.f(r14, r0)
            com.snaptube.ads_log_v2.AdForm r0 = r10.getAdForm()
            int[] r1 = net.pubnative.mediation.request.VungleAdRequestManager.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            r3 = 3
            if (r0 == r1) goto L3e
            r1 = 2
            if (r0 == r1) goto L37
            if (r0 == r3) goto L2f
            r1 = 4
            if (r0 == r1) goto L2f
            r4 = r2
            goto L45
        L2f:
            net.pubnative.mediation.request.VungleAdRequestManager r0 = net.pubnative.mediation.request.VungleAdRequestManager.INSTANCE
            net.pubnative.mediation.request.VungleBannerAdRequester r0 = r0.getBannerAdRequester()
        L35:
            r4 = r0
            goto L45
        L37:
            net.pubnative.mediation.request.VungleAdRequestManager r0 = net.pubnative.mediation.request.VungleAdRequestManager.INSTANCE
            net.pubnative.mediation.request.VungleRewardAdRequester r0 = r0.getRewardAdRequester()
            goto L35
        L3e:
            net.pubnative.mediation.request.VungleAdRequestManager r0 = net.pubnative.mediation.request.VungleAdRequestManager.INSTANCE
            net.pubnative.mediation.request.VungleInterstitialAdRequester r0 = r0.getInterstitialAdRequester()
            goto L35
        L45:
            if (r4 == 0) goto L51
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r10
            r9 = r14
            r4.requestAd(r5, r6, r7, r8, r9)
            o.dd8 r2 = o.dd8.a
        L51:
            if (r2 != 0) goto L7a
            net.pubnative.mediation.exception.AdSingleRequestException r11 = new net.pubnative.mediation.exception.AdSingleRequestException
            com.snaptube.ads_log_v2.AdForm r13 = r10.getAdForm()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "vungle do not support "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            java.lang.String r0 = "illegal argument fail"
            r11.<init>(r0, r13, r3)
            java.lang.String r10 = r10.getAdPos()
            net.pubnative.mediation.exception.AdSingleRequestException r10 = net.pubnative.mediation.exception.AdExceptionExtKt.attachBaseInfo(r11, r10, r12)
            r14.onAdLoadFail(r10)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.pubnative.mediation.request.VungleAdRequestManager.dispatchAdRequest$lambda$0(net.pubnative.mediation.request.CommonAdParams, android.content.Context, java.lang.String, java.lang.String, net.pubnative.mediation.request.CommonAdListener):void");
    }

    private final void dispatchAdRequestWhenInitialized(final Context context, final String str, final String str2, final CommonAdParams commonAdParams, final CommonAdListener commonAdListener) {
        if (VungleAds.Companion.isInitialized()) {
            dispatchAdRequest(context, str, str2, commonAdParams, commonAdListener);
        } else {
            qw8.m(context, new qw8.b() { // from class: net.pubnative.mediation.request.VungleAdRequestManager$dispatchAdRequestWhenInitialized$1
                @Override // o.qw8.b
                public void onError(@NotNull AdSingleRequestException adSingleRequestException) {
                    cr3.f(adSingleRequestException, "e");
                    commonAdListener.onAdLoadFail(AdExceptionExtKt.attachBaseInfo(adSingleRequestException, commonAdParams.getAdPos(), str));
                }

                @Override // o.qw8.b
                public void onSuccess() {
                    VungleAdRequestManager.INSTANCE.dispatchAdRequest(context, str, str2, commonAdParams, commonAdListener);
                }
            });
        }
    }

    public static /* synthetic */ void dispatchAdRequestWhenInitialized$default(VungleAdRequestManager vungleAdRequestManager, Context context, String str, String str2, CommonAdParams commonAdParams, CommonAdListener commonAdListener, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        vungleAdRequestManager.dispatchAdRequestWhenInitialized(context, str, str2, commonAdParams, commonAdListener);
    }

    private final VungleBannerAdRequester getBannerAdRequester() {
        return (VungleBannerAdRequester) bannerAdRequester$delegate.getValue();
    }

    private final VungleInterstitialAdRequester getInterstitialAdRequester() {
        return (VungleInterstitialAdRequester) interstitialAdRequester$delegate.getValue();
    }

    private final VungleRewardAdRequester getRewardAdRequester() {
        return (VungleRewardAdRequester) rewardAdRequester$delegate.getValue();
    }

    @Override // net.pubnative.mediation.request.NormalAdRequest
    public void requestAd(@NotNull Context context, @NotNull NormalAdRequestParams normalAdRequestParams, @NotNull CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(normalAdRequestParams, "requestParams");
        cr3.f(commonAdListener, "commonAdListener");
        dispatchAdRequestWhenInitialized(context, normalAdRequestParams.getPlacementId(), null, normalAdRequestParams.getCommonAdParams(), commonAdListener);
    }

    @Override // net.pubnative.mediation.request.BiddingAdRequest
    public void requestBiddingAd(@NotNull Context context, @NotNull BiddingAdRequestParams biddingAdRequestParams, @NotNull CommonAdListener commonAdListener) {
        cr3.f(context, "context");
        cr3.f(biddingAdRequestParams, "biddingAdRequestParams");
        cr3.f(commonAdListener, "commonAdListener");
        dispatchAdRequestWhenInitialized(context, biddingAdRequestParams.getPlacementId(), biddingAdRequestParams.getAdm(), biddingAdRequestParams.getCommonAdParams(), commonAdListener);
    }
}
