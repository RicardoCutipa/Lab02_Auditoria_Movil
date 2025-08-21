package q4;

import java.io.Serializable;
/* compiled from: Tuples.kt */
/* loaded from: classes.dex */
public final class d<A, B> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final A f4122a;

    /* renamed from: b  reason: collision with root package name */
    public final B f4123b;

    public d(A a6, B b6) {
        this.f4122a = a6;
        this.f4123b = b6;
    }

    public final A a() {
        return this.f4122a;
    }

    public final B b() {
        return this.f4123b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return y4.f.a(this.f4122a, dVar.f4122a) && y4.f.a(this.f4123b, dVar.f4123b);
        }
        return false;
    }

    public final int hashCode() {
        A a6 = this.f4122a;
        int hashCode = (a6 == null ? 0 : a6.hashCode()) * 31;
        B b6 = this.f4123b;
        return hashCode + (b6 != null ? b6.hashCode() : 0);
    }

    public final String toString() {
        return '(' + this.f4122a + ", " + this.f4123b + ')';
    }
}
