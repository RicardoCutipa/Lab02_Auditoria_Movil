package o;

import java.util.concurrent.TimeUnit;
import rx.c;
import rx.d;
/* loaded from: classes5.dex */
public final class ji5 implements c.b {
    public final long a;
    public final TimeUnit b;
    public final rx.d c;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public final b a;
        public final nr7 b;
        public final /* synthetic */ q37 c;
        public final /* synthetic */ d.a d;
        public final /* synthetic */ x37 e;

        /* renamed from: o.ji5$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0533a implements v3 {
            public final /* synthetic */ int a;

            public C0533a(int i) {
                this.a = i;
            }

            @Override // o.v3
            public void call() {
                a aVar = a.this;
                aVar.a.b(this.a, aVar.e, aVar.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nr7 nr7Var, q37 q37Var, d.a aVar, x37 x37Var) {
            super(nr7Var);
            this.c = q37Var;
            this.d = aVar;
            this.e = x37Var;
            this.a = new b();
            this.b = this;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.c(this.e, this);
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.e.onError(th);
            unsubscribe();
            this.a.a();
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            int d = this.a.d(obj);
            q37 q37Var = this.c;
            d.a aVar = this.d;
            C0533a c0533a = new C0533a(d);
            ji5 ji5Var = ji5.this;
            q37Var.a(aVar.c(c0533a, ji5Var.a, ji5Var.b));
        }

        @Override // o.nr7
        public void onStart() {
            request(Long.MAX_VALUE);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public int a;
        public Object b;
        public boolean c;
        public boolean d;
        public boolean e;

        public synchronized void a() {
            this.a++;
            this.b = null;
            this.c = false;
        }

        public void b(int i, nr7 nr7Var, nr7 nr7Var2) {
            synchronized (this) {
                if (!this.e && this.c && i == this.a) {
                    Object obj = this.b;
                    this.b = null;
                    this.c = false;
                    this.e = true;
                    try {
                        nr7Var.onNext(obj);
                        synchronized (this) {
                            try {
                                if (!this.d) {
                                    this.e = false;
                                } else {
                                    nr7Var.onCompleted();
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th) {
                        b62.g(th, nr7Var2, obj);
                    }
                }
            }
        }

        public void c(nr7 nr7Var, nr7 nr7Var2) {
            synchronized (this) {
                try {
                    if (this.e) {
                        this.d = true;
                        return;
                    }
                    Object obj = this.b;
                    boolean z = this.c;
                    this.b = null;
                    this.c = false;
                    this.e = true;
                    if (z) {
                        try {
                            nr7Var.onNext(obj);
                        } catch (Throwable th) {
                            b62.g(th, nr7Var2, obj);
                            return;
                        }
                    }
                    nr7Var.onCompleted();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public synchronized int d(Object obj) {
            int i;
            this.b = obj;
            this.c = true;
            i = this.a + 1;
            this.a = i;
            return i;
        }
    }

    public ji5(long j, TimeUnit timeUnit, rx.d dVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = dVar;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        d.a a2 = this.c.a();
        x37 x37Var = new x37(nr7Var);
        q37 q37Var = new q37();
        x37Var.add(a2);
        x37Var.add(q37Var);
        return new a(nr7Var, q37Var, a2, x37Var);
    }
}
