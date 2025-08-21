package y4;
/* compiled from: PackageReference.kt */
/* loaded from: classes.dex */
public final class j implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Class<?> f4800a;

    public j(Class cls) {
        f.f(cls, "jClass");
        this.f4800a = cls;
    }

    @Override // y4.c
    public final Class<?> a() {
        return this.f4800a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof j) && f.a(this.f4800a, ((j) obj).f4800a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4800a.hashCode();
    }

    public final String toString() {
        return this.f4800a.toString() + " (Kotlin reflection is not available)";
    }
}
