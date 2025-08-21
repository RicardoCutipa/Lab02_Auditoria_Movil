package o;
/* loaded from: classes3.dex */
public final class eu4 {
    public final el3 a;
    public final el3 b;

    public eu4(el3 el3Var, el3 el3Var2) {
        cr3.f(el3Var, "adStrategy");
        cr3.f(el3Var2, "guideStrategy");
        this.a = el3Var;
        this.b = el3Var2;
    }

    public final el3 a() {
        return this.a;
    }

    public final el3 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu4)) {
            return false;
        }
        eu4 eu4Var = (eu4) obj;
        if (cr3.a(this.a, eu4Var.a) && cr3.a(this.b, eu4Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        el3 el3Var = this.a;
        el3 el3Var2 = this.b;
        return "MixGuideImpressionStrategy(adStrategy=" + el3Var + ", guideStrategy=" + el3Var2 + ")";
    }
}
