package com.snaptube.ad.mediation.request;

import com.snaptube.base.ktx.AdFrequencyControlService;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.exception.AdPosExceptionMessage;
import net.pubnative.mediation.utils.NewUserProtectionUtils;
import o.cc6;
import o.cr3;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.jv2;
import o.nc0;
import o.tp4;
import o.up4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo/jo2;", "Lo/io2;", "Lcom/snaptube/ad/mediation/request/a;", "Lo/dd8;", "<anonymous>", "(Lo/jo2;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.request.MediationRequest$startRequest$1", f = "MediationRequest.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class MediationRequest$startRequest$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediationRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediationRequest$startRequest$1(MediationRequest mediationRequest, Continuation<? super MediationRequest$startRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = mediationRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MediationRequest$startRequest$1 mediationRequest$startRequest$1 = new MediationRequest$startRequest$1(this.this$0, continuation);
        mediationRequest$startRequest$1.L$0 = obj;
        return mediationRequest$startRequest$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        cc6 cc6Var;
        Object m508constructorimpl;
        cc6 cc6Var2;
        cc6 cc6Var3;
        tp4 tp4Var;
        tp4 tp4Var2;
        String d;
        cc6 cc6Var4;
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
            jo2 jo2Var = (jo2) this.L$0;
            if (NewUserProtectionUtils.isInNewUserProtection()) {
                cc6Var = this.this$0.a;
                throw up4.b(cc6Var.b(), AdPosExceptionMessage.NEW_USER_PROTECT, 11, null, 8, null);
            }
            MediationRequest mediationRequest = this.this$0;
            try {
                Result.a aVar = Result.Companion;
                AdFrequencyControlService a = AdFrequencyControlService.f.a();
                cc6Var4 = mediationRequest.a;
                m508constructorimpl = Result.m508constructorimpl(nc0.a(AdFrequencyControlService.c(a, cc6Var4.b(), null, 2, null)));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(c.a(th));
            }
            MediationRequest mediationRequest2 = this.this$0;
            Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
            if (m511exceptionOrNullimpl == null) {
                cc6Var3 = this.this$0.a;
                tp4Var = this.this$0.b;
                List d2 = tp4Var.d();
                tp4Var2 = this.this$0.b;
                String c = tp4Var2.c();
                d = this.this$0.d();
                cr3.e(d, "requestId");
                io2 f2 = new RequestSequence(cc6Var3, d2, c, d).f();
                this.label = 1;
                if (jo2Var.emit(f2, this) == f) {
                    return f;
                }
            } else {
                cc6Var2 = mediationRequest2.a;
                throw up4.a(cc6Var2.b(), AdPosExceptionMessage.FREQUENCY_CONTROL, 7, m511exceptionOrNullimpl);
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MediationRequest$startRequest$1) create(jo2Var, continuation)).invokeSuspend(dd8.a);
    }
}
