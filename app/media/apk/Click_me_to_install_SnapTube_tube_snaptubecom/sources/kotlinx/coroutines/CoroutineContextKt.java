package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.ad8;
import o.c61;
import o.e61;
import o.in1;
import o.jv2;
import o.nn1;
import o.yc8;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class CoroutineContextKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z) {
        boolean c = c(coroutineContext);
        boolean c2 = c(coroutineContext2);
        if (!c && !c2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new jv2() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$folded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // o.jv2
            @NotNull
            public final CoroutineContext invoke(@NotNull CoroutineContext coroutineContext4, @NotNull CoroutineContext.a aVar) {
                return coroutineContext4.plus(aVar);
            }
        });
        if (c2) {
            ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).fold(emptyCoroutineContext, new jv2() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$1
                @Override // o.jv2
                @NotNull
                public final CoroutineContext invoke(@NotNull CoroutineContext coroutineContext4, @NotNull CoroutineContext.a aVar) {
                    return coroutineContext4.plus(aVar);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.element);
    }

    public static final String b(CoroutineContext coroutineContext) {
        return null;
    }

    public static final boolean c(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new jv2() { // from class: kotlinx.coroutines.CoroutineContextKt$hasCopyableElements$1
            @NotNull
            public final Boolean invoke(boolean z, @NotNull CoroutineContext.a aVar) {
                return Boolean.valueOf(z);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (CoroutineContext.a) obj2);
            }
        })).booleanValue();
    }

    public static final CoroutineContext d(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        if (!c(coroutineContext2)) {
            return coroutineContext.plus(coroutineContext2);
        }
        return a(coroutineContext, coroutineContext2, false);
    }

    public static final CoroutineContext e(c61 c61Var, CoroutineContext coroutineContext) {
        CoroutineContext a = a(c61Var.Z(), coroutineContext, true);
        if (a != nn1.a() && a.get(kotlin.coroutines.c.r0) == null) {
            return a.plus(nn1.a());
        }
        return a;
    }

    public static final yc8 f(e61 e61Var) {
        while (!(e61Var instanceof in1) && (e61Var = e61Var.getCallerFrame()) != null) {
            if (e61Var instanceof yc8) {
                return (yc8) e61Var;
            }
        }
        return null;
    }

    public static final yc8 g(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        if (!(continuation instanceof e61) || coroutineContext.get(ad8.a) == null) {
            return null;
        }
        yc8 f = f((e61) continuation);
        if (f != null) {
            f.b1(coroutineContext, obj);
        }
        return f;
    }
}
