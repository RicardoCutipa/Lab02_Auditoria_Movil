package o;
/* loaded from: classes2.dex */
public final class hq5 {
    public static final a d = new a(null);
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 10;
    public final String a;
    public long b;
    public int c;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return hq5.e;
        }

        public final int b() {
            return hq5.f;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public hq5(String str, long j, int i) {
        cr3.f(str, "type");
        this.a = str;
        this.b = j;
        this.c = i;
    }

    public final long c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public final void e(long j) {
        this.b = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hq5)) {
            return false;
        }
        hq5 hq5Var = (hq5) obj;
        if (cr3.a(this.a, hq5Var.a) && this.b == hq5Var.b && this.c == hq5Var.c) {
            return true;
        }
        return false;
    }

    public final void f(int i) {
        this.c = i;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + gq5.a(this.b)) * 31) + this.c;
    }

    public String toString() {
        String str = this.a;
        long j = this.b;
        int i = this.c;
        return "PhotoScanStateInfo(type=" + str + ", startTime=" + j + ", state=" + i + ")";
    }
}
