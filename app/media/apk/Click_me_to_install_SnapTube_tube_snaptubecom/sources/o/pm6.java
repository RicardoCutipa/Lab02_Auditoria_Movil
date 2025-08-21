package o;

import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public abstract class pm6 {
    public static volatile kv2 a;
    public static volatile kv2 b;

    public static Object a(kv2 kv2Var, Object obj) {
        try {
            return kv2Var.apply(obj);
        } catch (Throwable th) {
            throw a62.a(th);
        }
    }

    public static iu6 b(kv2 kv2Var, Callable callable) {
        iu6 iu6Var = (iu6) a(kv2Var, callable);
        if (iu6Var != null) {
            return iu6Var;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static iu6 c(Callable callable) {
        try {
            iu6 iu6Var = (iu6) callable.call();
            if (iu6Var != null) {
                return iu6Var;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw a62.a(th);
        }
    }

    public static iu6 d(Callable callable) {
        if (callable != null) {
            kv2 kv2Var = a;
            if (kv2Var == null) {
                return c(callable);
            }
            return b(kv2Var, callable);
        }
        throw new NullPointerException("scheduler == null");
    }

    public static iu6 e(iu6 iu6Var) {
        if (iu6Var != null) {
            kv2 kv2Var = b;
            if (kv2Var == null) {
                return iu6Var;
            }
            return (iu6) a(kv2Var, iu6Var);
        }
        throw new NullPointerException("scheduler == null");
    }
}
