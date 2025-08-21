package o;
/* loaded from: classes3.dex */
public final class el3 {
    public final int a;
    public final int b;

    public el3() {
        this(0, 0, 3, null);
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el3)) {
            return false;
        }
        el3 el3Var = (el3) obj;
        if (this.a == el3Var.a && this.b == el3Var.b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    public String toString() {
        int i = this.a;
        int i2 = this.b;
        return "ImpressionStrategy(startCount=" + i + ", interval=" + i2 + ")";
    }

    public el3(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public /* synthetic */ el3(int i, int i2, int i3, nf1 nf1Var) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
