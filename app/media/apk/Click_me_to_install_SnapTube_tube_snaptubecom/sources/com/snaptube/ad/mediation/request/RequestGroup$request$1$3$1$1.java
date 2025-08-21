package com.snaptube.ad.mediation.request;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.a56;
import o.c61;
import o.dd8;
import o.it3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/it3;", "<anonymous>", "(Lo/c61;)Lo/it3;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.request.RequestGroup$request$1$3$1$1", f = "RequestGroup.kt", i = {}, l = {58, 58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class RequestGroup$request$1$3$1$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ a56 $$this$channelFlow;
    final /* synthetic */ DeferredMediationNode $node;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RequestGroup this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestGroup$request$1$3$1$1(DeferredMediationNode deferredMediationNode, a56 a56Var, RequestGroup requestGroup, Continuation<? super RequestGroup$request$1$3$1$1> continuation) {
        super(2, continuation);
        this.$node = deferredMediationNode;
        this.$$this$channelFlow = a56Var;
        this.this$0 = requestGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RequestGroup$request$1$3$1$1 requestGroup$request$1$3$1$1 = new RequestGroup$request$1$3$1$1(this.$node, this.$$this$channelFlow, this.this$0, continuation);
        requestGroup$request$1$3$1$1.L$0 = obj;
        return requestGroup$request$1$3$1$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = o.dr3.f()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L29
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.c.b(r12)     // Catch: java.lang.Throwable -> L13
            goto L5c
        L13:
            r12 = move-exception
            goto L63
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1d:
            java.lang.Object r1 = r11.L$1
            o.a56 r1 = (o.a56) r1
            java.lang.Object r3 = r11.L$0
            com.snaptube.ad.mediation.request.a$b r3 = (com.snaptube.ad.mediation.request.a.b) r3
            kotlin.c.b(r12)     // Catch: java.lang.Throwable -> L13
            goto L49
        L29:
            kotlin.c.b(r12)
            java.lang.Object r12 = r11.L$0
            o.c61 r12 = (o.c61) r12
            com.snaptube.ad.mediation.request.DeferredMediationNode r12 = r11.$node
            o.a56 r1 = r11.$$this$channelFlow
            kotlin.Result$a r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L13
            r12.o()     // Catch: java.lang.Throwable -> L13
            com.snaptube.ad.mediation.request.a$b r5 = com.snaptube.ad.mediation.request.a.b     // Catch: java.lang.Throwable -> L13
            r11.L$0 = r5     // Catch: java.lang.Throwable -> L13
            r11.L$1 = r1     // Catch: java.lang.Throwable -> L13
            r11.label = r3     // Catch: java.lang.Throwable -> L13
            java.lang.Object r12 = r12.l(r11)     // Catch: java.lang.Throwable -> L13
            if (r12 != r0) goto L48
            return r0
        L48:
            r3 = r5
        L49:
            net.pubnative.mediation.request.model.PubnativeAdModel r12 = (net.pubnative.mediation.request.model.PubnativeAdModel) r12     // Catch: java.lang.Throwable -> L13
            com.snaptube.ad.mediation.request.a r12 = r3.b(r12)     // Catch: java.lang.Throwable -> L13
            r11.L$0 = r4     // Catch: java.lang.Throwable -> L13
            r11.L$1 = r4     // Catch: java.lang.Throwable -> L13
            r11.label = r2     // Catch: java.lang.Throwable -> L13
            java.lang.Object r12 = r1.E(r12, r11)     // Catch: java.lang.Throwable -> L13
            if (r12 != r0) goto L5c
            return r0
        L5c:
            o.dd8 r12 = o.dd8.a     // Catch: java.lang.Throwable -> L13
            java.lang.Object r12 = kotlin.Result.m508constructorimpl(r12)     // Catch: java.lang.Throwable -> L13
            goto L6d
        L63:
            kotlin.Result$a r0 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.c.a(r12)
            java.lang.Object r12 = kotlin.Result.m508constructorimpl(r12)
        L6d:
            com.snaptube.ad.mediation.request.RequestGroup r0 = r11.this$0
            com.snaptube.ad.mediation.request.DeferredMediationNode r1 = r11.$node
            monitor-enter(r0)
            java.lang.Throwable r2 = kotlin.Result.m511exceptionOrNullimpl(r12)     // Catch: java.lang.Throwable -> L95
            com.snaptube.ad.mediation.request.RequestGroup.x(r0, r1, r2)     // Catch: java.lang.Throwable -> L95
            java.lang.Throwable r12 = kotlin.Result.m511exceptionOrNullimpl(r12)     // Catch: java.lang.Throwable -> L95
            if (r12 == 0) goto L97
            kotlin.coroutines.CoroutineContext r1 = com.snaptube.ad.mediation.request.RequestGroup.h(r0)     // Catch: java.lang.Throwable -> L95
            o.c61 r5 = o.d61.a(r1)     // Catch: java.lang.Throwable -> L95
            com.snaptube.ad.mediation.request.RequestGroup$request$1$3$1$1$2$1$1$1 r8 = new com.snaptube.ad.mediation.request.RequestGroup$request$1$3$1$1$2$1$1$1     // Catch: java.lang.Throwable -> L95
            r8.<init>(r12, r4)     // Catch: java.lang.Throwable -> L95
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            o.it3 r4 = o.xd0.d(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L95
            goto L97
        L95:
            r12 = move-exception
            goto L99
        L97:
            monitor-exit(r0)
            return r4
        L99:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.mediation.request.RequestGroup$request$1$3$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super it3> continuation) {
        return ((RequestGroup$request$1$3$1$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
