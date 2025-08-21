package o;
/* loaded from: classes5.dex */
public final class bc8 implements Comparable {
    public static final a b = new a(null);
    public final short a;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ bc8(short s) {
        this.a = s;
    }

    public static final /* synthetic */ bc8 a(short s) {
        return new bc8(s);
    }

    public static boolean c(short s, Object obj) {
        if (!(obj instanceof bc8) || s != ((bc8) obj).g()) {
            return false;
        }
        return true;
    }

    public static String f(short s) {
        return String.valueOf(s & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return cr3.h(g() & 65535, ((bc8) obj).g() & 65535);
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final /* synthetic */ short g() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    public String toString() {
        return f(this.a);
    }

    public static short b(short s) {
        return s;
    }

    public static int d(short s) {
        return s;
    }
}
