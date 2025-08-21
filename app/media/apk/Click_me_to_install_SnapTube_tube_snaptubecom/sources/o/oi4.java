package o;
/* loaded from: classes5.dex */
public final class oi4 {
    public final String a;
    public final pp3 b;

    public oi4(String str, pp3 pp3Var) {
        cr3.f(str, "value");
        cr3.f(pp3Var, "range");
        this.a = str;
        this.b = pp3Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi4)) {
            return false;
        }
        oi4 oi4Var = (oi4) obj;
        if (cr3.a(this.a, oi4Var.a) && cr3.a(this.b, oi4Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ')';
    }
}
