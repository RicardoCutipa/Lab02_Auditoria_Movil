package o;
/* loaded from: classes2.dex */
public final class i17 {
    public static final i17 c;
    public static final i17 d;
    public static final i17 e;
    public static final i17 f;
    public static final i17 g;
    public final long a;
    public final long b;

    static {
        i17 i17Var = new i17(0L, 0L);
        c = i17Var;
        d = new i17(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new i17(Long.MAX_VALUE, 0L);
        f = new i17(0L, Long.MAX_VALUE);
        g = i17Var;
    }

    public i17(long j, long j2) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        ju.a(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i17.class != obj.getClass()) {
            return false;
        }
        i17 i17Var = (i17) obj;
        if (this.a == i17Var.a && this.b == i17Var.b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
