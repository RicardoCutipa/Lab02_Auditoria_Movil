package n1;

import java.nio.charset.Charset;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class t2 {

    /* renamed from: a  reason: collision with root package name */
    public final s2 f3069a;

    public t2(s2 s2Var) {
        Charset charset = l3.f2928a;
        if (s2Var != null) {
            this.f3069a = s2Var;
            s2Var.f3058a = this;
            return;
        }
        throw new NullPointerException("output");
    }

    public final void a(int i6, double d2) {
        s2 s2Var = this.f3069a;
        s2Var.getClass();
        s2Var.T(i6, Double.doubleToRawLongBits(d2));
    }

    public final void b(int i6, float f6) {
        s2 s2Var = this.f3069a;
        s2Var.getClass();
        s2Var.a0(i6, Float.floatToRawIntBits(f6));
    }

    public final void c(int i6, int i7) {
        this.f3069a.a0(i6, i7);
    }

    public final void d(int i6, long j6) {
        this.f3069a.B(i6, j6);
    }

    public final void e(int i6, Object obj) {
        if (obj instanceof o2) {
            this.f3069a.N(i6, (o2) obj);
        } else {
            this.f3069a.E(i6, (n4) obj);
        }
    }

    public final void f(int i6, o2 o2Var) {
        this.f3069a.D(i6, o2Var);
    }

    public final void g(int i6, e5 e5Var, Object obj) {
        this.f3069a.F(i6, (n4) obj, e5Var);
    }

    public final void h(int i6, boolean z5) {
        this.f3069a.G(i6, z5);
    }

    public final void i(int i6, int i7) {
        this.f3069a.M(i6, i7);
    }

    public final void j(int i6, long j6) {
        this.f3069a.T(i6, j6);
    }

    public final void k(int i6, e5 e5Var, Object obj) {
        s2 s2Var = this.f3069a;
        s2Var.A(i6, 3);
        e5Var.d((n4) obj, s2Var.f3058a);
        s2Var.A(i6, 4);
    }

    public final void l(int i6, int i7) {
        this.f3069a.M(i6, i7);
    }

    public final void m(int i6, long j6) {
        this.f3069a.B(i6, j6);
    }

    public final void n(int i6, int i7) {
        this.f3069a.a0(i6, i7);
    }

    public final void o(int i6, long j6) {
        this.f3069a.T(i6, j6);
    }

    public final void p(int i6, int i7) {
        this.f3069a.S(i6, i7);
    }

    public final void q(int i6, long j6) {
        this.f3069a.B(i6, (j6 >> 63) ^ (j6 << 1));
    }

    public final void r(int i6, int i7) {
        this.f3069a.S(i6, (i7 >> 31) ^ (i7 << 1));
    }
}
