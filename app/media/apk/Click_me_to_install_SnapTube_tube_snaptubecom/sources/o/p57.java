package o;
/* loaded from: classes5.dex */
public final class p57 {
    public static final a c = new a(null);
    public int a;
    public final int[] b = new int[10];

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final int a(int i) {
        return this.b[i];
    }

    public final int b() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.a & 128) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    public final int d() {
        if ((this.a & 16) != 0) {
            return this.b[4];
        }
        return Integer.MAX_VALUE;
    }

    public final int e(int i) {
        if ((this.a & 32) != 0) {
            return this.b[5];
        }
        return i;
    }

    public final boolean f(int i) {
        if (((1 << i) & this.a) != 0) {
            return true;
        }
        return false;
    }

    public final void g(p57 p57Var) {
        cr3.f(p57Var, "other");
        int i = 0;
        while (i < 10) {
            int i2 = i + 1;
            if (p57Var.f(i)) {
                h(i, p57Var.a(i));
            }
            i = i2;
        }
    }

    public final p57 h(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                this.a = (1 << i) | this.a;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.a);
    }
}
