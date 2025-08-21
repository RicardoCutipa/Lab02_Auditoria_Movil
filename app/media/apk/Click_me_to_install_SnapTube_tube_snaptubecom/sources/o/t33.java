package o;
/* loaded from: classes4.dex */
public final class t33 {
    public final String a;
    public final String b;
    public final long c;

    public t33(String str, String str2, long j) {
        cr3.f(str, "url");
        cr3.f(str2, "title");
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final long a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t33)) {
            return false;
        }
        t33 t33Var = (t33) obj;
        if (cr3.a(this.a, t33Var.a) && cr3.a(this.b, t33Var.b) && this.c == t33Var.c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + gq5.a(this.c);
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        long j = this.c;
        return "HistoryEntry(url=" + str + ", title=" + str2 + ", lastTimeVisited=" + j + ")";
    }

    public /* synthetic */ t33(String str, String str2, long j, int i, nf1 nf1Var) {
        this(str, str2, (i & 4) != 0 ? System.currentTimeMillis() : j);
    }
}
