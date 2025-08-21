package com.snaptube.premium.youtube;

import com.snaptube.premium.LoginState;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lcom/snaptube/premium/LoginState;", "<anonymous>", "(Lo/c61;)Lcom/snaptube/premium/LoginState;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.youtube.YtbLoginStatusHelper$checkLoginStateByApi$2", f = "YtbLoginStatusHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class YtbLoginStatusHelper$checkLoginStateByApi$2 extends SuspendLambda implements jv2 {
    int label;

    public YtbLoginStatusHelper$checkLoginStateByApi$2(Continuation<? super YtbLoginStatusHelper$checkLoginStateByApi$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new YtbLoginStatusHelper$checkLoginStateByApi$2(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        LoginState o2;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            o2 = YtbLoginStatusHelper.a.o();
            return o2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super LoginState> continuation) {
        return ((YtbLoginStatusHelper$checkLoginStateByApi$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
