package com.snaptube.search.viewmodel;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.cn3;
import o.dd8;
import o.dr3;
import o.jo2;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/jo2;", "Lcom/snaptube/search/api/ins/model/InsSearchResult;", "Lo/dd8;", "<anonymous>", "(Lo/jo2;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.search.viewmodel.InsSearchViewModel$search$1", f = "InsSearchViewModel.kt", i = {}, l = {42, 42}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class InsSearchViewModel$search$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $query;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InsSearchViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsSearchViewModel$search$1(InsSearchViewModel insSearchViewModel, String str, Continuation<? super InsSearchViewModel$search$1> continuation) {
        super(2, continuation);
        this.this$0 = insSearchViewModel;
        this.$query = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        InsSearchViewModel$search$1 insSearchViewModel$search$1 = new InsSearchViewModel$search$1(this.this$0, this.$query, continuation);
        insSearchViewModel$search$1.L$0 = obj;
        return insSearchViewModel$search$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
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
            jo2Var = (jo2) this.L$0;
            c.b(obj);
        } else {
            c.b(obj);
            jo2Var = (jo2) this.L$0;
            cn3 N = this.this$0.N();
            String str = this.$query;
            this.L$0 = jo2Var;
            this.label = 1;
            obj = N.a(str, this);
            if (obj == f) {
                return f;
            }
        }
        this.L$0 = null;
        this.label = 2;
        if (jo2Var.emit(obj, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        return ((InsSearchViewModel$search$1) create(jo2Var, continuation)).invokeSuspend(dd8.a);
    }
}
