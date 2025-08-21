package o;

import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public interface n27 {

    /* loaded from: classes5.dex */
    public static final class a {
        public static /* synthetic */ boolean a(n27 n27Var, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    th = null;
                }
                return n27Var.C(th);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
        }
    }

    boolean C(Throwable th);

    Object E(Object obj, Continuation continuation);

    boolean F();

    void h(vu2 vu2Var);

    Object n(Object obj);
}
