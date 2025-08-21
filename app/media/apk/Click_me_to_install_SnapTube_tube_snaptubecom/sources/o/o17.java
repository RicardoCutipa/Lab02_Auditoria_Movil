package o;
/* loaded from: classes5.dex */
public abstract class o17 {
    public static final l17 b(Object obj) {
        vt7 vt7Var;
        vt7Var = k01.a;
        if (obj != vt7Var) {
            if (obj != null) {
                return (l17) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean c(Object obj) {
        vt7 vt7Var;
        vt7Var = k01.a;
        if (obj == vt7Var) {
            return true;
        }
        return false;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
