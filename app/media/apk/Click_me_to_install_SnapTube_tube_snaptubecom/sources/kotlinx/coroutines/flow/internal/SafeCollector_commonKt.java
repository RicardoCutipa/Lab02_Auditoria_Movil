package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import o.fv6;
import o.it3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class SafeCollector_commonKt {
    public static final void a(final SafeCollector safeCollector, CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new jv2() { // from class: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$checkContext$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (CoroutineContext.a) obj2);
            }

            @NotNull
            public final Integer invoke(int i, @NotNull CoroutineContext.a aVar) {
                CoroutineContext.b key = aVar.getKey();
                CoroutineContext.a aVar2 = safeCollector.collectContext.get(key);
                if (key != it3.u0) {
                    return Integer.valueOf(aVar != aVar2 ? Integer.MIN_VALUE : i + 1);
                }
                it3 it3Var = (it3) aVar2;
                it3 b = SafeCollector_commonKt.b((it3) aVar, it3Var);
                if (b == it3Var) {
                    if (it3Var != null) {
                        i++;
                    }
                    return Integer.valueOf(i);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + b + ", expected child of " + it3Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            }
        })).intValue() == safeCollector.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector.collectContext + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final it3 b(it3 it3Var, it3 it3Var2) {
        while (it3Var != null) {
            if (it3Var == it3Var2) {
                return it3Var;
            }
            if (!(it3Var instanceof fv6)) {
                return it3Var;
            }
            it3Var = ((fv6) it3Var).Z0();
        }
        return null;
    }
}
