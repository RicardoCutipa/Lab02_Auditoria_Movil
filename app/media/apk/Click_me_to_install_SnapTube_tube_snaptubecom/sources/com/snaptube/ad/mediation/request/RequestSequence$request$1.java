package com.snaptube.ad.mediation.request;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.dd8;
import o.jo2;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo/jo2;", "Lo/io2;", "Lcom/snaptube/ad/mediation/request/a;", "Lo/dd8;", "<anonymous>", "(Lo/jo2;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.request.RequestSequence$request$1", f = "RequestSequence.kt", i = {0, 0, 1, 1, 2}, l = {30, 30, 38, 41}, m = "invokeSuspend", n = {"$this$flow", "last", "$this$flow", "last", "$this$flow"}, s = {"L$0", "L$3", "L$0", "L$3", "L$0"})
@SourceDebugExtension({"SMAP\nRequestSequence.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestSequence.kt\ncom/snaptube/ad/mediation/request/RequestSequence$request$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1477#2:49\n1502#2,3:50\n1505#2,3:60\n1789#2,2:63\n1963#2,14:66\n1791#2:80\n361#3,7:53\n1#4:65\n*S KotlinDebug\n*F\n+ 1 RequestSequence.kt\ncom/snaptube/ad/mediation/request/RequestSequence$request$1\n*L\n22#1:49\n22#1:50,3\n22#1:60,3\n22#1:63,2\n31#1:66,14\n22#1:80\n22#1:53,7\n*E\n"})
/* loaded from: classes3.dex */
public final class RequestSequence$request$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ RequestSequence this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestSequence$request$1(RequestSequence requestSequence, Continuation<? super RequestSequence$request$1> continuation) {
        super(2, continuation);
        this.this$0 = requestSequence;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RequestSequence$request$1 requestSequence$request$1 = new RequestSequence$request$1(this.this$0, continuation);
        requestSequence$request$1.L$0 = obj;
        return requestSequence$request$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0137 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01dd A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ee -> B:59:0x018b). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0135 -> B:43:0x0138). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.mediation.request.RequestSequence$request$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        return ((RequestSequence$request$1) create(jo2Var, continuation)).invokeSuspend(dd8.a);
    }
}
