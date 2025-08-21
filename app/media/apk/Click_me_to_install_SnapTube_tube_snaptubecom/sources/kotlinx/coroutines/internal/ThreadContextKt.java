package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import o.cr3;
import o.jv2;
import o.l18;
import o.vt7;
import o.x08;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class ThreadContextKt {
    public static final vt7 a = new vt7("NO_THREAD_ELEMENTS");
    public static final jv2 b = new jv2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // o.jv2
        @Nullable
        public final Object invoke(@Nullable Object obj, @NotNull CoroutineContext.a aVar) {
            if (aVar instanceof x08) {
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? aVar : Integer.valueOf(intValue + 1);
            }
            return obj;
        }
    };
    public static final jv2 c = new jv2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // o.jv2
        @Nullable
        public final x08 invoke(@Nullable x08 x08Var, @NotNull CoroutineContext.a aVar) {
            if (x08Var != null) {
                return x08Var;
            }
            if (aVar instanceof x08) {
                return (x08) aVar;
            }
            return null;
        }
    };
    public static final jv2 d = new jv2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // o.jv2
        @NotNull
        public final l18 invoke(@NotNull l18 l18Var, @NotNull CoroutineContext.a aVar) {
            if (aVar instanceof x08) {
                x08 x08Var = (x08) aVar;
                l18Var.a(x08Var, x08Var.d0(l18Var.a));
            }
            return l18Var;
        }
    };

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof l18) {
            ((l18) obj).b(coroutineContext);
            return;
        }
        Object fold = coroutineContext.fold(null, c);
        if (fold != null) {
            ((x08) fold).r(coroutineContext, obj);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object fold = coroutineContext.fold(0, b);
        cr3.c(fold);
        return fold;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new l18(coroutineContext, ((Number) obj).intValue()), d);
        }
        return ((x08) obj).d0(coroutineContext);
    }
}
