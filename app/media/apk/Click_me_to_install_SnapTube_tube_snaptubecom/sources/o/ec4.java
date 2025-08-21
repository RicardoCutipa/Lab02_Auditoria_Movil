package o;
/* loaded from: classes5.dex */
public final class ec4 extends cc4 implements du0 {
    public static final a e = new a(null);
    public static final ec4 f = new ec4(1, 0);

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ec4(long j, long j2) {
        super(j, j2, 1L);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ec4) {
            if (!isEmpty() || !((ec4) obj).isEmpty()) {
                ec4 ec4Var = (ec4) obj;
                if (d() != ec4Var.d() || e() != ec4Var.e()) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean g(long j) {
        if (d() <= j && j <= e()) {
            return true;
        }
        return false;
    }

    @Override // o.du0
    /* renamed from: h */
    public Long b() {
        return Long.valueOf(e());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((31 * (d() ^ (d() >>> 32))) + (e() ^ (e() >>> 32)));
    }

    @Override // o.du0
    /* renamed from: i */
    public Long a() {
        return Long.valueOf(d());
    }

    @Override // o.du0
    public boolean isEmpty() {
        if (d() > e()) {
            return true;
        }
        return false;
    }

    public String toString() {
        return d() + ".." + e();
    }
}
