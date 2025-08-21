package rx;

import java.util.concurrent.Callable;
import o.b62;
import o.ds7;
import o.ec7;
import o.gc7;
import o.ic7;
import o.nr7;
import o.qr7;
import o.rc7;
import o.v3;
import o.w3;
import o.xm6;
import o.yq6;
import rx.d;
/* loaded from: classes5.dex */
public class e {
    public final c a;

    /* loaded from: classes5.dex */
    public class a extends rc7 {
        public final /* synthetic */ w3 b;
        public final /* synthetic */ w3 c;

        public a(w3 w3Var, w3 w3Var2) {
            this.b = w3Var;
            this.c = w3Var2;
        }

        @Override // o.rc7
        public final void b(Throwable th) {
            try {
                this.b.call(th);
            } finally {
                unsubscribe();
            }
        }

        @Override // o.rc7
        public final void c(Object obj) {
            try {
                this.c.call(obj);
            } finally {
                unsubscribe();
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b implements c {
        public final /* synthetic */ d a;

        /* loaded from: classes5.dex */
        public class a implements v3 {
            public final /* synthetic */ rc7 a;
            public final /* synthetic */ d.a b;

            /* renamed from: rx.e$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C0597a extends rc7 {
                public C0597a() {
                }

                @Override // o.rc7
                public void b(Throwable th) {
                    try {
                        a.this.a.b(th);
                    } finally {
                        a.this.b.unsubscribe();
                    }
                }

                @Override // o.rc7
                public void c(Object obj) {
                    try {
                        a.this.a.c(obj);
                    } finally {
                        a.this.b.unsubscribe();
                    }
                }
            }

            public a(rc7 rc7Var, d.a aVar) {
                this.a = rc7Var;
                this.b = aVar;
            }

            @Override // o.v3
            public void call() {
                C0597a c0597a = new C0597a();
                this.a.a(c0597a);
                e.this.e(c0597a);
            }
        }

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(rc7 rc7Var) {
            d.a a2 = this.a.a();
            rc7Var.a(a2);
            a2.b(new a(rc7Var, a2));
        }
    }

    /* loaded from: classes5.dex */
    public interface c extends w3 {
    }

    public e(c cVar) {
        this.a = xm6.i(cVar);
    }

    public static e a(c cVar) {
        return new e(cVar);
    }

    public static e b(Callable callable) {
        return a(new ec7(callable));
    }

    public final e c(d dVar) {
        if (dVar != null) {
            return a(new ic7(this.a, dVar));
        }
        throw new NullPointerException("scheduler is null");
    }

    public final qr7 d(w3 w3Var, w3 w3Var2) {
        if (w3Var != null) {
            if (w3Var2 != null) {
                return e(new a(w3Var2, w3Var));
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onSuccess can not be null");
    }

    public final qr7 e(rc7 rc7Var) {
        if (rc7Var != null) {
            try {
                xm6.s(this, this.a).call(rc7Var);
                return xm6.r(rc7Var);
            } catch (Throwable th) {
                b62.e(th);
                try {
                    rc7Var.b(xm6.q(th));
                    return ds7.b();
                } catch (Throwable th2) {
                    b62.e(th2);
                    RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                    xm6.q(runtimeException);
                    throw runtimeException;
                }
            }
        }
        throw new IllegalArgumentException("te is null");
    }

    public final qr7 f(nr7 nr7Var) {
        if (nr7Var != null) {
            nr7Var.onStart();
            if (!(nr7Var instanceof yq6)) {
                return h(new yq6(nr7Var), false);
            }
            return h(nr7Var, true);
        }
        throw new IllegalArgumentException("observer can not be null");
    }

    public final e g(d dVar) {
        return a(new b(dVar));
    }

    public final qr7 h(nr7 nr7Var, boolean z) {
        if (z) {
            try {
                nr7Var.onStart();
            } catch (Throwable th) {
                b62.e(th);
                try {
                    nr7Var.onError(xm6.q(th));
                    return ds7.c();
                } catch (Throwable th2) {
                    b62.e(th2);
                    RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                    xm6.q(runtimeException);
                    throw runtimeException;
                }
            }
        }
        xm6.s(this, this.a).call(gc7.a(nr7Var));
        return xm6.r(nr7Var);
    }
}
