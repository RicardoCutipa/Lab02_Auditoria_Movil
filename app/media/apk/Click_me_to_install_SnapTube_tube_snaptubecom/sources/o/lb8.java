package o;
/* loaded from: classes5.dex */
public final class lb8 implements Comparable {
    public static final a b = new a(null);
    public final int a;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ lb8(int i) {
        this.a = i;
    }

    public static final /* synthetic */ lb8 a(int i) {
        return new lb8(i);
    }

    public static boolean c(int i, Object obj) {
        if (!(obj instanceof lb8) || i != ((lb8) obj).g()) {
            return false;
        }
        return true;
    }

    public static String f(int i) {
        return String.valueOf(i & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return yd8.a(g(), ((lb8) obj).g());
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ int g() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    public String toString() {
        return f(this.a);
    }

    public static int b(int i) {
        return i;
    }

    public static int d(int i) {
        return i;
    }
}
