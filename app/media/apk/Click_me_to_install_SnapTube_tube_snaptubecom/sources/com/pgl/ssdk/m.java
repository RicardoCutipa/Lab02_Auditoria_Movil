package com.pgl.ssdk;
/* loaded from: classes3.dex */
public final class m<A, B> {
    private final A a;
    private final B b;

    public m(A a, B b) {
        this.a = a;
        this.b = b;
    }

    public static <A, B> m<A, B> a(A a, B b) {
        return new m<>(a, b);
    }

    public B b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        A a = this.a;
        if (a == null) {
            if (mVar.a != null) {
                return false;
            }
        } else if (!a.equals(mVar.a)) {
            return false;
        }
        B b = this.b;
        if (b == null) {
            if (mVar.b != null) {
                return false;
            }
        } else if (!b.equals(mVar.b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode;
        A a = this.a;
        int i = 0;
        if (a == null) {
            hashCode = 0;
        } else {
            hashCode = a.hashCode();
        }
        int i2 = (hashCode + 31) * 31;
        B b = this.b;
        if (b != null) {
            i = b.hashCode();
        }
        return i2 + i;
    }

    public A a() {
        return this.a;
    }
}
