package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.dd8;
import o.dr3;
import o.jc5;
import o.jo2;
import o.jv2;
import o.nk0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lo/nk0;", "", "value", "Lo/dd8;", "<anonymous>", "(Lo/nk0;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", i = {0}, l = {243}, m = "invokeSuspend", n = {"$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ jo2 $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1$3$2(Ref$ObjectRef<Object> ref$ObjectRef, jo2 jo2Var, Continuation<? super FlowKt__DelayKt$debounceInternal$1$3$2> continuation) {
        super(2, continuation);
        this.$lastValue = ref$ObjectRef;
        this.$downstream = jo2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.$lastValue, this.$downstream, continuation);
        flowKt__DelayKt$debounceInternal$1$3$2.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    @Override // o.jv2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m520invokeWpGqRn0(((nk0) obj).k(), (Continuation) obj2);
    }

    @Nullable
    /* renamed from: invoke-WpGqRn0  reason: not valid java name */
    public final Object m520invokeWpGqRn0(@NotNull Object obj, @Nullable Continuation<? super dd8> continuation) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(nk0.b(obj), continuation)).invokeSuspend(dd8.a);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, o.vt7] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref$ObjectRef<Object> ref$ObjectRef;
        Ref$ObjectRef<Object> ref$ObjectRef2;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ref$ObjectRef2 = (Ref$ObjectRef) this.L$1;
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            ?? k = ((nk0) this.L$0).k();
            ref$ObjectRef = this.$lastValue;
            boolean z = k instanceof nk0.c;
            if (!z) {
                ref$ObjectRef.element = k;
            }
            jo2 jo2Var = this.$downstream;
            if (z) {
                Throwable e = nk0.e(k);
                if (e == null) {
                    Object obj2 = ref$ObjectRef.element;
                    if (obj2 != null) {
                        if (obj2 == jc5.a) {
                            obj2 = null;
                        }
                        this.L$0 = k;
                        this.L$1 = ref$ObjectRef;
                        this.label = 1;
                        if (jo2Var.emit(obj2, this) == f) {
                            return f;
                        }
                        ref$ObjectRef2 = ref$ObjectRef;
                    }
                    ref$ObjectRef.element = jc5.c;
                } else {
                    throw e;
                }
            }
            return dd8.a;
        }
        ref$ObjectRef = ref$ObjectRef2;
        ref$ObjectRef.element = jc5.c;
        return dd8.a;
    }
}
