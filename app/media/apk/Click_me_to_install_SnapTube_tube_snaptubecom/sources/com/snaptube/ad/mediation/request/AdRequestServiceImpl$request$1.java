package com.snaptube.ad.mediation.request;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.cc6;
import o.cr3;
import o.dd8;
import o.dr3;
import o.ii6;
import o.io2;
import o.ji6;
import o.jo2;
import o.jv2;
import o.n36;
import o.sp4;
import o.tp4;
import o.v04;
import o.vu2;
import o.y01;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo/jo2;", "Lo/io2;", "Lcom/snaptube/ad/mediation/request/a;", "Lo/dd8;", "<anonymous>", "(Lo/jo2;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.request.AdRequestServiceImpl$request$1", f = "AdRequestServiceImpl.kt", i = {}, l = {33, 30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AdRequestServiceImpl$request$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ cc6 $requestModel;
    final /* synthetic */ ii6 $validCondition;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AdRequestServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRequestServiceImpl$request$1(cc6 cc6Var, ii6 ii6Var, AdRequestServiceImpl adRequestServiceImpl, Continuation<? super AdRequestServiceImpl$request$1> continuation) {
        super(2, continuation);
        this.$requestModel = cc6Var;
        this.$validCondition = ii6Var;
        this.this$0 = adRequestServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AdRequestServiceImpl$request$1 adRequestServiceImpl$request$1 = new AdRequestServiceImpl$request$1(this.$requestModel, this.$validCondition, this.this$0, continuation);
        adRequestServiceImpl$request$1.L$0 = obj;
        return adRequestServiceImpl$request$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        cc6 cc6Var;
        jo2 jo2Var;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c.b(obj);
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cc6Var = (cc6) this.L$1;
            jo2Var = (jo2) this.L$0;
            c.b(obj);
        } else {
            c.b(obj);
            jo2 jo2Var2 = (jo2) this.L$0;
            cc6Var = this.$requestModel;
            y01 y01Var = y01.a;
            String b = cc6Var.b();
            float c = this.$requestModel.c();
            this.L$0 = jo2Var2;
            this.L$1 = cc6Var;
            this.label = 1;
            Object a = y01Var.a(b, c, this);
            if (a == f) {
                return f;
            }
            jo2Var = jo2Var2;
            obj = a;
        }
        final ii6 ii6Var = this.$validCondition;
        final AdRequestServiceImpl adRequestServiceImpl = this.this$0;
        io2 e = new MediationRequest(cc6Var, ((tp4) obj).b(new vu2() { // from class: com.snaptube.ad.mediation.request.AdRequestServiceImpl$request$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull sp4 sp4Var) {
                boolean c2;
                boolean z;
                cr3.f(sp4Var, "it");
                ii6<ji6> ii6Var2 = ii6.this;
                AdRequestServiceImpl adRequestServiceImpl2 = adRequestServiceImpl;
                if (!(ii6Var2 instanceof Collection) || !((Collection) ii6Var2).isEmpty()) {
                    for (ji6 ji6Var : ii6Var2) {
                        if (!(ji6Var instanceof n36)) {
                            if (!(ji6Var instanceof v04) || ((v04) ji6Var).c().contains(sp4Var.c())) {
                                break;
                            }
                        } else if (sp4Var.b() <= ((n36) ji6Var).c()) {
                            c2 = adRequestServiceImpl2.c(sp4Var.b());
                            if (!c2) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        return Boolean.valueOf(z);
                    }
                }
                if (sp4Var.f()) {
                    z = true;
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            }
        })).e();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (jo2Var.emit(e, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdRequestServiceImpl$request$1) create(jo2Var, continuation)).invokeSuspend(dd8.a);
    }
}
