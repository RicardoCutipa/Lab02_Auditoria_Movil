package o;
/* loaded from: classes.dex */
public class g26 {
    public String a;
    public Long b;

    public g26(String str, boolean z) {
        this(str, z ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g26)) {
            return false;
        }
        g26 g26Var = (g26) obj;
        if (!this.a.equals(g26Var.a)) {
            return false;
        }
        Long l = this.b;
        Long l2 = g26Var.b;
        if (l != null) {
            return l.equals(l2);
        }
        if (l2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = this.a.hashCode() * 31;
        Long l = this.b;
        if (l != null) {
            i = l.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public g26(String str, long j) {
        this.a = str;
        this.b = Long.valueOf(j);
    }
}
