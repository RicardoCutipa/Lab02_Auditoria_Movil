package o;

import rx.d;
import rx.e;
/* loaded from: classes5.dex */
public final class ic7 implements e.c {
    public final e.c a;
    public final rx.d b;

    /* loaded from: classes5.dex */
    public static final class a extends rc7 implements v3 {
        public final rc7 b;
        public final d.a c;
        public Object d;
        public Throwable e;

        public a(rc7 rc7Var, d.a aVar) {
            this.b = rc7Var;
            this.c = aVar;
        }

        @Override // o.rc7
        public void b(Throwable th) {
            this.e = th;
            this.c.b(this);
        }

        @Override // o.rc7
        public void c(Object obj) {
            this.d = obj;
            this.c.b(this);
        }

        @Override // o.v3
        public void call() {
            try {
                Throwable th = this.e;
                if (th != null) {
                    this.e = null;
                    this.b.b(th);
                } else {
                    Object obj = this.d;
                    this.d = null;
                    this.b.c(obj);
                }
                this.c.unsubscribe();
            } catch (Throwable th2) {
                this.c.unsubscribe();
                throw th2;
            }
        }
    }

    public ic7(e.c cVar, rx.d dVar) {
        this.a = cVar;
        this.b = dVar;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(rc7 rc7Var) {
        d.a a2 = this.b.a();
        qr7 aVar = new a(rc7Var, a2);
        rc7Var.a(a2);
        rc7Var.a(aVar);
        this.a.call(aVar);
    }
}
