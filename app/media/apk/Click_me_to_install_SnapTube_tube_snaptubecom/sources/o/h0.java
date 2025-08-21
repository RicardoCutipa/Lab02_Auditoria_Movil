package o;

import kotlinx.serialization.SerializationException;
import o.le1;
import o.qz0;
/* loaded from: classes5.dex */
public abstract class h0 implements le1, qz0 {
    @Override // o.qz0
    public final double A(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return w();
    }

    @Override // o.le1
    public String B() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.String");
        return (String) J;
    }

    @Override // o.le1
    public Object C(vk1 vk1Var) {
        return le1.a.a(this, vk1Var);
    }

    @Override // o.le1
    public boolean D() {
        return true;
    }

    @Override // o.qz0
    public final float E(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return t();
    }

    @Override // o.qz0
    public final int F(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return h();
    }

    @Override // o.le1
    public byte G() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) J).byteValue();
    }

    @Override // o.qz0
    public final long H(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return l();
    }

    public Object I(vk1 vk1Var, Object obj) {
        cr3.f(vk1Var, "deserializer");
        return C(vk1Var);
    }

    public Object J() {
        throw new SerializationException(ve6.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // o.le1
    public qz0 b(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return this;
    }

    @Override // o.qz0
    public void c(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
    }

    @Override // o.le1
    public int e(j37 j37Var) {
        cr3.f(j37Var, "enumDescriptor");
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) J).intValue();
    }

    @Override // o.qz0
    public le1 g(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return z(j37Var.h(i));
    }

    @Override // o.le1
    public int h() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) J).intValue();
    }

    @Override // o.le1
    public Void i() {
        return null;
    }

    @Override // o.qz0
    public final byte j(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return G();
    }

    @Override // o.le1
    public long l() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) J).longValue();
    }

    @Override // o.qz0
    public final Object m(j37 j37Var, int i, vk1 vk1Var, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(vk1Var, "deserializer");
        if (!vk1Var.getDescriptor().b() && !D()) {
            return i();
        }
        return I(vk1Var, obj);
    }

    @Override // o.qz0
    public boolean n() {
        return qz0.a.b(this);
    }

    @Override // o.qz0
    public final short o(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return s();
    }

    @Override // o.qz0
    public final String p(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return B();
    }

    @Override // o.qz0
    public int q(j37 j37Var) {
        return qz0.a.a(this, j37Var);
    }

    @Override // o.qz0
    public final char r(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return y();
    }

    @Override // o.le1
    public short s() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) J).shortValue();
    }

    @Override // o.le1
    public float t() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) J).floatValue();
    }

    @Override // o.qz0
    public Object u(j37 j37Var, int i, vk1 vk1Var, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(vk1Var, "deserializer");
        return I(vk1Var, obj);
    }

    @Override // o.qz0
    public final boolean v(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return x();
    }

    @Override // o.le1
    public double w() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) J).doubleValue();
    }

    @Override // o.le1
    public boolean x() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) J).booleanValue();
    }

    @Override // o.le1
    public char y() {
        Object J = J();
        cr3.d(J, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) J).charValue();
    }

    @Override // o.le1
    public le1 z(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return this;
    }
}
