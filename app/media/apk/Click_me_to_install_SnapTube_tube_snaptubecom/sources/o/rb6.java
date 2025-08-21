package o;

import android.net.Uri;
/* loaded from: classes2.dex */
public final class rb6 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public rb6(String str, long j, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public rb6 a(rb6 rb6Var, String str) {
        String c = c(str);
        if (rb6Var != null && c.equals(rb6Var.c(str))) {
            long j = this.b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.a;
                if (j3 + j == rb6Var.a) {
                    long j4 = rb6Var.b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new rb6(c, j3, j2);
                }
            }
            long j5 = rb6Var.b;
            if (j5 != -1) {
                long j6 = rb6Var.a;
                if (j6 + j5 == this.a) {
                    if (j != -1) {
                        j2 = j5 + j;
                    }
                    return new rb6(c, j6, j2);
                }
            }
        }
        return null;
    }

    public Uri b(String str) {
        return nf8.d(str, this.c);
    }

    public String c(String str) {
        return nf8.c(str, this.c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rb6.class != obj.getClass()) {
            return false;
        }
        rb6 rb6Var = (rb6) obj;
        if (this.a == rb6Var.a && this.b == rb6Var.b && this.c.equals(rb6Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this.d == 0) {
            this.d = ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c.hashCode();
        }
        return this.d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.c + ", start=" + this.a + ", length=" + this.b + ")";
    }
}
