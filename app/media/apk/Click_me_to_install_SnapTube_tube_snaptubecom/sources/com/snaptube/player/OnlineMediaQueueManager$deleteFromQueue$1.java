package com.snaptube.player;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.player.OnlineMediaQueueManager$deleteFromQueue$1", f = "OnlineMediaQueueManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOnlineMediaQueueManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlineMediaQueueManager.kt\ncom/snaptube/player/OnlineMediaQueueManager$deleteFromQueue$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n350#2,7:343\n*S KotlinDebug\n*F\n+ 1 OnlineMediaQueueManager.kt\ncom/snaptube/player/OnlineMediaQueueManager$deleteFromQueue$1\n*L\n224#1:343,7\n*E\n"})
/* loaded from: classes3.dex */
public final class OnlineMediaQueueManager$deleteFromQueue$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $mediaId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineMediaQueueManager$deleteFromQueue$1(String str, Continuation<? super OnlineMediaQueueManager$deleteFromQueue$1> continuation) {
        super(2, continuation);
        this.$mediaId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        OnlineMediaQueueManager$deleteFromQueue$1 onlineMediaQueueManager$deleteFromQueue$1 = new OnlineMediaQueueManager$deleteFromQueue$1(this.$mediaId, continuation);
        onlineMediaQueueManager$deleteFromQueue$1.L$0 = obj;
        return onlineMediaQueueManager$deleteFromQueue$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
        com.snaptube.premium.configs.Config.T5("");
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            o.dr3.f()
            int r0 = r7.label
            if (r0 != 0) goto L92
            kotlin.c.b(r8)
            java.lang.Object r8 = r7.L$0
            o.c61 r8 = (o.c61) r8
            java.lang.String r0 = r7.$mediaId
            monitor-enter(r8)
            com.snaptube.player.OnlineMediaQueueManager r1 = com.snaptube.player.OnlineMediaQueueManager.a     // Catch: java.lang.Throwable -> L55
            o.lc3 r1 = com.snaptube.player.OnlineMediaQueueManager.g(r1)     // Catch: java.lang.Throwable -> L55
            java.util.List r1 = r1.k()     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = com.snaptube.premium.configs.Config.E0()     // Catch: java.lang.Throwable -> L55
            java.lang.String r3 = "getLastOnlineAudioMediaId()"
            o.cr3.e(r2, r3)     // Catch: java.lang.Throwable -> L55
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L55
            if (r3 <= 0) goto L7a
            boolean r3 = o.cr3.a(r0, r2)     // Catch: java.lang.Throwable -> L55
            if (r3 == 0) goto L7a
            java.lang.String r3 = "queueMedias"
            o.cr3.e(r1, r3)     // Catch: java.lang.Throwable -> L55
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Throwable -> L55
            r4 = 0
            r5 = 0
        L3b:
            boolean r6 = r3.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L57
            java.lang.Object r6 = r3.next()     // Catch: java.lang.Throwable -> L55
            o.sh5 r6 = (o.sh5) r6     // Catch: java.lang.Throwable -> L55
            java.lang.String r6 = r6.j()     // Catch: java.lang.Throwable -> L55
            boolean r6 = o.cr3.a(r6, r2)     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L52
            goto L58
        L52:
            int r5 = r5 + 1
            goto L3b
        L55:
            r0 = move-exception
            goto L90
        L57:
            r5 = -1
        L58:
            if (r5 < 0) goto L65
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L55
            int r2 = r2 + (-1)
            if (r5 < r2) goto L63
            goto L65
        L63:
            int r4 = r5 + 1
        L65:
            if (r5 != r4) goto L6d
            java.lang.String r1 = ""
            com.snaptube.premium.configs.Config.T5(r1)     // Catch: java.lang.Throwable -> L55
            goto L7a
        L6d:
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L55
            o.sh5 r1 = (o.sh5) r1     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r1.j()     // Catch: java.lang.Throwable -> L55
            com.snaptube.premium.configs.Config.T5(r1)     // Catch: java.lang.Throwable -> L55
        L7a:
            com.snaptube.player.OnlineMediaQueueManager r1 = com.snaptube.player.OnlineMediaQueueManager.a     // Catch: java.lang.Throwable -> L55
            o.lc3 r1 = com.snaptube.player.OnlineMediaQueueManager.g(r1)     // Catch: java.lang.Throwable -> L55
            r1.F(r0)     // Catch: java.lang.Throwable -> L55
            com.wandoujia.base.utils.RxBus r1 = com.wandoujia.base.utils.RxBus.d()     // Catch: java.lang.Throwable -> L55
            r2 = 1223(0x4c7, float:1.714E-42)
            r1.g(r2, r0)     // Catch: java.lang.Throwable -> L55
            monitor-exit(r8)
            o.dd8 r8 = o.dd8.a
            return r8
        L90:
            monitor-exit(r8)
            throw r0
        L92:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.player.OnlineMediaQueueManager$deleteFromQueue$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((OnlineMediaQueueManager$deleteFromQueue$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
