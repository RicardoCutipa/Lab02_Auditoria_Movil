package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.snaptube.ads.pangle.PangleSDK;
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
@DebugMetadata(c = "net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter$request$1", f = "PangleBaseNetworkAdapter.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PangleBaseNetworkAdapter$request$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ PangleBaseNetworkAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleBaseNetworkAdapter$request$1(Context context, PangleBaseNetworkAdapter pangleBaseNetworkAdapter, Continuation<? super PangleBaseNetworkAdapter$request$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = pangleBaseNetworkAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PangleBaseNetworkAdapter$request$1(this.$context, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            PangleSDK b = PangleSDK.c.b(this.$context);
            this.label = 1;
            obj = b.f(this);
            if (obj == f) {
                return f;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.load(this.$context);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PangleBaseNetworkAdapter$request$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
