package o;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public interface it3 extends CoroutineContext.a {
    public static final b u0 = b.a;

    /* loaded from: classes5.dex */
    public static final class a {
        public static /* synthetic */ void a(it3 it3Var, CancellationException cancellationException, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    cancellationException = null;
                }
                it3Var.b(cancellationException);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }

        public static Object b(it3 it3Var, Object obj, jv2 jv2Var) {
            return CoroutineContext.a.C0496a.a(it3Var, obj, jv2Var);
        }

        public static CoroutineContext.a c(it3 it3Var, CoroutineContext.b bVar) {
            return CoroutineContext.a.C0496a.b(it3Var, bVar);
        }

        public static /* synthetic */ go1 d(it3 it3Var, boolean z, boolean z2, vu2 vu2Var, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                if ((i & 2) != 0) {
                    z2 = true;
                }
                return it3Var.Y(z, z2, vu2Var);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }

        public static CoroutineContext e(it3 it3Var, CoroutineContext.b bVar) {
            return CoroutineContext.a.C0496a.c(it3Var, bVar);
        }

        public static CoroutineContext f(it3 it3Var, CoroutineContext coroutineContext) {
            return CoroutineContext.a.C0496a.d(it3Var, coroutineContext);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements CoroutineContext.b {
        public static final /* synthetic */ b a = new b();
    }

    Object U(Continuation continuation);

    go1 Y(boolean z, boolean z2, vu2 vu2Var);

    boolean a();

    void b(CancellationException cancellationException);

    go1 g0(vu2 vu2Var);

    boolean isActive();

    boolean isCancelled();

    CancellationException k();

    boolean start();

    yl0 y(am0 am0Var);
}
