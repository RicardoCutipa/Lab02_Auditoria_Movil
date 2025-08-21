package com.snaptube.premium.home.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.viewmodel.SearchHomeViewModel$start$1", f = "SearchHomeViewModel.kt", i = {0, 1}, l = {Token.SETELEM_OP, Token.DOTDOT}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class SearchHomeViewModel$start$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SearchHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHomeViewModel$start$1(SearchHomeViewModel searchHomeViewModel, Continuation<? super SearchHomeViewModel$start$1> continuation) {
        super(2, continuation);
        this.this$0 = searchHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        SearchHomeViewModel$start$1 searchHomeViewModel$start$1 = new SearchHomeViewModel$start$1(this.this$0, continuation);
        searchHomeViewModel$start$1.L$0 = obj;
        return searchHomeViewModel$start$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0080 -> B:26:0x008d). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008a -> B:26:0x008d). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = o.dr3.f()
            int r1 = r8.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r8.L$0
            o.c61 r1 = (o.c61) r1
            kotlin.c.b(r9)
            goto L8d
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            java.lang.Object r1 = r8.L$0
            o.c61 r1 = (o.c61) r1
            kotlin.c.b(r9)
            goto L30
        L28:
            kotlin.c.b(r9)
            java.lang.Object r9 = r8.L$0
            o.c61 r9 = (o.c61) r9
            r1 = r9
        L30:
            boolean r9 = o.d61.g(r1)
            if (r9 == 0) goto Ldb
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            java.util.List r9 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.T(r9)
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L49
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel.b0(r9)
            goto Ldb
        L49:
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            o.hz4 r9 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.W(r9)
            java.lang.Object r9 = r9.getValue()
            r5 = 5000(0x1388, double:2.4703E-320)
            if (r9 != 0) goto L7a
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel.d0(r9, r3)
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            o.hz4 r9 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.W(r9)
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r7 = r8.this$0
            java.util.List r7 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.T(r7)
            java.lang.Object r7 = r7.get(r3)
            r9.setValue(r7)
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = o.yi1.a(r5, r8)
            if (r9 != r0) goto L30
            return r0
        L7a:
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            boolean r9 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.V(r9)
            if (r9 != 0) goto L8d
            r8.L$0 = r1
            r8.label = r2
            java.lang.Object r9 = o.yi1.a(r5, r8)
            if (r9 != r0) goto L8d
            return r0
        L8d:
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            java.util.List r9 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.T(r9)
            boolean r9 = r9.isEmpty()
            r9 = r9 ^ r4
            if (r9 == 0) goto L30
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            int r5 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.S(r9)
            int r5 = r5 + r4
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel.d0(r9, r5)
            int r9 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.S(r9)
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r5 = r8.this$0
            java.util.List r5 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.T(r5)
            int r5 = r5.size()
            if (r9 >= r5) goto Lbb
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            int r9 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.S(r9)
            goto Lbc
        Lbb:
            r9 = 0
        Lbc:
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r5 = r8.this$0
            o.hz4 r5 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.W(r5)
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r6 = r8.this$0
            java.util.List r6 = com.snaptube.premium.home.viewmodel.SearchHomeViewModel.T(r6)
            java.lang.Object r6 = r6.get(r9)
            r5.setValue(r6)
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r5 = r8.this$0
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel.d0(r5, r9)
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel r9 = r8.this$0
            com.snaptube.premium.home.viewmodel.SearchHomeViewModel.e0(r9, r3)
            goto L30
        Ldb:
            o.dd8 r9 = o.dd8.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.home.viewmodel.SearchHomeViewModel$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SearchHomeViewModel$start$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
