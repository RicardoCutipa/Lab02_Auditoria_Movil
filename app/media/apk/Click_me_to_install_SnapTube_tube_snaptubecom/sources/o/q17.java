package o;
/* loaded from: classes4.dex */
public final class q17 {
    public final String a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public String g;

    public q17(String str, long j, long j2, long j3, long j4, boolean z, String str2) {
        cr3.f(str, "url");
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = str2;
    }

    public final String a() {
        return this.g;
    }

    public final String b() {
        return this.a;
    }

    public final void c(String str) {
        this.g = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q17)) {
            return false;
        }
        q17 q17Var = (q17) obj;
        if (cr3.a(this.a, q17Var.a) && this.b == q17Var.b && this.c == q17Var.c && this.d == q17Var.d && this.e == q17Var.e && this.f == q17Var.f && cr3.a(this.g, q17Var.g)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((((((this.a.hashCode() * 31) + gq5.a(this.b)) * 31) + gq5.a(this.c)) * 31) + gq5.a(this.d)) * 31) + gq5.a(this.e)) * 31;
        boolean z = this.f;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode2 + i) * 31;
        String str = this.g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return i2 + hashCode;
    }

    public String toString() {
        return "SegmentUrl(url=" + this.a + ", start=" + this.b + ", length=" + this.c + ", startTimeUs=" + this.d + ", durationUs=" + this.e + ", initialization=" + this.f + ", savePath=" + this.g + ')';
    }

    public /* synthetic */ q17(String str, long j, long j2, long j3, long j4, boolean z, String str2, int i, nf1 nf1Var) {
        this(str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? 0L : j3, (i & 16) == 0 ? j4 : 0L, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str2);
    }
}
