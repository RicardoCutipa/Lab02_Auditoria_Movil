package com.snaptube.ad.preload;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.jv2;
import o.xp4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$internalLoad$1$1$source$1$1", f = "AdResourceService.kt", i = {0, 1, 1}, l = {Token.XML, Token.DOTQUERY}, m = "invokeSuspend", n = {"startTime", "it", "startTime"}, s = {"J$0", "L$3", "J$0"})
/* loaded from: classes3.dex */
public final class AdResourceService$internalLoad$1$1$source$1$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ xp4 $result;
    final /* synthetic */ boolean $unzip;
    final /* synthetic */ String $url;
    final /* synthetic */ long $validDuration;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AdResourceService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdResourceService$internalLoad$1$1$source$1$1(AdResourceService adResourceService, String str, long j, boolean z, xp4 xp4Var, Continuation<? super AdResourceService$internalLoad$1$1$source$1$1> continuation) {
        super(2, continuation);
        this.this$0 = adResourceService;
        this.$url = str;
        this.$validDuration = j;
        this.$unzip = z;
        this.$result = xp4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdResourceService$internalLoad$1$1$source$1$1(this.this$0, this.$url, this.$validDuration, this.$unzip, this.$result, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = o.dr3.f()
            int r1 = r13.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 == r3) goto L2e
            if (r1 != r2) goto L26
            long r0 = r13.J$0
            java.lang.Object r2 = r13.L$3
            o.gk6 r2 = (o.gk6) r2
            java.lang.Object r3 = r13.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r13.L$1
            o.xp4 r4 = (o.xp4) r4
            java.lang.Object r5 = r13.L$0
            com.snaptube.ad.preload.AdResourceService r5 = (com.snaptube.ad.preload.AdResourceService) r5
            kotlin.c.b(r14)
            r11 = r4
            r4 = r3
            goto L7c
        L26:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L2e:
            long r3 = r13.J$0
            kotlin.c.b(r14)
            goto L56
        L34:
            kotlin.c.b(r14)
            com.snaptube.ad.preload.AdResourceService r14 = r13.this$0
            o.ac r14 = com.snaptube.ad.preload.AdResourceService.q(r14)
            java.lang.String r1 = r13.$url
            r14.d(r1)
            long r4 = android.os.SystemClock.elapsedRealtime()
            com.snaptube.ad.preload.AdResourceService r14 = r13.this$0
            java.lang.String r1 = r13.$url
            r13.J$0 = r4
            r13.label = r3
            java.lang.Object r14 = com.snaptube.ad.preload.AdResourceService.e(r14, r1, r13)
            if (r14 != r0) goto L55
            return r0
        L55:
            r3 = r4
        L56:
            com.snaptube.ad.preload.AdResourceService r1 = r13.this$0
            long r7 = r13.$validDuration
            boolean r9 = r13.$unzip
            o.xp4 r11 = r13.$result
            java.lang.String r12 = r13.$url
            o.gk6 r14 = (o.gk6) r14
            r13.L$0 = r1
            r13.L$1 = r11
            r13.L$2 = r12
            r13.L$3 = r14
            r13.J$0 = r3
            r13.label = r2
            r5 = r1
            r6 = r14
            r10 = r13
            java.lang.Object r2 = com.snaptube.ad.preload.AdResourceService.s(r5, r6, r7, r9, r10)
            if (r2 != r0) goto L78
            return r0
        L78:
            r2 = r14
            r5 = r1
            r0 = r3
            r4 = r12
        L7c:
            com.snaptube.ad.preload.AdResourceService$CacheState r14 = com.snaptube.ad.preload.AdResourceService.CacheState.REALTIME
            r11.m(r14)
            java.util.concurrent.ConcurrentHashMap r14 = com.snaptube.ad.preload.AdResourceService.m(r5)
            r14.remove(r4)
            o.ac r3 = com.snaptube.ad.preload.AdResourceService.q(r5)
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r0
            o.hk6 r14 = r2.a()
            if (r14 == 0) goto L9d
            long r0 = r14.contentLength()
        L9b:
            r7 = r0
            goto La0
        L9d:
            r0 = 0
            goto L9b
        La0:
            r3.b(r4, r5, r7)
            o.dd8 r14 = o.dd8.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.preload.AdResourceService$internalLoad$1$1$source$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdResourceService$internalLoad$1$1$source$1$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
