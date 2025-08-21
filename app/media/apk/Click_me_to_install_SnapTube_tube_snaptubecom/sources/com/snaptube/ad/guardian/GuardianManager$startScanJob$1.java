package com.snaptube.ad.guardian;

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
@DebugMetadata(c = "com.snaptube.ad.guardian.GuardianManager$startScanJob$1", f = "GuardianManager.kt", i = {}, l = {Token.CONST}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class GuardianManager$startScanJob$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ int $repeatCount;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ GuardianManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuardianManager$startScanJob$1(int i, GuardianManager guardianManager, Continuation<? super GuardianManager$startScanJob$1> continuation) {
        super(2, continuation);
        this.$repeatCount = i;
        this.this$0 = guardianManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GuardianManager$startScanJob$1(this.$repeatCount, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0045 -> B:17:0x0048). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = o.dr3.f()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            int r1 = r7.I$1
            int r3 = r7.I$0
            java.lang.Object r4 = r7.L$0
            com.snaptube.ad.guardian.GuardianManager r4 = (com.snaptube.ad.guardian.GuardianManager) r4
            kotlin.c.b(r8)
            goto L48
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            kotlin.c.b(r8)
            int r8 = r7.$repeatCount
            com.snaptube.ad.guardian.GuardianManager r1 = r7.this$0
            r3 = 0
            r3 = r8
            r4 = r1
            r1 = 0
        L2a:
            if (r1 >= r3) goto L4d
            com.snaptube.ad.guardian.entity.InstallingConfig r8 = com.snaptube.ad.guardian.GuardianManager.access$getInstallingConfig$p(r4)
            if (r8 == 0) goto L37
            long r5 = r8.getInterval()
            goto L39
        L37:
            r5 = 1000(0x3e8, double:4.94E-321)
        L39:
            r7.L$0 = r4
            r7.I$0 = r3
            r7.I$1 = r1
            r7.label = r2
            java.lang.Object r8 = o.yi1.a(r5, r7)
            if (r8 != r0) goto L48
            return r0
        L48:
            com.snaptube.ad.guardian.GuardianManager.access$scanInstallingApk(r4)
            int r1 = r1 + r2
            goto L2a
        L4d:
            o.dd8 r8 = o.dd8.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.guardian.GuardianManager$startScanJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((GuardianManager$startScanJob$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
