package o;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes5.dex */
public interface jh0 extends Continuation {

    /* loaded from: classes5.dex */
    public static final class a {
        public static /* synthetic */ Object a(jh0 jh0Var, Object obj, Object obj2, int i, Object obj3) {
            if (obj3 == null) {
                if ((i & 2) != 0) {
                    obj2 = null;
                }
                return jh0Var.e(obj, obj2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
        }
    }

    void A(vu2 vu2Var);

    void B(CoroutineDispatcher coroutineDispatcher, Object obj);

    void D(Object obj, vu2 vu2Var);

    void G(Object obj);

    boolean a();

    Object e(Object obj, Object obj2);

    Object i(Throwable th);

    boolean isActive();

    boolean j(Throwable th);

    Object m(Object obj, Object obj2, vu2 vu2Var);
}
