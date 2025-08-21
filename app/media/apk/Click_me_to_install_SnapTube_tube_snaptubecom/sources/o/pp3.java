package o;
/* loaded from: classes5.dex */
public final class pp3 extends np3 implements du0 {
    public static final a e = new a(null);
    public static final pp3 f = new pp3(1, 0);

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final pp3 a() {
            return pp3.f;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public pp3(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // o.np3
    public boolean equals(Object obj) {
        if (obj instanceof pp3) {
            if (!isEmpty() || !((pp3) obj).isEmpty()) {
                pp3 pp3Var = (pp3) obj;
                if (d() != pp3Var.d() || e() != pp3Var.e()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // o.np3
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (d() * 31) + e();
    }

    public boolean i(int i) {
        if (d() <= i && i <= e()) {
            return true;
        }
        return false;
    }

    @Override // o.np3, o.du0
    public boolean isEmpty() {
        if (d() > e()) {
            return true;
        }
        return false;
    }

    @Override // o.du0
    /* renamed from: j */
    public Integer b() {
        return Integer.valueOf(e());
    }

    @Override // o.du0
    /* renamed from: k */
    public Integer a() {
        return Integer.valueOf(d());
    }

    @Override // o.np3
    public String toString() {
        return d() + ".." + e();
    }
}
