package o;
/* loaded from: classes4.dex */
public final class ud1 {
    public static final a d = new a(null);
    public int a;
    public int b;
    public boolean c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ud1 a() {
            return new ud1(0, 1, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ud1() {
        this(0, 1, null);
    }

    public final int a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final void d(boolean z) {
        this.c = z;
    }

    public final void e(int i) {
        this.b = i;
    }

    public String toString() {
        int i = this.a;
        int i2 = this.b;
        boolean z = this.c;
        return "DbPagerInfo(count=" + i + ", position=" + i2 + ", hasNextPage=" + z + ")";
    }

    public ud1(int i) {
        this.a = i;
        this.c = true;
    }

    public /* synthetic */ ud1(int i, int i2, nf1 nf1Var) {
        this((i2 & 1) != 0 ? 20 : i);
    }
}
