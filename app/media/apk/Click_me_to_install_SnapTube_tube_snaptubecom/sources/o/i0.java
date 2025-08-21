package o;

import kotlinx.serialization.SerializationException;
import o.g32;
import o.sz0;
/* loaded from: classes5.dex */
public abstract class i0 implements g32, sz0 {
    @Override // o.g32
    public void A() {
        g32.a.b(this);
    }

    @Override // o.g32
    public void C(int i) {
        J(Integer.valueOf(i));
    }

    @Override // o.sz0
    public final void D(j37 j37Var, int i, float f) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            x(f);
        }
    }

    @Override // o.g32
    public sz0 E(j37 j37Var, int i) {
        return g32.a.a(this, j37Var, i);
    }

    @Override // o.sz0
    public final void F(j37 j37Var, int i, byte b) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            h(b);
        }
    }

    @Override // o.g32
    public void G(String str) {
        cr3.f(str, "value");
        J(str);
    }

    public boolean H(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return true;
    }

    public void I(t37 t37Var, Object obj) {
        g32.a.c(this, t37Var, obj);
    }

    public void J(Object obj) {
        cr3.f(obj, "value");
        throw new SerializationException("Non-serializable " + ve6.b(obj.getClass()) + " is not supported by " + ve6.b(getClass()) + " encoder");
    }

    @Override // o.g32
    public sz0 b(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return this;
    }

    @Override // o.sz0
    public void c(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
    }

    @Override // o.sz0
    public final void e(j37 j37Var, int i, boolean z) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            w(z);
        }
    }

    @Override // o.sz0
    public final void f(j37 j37Var, int i, int i2) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            C(i2);
        }
    }

    @Override // o.g32
    public void g(double d) {
        J(Double.valueOf(d));
    }

    @Override // o.g32
    public void h(byte b) {
        J(Byte.valueOf(b));
    }

    @Override // o.sz0
    public final void i(j37 j37Var, int i, char c) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            y(c);
        }
    }

    @Override // o.sz0
    public final void j(j37 j37Var, int i, double d) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            g(d);
        }
    }

    @Override // o.sz0
    public final void k(j37 j37Var, int i, long j) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            q(j);
        }
    }

    @Override // o.sz0
    public void l(j37 j37Var, int i, t37 t37Var, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(t37Var, "serializer");
        if (H(j37Var, i)) {
            n(t37Var, obj);
        }
    }

    @Override // o.g32
    public void m(j37 j37Var, int i) {
        cr3.f(j37Var, "enumDescriptor");
        J(Integer.valueOf(i));
    }

    @Override // o.g32
    public void n(t37 t37Var, Object obj) {
        g32.a.d(this, t37Var, obj);
    }

    @Override // o.sz0
    public final g32 o(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            return t(j37Var.h(i));
        }
        return c55.a;
    }

    @Override // o.sz0
    public final void p(j37 j37Var, int i, String str) {
        cr3.f(j37Var, "descriptor");
        cr3.f(str, "value");
        if (H(j37Var, i)) {
            G(str);
        }
    }

    @Override // o.g32
    public void q(long j) {
        J(Long.valueOf(j));
    }

    @Override // o.sz0
    public boolean r(j37 j37Var, int i) {
        return sz0.a.a(this, j37Var, i);
    }

    @Override // o.g32
    public void s() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // o.g32
    public g32 t(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return this;
    }

    @Override // o.g32
    public void u(short s) {
        J(Short.valueOf(s));
    }

    @Override // o.sz0
    public final void v(j37 j37Var, int i, short s) {
        cr3.f(j37Var, "descriptor");
        if (H(j37Var, i)) {
            u(s);
        }
    }

    @Override // o.g32
    public void w(boolean z) {
        J(Boolean.valueOf(z));
    }

    @Override // o.g32
    public void x(float f) {
        J(Float.valueOf(f));
    }

    @Override // o.g32
    public void y(char c) {
        J(Character.valueOf(c));
    }

    @Override // o.sz0
    public void z(j37 j37Var, int i, t37 t37Var, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(t37Var, "serializer");
        if (H(j37Var, i)) {
            I(t37Var, obj);
        }
    }
}
