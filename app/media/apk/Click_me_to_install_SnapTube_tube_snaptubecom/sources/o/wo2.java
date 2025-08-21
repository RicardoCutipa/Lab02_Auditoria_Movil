package o;
/* loaded from: classes.dex */
public interface wo2 extends wn1 {

    /* loaded from: classes.dex */
    public static final class a {
        public static final C0571a b = new C0571a(null);
        public static final a c = new a("VERTICAL");
        public static final a d = new a("HORIZONTAL");
        public final String a;

        /* renamed from: o.wo2$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0571a {
            public C0571a() {
            }

            public /* synthetic */ C0571a(nf1 nf1Var) {
                this();
            }
        }

        public a(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static final a b = new a(null);
        public static final b c = new b("FLAT");
        public static final b d = new b("HALF_OPENED");
        public final String a;

        /* loaded from: classes.dex */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        public b(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    boolean b();

    a c();
}
