package g0;
/* compiled from: WorkSpec.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: s  reason: collision with root package name */
    public static final String f1450s = x.h.b("WorkSpec");

    /* renamed from: a  reason: collision with root package name */
    public String f1451a;

    /* renamed from: b  reason: collision with root package name */
    public x.m f1452b;

    /* renamed from: c  reason: collision with root package name */
    public String f1453c;

    /* renamed from: d  reason: collision with root package name */
    public String f1454d;
    public androidx.work.b e;

    /* renamed from: f  reason: collision with root package name */
    public androidx.work.b f1455f;

    /* renamed from: g  reason: collision with root package name */
    public long f1456g;

    /* renamed from: h  reason: collision with root package name */
    public long f1457h;

    /* renamed from: i  reason: collision with root package name */
    public long f1458i;

    /* renamed from: j  reason: collision with root package name */
    public x.b f1459j;

    /* renamed from: k  reason: collision with root package name */
    public int f1460k;

    /* renamed from: l  reason: collision with root package name */
    public int f1461l;

    /* renamed from: m  reason: collision with root package name */
    public long f1462m;

    /* renamed from: n  reason: collision with root package name */
    public long f1463n;

    /* renamed from: o  reason: collision with root package name */
    public long f1464o;

    /* renamed from: p  reason: collision with root package name */
    public long f1465p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f1466q;

    /* renamed from: r  reason: collision with root package name */
    public int f1467r;

    /* compiled from: WorkSpec.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f1468a;

        /* renamed from: b  reason: collision with root package name */
        public x.m f1469b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f1469b != aVar.f1469b) {
                return false;
            }
            return this.f1468a.equals(aVar.f1468a);
        }

        public final int hashCode() {
            return this.f1469b.hashCode() + (this.f1468a.hashCode() * 31);
        }
    }

    public o(String str, String str2) {
        this.f1452b = x.m.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f222b;
        this.e = bVar;
        this.f1455f = bVar;
        this.f1459j = x.b.f4593i;
        this.f1461l = 1;
        this.f1462m = 30000L;
        this.f1465p = -1L;
        this.f1467r = 1;
        this.f1451a = str;
        this.f1453c = str2;
    }

    public final long a() {
        boolean z5;
        long j6;
        long j7;
        long scalb;
        boolean z6 = false;
        if (this.f1452b == x.m.ENQUEUED && this.f1460k > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            if (this.f1461l == 2) {
                z6 = true;
            }
            if (z6) {
                scalb = this.f1462m * this.f1460k;
            } else {
                scalb = Math.scalb((float) this.f1462m, this.f1460k - 1);
            }
            j7 = this.f1463n;
            j6 = Math.min(18000000L, scalb);
        } else {
            long j8 = 0;
            if (c()) {
                long currentTimeMillis = System.currentTimeMillis();
                long j9 = this.f1463n;
                int i6 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
                if (i6 == 0) {
                    j9 = this.f1456g + currentTimeMillis;
                }
                long j10 = this.f1458i;
                long j11 = this.f1457h;
                if (j10 != j11) {
                    z6 = true;
                }
                if (z6) {
                    if (i6 == 0) {
                        j8 = j10 * (-1);
                    }
                    return j9 + j11 + j8;
                }
                if (i6 != 0) {
                    j8 = j11;
                }
                return j9 + j8;
            }
            j6 = this.f1463n;
            if (j6 == 0) {
                j6 = System.currentTimeMillis();
            }
            j7 = this.f1456g;
        }
        return j6 + j7;
    }

    public final boolean b() {
        return !x.b.f4593i.equals(this.f1459j);
    }

    public final boolean c() {
        if (this.f1457h != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f1456g != oVar.f1456g || this.f1457h != oVar.f1457h || this.f1458i != oVar.f1458i || this.f1460k != oVar.f1460k || this.f1462m != oVar.f1462m || this.f1463n != oVar.f1463n || this.f1464o != oVar.f1464o || this.f1465p != oVar.f1465p || this.f1466q != oVar.f1466q || !this.f1451a.equals(oVar.f1451a) || this.f1452b != oVar.f1452b || !this.f1453c.equals(oVar.f1453c)) {
            return false;
        }
        String str = this.f1454d;
        if (str == null ? oVar.f1454d != null : !str.equals(oVar.f1454d)) {
            return false;
        }
        if (this.e.equals(oVar.e) && this.f1455f.equals(oVar.f1455f) && this.f1459j.equals(oVar.f1459j) && this.f1461l == oVar.f1461l && this.f1467r == oVar.f1467r) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f1452b.hashCode();
        int hashCode2 = (this.f1453c.hashCode() + ((hashCode + (this.f1451a.hashCode() * 31)) * 31)) * 31;
        String str = this.f1454d;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.f1455f.hashCode();
        long j6 = this.f1456g;
        long j7 = this.f1457h;
        long j8 = this.f1458i;
        int hashCode5 = this.f1459j.hashCode();
        int b6 = p.i.b(this.f1461l);
        long j9 = this.f1462m;
        long j10 = this.f1463n;
        long j11 = this.f1464o;
        long j12 = this.f1465p;
        return p.i.b(this.f1467r) + ((((((((((((b6 + ((((hashCode5 + ((((((((hashCode4 + ((hashCode3 + ((hashCode2 + i6) * 31)) * 31)) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31)) * 31) + this.f1460k) * 31)) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f1466q ? 1 : 0)) * 31);
    }

    public final String toString() {
        return k3.e.f(c.b.c("{WorkSpec: "), this.f1451a, "}");
    }

    public o(o oVar) {
        this.f1452b = x.m.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f222b;
        this.e = bVar;
        this.f1455f = bVar;
        this.f1459j = x.b.f4593i;
        this.f1461l = 1;
        this.f1462m = 30000L;
        this.f1465p = -1L;
        this.f1467r = 1;
        this.f1451a = oVar.f1451a;
        this.f1453c = oVar.f1453c;
        this.f1452b = oVar.f1452b;
        this.f1454d = oVar.f1454d;
        this.e = new androidx.work.b(oVar.e);
        this.f1455f = new androidx.work.b(oVar.f1455f);
        this.f1456g = oVar.f1456g;
        this.f1457h = oVar.f1457h;
        this.f1458i = oVar.f1458i;
        this.f1459j = new x.b(oVar.f1459j);
        this.f1460k = oVar.f1460k;
        this.f1461l = oVar.f1461l;
        this.f1462m = oVar.f1462m;
        this.f1463n = oVar.f1463n;
        this.f1464o = oVar.f1464o;
        this.f1465p = oVar.f1465p;
        this.f1466q = oVar.f1466q;
        this.f1467r = oVar.f1467r;
    }
}
