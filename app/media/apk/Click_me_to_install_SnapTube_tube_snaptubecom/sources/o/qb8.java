package o;
/* loaded from: classes5.dex */
public final class qb8 implements Comparable {
    public static final a b = new a(null);
    public final long a;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ qb8(long j) {
        this.a = j;
    }

    public static final /* synthetic */ qb8 a(long j) {
        return new qb8(j);
    }

    public static boolean c(long j, Object obj) {
        if (!(obj instanceof qb8) || j != ((qb8) obj).g()) {
            return false;
        }
        return true;
    }

    public static int d(long j) {
        return gq5.a(j);
    }

    public static String f(long j) {
        return yd8.c(j);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return yd8.b(g(), ((qb8) obj).g());
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ long g() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    public String toString() {
        return f(this.a);
    }

    public static long b(long j) {
        return j;
    }
}
