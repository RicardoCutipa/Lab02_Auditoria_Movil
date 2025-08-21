package com.snaptube.premium.push.fcm.handler;

import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.ef3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.push.fcm.handler.PushInterceptorManager$handle$1$1", f = "PushInterceptorManager.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class PushInterceptorManager$handle$1$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ ef3 $it;
    int label;
    final /* synthetic */ PushInterceptorManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushInterceptorManager$handle$1$1(PushInterceptorManager pushInterceptorManager, ef3 ef3Var, Continuation<? super PushInterceptorManager$handle$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pushInterceptorManager;
        this.$it = ef3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PushInterceptorManager$handle$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object d;
        Object f = dr3.f();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
                PushInterceptorManager pushInterceptorManager = this.this$0;
                ef3 ef3Var = this.$it;
                this.label = 1;
                d = pushInterceptorManager.d(ef3Var, this);
                if (d == f) {
                    return f;
                }
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("PushDataPullException", new IllegalStateException(this.$it.tag(), e));
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PushInterceptorManager$handle$1$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
