package o;

import rx.c;
/* loaded from: classes5.dex */
public final class ti5 implements c.b {
    public final pu2 a;

    /* loaded from: classes5.dex */
    public static class a implements pu2 {
        public final /* synthetic */ pu2 a;

        public a(pu2 pu2Var) {
            this.a = pu2Var;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(Throwable th) {
            return rx.c.O(this.a.call(th));
        }
    }

    /* loaded from: classes5.dex */
    public static class b implements pu2 {
        public final /* synthetic */ rx.c a;

        public b(rx.c cVar) {
            this.a = cVar;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(Throwable th) {
            return this.a;
        }
    }

    /* loaded from: classes5.dex */
    public class c extends nr7 {
        public boolean a;
        public long b;
        public final /* synthetic */ nr7 c;
        public final /* synthetic */ y46 d;
        public final /* synthetic */ q37 e;

        /* loaded from: classes5.dex */
        public class a extends nr7 {
            public a() {
            }

            @Override // o.qd5
            public void onCompleted() {
                c.this.c.onCompleted();
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                c.this.c.onError(th);
            }

            @Override // o.qd5
            public void onNext(Object obj) {
                c.this.c.onNext(obj);
            }

            @Override // o.nr7
            public void setProducer(x46 x46Var) {
                c.this.d.c(x46Var);
            }
        }

        public c(nr7 nr7Var, y46 y46Var, q37 q37Var) {
            this.c = nr7Var;
            this.d = y46Var;
            this.e = q37Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (this.a) {
                return;
            }
            this.a = true;
            this.c.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.a) {
                b62.e(th);
                xm6.j(th);
                return;
            }
            this.a = true;
            try {
                unsubscribe();
                a aVar = new a();
                this.e.a(aVar);
                long j = this.b;
                if (j != 0) {
                    this.d.b(j);
                }
                ((rx.c) ti5.this.a.call(th)).R0(aVar);
            } catch (Throwable th2) {
                b62.f(th2, this.c);
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (this.a) {
                return;
            }
            this.b++;
            this.c.onNext(obj);
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.d.c(x46Var);
        }
    }

    public ti5(pu2 pu2Var) {
        this.a = pu2Var;
    }

    public static ti5 b(rx.c cVar) {
        return new ti5(new b(cVar));
    }

    public static ti5 c(pu2 pu2Var) {
        return new ti5(new a(pu2Var));
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        y46 y46Var = new y46();
        q37 q37Var = new q37();
        c cVar = new c(nr7Var, y46Var, q37Var);
        q37Var.a(cVar);
        nr7Var.add(q37Var);
        nr7Var.setProducer(y46Var);
        return cVar;
    }
}
