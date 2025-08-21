package com.snaptube.premium.home.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.viewmodel.SearchHomeViewModel$loadSourceData$1", f = "SearchHomeViewModel.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class SearchHomeViewModel$loadSourceData$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ SearchHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHomeViewModel$loadSourceData$1(SearchHomeViewModel searchHomeViewModel, Continuation<? super SearchHomeViewModel$loadSourceData$1> continuation) {
        super(2, continuation);
        this.this$0 = searchHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SearchHomeViewModel$loadSourceData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List list;
        List list2;
        List list3;
        hz4 hz4Var;
        int i;
        boolean z;
        Object f = dr3.f();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            SearchHomeViewModel searchHomeViewModel = this.this$0;
            this.label = 1;
            obj = searchHomeViewModel.o0(this);
            if (obj == f) {
                return f;
            }
        }
        List list4 = (List) obj;
        list = this.this$0.e;
        list.clear();
        list2 = this.this$0.e;
        cr3.e(list4, "searchWords");
        list2.addAll(list4);
        SearchHomeViewModel searchHomeViewModel2 = this.this$0;
        list3 = searchHomeViewModel2.e;
        hz4Var = this.this$0.f;
        searchHomeViewModel2.j = CollectionsKt___CollectionsKt.d0(list3, hz4Var.getValue());
        i = this.this$0.j;
        if (i == -1) {
            this.this$0.i = true;
        }
        z = this.this$0.h;
        if (z) {
            this.this$0.t0();
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SearchHomeViewModel$loadSourceData$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
