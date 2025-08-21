package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.serialization.SerializationException;
import o.cr3;
import o.e47;
import o.f47;
import o.j37;
import o.le1;
import o.qz0;
import o.tu2;
import o.ve6;
import o.vk1;
import o.vu0;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class TaggedDecoder implements le1, qz0 {
    public final ArrayList a = new ArrayList();
    public boolean b;

    @Override // o.qz0
    public final double A(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return M(X(j37Var, i));
    }

    @Override // o.le1
    public final String B() {
        return U(Y());
    }

    @Override // o.le1
    public Object C(vk1 vk1Var) {
        return le1.a.a(this, vk1Var);
    }

    @Override // o.le1
    public boolean D() {
        Object W = W();
        if (W == null) {
            return false;
        }
        return S(W);
    }

    @Override // o.qz0
    public final float E(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return O(X(j37Var, i));
    }

    @Override // o.qz0
    public final int F(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return Q(X(j37Var, i));
    }

    @Override // o.le1
    public final byte G() {
        return K(Y());
    }

    @Override // o.qz0
    public final long H(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return R(X(j37Var, i));
    }

    public Object I(vk1 vk1Var, Object obj) {
        cr3.f(vk1Var, "deserializer");
        return C(vk1Var);
    }

    public boolean J(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) V).booleanValue();
    }

    public byte K(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) V).byteValue();
    }

    public char L(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) V).charValue();
    }

    public double M(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) V).doubleValue();
    }

    public int N(Object obj, j37 j37Var) {
        cr3.f(j37Var, "enumDescriptor");
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) V).intValue();
    }

    public float O(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) V).floatValue();
    }

    public le1 P(Object obj, j37 j37Var) {
        cr3.f(j37Var, "inlineDescriptor");
        Z(obj);
        return this;
    }

    public int Q(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) V).intValue();
    }

    public long R(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) V).longValue();
    }

    public boolean S(Object obj) {
        return true;
    }

    public short T(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) V).shortValue();
    }

    public String U(Object obj) {
        Object V = V(obj);
        cr3.d(V, "null cannot be cast to non-null type kotlin.String");
        return (String) V;
    }

    public Object V(Object obj) {
        throw new SerializationException(ve6.b(getClass()) + " can't retrieve untyped values");
    }

    public final Object W() {
        return CollectionsKt___CollectionsKt.l0(this.a);
    }

    public abstract Object X(j37 j37Var, int i);

    public final Object Y() {
        ArrayList arrayList = this.a;
        Object remove = arrayList.remove(vu0.l(arrayList));
        this.b = true;
        return remove;
    }

    public final void Z(Object obj) {
        this.a.add(obj);
    }

    @Override // o.le1, o.qz0
    public e47 a() {
        return f47.a();
    }

    public final Object a0(Object obj, tu2 tu2Var) {
        Z(obj);
        Object invoke = tu2Var.invoke();
        if (!this.b) {
            Y();
        }
        this.b = false;
        return invoke;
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
    public final int e(j37 j37Var) {
        cr3.f(j37Var, "enumDescriptor");
        return N(Y(), j37Var);
    }

    @Override // o.qz0
    public final le1 g(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return P(X(j37Var, i), j37Var.h(i));
    }

    @Override // o.le1
    public final int h() {
        return Q(Y());
    }

    @Override // o.le1
    public final Void i() {
        return null;
    }

    @Override // o.qz0
    public final byte j(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return K(X(j37Var, i));
    }

    @Override // o.le1
    public final long l() {
        return R(Y());
    }

    @Override // o.qz0
    public final Object m(j37 j37Var, int i, final vk1 vk1Var, final Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(vk1Var, "deserializer");
        return a0(X(j37Var, i), new tu2() { // from class: kotlinx.serialization.internal.TaggedDecoder$decodeNullableSerializableElement$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Object invoke() {
                if (TaggedDecoder.this.D()) {
                    return TaggedDecoder.this.I(vk1Var, obj);
                }
                return TaggedDecoder.this.i();
            }
        });
    }

    @Override // o.qz0
    public boolean n() {
        return qz0.a.b(this);
    }

    @Override // o.qz0
    public final short o(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return T(X(j37Var, i));
    }

    @Override // o.qz0
    public final String p(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return U(X(j37Var, i));
    }

    @Override // o.qz0
    public int q(j37 j37Var) {
        return qz0.a.a(this, j37Var);
    }

    @Override // o.qz0
    public final char r(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return L(X(j37Var, i));
    }

    @Override // o.le1
    public final short s() {
        return T(Y());
    }

    @Override // o.le1
    public final float t() {
        return O(Y());
    }

    @Override // o.qz0
    public final Object u(j37 j37Var, int i, final vk1 vk1Var, final Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(vk1Var, "deserializer");
        return a0(X(j37Var, i), new tu2() { // from class: kotlinx.serialization.internal.TaggedDecoder$decodeSerializableElement$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final Object invoke() {
                return TaggedDecoder.this.I(vk1Var, obj);
            }
        });
    }

    @Override // o.qz0
    public final boolean v(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return J(X(j37Var, i));
    }

    @Override // o.le1
    public final double w() {
        return M(Y());
    }

    @Override // o.le1
    public final boolean x() {
        return J(Y());
    }

    @Override // o.le1
    public final char y() {
        return L(Y());
    }

    @Override // o.le1
    public final le1 z(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        return P(Y(), j37Var);
    }
}
