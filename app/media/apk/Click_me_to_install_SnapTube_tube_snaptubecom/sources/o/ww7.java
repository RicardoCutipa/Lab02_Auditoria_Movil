package o;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.serialization.SerializationException;
import o.g32;
import o.sz0;
/* loaded from: classes5.dex */
public abstract class ww7 implements g32, sz0 {
    public final ArrayList a = new ArrayList();

    private final boolean H(j37 j37Var, int i) {
        c0(a0(j37Var, i));
        return true;
    }

    @Override // o.g32
    public void A() {
        S(Y());
    }

    @Override // o.g32
    public final void C(int i) {
        Q(b0(), i);
    }

    @Override // o.sz0
    public final void D(j37 j37Var, int i, float f) {
        cr3.f(j37Var, "descriptor");
        O(a0(j37Var, i), f);
    }

    @Override // o.g32
    public sz0 E(j37 j37Var, int i) {
        return g32.a.a(this, j37Var, i);
    }

    @Override // o.sz0
    public final void F(j37 j37Var, int i, byte b) {
        cr3.f(j37Var, "descriptor");
        K(a0(j37Var, i), b);
    }

    @Override // o.g32
    public final void G(String str) {
        cr3.f(str, "value");
        V(b0(), str);
    }

    public void I(t37 t37Var, Object obj) {
        g32.a.c(this, t37Var, obj);
    }

    public void J(Object obj, boolean z) {
        W(obj, Boolean.valueOf(z));
    }

    public void K(Object obj, byte b) {
        W(obj, Byte.valueOf(b));
    }

    public void L(Object obj, char c) {
        W(obj, Character.valueOf(c));
    }

    public void M(Object obj, double d) {
        W(obj, Double.valueOf(d));
    }

    public void N(Object obj, j37 j37Var, int i) {
        cr3.f(j37Var, "enumDescriptor");
        W(obj, Integer.valueOf(i));
    }

    public void O(Object obj, float f) {
        W(obj, Float.valueOf(f));
    }

    public g32 P(Object obj, j37 j37Var) {
        cr3.f(j37Var, "inlineDescriptor");
        c0(obj);
        return this;
    }

    public void Q(Object obj, int i) {
        W(obj, Integer.valueOf(i));
    }

    public void R(Object obj, long j) {
        W(obj, Long.valueOf(j));
    }

    public void T(Object obj) {
        throw new SerializationException("null is not supported");
    }

    public void U(Object obj, short s) {
        W(obj, Short.valueOf(s));
    }

    public void V(Object obj, String str) {
        cr3.f(str, "value");
        W(obj, str);
    }

    public void W(Object obj, Object obj2) {
        cr3.f(obj2, "value");
        throw new SerializationException("Non-serializable " + ve6.b(obj2.getClass()) + " is not supported by " + ve6.b(getClass()) + " encoder");
    }

    public void X(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
    }

    public final Object Y() {
        return CollectionsKt___CollectionsKt.k0(this.a);
    }

    public final Object Z() {
        return CollectionsKt___CollectionsKt.l0(this.a);
    }

    @Override // o.g32
    public e47 a() {
        return f47.a();
    }

    public abstract Object a0(j37 j37Var, int i);

    @Override // o.g32
    public sz0 b(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return this;
    }

    public final Object b0() {
        if (!this.a.isEmpty()) {
            ArrayList arrayList = this.a;
            return arrayList.remove(vu0.l(arrayList));
        }
        throw new SerializationException("No tag in stack for requested element");
    }

    @Override // o.sz0
    public final void c(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        if (!this.a.isEmpty()) {
            b0();
        }
        X(j37Var);
    }

    public final void c0(Object obj) {
        this.a.add(obj);
    }

    @Override // o.sz0
    public final void e(j37 j37Var, int i, boolean z) {
        cr3.f(j37Var, "descriptor");
        J(a0(j37Var, i), z);
    }

    @Override // o.sz0
    public final void f(j37 j37Var, int i, int i2) {
        cr3.f(j37Var, "descriptor");
        Q(a0(j37Var, i), i2);
    }

    @Override // o.g32
    public final void g(double d) {
        M(b0(), d);
    }

    @Override // o.g32
    public final void h(byte b) {
        K(b0(), b);
    }

    @Override // o.sz0
    public final void i(j37 j37Var, int i, char c) {
        cr3.f(j37Var, "descriptor");
        L(a0(j37Var, i), c);
    }

    @Override // o.sz0
    public final void j(j37 j37Var, int i, double d) {
        cr3.f(j37Var, "descriptor");
        M(a0(j37Var, i), d);
    }

    @Override // o.sz0
    public final void k(j37 j37Var, int i, long j) {
        cr3.f(j37Var, "descriptor");
        R(a0(j37Var, i), j);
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
    public final void m(j37 j37Var, int i) {
        cr3.f(j37Var, "enumDescriptor");
        N(b0(), j37Var, i);
    }

    @Override // o.g32
    public void n(t37 t37Var, Object obj) {
        g32.a.d(this, t37Var, obj);
    }

    @Override // o.sz0
    public final g32 o(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return P(a0(j37Var, i), j37Var.h(i));
    }

    @Override // o.sz0
    public final void p(j37 j37Var, int i, String str) {
        cr3.f(j37Var, "descriptor");
        cr3.f(str, "value");
        V(a0(j37Var, i), str);
    }

    @Override // o.g32
    public final void q(long j) {
        R(b0(), j);
    }

    public boolean r(j37 j37Var, int i) {
        return sz0.a.a(this, j37Var, i);
    }

    @Override // o.g32
    public void s() {
        T(b0());
    }

    @Override // o.g32
    public final g32 t(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return P(b0(), j37Var);
    }

    @Override // o.g32
    public final void u(short s) {
        U(b0(), s);
    }

    @Override // o.sz0
    public final void v(j37 j37Var, int i, short s) {
        cr3.f(j37Var, "descriptor");
        U(a0(j37Var, i), s);
    }

    @Override // o.g32
    public final void w(boolean z) {
        J(b0(), z);
    }

    @Override // o.g32
    public final void x(float f) {
        O(b0(), f);
    }

    @Override // o.g32
    public final void y(char c) {
        L(b0(), c);
    }

    public void z(j37 j37Var, int i, t37 t37Var, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(t37Var, "serializer");
        if (H(j37Var, i)) {
            I(t37Var, obj);
        }
    }

    public void S(Object obj) {
    }
}
