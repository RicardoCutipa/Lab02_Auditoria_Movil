package o;
/* loaded from: classes2.dex */
public final class xv5 {
    public final long a;
    public final int b;

    public xv5(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public final long a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv5)) {
            return false;
        }
        xv5 xv5Var = (xv5) obj;
        if (this.a == xv5Var.a && this.b == xv5Var.b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (gq5.a(this.a) * 31) + this.b;
    }

    public String toString() {
        long j = this.a;
        int i = this.b;
        return "PlayingPayload(mediaId=" + j + ", state=" + i + ")";
    }
}
