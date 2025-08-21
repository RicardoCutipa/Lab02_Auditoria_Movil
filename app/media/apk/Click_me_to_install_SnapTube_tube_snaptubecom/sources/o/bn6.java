package o;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public abstract class bn6 {
    public static volatile l31 a;
    public static volatile kv2 b;
    public static volatile kv2 c;
    public static volatile kv2 d;
    public static volatile kv2 e;
    public static volatile kv2 f;
    public static volatile kv2 g;
    public static volatile kv2 h;
    public static volatile kv2 i;
    public static volatile kv2 j;
    public static volatile kv2 k;
    public static volatile kv2 l;
    public static volatile kv2 m;
    public static volatile kv2 n;

    /* renamed from: o  reason: collision with root package name */
    public static volatile kv2 f534o;
    public static volatile boolean p;

    public static Object a(kv2 kv2Var, Object obj) {
        try {
            return kv2Var.apply(obj);
        } catch (Throwable th) {
            throw ExceptionHelper.c(th);
        }
    }

    public static iu6 b(kv2 kv2Var, Callable callable) {
        return (iu6) sc5.d(a(kv2Var, callable), "Scheduler Callable result can't be null");
    }

    public static iu6 c(Callable callable) {
        try {
            return (iu6) sc5.d(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw ExceptionHelper.c(th);
        }
    }

    public static iu6 d(Callable callable) {
        sc5.d(callable, "Scheduler Callable can't be null");
        kv2 kv2Var = c;
        if (kv2Var == null) {
            return c(callable);
        }
        return b(kv2Var, callable);
    }

    public static iu6 e(Callable callable) {
        sc5.d(callable, "Scheduler Callable can't be null");
        kv2 kv2Var = e;
        if (kv2Var == null) {
            return c(callable);
        }
        return b(kv2Var, callable);
    }

    public static iu6 f(Callable callable) {
        sc5.d(callable, "Scheduler Callable can't be null");
        kv2 kv2Var = f;
        if (kv2Var == null) {
            return c(callable);
        }
        return b(kv2Var, callable);
    }

    public static iu6 g(Callable callable) {
        sc5.d(callable, "Scheduler Callable can't be null");
        kv2 kv2Var = d;
        if (kv2Var == null) {
            return c(callable);
        }
        return b(kv2Var, callable);
    }

    public static boolean h(Throwable th) {
        if ((th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException)) {
            return true;
        }
        return false;
    }

    public static ox0 i(ox0 ox0Var) {
        kv2 kv2Var = f534o;
        if (kv2Var != null) {
            return (ox0) a(kv2Var, ox0Var);
        }
        return ox0Var;
    }

    public static m21 j(m21 m21Var) {
        kv2 kv2Var = l;
        if (kv2Var != null) {
            return (m21) a(kv2Var, m21Var);
        }
        return m21Var;
    }

    public static oo2 k(oo2 oo2Var) {
        kv2 kv2Var = j;
        if (kv2Var != null) {
            return (oo2) a(kv2Var, oo2Var);
        }
        return oo2Var;
    }

    public static lj4 l(lj4 lj4Var) {
        kv2 kv2Var = m;
        if (kv2Var != null) {
            return (lj4) a(kv2Var, lj4Var);
        }
        return lj4Var;
    }

    public static vc5 m(vc5 vc5Var) {
        kv2 kv2Var = k;
        if (kv2Var != null) {
            return (vc5) a(kv2Var, vc5Var);
        }
        return vc5Var;
    }

    public static zb7 n(zb7 zb7Var) {
        kv2 kv2Var = n;
        if (kv2Var != null) {
            return (zb7) a(kv2Var, zb7Var);
        }
        return zb7Var;
    }

    public static iu6 o(iu6 iu6Var) {
        kv2 kv2Var = g;
        if (kv2Var == null) {
            return iu6Var;
        }
        return (iu6) a(kv2Var, iu6Var);
    }

    public static void p(Throwable th) {
        l31 l31Var = a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!h(th)) {
            th = new UndeliverableException(th);
        }
        if (l31Var != null) {
            try {
                l31Var.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                z(th2);
            }
        }
        th.printStackTrace();
        z(th);
    }

    public static iu6 q(iu6 iu6Var) {
        kv2 kv2Var = i;
        if (kv2Var == null) {
            return iu6Var;
        }
        return (iu6) a(kv2Var, iu6Var);
    }

    public static Runnable r(Runnable runnable) {
        sc5.d(runnable, "run is null");
        kv2 kv2Var = b;
        if (kv2Var == null) {
            return runnable;
        }
        return (Runnable) a(kv2Var, runnable);
    }

    public static iu6 s(iu6 iu6Var) {
        kv2 kv2Var = h;
        if (kv2Var == null) {
            return iu6Var;
        }
        return (iu6) a(kv2Var, iu6Var);
    }

    public static void y(l31 l31Var) {
        if (!p) {
            a = l31Var;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    public static void z(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    public static vx0 t(ox0 ox0Var, vx0 vx0Var) {
        return vx0Var;
    }

    public static nj4 u(lj4 lj4Var, nj4 nj4Var) {
        return nj4Var;
    }

    public static pd5 v(vc5 vc5Var, pd5 pd5Var) {
        return pd5Var;
    }

    public static jc7 w(zb7 zb7Var, jc7 jc7Var) {
        return jc7Var;
    }

    public static mr7 x(oo2 oo2Var, mr7 mr7Var) {
        return mr7Var;
    }
}
