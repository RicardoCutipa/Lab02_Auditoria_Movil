package l0;
/* compiled from: Encoding.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f2240a;

    public b(String str) {
        if (str != null) {
            this.f2240a = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f2240a.equals(((b) obj).f2240a);
    }

    public final int hashCode() {
        return this.f2240a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return k3.e.f(c.b.c("Encoding{name=\""), this.f2240a, "\"}");
    }
}
