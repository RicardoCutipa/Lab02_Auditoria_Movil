package o;
/* loaded from: classes5.dex */
public final class xa8 implements Comparable {
    public static final a b = new a(null);
    public final byte a;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ xa8(byte b2) {
        this.a = b2;
    }

    public static final /* synthetic */ xa8 a(byte b2) {
        return new xa8(b2);
    }

    public static boolean c(byte b2, Object obj) {
        if (!(obj instanceof xa8) || b2 != ((xa8) obj).g()) {
            return false;
        }
        return true;
    }

    public static String f(byte b2) {
        return String.valueOf(b2 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return cr3.h(g() & 255, ((xa8) obj).g() & 255);
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ byte g() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    public String toString() {
        return f(this.a);
    }

    public static byte b(byte b2) {
        return b2;
    }

    public static int d(byte b2) {
        return b2;
    }
}
