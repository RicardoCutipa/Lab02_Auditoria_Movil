package com.snaptube.ad.mediation.repository;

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
@DebugMetadata(c = "com.snaptube.ad.mediation.repository.AdRepositoryManager$launchClearExpiredCache$1", f = "AdRepositoryManager.kt", i = {0}, l = {182}, m = "invokeSuspend", n = {"lastExpiredAd"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAdRepositoryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdRepositoryManager.kt\ncom/snaptube/ad/mediation/repository/AdRepositoryManager$launchClearExpiredCache$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
/* loaded from: classes3.dex */
public final class AdRepositoryManager$launchClearExpiredCache$1 extends SuspendLambda implements jv2 {
    Object L$0;
    int label;
    final /* synthetic */ AdRepositoryManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRepositoryManager$launchClearExpiredCache$1(AdRepositoryManager adRepositoryManager, Continuation<? super AdRepositoryManager$launchClearExpiredCache$1> continuation) {
        super(2, continuation);
        this.this$0 = adRepositoryManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdRepositoryManager$launchClearExpiredCache$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007b -> B:24:0x007e). Please submit an issue!!! */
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
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            kotlin.c.b(r8)
            goto L7e
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.c.b(r8)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            r1 = r8
        L24:
            com.snaptube.ad.mediation.repository.AdRepositoryManager r8 = r7.this$0
            com.snaptube.ad.mediation.repository.AdRepository r8 = com.snaptube.ad.mediation.repository.AdRepositoryManager.f(r8)
            boolean r8 = r8.isEmpty()
            r3 = 0
            if (r8 != 0) goto L8d
            com.snaptube.ad.mediation.repository.AdRepositoryManager r8 = r7.this$0
            com.snaptube.ad.mediation.repository.AdRepository r8 = com.snaptube.ad.mediation.repository.AdRepositoryManager.f(r8)
            java.util.Iterator r8 = r8.iterator()
            boolean r4 = r8.hasNext()
            if (r4 != 0) goto L43
            r4 = r3
            goto L6d
        L43:
            java.lang.Object r4 = r8.next()
            net.pubnative.mediation.request.model.PubnativeAdModel r4 = (net.pubnative.mediation.request.model.PubnativeAdModel) r4
            long r4 = r4.getRemainLifeMills()
            java.lang.Long r4 = o.nc0.d(r4)
        L51:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r8.next()
            net.pubnative.mediation.request.model.PubnativeAdModel r5 = (net.pubnative.mediation.request.model.PubnativeAdModel) r5
            long r5 = r5.getRemainLifeMills()
            java.lang.Long r5 = o.nc0.d(r5)
            int r6 = r4.compareTo(r5)
            if (r6 <= 0) goto L51
            r4 = r5
            goto L51
        L6d:
            if (r4 == 0) goto L8d
            long r3 = r4.longValue()
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r8 = o.yi1.a(r3, r7)
            if (r8 != r0) goto L7e
            return r0
        L7e:
            com.snaptube.ad.mediation.repository.AdRepositoryManager r8 = r7.this$0
            com.snaptube.ad.mediation.repository.AdRepository r8 = com.snaptube.ad.mediation.repository.AdRepositoryManager.f(r8)
            com.snaptube.ad.mediation.repository.AdRepositoryManager$launchClearExpiredCache$1$2 r3 = new com.snaptube.ad.mediation.repository.AdRepositoryManager$launchClearExpiredCache$1$2
            r3.<init>()
            r8.h(r3)
            goto L24
        L8d:
            T r8 = r1.element
            net.pubnative.mediation.request.model.PubnativeAdModel r8 = (net.pubnative.mediation.request.model.PubnativeAdModel) r8
            if (r8 == 0) goto Ld2
            int r0 = r8.getAge()
            android.content.Context r1 = o.j78.a()
            o.n83 r1 = o.ke.a(r1)
            java.lang.String r4 = r8.getAdPos()
            int r1 = r1.w(r4)
            if (r0 >= r1) goto Laa
            r3 = r8
        Laa:
            if (r3 == 0) goto Ld2
            com.snaptube.ad.mediation.repository.AdRepositoryManager r8 = r7.this$0
            o.vb$a r0 = o.vb.e
            java.lang.String r1 = r3.getAdPos()
            if (r1 != 0) goto Lb9
            java.lang.String r1 = ""
            goto Lbe
        Lb9:
            java.lang.String r4 = "it.adPos ?: \"\""
            o.cr3.e(r1, r4)
        Lbe:
            o.vb r0 = r0.a(r1)
            java.lang.String r1 = "ad_request_scene"
            java.lang.String r4 = "expired"
            o.vb r0 = r0.a(r1, r4)
            int r1 = r3.getAge()
            int r1 = r1 + r2
            r8.u(r0, r1)
        Ld2:
            o.dd8 r8 = o.dd8.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.mediation.repository.AdRepositoryManager$launchClearExpiredCache$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdRepositoryManager$launchClearExpiredCache$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
