package o;
/* loaded from: classes5.dex */
public final class cl0 extends al0 implements du0 {
    public static final a e = new a(null);
    public static final cl0 f = new cl0(1, 0);

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public cl0(char c, char c2) {
        super(c, c2, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof cl0) {
            if (!isEmpty() || !((cl0) obj).isEmpty()) {
                cl0 cl0Var = (cl0) obj;
                if (d() != cl0Var.d() || e() != cl0Var.e()) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean g(char c) {
        if (cr3.h(d(), c) <= 0 && cr3.h(c, e()) <= 0) {
            return true;
        }
        return false;
    }

    @Override // o.du0
    /* renamed from: h */
    public Character b() {
        return Character.valueOf(e());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (d() * 31) + e();
    }

    @Override // o.du0
    /* renamed from: i */
    public Character a() {
        return Character.valueOf(d());
    }

    @Override // o.du0
    public boolean isEmpty() {
        if (cr3.h(d(), e()) > 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        return d() + ".." + e();
    }
}
