package o;
/* loaded from: classes4.dex */
public final class e88 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public e88() {
        this(0, 0, 0, 0, 15, null);
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e88)) {
            return false;
        }
        e88 e88Var = (e88) obj;
        if (this.a == e88Var.a && this.b == e88Var.b && this.c == e88Var.c && this.d == e88Var.d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        return "Transition(enter=" + i + ", exit=" + i2 + ", popEnter=" + i3 + ", popExit=" + i4 + ")";
    }

    public e88(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public /* synthetic */ e88(int i, int i2, int i3, int i4, int i5, nf1 nf1Var) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }
}
