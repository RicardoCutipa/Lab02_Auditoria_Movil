package o;
/* loaded from: classes2.dex */
public final class q68 {
    public xh1 a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public long[] k;
    public boolean[] l;
    public boolean m;
    public boolean[] n;

    /* renamed from: o  reason: collision with root package name */
    public p68 f638o;
    public int p;
    public em5 q;
    public boolean r;
    public long s;

    public void a(mb2 mb2Var) {
        mb2Var.readFully(this.q.a, 0, this.p);
        this.q.M(0);
        this.r = false;
    }

    public void b(em5 em5Var) {
        em5Var.h(this.q.a, 0, this.p);
        this.q.M(0);
        this.r = false;
    }

    public long c(int i) {
        return this.k[i] + this.j[i];
    }

    public void d(int i) {
        em5 em5Var = this.q;
        if (em5Var == null || em5Var.d() < i) {
            this.q = new em5(i);
        }
        this.p = i;
        this.m = true;
        this.r = true;
    }

    public void e(int i, int i2) {
        this.e = i;
        this.f = i2;
        int[] iArr = this.h;
        if (iArr == null || iArr.length < i) {
            this.g = new long[i];
            this.h = new int[i];
        }
        int[] iArr2 = this.i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.i = new int[i3];
            this.j = new int[i3];
            this.k = new long[i3];
            this.l = new boolean[i3];
            this.n = new boolean[i3];
        }
    }

    public void f() {
        this.e = 0;
        this.s = 0L;
        this.m = false;
        this.r = false;
        this.f638o = null;
    }

    public boolean g(int i) {
        if (this.m && this.n[i]) {
            return true;
        }
        return false;
    }
}
