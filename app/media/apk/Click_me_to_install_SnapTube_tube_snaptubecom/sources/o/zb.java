package o;
/* loaded from: classes3.dex */
public final class zb {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public String e;
    public long f;

    public zb(String str, String str2, long j, String str3, String str4, long j2) {
        cr3.f(str, "resourceId");
        cr3.f(str2, "parentId");
        cr3.f(str3, "mimeType");
        cr3.f(str4, "resourceSha1");
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = j2;
    }

    public final long a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final long e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb)) {
            return false;
        }
        zb zbVar = (zb) obj;
        if (cr3.a(this.a, zbVar.a) && cr3.a(this.b, zbVar.b) && this.c == zbVar.c && cr3.a(this.d, zbVar.d) && cr3.a(this.e, zbVar.e) && this.f == zbVar.f) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.e;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + gq5.a(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + gq5.a(this.f);
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        long j = this.c;
        String str3 = this.d;
        String str4 = this.e;
        long j2 = this.f;
        return "AdResourceEntity(resourceId=" + str + ", parentId=" + str2 + ", expiredTime=" + j + ", mimeType=" + str3 + ", resourceSha1=" + str4 + ", resourceLength=" + j2 + ")";
    }

    public /* synthetic */ zb(String str, String str2, long j, String str3, String str4, long j2, int i, nf1 nf1Var) {
        this(str, str2, j, str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? 0L : j2);
    }
}
