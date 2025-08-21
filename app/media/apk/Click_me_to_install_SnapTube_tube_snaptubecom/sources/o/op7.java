package o;
/* loaded from: classes4.dex */
public final class op7 {
    public final int a;
    public final int b;
    public final int c;

    public op7() {
        this(0, 0, 0, 7, null);
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof op7)) {
            return false;
        }
        op7 op7Var = (op7) obj;
        if (this.a == op7Var.a && this.b == op7Var.b && this.c == op7Var.c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public String toString() {
        return "StreamKey(periodIndex=" + this.a + ", groupIndex=" + this.b + ", trackIndex=" + this.c + ')';
    }

    public op7(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public /* synthetic */ op7(int i, int i2, int i3, int i4, nf1 nf1Var) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }
}
