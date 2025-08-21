package o;
/* loaded from: classes3.dex */
public abstract class uc {
    public static final a c = new a(null);
    public final String a;
    public final String b;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(uc ucVar) {
            cr3.f(ucVar, "<this>");
            return cr3.a(ucVar, c.d);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends uc {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(str, str2);
            cr3.f(str, "msg");
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends uc {
        public static final c d = new c();

        public c() {
            super("Valid Success", "");
        }
    }

    public uc(String str, String str2) {
        cr3.f(str, "msg");
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }
}
