package com.snaptube.account.ktx;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.jv2;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.account.ktx.AccountKt$runIfIsMobiuspacer$4", f = "Account.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AccountKt$runIfIsMobiuspacer$4 extends SuspendLambda implements jv2 {
    final /* synthetic */ tu2 $onFail;
    final /* synthetic */ tu2 $onSuccess;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountKt$runIfIsMobiuspacer$4(tu2 tu2Var, tu2 tu2Var2, Continuation<? super AccountKt$runIfIsMobiuspacer$4> continuation) {
        super(2, continuation);
        this.$onSuccess = tu2Var;
        this.$onFail = tu2Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AccountKt$runIfIsMobiuspacer$4(this.$onSuccess, this.$onFail, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        if (r4 != null) goto L8;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = o.dr3.f()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.c.b(r4)
            goto L23
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L17:
            kotlin.c.b(r4)
            r3.label = r2
            java.lang.Object r4 = com.snaptube.account.ktx.AccountKt.a(r3)
            if (r4 != r0) goto L23
            return r0
        L23:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L31
            o.tu2 r4 = r3.$onSuccess
        L2d:
            r4.invoke()
            goto L36
        L31:
            o.tu2 r4 = r3.$onFail
            if (r4 == 0) goto L36
            goto L2d
        L36:
            o.dd8 r4 = o.dd8.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.account.ktx.AccountKt$runIfIsMobiuspacer$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AccountKt$runIfIsMobiuspacer$4) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
