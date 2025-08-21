package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import o.a61;
import o.dd8;
import o.f62;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class OnUndeliveredElementKt {
    public static final vu2 a(final vu2 vu2Var, final Object obj, final CoroutineContext coroutineContext) {
        return new vu2() { // from class: kotlinx.coroutines.internal.OnUndeliveredElementKt$bindCancellationFun$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return dd8.a;
            }

            public final void invoke(@NotNull Throwable th) {
                OnUndeliveredElementKt.b(vu2.this, obj, coroutineContext);
            }
        };
    }

    public static final void b(vu2 vu2Var, Object obj, CoroutineContext coroutineContext) {
        UndeliveredElementException c = c(vu2Var, obj, null);
        if (c != null) {
            a61.a(coroutineContext, c);
        }
    }

    public static final UndeliveredElementException c(vu2 vu2Var, Object obj, UndeliveredElementException undeliveredElementException) {
        try {
            vu2Var.invoke(obj);
        } catch (Throwable th) {
            if (undeliveredElementException != null && undeliveredElementException.getCause() != th) {
                f62.a(undeliveredElementException, th);
            } else {
                return new UndeliveredElementException("Exception in undelivered element handler for " + obj, th);
            }
        }
        return undeliveredElementException;
    }

    public static /* synthetic */ UndeliveredElementException d(vu2 vu2Var, Object obj, UndeliveredElementException undeliveredElementException, int i, Object obj2) {
        if ((i & 2) != 0) {
            undeliveredElementException = null;
        }
        return c(vu2Var, obj, undeliveredElementException);
    }
}
