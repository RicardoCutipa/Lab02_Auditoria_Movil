package o;

import com.google.firebase.perf.FirebasePerformance;
/* loaded from: classes2.dex */
public final class eb1 implements kl2 {
    public a76 a;
    public a76 b;
    public a76 c;
    public a76 d;
    public a76 e;
    public a76 f;
    public a76 g;
    public a76 h;

    /* loaded from: classes2.dex */
    public static final class b {
        public ml2 a;

        public kl2 a() {
            d26.a(this.a, ml2.class);
            return new eb1(this.a);
        }

        public b b(ml2 ml2Var) {
            this.a = (ml2) d26.b(ml2Var);
            return this;
        }

        public b() {
        }
    }

    public static b b() {
        return new b();
    }

    @Override // o.kl2
    public FirebasePerformance a() {
        return (FirebasePerformance) this.h.get();
    }

    public final void c(ml2 ml2Var) {
        this.a = ol2.a(ml2Var);
        this.b = ql2.a(ml2Var);
        this.c = pl2.a(ml2Var);
        this.d = tl2.a(ml2Var);
        this.e = rl2.a(ml2Var);
        this.f = nl2.a(ml2Var);
        sl2 a2 = sl2.a(ml2Var);
        this.g = a2;
        this.h = jp1.b(ul2.a(this.a, this.b, this.c, this.d, this.e, this.f, a2));
    }

    public eb1(ml2 ml2Var) {
        c(ml2Var);
    }
}
