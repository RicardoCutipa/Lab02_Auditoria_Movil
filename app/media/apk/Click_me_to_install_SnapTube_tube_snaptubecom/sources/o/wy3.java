package o;
/* loaded from: classes5.dex */
public final class wy3 implements Comparable {
    public static final a e = new a(null);
    public static final wy3 f = xy3.a();
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public wy3(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = b(i, i2, i3);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(wy3 wy3Var) {
        cr3.f(wy3Var, "other");
        return this.d - wy3Var.d;
    }

    public final int b(int i, int i2, int i3) {
        if (new pp3(0, 255).i(i) && new pp3(0, 255).i(i2) && new pp3(0, 255).i(i3)) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    public boolean equals(Object obj) {
        wy3 wy3Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof wy3) {
            wy3Var = (wy3) obj;
        } else {
            wy3Var = null;
        }
        if (wy3Var != null && this.d == wy3Var.d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.b);
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }
}
