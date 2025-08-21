package com.snaptube.ktx;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.dd8;
import o.dr3;
import o.jv2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00018\u0000H\u008a@"}, d2 = {"T", "it", "Lo/dd8;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ktx.FlowKt$safeCollect$1", f = "Flow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FlowKt$safeCollect$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ vu2 $success;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt$safeCollect$1(vu2 vu2Var, Continuation<? super FlowKt$safeCollect$1> continuation) {
        super(2, continuation);
        this.$success = vu2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FlowKt$safeCollect$1 flowKt$safeCollect$1 = new FlowKt$safeCollect$1(this.$success, continuation);
        flowKt$safeCollect$1.L$0 = obj;
        return flowKt$safeCollect$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            Object obj2 = this.L$0;
            if (obj2 != null) {
                this.$success.invoke(obj2);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Continuation<? super dd8> continuation) {
        return ((FlowKt$safeCollect$1) create(obj, continuation)).invokeSuspend(dd8.a);
    }
}
