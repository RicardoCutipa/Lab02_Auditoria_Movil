package o;
/* loaded from: classes2.dex */
public final class j17 {
    public static final j17 c = new j17(0, 0);
    public final long a;
    public final long b;

    public j17(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j17.class != obj.getClass()) {
            return false;
        }
        j17 j17Var = (j17) obj;
        if (this.a == j17Var.a && this.b == j17Var.b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public String toString() {
        return "[timeUs=" + this.a + ", position=" + this.b + "]";
    }
}
