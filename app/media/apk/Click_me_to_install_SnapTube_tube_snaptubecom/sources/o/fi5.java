package o;
/* loaded from: classes.dex */
public interface fi5 {
    public static final b.c a = new b.c();
    public static final b.C0519b b = new b.C0519b();

    /* loaded from: classes.dex */
    public static abstract class b {

        /* loaded from: classes.dex */
        public static final class a extends b {
            public final Throwable a;

            public a(Throwable th) {
                this.a = th;
            }

            public Throwable a() {
                return this.a;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.a.getMessage());
            }
        }

        /* renamed from: o.fi5$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0519b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            public C0519b() {
            }
        }

        /* loaded from: classes.dex */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            public c() {
            }
        }
    }
}
