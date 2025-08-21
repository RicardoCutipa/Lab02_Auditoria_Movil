package coil;

import coil.intercept.RealInterceptorChain;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dk3;
import o.dr3;
import o.ek3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/ek3;", "<anonymous>", "(Lo/c61;)Lo/ek3;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "coil.RealImageLoader$executeChain$2", f = "RealImageLoader.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes.dex */
public final class RealImageLoader$executeChain$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ RealInterceptorChain $chain;
    final /* synthetic */ dk3 $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$executeChain$2(RealInterceptorChain realInterceptorChain, dk3 dk3Var, Continuation<? super RealImageLoader$executeChain$2> continuation) {
        super(2, continuation);
        this.$chain = realInterceptorChain;
        this.$request = dk3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RealImageLoader$executeChain$2(this.$chain, this.$request, continuation);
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
            RealInterceptorChain realInterceptorChain = this.$chain;
            dk3 dk3Var = this.$request;
            this.label = 1;
            obj = realInterceptorChain.k(dk3Var, this);
            if (obj == f) {
                return f;
            }
        }
        return obj;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super ek3> continuation) {
        return ((RealImageLoader$executeChain$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
