package rx;

import o.b62;
import o.bs7;
import o.ds7;
import o.ky4;
import o.nr7;
import o.pu2;
import o.qr7;
import o.v3;
import o.w3;
import o.wb0;
import o.wx0;
import o.xm6;
import rx.d;
/* loaded from: classes5.dex */
public class b {
    public static final b b = new b(new C0593b(), false);
    public static final b c = new b(new e(), false);
    public final h a;

    /* loaded from: classes5.dex */
    public static class a implements h {
        public final /* synthetic */ rx.c a;

        /* renamed from: rx.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0592a extends nr7 {
            public final /* synthetic */ wx0 a;

            public C0592a(wx0 wx0Var) {
                this.a = wx0Var;
            }

            @Override // o.qd5
            public void onCompleted() {
                this.a.onCompleted();
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // o.qd5
            public void onNext(Object obj) {
            }
        }

        public a(rx.c cVar) {
            this.a = cVar;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(wx0 wx0Var) {
            C0592a c0592a = new C0592a(wx0Var);
            wx0Var.a(c0592a);
            this.a.R0(c0592a);
        }
    }

    /* renamed from: rx.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0593b implements h {
        @Override // o.w3
        /* renamed from: a */
        public void call(wx0 wx0Var) {
            wx0Var.a(ds7.c());
            wx0Var.onCompleted();
        }
    }

    /* loaded from: classes5.dex */
    public class c implements h {
        public final /* synthetic */ rx.d a;

        /* loaded from: classes5.dex */
        public class a implements wx0 {
            public final /* synthetic */ d.a a;
            public final /* synthetic */ wx0 b;
            public final /* synthetic */ bs7 c;

            /* renamed from: rx.b$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C0594a implements v3 {
                public C0594a() {
                }

                @Override // o.v3
                public void call() {
                    try {
                        a.this.b.onCompleted();
                    } finally {
                        a.this.c.unsubscribe();
                    }
                }
            }

            /* renamed from: rx.b$c$a$b  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C0595b implements v3 {
                public final /* synthetic */ Throwable a;

                public C0595b(Throwable th) {
                    this.a = th;
                }

                @Override // o.v3
                public void call() {
                    try {
                        a.this.b.onError(this.a);
                    } finally {
                        a.this.c.unsubscribe();
                    }
                }
            }

            public a(d.a aVar, wx0 wx0Var, bs7 bs7Var) {
                this.a = aVar;
                this.b = wx0Var;
                this.c = bs7Var;
            }

            @Override // o.wx0
            public void a(qr7 qr7Var) {
                this.c.a(qr7Var);
            }

            @Override // o.wx0
            public void onCompleted() {
                this.a.b(new C0594a());
            }

            @Override // o.wx0
            public void onError(Throwable th) {
                this.a.b(new C0595b(th));
            }
        }

        public c(rx.d dVar) {
            this.a = dVar;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(wx0 wx0Var) {
            bs7 bs7Var = new bs7();
            d.a a2 = this.a.a();
            bs7Var.a(a2);
            wx0Var.a(bs7Var);
            b.this.j(new a(a2, wx0Var, bs7Var));
        }
    }

    /* loaded from: classes5.dex */
    public class d implements wx0 {
        public boolean a;
        public final /* synthetic */ v3 b;
        public final /* synthetic */ ky4 c;
        public final /* synthetic */ w3 d;

        public d(v3 v3Var, ky4 ky4Var, w3 w3Var) {
            this.b = v3Var;
            this.c = ky4Var;
            this.d = w3Var;
        }

        @Override // o.wx0
        public void a(qr7 qr7Var) {
            this.c.a(qr7Var);
        }

        public void b(Throwable th) {
            try {
                this.d.call(th);
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // o.wx0
        public void onCompleted() {
            if (!this.a) {
                this.a = true;
                try {
                    this.b.call();
                    this.c.unsubscribe();
                } catch (Throwable th) {
                    b(th);
                }
            }
        }

        @Override // o.wx0
        public void onError(Throwable th) {
            if (!this.a) {
                this.a = true;
                b(th);
                return;
            }
            xm6.j(th);
            b.b(th);
        }
    }

    /* loaded from: classes5.dex */
    public static class e implements h {
        @Override // o.w3
        /* renamed from: a */
        public void call(wx0 wx0Var) {
            wx0Var.a(ds7.c());
        }
    }

    /* loaded from: classes5.dex */
    public class f implements h {
        public final /* synthetic */ rx.d a;

        /* loaded from: classes5.dex */
        public class a implements v3 {
            public final /* synthetic */ wx0 a;
            public final /* synthetic */ d.a b;

            public a(wx0 wx0Var, d.a aVar) {
                this.a = wx0Var;
                this.b = aVar;
            }

            @Override // o.v3
            public void call() {
                try {
                    b.this.j(this.a);
                } finally {
                    this.b.unsubscribe();
                }
            }
        }

        public f(rx.d dVar) {
            this.a = dVar;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(wx0 wx0Var) {
            d.a a2 = this.a.a();
            a2.b(new a(wx0Var, a2));
        }
    }

    /* loaded from: classes5.dex */
    public static class g implements h {
        public final /* synthetic */ v3 a;

        public g(v3 v3Var) {
            this.a = v3Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(wx0 wx0Var) {
            wb0 wb0Var = new wb0();
            wx0Var.a(wb0Var);
            try {
                this.a.call();
                if (!wb0Var.isUnsubscribed()) {
                    wx0Var.onCompleted();
                }
            } catch (Throwable th) {
                if (!wb0Var.isUnsubscribed()) {
                    wx0Var.onError(th);
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface h extends w3 {
    }

    /* loaded from: classes5.dex */
    public interface i extends pu2 {
    }

    public b(h hVar) {
        this.a = xm6.g(hVar);
    }

    public static b a(h hVar) {
        f(hVar);
        try {
            return new b(hVar);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            xm6.j(th);
            throw i(th);
        }
    }

    public static void b(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    public static b c(v3 v3Var) {
        f(v3Var);
        return a(new g(v3Var));
    }

    public static b d(rx.c cVar) {
        f(cVar);
        return a(new a(cVar));
    }

    public static Object f(Object obj) {
        obj.getClass();
        return obj;
    }

    public static NullPointerException i(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    public final b e(rx.d dVar) {
        f(dVar);
        return a(new c(dVar));
    }

    public final qr7 g(v3 v3Var, w3 w3Var) {
        f(v3Var);
        f(w3Var);
        ky4 ky4Var = new ky4();
        j(new d(v3Var, ky4Var, w3Var));
        return ky4Var;
    }

    public final b h(rx.d dVar) {
        f(dVar);
        return a(new f(dVar));
    }

    public final void j(wx0 wx0Var) {
        f(wx0Var);
        try {
            xm6.e(this, this.a).call(wx0Var);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            b62.e(th);
            Throwable d2 = xm6.d(th);
            xm6.j(d2);
            throw i(d2);
        }
    }

    public b(h hVar, boolean z) {
        this.a = z ? xm6.g(hVar) : hVar;
    }
}
