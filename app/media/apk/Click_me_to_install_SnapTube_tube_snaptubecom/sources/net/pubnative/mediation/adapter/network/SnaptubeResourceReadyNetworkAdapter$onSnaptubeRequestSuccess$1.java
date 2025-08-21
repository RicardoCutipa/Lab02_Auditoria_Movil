package net.pubnative.mediation.adapter.network;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "net.pubnative.mediation.adapter.network.SnaptubeResourceReadyNetworkAdapter$onSnaptubeRequestSuccess$1", f = "SnaptubeResourceReadyNetworkAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SnaptubeResourceReadyNetworkAdapter$onSnaptubeRequestSuccess$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ SnaptubeNativeAdModel $wrapModel;
    int label;
    final /* synthetic */ SnaptubeResourceReadyNetworkAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnaptubeResourceReadyNetworkAdapter$onSnaptubeRequestSuccess$1(SnaptubeNativeAdModel snaptubeNativeAdModel, SnaptubeResourceReadyNetworkAdapter snaptubeResourceReadyNetworkAdapter, Continuation<? super SnaptubeResourceReadyNetworkAdapter$onSnaptubeRequestSuccess$1> continuation) {
        super(2, continuation);
        this.$wrapModel = snaptubeNativeAdModel;
        this.this$0 = snaptubeResourceReadyNetworkAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SnaptubeResourceReadyNetworkAdapter$onSnaptubeRequestSuccess$1(this.$wrapModel, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            final SnaptubeNativeAdModel snaptubeNativeAdModel = this.$wrapModel;
            final SnaptubeResourceReadyNetworkAdapter snaptubeResourceReadyNetworkAdapter = this.this$0;
            snaptubeNativeAdModel.syncLoadImage(new t0() { // from class: net.pubnative.mediation.adapter.network.SnaptubeResourceReadyNetworkAdapter$onSnaptubeRequestSuccess$1.1
                @Override // o.t0, o.v44
                public <T> void onResourceReady(T t) {
                    SnaptubeResourceReadyNetworkAdapter.this.onAdLoaded(snaptubeNativeAdModel);
                }
            });
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SnaptubeResourceReadyNetworkAdapter$onSnaptubeRequestSuccess$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
