package com.snaptube.ad.mediation.repository;

import com.snaptube.ad.mediation.request.a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.dd8;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snaptube/ad/mediation/request/a;", "it", "Lo/dd8;", "<anonymous>", "(Lcom/snaptube/ad/mediation/request/a;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.repository.AdRepositoryManager$preload$1", f = "AdRepositoryManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAdRepositoryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdRepositoryManager.kt\ncom/snaptube/ad/mediation/repository/AdRepositoryManager$preload$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
/* loaded from: classes3.dex */
public final class AdRepositoryManager$preload$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ int $age;
    final /* synthetic */ Ref$BooleanRef $hasValidData;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdRepositoryManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRepositoryManager$preload$1(AdRepositoryManager adRepositoryManager, int i, Ref$BooleanRef ref$BooleanRef, Continuation<? super AdRepositoryManager$preload$1> continuation) {
        super(2, continuation);
        this.this$0 = adRepositoryManager;
        this.$age = i;
        this.$hasValidData = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AdRepositoryManager$preload$1 adRepositoryManager$preload$1 = new AdRepositoryManager$preload$1(this.this$0, this.$age, this.$hasValidData, continuation);
        adRepositoryManager$preload$1.L$0 = obj;
        return adRepositoryManager$preload$1;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull a aVar, @Nullable Continuation<? super dd8> continuation) {
        return ((AdRepositoryManager$preload$1) create(aVar, continuation)).invokeSuspend(dd8.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        r4 = r3.this$0.i;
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
            o.dr3.f()
            int r0 = r3.label
            if (r0 != 0) goto L72
            kotlin.c.b(r4)
            java.lang.Object r4 = r3.L$0
            com.snaptube.ad.mediation.request.a r4 = (com.snaptube.ad.mediation.request.a) r4
            java.lang.Object r4 = r4.a()
            boolean r0 = r4 instanceof net.pubnative.mediation.request.model.PubnativeAdModel
            r1 = 1
            if (r0 == 0) goto L27
            com.snaptube.ad.mediation.repository.AdRepositoryManager r0 = r3.this$0
            net.pubnative.mediation.request.model.PubnativeAdModel r4 = (net.pubnative.mediation.request.model.PubnativeAdModel) r4
            int r2 = r3.$age
            com.snaptube.ad.mediation.repository.AdRepositoryManager.i(r0, r4, r2)
            o.dd8 r4 = o.dd8.a
            kotlin.jvm.internal.Ref$BooleanRef r4 = r3.$hasValidData
            r4.element = r1
            goto L6f
        L27:
            boolean r0 = r4 instanceof com.snaptube.ad.mediation.request.a.C0365a
            if (r0 == 0) goto L3d
            com.snaptube.ad.mediation.repository.AdRepositoryManager r4 = r3.this$0
            o.yj0 r4 = com.snaptube.ad.mediation.repository.AdRepositoryManager.b(r4)
            if (r4 == 0) goto L6f
            o.dd8 r0 = o.dd8.a
            java.lang.Object r4 = r4.n(r0)
            o.nk0.b(r4)
            goto L6f
        L3d:
            boolean r4 = r4 instanceof com.snaptube.ad.mediation.request.a.c
            if (r4 == 0) goto L6f
            com.snaptube.ad.mediation.repository.AdRepositoryManager r4 = r3.this$0
            o.j27 r4 = com.snaptube.ad.mediation.repository.AdRepositoryManager.g(r4)
            r4.release()
            kotlin.jvm.internal.Ref$BooleanRef r4 = r3.$hasValidData
            boolean r4 = r4.element
            if (r4 != 0) goto L63
            com.snaptube.ad.mediation.repository.AdRepositoryManager r4 = r3.this$0
            java.lang.ref.WeakReference r4 = com.snaptube.ad.mediation.repository.AdRepositoryManager.e(r4)
            if (r4 == 0) goto L63
            java.lang.Object r4 = r4.get()
            o.tu2 r4 = (o.tu2) r4
            if (r4 == 0) goto L63
            r4.invoke()
        L63:
            com.snaptube.ad.mediation.repository.AdRepositoryManager r4 = r3.this$0
            o.yj0 r4 = com.snaptube.ad.mediation.repository.AdRepositoryManager.b(r4)
            if (r4 == 0) goto L6f
            r0 = 0
            o.fd6.a.a(r4, r0, r1, r0)
        L6f:
            o.dd8 r4 = o.dd8.a
            return r4
        L72:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.mediation.repository.AdRepositoryManager$preload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
