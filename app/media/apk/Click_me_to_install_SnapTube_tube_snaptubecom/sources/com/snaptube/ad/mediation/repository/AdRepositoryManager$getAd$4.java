package com.snaptube.ad.mediation.repository;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.kk0;
import o.nk0;
import o.yj0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "Lo/nk0;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)Lo/nk0;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$4", f = "AdRepositoryManager.kt", i = {}, l = {Token.SET_REF_OP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AdRepositoryManager$getAd$4 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ AdRepositoryManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRepositoryManager$getAd$4(AdRepositoryManager adRepositoryManager, Continuation<? super AdRepositoryManager$getAd$4> continuation) {
        super(2, continuation);
        this.this$0 = adRepositoryManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdRepositoryManager$getAd$4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        yj0 yj0Var;
        Object z;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
                z = ((nk0) obj).k();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            this.this$0.g = kk0.b(Integer.MAX_VALUE, null, null, 6, null);
            yj0Var = this.this$0.g;
            if (yj0Var == null) {
                return null;
            }
            this.label = 1;
            z = yj0Var.z(this);
            if (z == f) {
                return f;
            }
        }
        return nk0.b(z);
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super nk0> continuation) {
        return ((AdRepositoryManager$getAd$4) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
