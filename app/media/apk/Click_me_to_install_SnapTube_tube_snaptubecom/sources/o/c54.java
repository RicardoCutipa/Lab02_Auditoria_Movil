package o;
/* loaded from: classes.dex */
public abstract class c54 {
    public final boolean a;

    /* loaded from: classes.dex */
    public static final class a extends c54 {
        public final Throwable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(false, null);
            cr3.f(th, "error");
            this.b = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (a() == aVar.a() && cr3.a(this.b, aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return b54.a(a()) + this.b.hashCode();
        }

        public String toString() {
            return "Error(endOfPaginationReached=" + a() + ", error=" + this.b + ')';
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends c54 {
        public static final b b = new b();

        public b() {
            super(false, null);
        }

        public boolean equals(Object obj) {
            if ((obj instanceof b) && a() == ((b) obj).a()) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return b54.a(a());
        }

        public String toString() {
            return "Loading(endOfPaginationReached=" + a() + ')';
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends c54 {
        public static final a b = new a(null);
        public static final c c = new c(true);
        public static final c d = new c(false);

        /* loaded from: classes.dex */
        public static final class a {
            public a() {
            }

            public final c a() {
                return c.c;
            }

            public final c b() {
                return c.d;
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        public c(boolean z) {
            super(z, null);
        }

        public boolean equals(Object obj) {
            if ((obj instanceof c) && a() == ((c) obj).a()) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return b54.a(a());
        }

        public String toString() {
            return "NotLoading(endOfPaginationReached=" + a() + ')';
        }
    }

    public /* synthetic */ c54(boolean z, nf1 nf1Var) {
        this(z);
    }

    public final boolean a() {
        return this.a;
    }

    public c54(boolean z) {
        this.a = z;
    }
}
