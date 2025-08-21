package o;
/* loaded from: classes5.dex */
public final class al5 implements cp0 {
    public final Class a;
    public final String b;

    public al5(Class cls, String str) {
        cr3.f(cls, "jClass");
        cr3.f(str, "moduleName");
        this.a = cls;
        this.b = str;
    }

    @Override // o.cp0
    public Class c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof al5) && cr3.a(c(), ((al5) obj).c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return c().hashCode();
    }

    public String toString() {
        return c().toString() + " (Kotlin reflection is not available)";
    }
}
