package o;

import android.content.Context;
import o.e98;
/* loaded from: classes2.dex */
public final class gb1 extends e98 {
    public a76 a;
    public a76 b;
    public a76 c;
    public a76 d;
    public a76 e;
    public a76 f;
    public a76 g;
    public a76 h;
    public a76 i;
    public a76 j;
    public a76 k;
    public a76 l;
    public a76 m;

    /* loaded from: classes2.dex */
    public static final class b implements e98.a {
        public Context a;

        public b() {
        }

        @Override // o.e98.a
        /* renamed from: b */
        public b a(Context context) {
            this.a = (Context) x16.b(context);
            return this;
        }

        @Override // o.e98.a
        public e98 build() {
            x16.a(this.a, Context.class);
            return new gb1(this.a);
        }
    }

    public static e98.a c() {
        return new b();
    }

    @Override // o.e98
    public n52 a() {
        return (n52) this.g.get();
    }

    @Override // o.e98
    public d98 b() {
        return (d98) this.m.get();
    }

    public final void d(Context context) {
        this.a = kp1.a(l62.a());
        gd2 a2 = no3.a(context);
        this.b = a2;
        w71 a3 = w71.a(a2, d38.a(), e38.a());
        this.c = a3;
        this.d = kp1.a(fs4.a(this.b, a3));
        this.e = dv6.a(this.b, q52.a(), s52.a());
        this.f = kp1.a(r52.a(this.b));
        this.g = kp1.a(yp6.a(d38.a(), e38.a(), t52.a(), this.e, this.f));
        su6 b2 = su6.b(d38.a());
        this.h = b2;
        uu6 a4 = uu6.a(this.b, this.g, b2, e38.a());
        this.i = a4;
        a76 a76Var = this.a;
        a76 a76Var2 = this.d;
        a76 a76Var3 = this.g;
        this.j = ci1.a(a76Var, a76Var2, a4, a76Var3, a76Var3);
        a76 a76Var4 = this.b;
        a76 a76Var5 = this.d;
        a76 a76Var6 = this.g;
        this.k = af8.a(a76Var4, a76Var5, a76Var6, this.i, this.a, a76Var6, d38.a(), e38.a(), this.g);
        a76 a76Var7 = this.a;
        a76 a76Var8 = this.g;
        this.l = z49.a(a76Var7, a76Var8, this.i, a76Var8);
        this.m = kp1.a(f98.a(d38.a(), e38.a(), this.j, this.k, this.l));
    }

    public gb1(Context context) {
        d(context);
    }
}
