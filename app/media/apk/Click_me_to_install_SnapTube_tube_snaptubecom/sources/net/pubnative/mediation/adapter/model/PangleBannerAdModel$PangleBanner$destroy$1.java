package net.pubnative.mediation.adapter.model;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "net.pubnative.mediation.adapter.model.PangleBannerAdModel$PangleBanner$destroy$1", f = "PangleBannerAdModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PangleBannerAdModel$PangleBanner$destroy$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ PangleBannerAdModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleBannerAdModel$PangleBanner$destroy$1(PangleBannerAdModel pangleBannerAdModel, Continuation<? super PangleBannerAdModel$PangleBanner$destroy$1> continuation) {
        super(2, continuation);
        this.this$0 = pangleBannerAdModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PangleBannerAdModel$PangleBanner$destroy$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PAGBannerAd pAGBannerAd;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            pAGBannerAd = this.this$0.pagBannerAd;
            pAGBannerAd.destroy();
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PangleBannerAdModel$PangleBanner$destroy$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
