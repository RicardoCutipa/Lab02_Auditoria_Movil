package o;

import kotlin.KotlinNothingValueException;
/* loaded from: classes5.dex */
public final class xu3 extends h0 {
    public final m0 a;
    public final e47 b;

    public xu3(m0 m0Var, nu3 nu3Var) {
        cr3.f(m0Var, "lexer");
        cr3.f(nu3Var, "json");
        this.a = m0Var;
        this.b = nu3Var.a();
    }

    @Override // o.h0, o.le1
    public byte G() {
        m0 m0Var = this.a;
        String s = m0Var.s();
        try {
            return kc8.a(s);
        } catch (IllegalArgumentException unused) {
            m0.y(m0Var, "Failed to parse type 'UByte' for input '" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // o.le1, o.qz0
    public e47 a() {
        return this.b;
    }

    @Override // o.h0, o.le1
    public int h() {
        m0 m0Var = this.a;
        String s = m0Var.s();
        try {
            return kc8.d(s);
        } catch (IllegalArgumentException unused) {
            m0.y(m0Var, "Failed to parse type 'UInt' for input '" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // o.qz0
    public int k(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // o.h0, o.le1
    public long l() {
        m0 m0Var = this.a;
        String s = m0Var.s();
        try {
            return kc8.g(s);
        } catch (IllegalArgumentException unused) {
            m0.y(m0Var, "Failed to parse type 'ULong' for input '" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // o.h0, o.le1
    public short s() {
        m0 m0Var = this.a;
        String s = m0Var.s();
        try {
            return kc8.j(s);
        } catch (IllegalArgumentException unused) {
            m0.y(m0Var, "Failed to parse type 'UShort' for input '" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
