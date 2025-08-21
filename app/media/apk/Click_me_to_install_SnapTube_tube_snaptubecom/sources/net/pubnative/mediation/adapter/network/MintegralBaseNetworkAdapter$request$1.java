package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.snaptube.ads.mintegral.MintegralAdRequestManger;
import com.snaptube.ads.mintegral.MintegralSdk;
import com.snaptube.ads.mraid.SnapAdConstants;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.CommonAdListener;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.NormalAdRequestParams;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "net.pubnative.mediation.adapter.network.MintegralBaseNetworkAdapter$request$1", f = "MintegralBaseNetworkAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MintegralBaseNetworkAdapter$request$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ MintegralBaseNetworkAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MintegralBaseNetworkAdapter$request$1(Context context, MintegralBaseNetworkAdapter mintegralBaseNetworkAdapter, Continuation<? super MintegralBaseNetworkAdapter$request$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = mintegralBaseNetworkAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MintegralBaseNetworkAdapter$request$1(this.$context, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            MintegralSdk mintegralSdk = MintegralSdk.a;
            final Context context = this.$context;
            final MintegralBaseNetworkAdapter mintegralBaseNetworkAdapter = this.this$0;
            mintegralSdk.i(context, new SDKInitStatusListener() { // from class: net.pubnative.mediation.adapter.network.MintegralBaseNetworkAdapter$request$1.1
                @Override // com.mbridge.msdk.out.SDKInitStatusListener
                public void onInitFail(@Nullable String str) {
                    AdSingleRequestException requestException;
                    MintegralBaseNetworkAdapter mintegralBaseNetworkAdapter2 = MintegralBaseNetworkAdapter.this;
                    requestException = mintegralBaseNetworkAdapter2.getRequestException(AdSingleExceptionMessage.SDK_INITIALIZE_ERROR, 14);
                    mintegralBaseNetworkAdapter2.invokeFailed(requestException);
                }

                @Override // com.mbridge.msdk.out.SDKInitStatusListener
                public void onInitSuccess() {
                    CommonAdParams commonParams;
                    MintegralBaseNetworkAdapter.this.log(SnapAdConstants.VALUE_CONTAINER_STATUS_LOADING);
                    MintegralAdRequestManger mintegralAdRequestManger = MintegralAdRequestManger.a;
                    Context context2 = context;
                    String provider = MintegralBaseNetworkAdapter.this.getProvider();
                    String pid = MintegralBaseNetworkAdapter.this.getMintegralIdInfo().getPid();
                    String unitId = MintegralBaseNetworkAdapter.this.getMintegralIdInfo().getUnitId();
                    commonParams = MintegralBaseNetworkAdapter.this.getCommonParams();
                    cr3.e(commonParams, "commonParams");
                    NormalAdRequestParams normalAdRequestParams = new NormalAdRequestParams(provider, pid, unitId, commonParams);
                    final MintegralBaseNetworkAdapter mintegralBaseNetworkAdapter2 = MintegralBaseNetworkAdapter.this;
                    mintegralAdRequestManger.requestAd(context2, normalAdRequestParams, new CommonAdListener() { // from class: net.pubnative.mediation.adapter.network.MintegralBaseNetworkAdapter$request$1$1$onInitSuccess$1
                        @Override // net.pubnative.mediation.request.CommonAdListener
                        public void onAdClick(@NotNull PubnativeAdModel pubnativeAdModel) {
                            CommonAdListener.DefaultImpls.onAdClick(this, pubnativeAdModel);
                        }

                        @Override // net.pubnative.mediation.request.CommonAdListener
                        public void onAdClose(@NotNull PubnativeAdModel pubnativeAdModel) {
                            CommonAdListener.DefaultImpls.onAdClose(this, pubnativeAdModel);
                        }

                        @Override // net.pubnative.mediation.request.CommonAdListener
                        public void onAdLoadFail(@NotNull AdException adException) {
                            cr3.f(adException, "adException");
                            MintegralBaseNetworkAdapter.this.log("onAdFail");
                            MintegralBaseNetworkAdapter.this.invokeFailed(adException);
                        }

                        @Override // net.pubnative.mediation.request.CommonAdListener
                        public void onAdLoaded(@NotNull PubnativeAdModel pubnativeAdModel) {
                            cr3.f(pubnativeAdModel, "adModel");
                            MintegralBaseNetworkAdapter.this.log("onAdLoaded");
                            MintegralBaseNetworkAdapter.this.invokeLoaded(pubnativeAdModel);
                        }

                        @Override // net.pubnative.mediation.request.CommonAdListener
                        public void onAdRewarded(@NotNull PubnativeAdModel pubnativeAdModel) {
                            CommonAdListener.DefaultImpls.onAdRewarded(this, pubnativeAdModel);
                        }

                        @Override // net.pubnative.mediation.request.CommonAdListener
                        public void onAdShow(@NotNull PubnativeAdModel pubnativeAdModel) {
                            CommonAdListener.DefaultImpls.onAdShow(this, pubnativeAdModel);
                        }

                        @Override // net.pubnative.mediation.request.CommonAdListener
                        public void onAdShowError(@NotNull PubnativeAdModel pubnativeAdModel) {
                            CommonAdListener.DefaultImpls.onAdShowError(this, pubnativeAdModel);
                        }
                    });
                }
            });
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MintegralBaseNetworkAdapter$request$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
