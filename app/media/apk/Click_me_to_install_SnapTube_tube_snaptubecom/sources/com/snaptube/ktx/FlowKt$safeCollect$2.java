package com.snaptube.ktx;

import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.dd8;
import o.dr3;
import o.jo2;
import o.lv2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lo/jo2;", "", "e", "Lo/dd8;", "<anonymous>", "(Lo/jo2;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ktx.FlowKt$safeCollect$2", f = "Flow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Flow.kt\ncom/snaptube/ktx/FlowKt$safeCollect$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
/* loaded from: classes3.dex */
public final class FlowKt$safeCollect$2 extends SuspendLambda implements lv2 {
    final /* synthetic */ vu2 $failure;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt$safeCollect$2(vu2 vu2Var, Continuation<? super FlowKt$safeCollect$2> continuation) {
        super(3, continuation);
        this.$failure = vu2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dd8 dd8Var;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            Throwable th = (Throwable) this.L$0;
            vu2 vu2Var = this.$failure;
            if (vu2Var != null) {
                vu2Var.invoke(th);
                dd8Var = dd8.a;
            } else {
                dd8Var = null;
            }
            if (dd8Var == null) {
                ProductionEnv.printStacktrace(th);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.lv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @NotNull Throwable th, @Nullable Continuation<? super dd8> continuation) {
        FlowKt$safeCollect$2 flowKt$safeCollect$2 = new FlowKt$safeCollect$2(this.$failure, continuation);
        flowKt$safeCollect$2.L$0 = th;
        return flowKt$safeCollect$2.invokeSuspend(dd8.a);
    }
}
