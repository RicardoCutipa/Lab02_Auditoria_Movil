package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.mbridge.msdk.foundation.entity.b;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.ads_log_v2.ResourcesType;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.ui.AdActivity;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.request.BiddingAdRequestManager;
import net.pubnative.mediation.request.BiddingAdRequestParams;
import net.pubnative.mediation.request.BiddingWinnerInfo;
import net.pubnative.mediation.request.CommonAdListener;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.d61;
import o.dd8;
import o.ng7;
import o.nn1;
import o.w52;
import o.xh4;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0003\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0014\u0010#\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010$\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lnet/pubnative/mediation/adapter/network/SnaptubeUnionAdapter;", "Lnet/pubnative/mediation/adapter/network/SnaptubeNetworkAdapter;", "", "map", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "", "biddingTokenTimeoutMs", "Lo/dd8;", "fillVungleBiddingParam", "(Landroid/content/Context;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBiddingTokenTimeoutMs", "()J", "logAdServerBiddingSuccess", "()V", AdActivity.REQUEST_KEY_EXTRA, "(Landroid/content/Context;)V", "Lo/ng7;", "", "Lcom/snaptube/ads/selfbuild/request/model/SnaptubeAdModel;", b.JSON_KEY_ADS, "onSnaptubeRequestSuccess", "(Lo/ng7;Ljava/util/List;)V", "Lnet/pubnative/mediation/adapter/model/SnaptubeNativeAdModel;", "snaptubeAdModel", "onBiddingSuccess", "(Lnet/pubnative/mediation/adapter/model/SnaptubeNativeAdModel;)V", "", Format.Fields.TAG, "Ljava/lang/String;", "MTG_BUYER_ID", "MTG_SDK_VERSION", "VUNGLE_TOKEN_ID", "VUNGLE_SDK_VERSION", "defaultBiddingTokenTimeoutMsOfSerialRequest", "J", "defaultBiddingTokenTimeoutMsOfParallelRequest", "ads_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSnaptubeUnionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnaptubeUnionAdapter.kt\nnet/pubnative/mediation/adapter/network/SnaptubeUnionAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,180:1\n215#2,2:181\n*S KotlinDebug\n*F\n+ 1 SnaptubeUnionAdapter.kt\nnet/pubnative/mediation/adapter/network/SnaptubeUnionAdapter\n*L\n116#1:181,2\n*E\n"})
/* loaded from: classes5.dex */
public class SnaptubeUnionAdapter extends SnaptubeNetworkAdapter {
    @NotNull
    private final String MTG_BUYER_ID;
    @NotNull
    private final String MTG_SDK_VERSION;
    @NotNull
    private final String VUNGLE_SDK_VERSION;
    @NotNull
    private final String VUNGLE_TOKEN_ID;
    private final long defaultBiddingTokenTimeoutMsOfParallelRequest;
    private final long defaultBiddingTokenTimeoutMsOfSerialRequest;
    @NotNull
    private final String tag;

    public SnaptubeUnionAdapter(@Nullable Map<?, ?> map) {
        super(map);
        this.tag = w52.a("SnaptubeUnionAdapter");
        this.MTG_BUYER_ID = "mtgBuyerId";
        this.MTG_SDK_VERSION = "mtgSdkVersion";
        this.VUNGLE_TOKEN_ID = "vungleTokenId";
        this.VUNGLE_SDK_VERSION = "vungleSdkVersion";
        this.defaultBiddingTokenTimeoutMsOfSerialRequest = 100L;
        this.defaultBiddingTokenTimeoutMsOfParallelRequest = 20L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fillVungleBiddingParam(android.content.Context r9, long r10, kotlin.coroutines.Continuation<? super o.dd8> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$1
            if (r0 == 0) goto L13
            r0 = r12
            net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$1 r0 = (net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$1 r0 = new net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$1
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            java.lang.String r3 = "extras"
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 != r4) goto L3d
            java.lang.Object r9 = r0.L$3
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r0.L$2
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r11 = r0.L$1
            android.content.Context r11 = (android.content.Context) r11
            java.lang.Object r0 = r0.L$0
            net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter r0 = (net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter) r0
            kotlin.c.b(r12)
            r2 = r9
            r9 = r11
            goto L6c
        L3d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L45:
            kotlin.c.b(r12)
            java.util.Map r12 = r8.getExtras()
            o.cr3.e(r12, r3)
            java.lang.String r2 = r8.VUNGLE_TOKEN_ID
            net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$2 r5 = new net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$2
            r6 = 0
            r5.<init>(r9, r6)
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r12
            r0.L$3 = r2
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.TimeoutKt.d(r10, r5, r0)
            if (r10 != r1) goto L68
            return r1
        L68:
            r0 = r8
            r7 = r12
            r12 = r10
            r10 = r7
        L6c:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto L74
            java.lang.String r12 = o.qw8.j(r9)
        L74:
            r10.put(r2, r12)
            java.util.Map r9 = r0.getExtras()
            o.cr3.e(r9, r3)
            java.lang.String r10 = r0.VUNGLE_SDK_VERSION
            java.lang.String r11 = o.qw8.k()
            r9.put(r10, r11)
            o.dd8 r9 = o.dd8.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter.fillVungleBiddingParam(android.content.Context, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getBiddingTokenTimeoutMs() {
        if (this.requestType == AdRequestType.PRE_TIME) {
            return this.defaultBiddingTokenTimeoutMsOfSerialRequest;
        }
        return this.defaultBiddingTokenTimeoutMsOfParallelRequest;
    }

    private final void logAdServerBiddingSuccess() {
        com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_SERVER_BIDDING_NOTICE).m(getProvider()).g(getAdForm()).j(getPlacementId()).k(getPlacementAlias()).l(AdsPos.adPosToParent(getPlacementAlias())).E(Boolean.valueOf(isFirstRequest())).M(ResourcesType.AD).n(getRequestType()).i(Integer.valueOf(getPriority())).Q(getWaterfallConfig()).x(buildReportMap()).a());
    }

    public final void onBiddingSuccess(@NotNull final SnaptubeNativeAdModel snaptubeNativeAdModel) {
        dd8 dd8Var;
        Map<String, Object> extras;
        cr3.f(snaptubeNativeAdModel, "snaptubeAdModel");
        ProductionEnv.debugLog(this.tag, "bidding success and do biddingRequest...");
        BiddingWinnerInfo biddingInfoIfValid = snaptubeNativeAdModel.getBiddingInfoIfValid();
        if (biddingInfoIfValid != null) {
            String biddingWinnerId = biddingInfoIfValid.getBiddingWinnerId();
            String provider = biddingInfoIfValid.getProvider();
            String placementId = biddingInfoIfValid.getPlacementId();
            String unitId = biddingInfoIfValid.getUnitId();
            String adm = biddingInfoIfValid.getAdm();
            CommonAdParams commonParams = getCommonParams();
            commonParams.setAdForm(biddingInfoIfValid.getAdForm());
            Map<String, Object> reportParams = commonParams.getReportParams();
            if (reportParams != null && (extras = snaptubeNativeAdModel.getExtras()) != null) {
                cr3.e(extras, "extras");
                for (Map.Entry<String, Object> entry : extras.entrySet()) {
                    String key = entry.getKey();
                    cr3.e(key, "entry.key");
                    xh4.a(reportParams, key, entry.getValue());
                }
            }
            dd8 dd8Var2 = dd8.a;
            cr3.e(commonParams, "commonParams.apply {\n   …  }\n          }\n        }");
            BiddingAdRequestParams biddingAdRequestParams = new BiddingAdRequestParams(biddingWinnerId, provider, placementId, unitId, adm, commonParams);
            logAdServerBiddingSuccess();
            BiddingAdRequestManager biddingAdRequestManager = BiddingAdRequestManager.INSTANCE;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            biddingAdRequestManager.dispatchBiddingAdRequest(appContext, biddingAdRequestParams, new CommonAdListener() { // from class: net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$onBiddingSuccess$1$1
                @Override // net.pubnative.mediation.request.CommonAdListener
                public void onAdClick(@NotNull PubnativeAdModel pubnativeAdModel) {
                    cr3.f(pubnativeAdModel, "adModel");
                    SnaptubeNativeAdModel.this.confirmBeacons("click", GlobalConfig.getAppContext());
                }

                @Override // net.pubnative.mediation.request.CommonAdListener
                public void onAdClose(@NotNull PubnativeAdModel pubnativeAdModel) {
                    CommonAdListener.DefaultImpls.onAdClose(this, pubnativeAdModel);
                }

                @Override // net.pubnative.mediation.request.CommonAdListener
                public void onAdLoadFail(@NotNull AdException adException) {
                    cr3.f(adException, "adException");
                    this.invokeFailed(adException);
                }

                @Override // net.pubnative.mediation.request.CommonAdListener
                public void onAdLoaded(@NotNull PubnativeAdModel pubnativeAdModel) {
                    cr3.f(pubnativeAdModel, "adModel");
                    pubnativeAdModel.setPrice(SnaptubeNativeAdModel.this.getPrice());
                    pubnativeAdModel.setAuctionResultReceiverDelegate(SnaptubeNativeAdModel.this.getAuctionResultReceiverDelegate());
                    String packageName = pubnativeAdModel.getPackageName();
                    if (packageName == null || packageName.length() == 0) {
                        pubnativeAdModel.setPackageName(SnaptubeNativeAdModel.this.getPackageName());
                    }
                    this.invokeLoaded(pubnativeAdModel);
                }

                @Override // net.pubnative.mediation.request.CommonAdListener
                public void onAdRewarded(@NotNull PubnativeAdModel pubnativeAdModel) {
                    CommonAdListener.DefaultImpls.onAdRewarded(this, pubnativeAdModel);
                }

                @Override // net.pubnative.mediation.request.CommonAdListener
                public void onAdShow(@NotNull PubnativeAdModel pubnativeAdModel) {
                    cr3.f(pubnativeAdModel, "adModel");
                    SnaptubeNativeAdModel.this.confirmBeacons("impression", GlobalConfig.getAppContext());
                }

                @Override // net.pubnative.mediation.request.CommonAdListener
                public void onAdShowError(@NotNull PubnativeAdModel pubnativeAdModel) {
                    CommonAdListener.DefaultImpls.onAdShowError(this, pubnativeAdModel);
                }
            });
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            invokeFailed(getRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, "bidding success but bidding info is no valid", 3));
        }
    }

    @Override // net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter, o.ng7.e
    public void onSnaptubeRequestSuccess(@Nullable ng7 ng7Var, @Nullable List<SnaptubeAdModel> list) {
        SnaptubeNativeAdModel snaptubeNativeAdModel = new SnaptubeNativeAdModel(list, this.placementId, getPlacementAlias(), this.mRequestTimestamp, getAndIncrementFilledOrder(), getPlacementAlias(), this.isVirtualRequest, buildReportMap(), getRequestType());
        if (snaptubeNativeAdModel.isBiddingSuccess()) {
            onBiddingSuccess(snaptubeNativeAdModel);
            return;
        }
        ProductionEnv.debugLog(this.tag, "bidding fail, return snaptube ad.");
        invokeLoaded(snaptubeNativeAdModel);
    }

    @Override // net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter, net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public void request(@NotNull Context context) {
        cr3.f(context, "context");
        zd0.d(d61.a(nn1.b()), null, null, new SnaptubeUnionAdapter$request$1(this, context, null), 3, null);
    }
}
