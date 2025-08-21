package o;
/* loaded from: classes4.dex */
public final class jj5 {
    public final int a;
    public final int b;
    public final int c;

    public jj5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj5)) {
            return false;
        }
        jj5 jj5Var = (jj5) obj;
        if (this.a == jj5Var.a && this.b == jj5Var.b && this.c == jj5Var.c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        return "OptionalModel(optional=" + i + ", fromIndex=" + i2 + ", endIndex=" + i3 + ")";
    }
}
