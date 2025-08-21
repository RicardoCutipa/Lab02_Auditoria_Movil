package com.snaptube.ad.mediation.request;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.dd8;
import o.dr3;
import o.io2;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/io2;", "Lcom/snaptube/ad/mediation/request/a;", "it", "<anonymous>", "(Lo/io2;)Lo/io2;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.request.MediationRequest$startRequest$2", f = "MediationRequest.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class MediationRequest$startRequest$2 extends SuspendLambda implements jv2 {
    /* synthetic */ Object L$0;
    int label;

    public MediationRequest$startRequest$2(Continuation<? super MediationRequest$startRequest$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MediationRequest$startRequest$2 mediationRequest$startRequest$2 = new MediationRequest$startRequest$2(continuation);
        mediationRequest$startRequest$2.L$0 = obj;
        return mediationRequest$startRequest$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            return (io2) this.L$0;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull io2 io2Var, @Nullable Continuation<? super io2> continuation) {
        return ((MediationRequest$startRequest$2) create(io2Var, continuation)).invokeSuspend(dd8.a);
    }
}
