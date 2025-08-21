package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProduceKt;
import o.be1;
import o.c61;
import o.dd8;
import o.dr3;
import o.fd6;
import o.io2;
import o.jc5;
import o.jo2;
import o.lv2;
import o.v17;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lo/c61;", "Lo/jo2;", "downstream", "Lo/dd8;", "<anonymous>", "(Lo/c61;Lo/jo2;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {352}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes5.dex */
public final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements lv2 {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ io2 $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2(long j, io2 io2Var, Continuation<? super FlowKt__DelayKt$sample$2> continuation) {
        super(3, continuation);
        this.$periodMillis = j;
        this.$this_sample = io2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        fd6 d;
        jo2 jo2Var;
        fd6 fd6Var;
        Ref$ObjectRef ref$ObjectRef;
        fd6 fd6Var2;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                fd6Var2 = (fd6) this.L$3;
                ref$ObjectRef = (Ref$ObjectRef) this.L$2;
                fd6Var = (fd6) this.L$1;
                jo2Var = (jo2) this.L$0;
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            fd6 e = ProduceKt.e(c61Var, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1, null);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            d = FlowKt__DelayKt.d(c61Var, this.$periodMillis, 0L, 2, null);
            jo2Var = (jo2) this.L$1;
            fd6Var = e;
            ref$ObjectRef = ref$ObjectRef2;
            fd6Var2 = d;
        }
        while (ref$ObjectRef.element != jc5.c) {
            this.L$0 = jo2Var;
            this.L$1 = fd6Var;
            this.L$2 = ref$ObjectRef;
            this.L$3 = fd6Var2;
            this.label = 1;
            v17 v17Var = new v17(this);
            try {
                v17Var.s(fd6Var.q(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, fd6Var2, null));
                v17Var.s(fd6Var2.p(), new FlowKt__DelayKt$sample$2$1$2(ref$ObjectRef, jo2Var, null));
            } catch (Throwable th) {
                v17Var.X(th);
            }
            Object W = v17Var.W();
            if (W == dr3.f()) {
                be1.c(this);
                continue;
            }
            if (W == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.lv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, continuation);
        flowKt__DelayKt$sample$2.L$0 = c61Var;
        flowKt__DelayKt$sample$2.L$1 = jo2Var;
        return flowKt__DelayKt$sample$2.invokeSuspend(dd8.a);
    }
}
