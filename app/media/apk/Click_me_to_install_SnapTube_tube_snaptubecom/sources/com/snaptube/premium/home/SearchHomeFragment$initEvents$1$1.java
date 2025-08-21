package com.snaptube.premium.home;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.dd8;
import o.dr3;
import o.jv2;
import o.ls2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lo/dd8;", "<anonymous>", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.SearchHomeFragment$initEvents$1$1", f = "SearchHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class SearchHomeFragment$initEvents$1$1 extends SuspendLambda implements jv2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SearchHomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHomeFragment$initEvents$1$1(SearchHomeFragment searchHomeFragment, Continuation<? super SearchHomeFragment$initEvents$1$1> continuation) {
        super(2, continuation);
        this.this$0 = searchHomeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        SearchHomeFragment$initEvents$1$1 searchHomeFragment$initEvents$1$1 = new SearchHomeFragment$initEvents$1$1(this.this$0, continuation);
        searchHomeFragment$initEvents$1$1.L$0 = obj;
        return searchHomeFragment$initEvents$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ls2 e3;
        ls2 e32;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            String str = (String) this.L$0;
            if (str.length() == 0) {
                e32 = this.this$0.e3();
                e32.f.setDefaultHint();
            } else {
                e3 = this.this$0.e3();
                e3.f.setHint(str);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull String str, @Nullable Continuation<? super dd8> continuation) {
        return ((SearchHomeFragment$initEvents$1$1) create(str, continuation)).invokeSuspend(dd8.a);
    }
}
