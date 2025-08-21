package o;
/* loaded from: classes4.dex */
public final class sf4 implements Comparable, r {
    public long a;
    public final String b;

    public sf4(long j, String str) {
        this.a = j;
        this.b = str;
    }

    @Override // o.r
    public long a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(sf4 sf4Var) {
        cr3.f(sf4Var, "other");
        long j = this.a;
        long j2 = sf4Var.a;
        if (j - j2 > 0) {
            return 1;
        }
        if (j - j2 < 0) {
            return -1;
        }
        return 0;
    }

    public final String c() {
        String str = this.b;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final long d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf4)) {
            return false;
        }
        sf4 sf4Var = (sf4) obj;
        if (this.a == sf4Var.a && cr3.a(this.b, sf4Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int a = gq5.a(this.a) * 31;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return a + hashCode;
    }

    public String toString() {
        long j = this.a;
        String str = this.b;
        return "LyricsLineInfo(startTime=" + j + ", lineText=" + str + ")";
    }
}
