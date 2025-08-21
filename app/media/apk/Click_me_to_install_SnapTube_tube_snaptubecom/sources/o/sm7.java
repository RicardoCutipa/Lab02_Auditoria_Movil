package o;
/* loaded from: classes5.dex */
public final class sm7 extends zh {
    public static final a j = new a(null);
    public final Class h;
    public final Class i;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ qh7 b(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final qh7 a(String str) {
            cr3.f(str, "packageName");
            try {
                Class<?> cls = Class.forName(cr3.o(str, ".OpenSSLSocketImpl"));
                Class<?> cls2 = Class.forName(cr3.o(str, ".OpenSSLSocketFactoryImpl"));
                Class<?> cls3 = Class.forName(cr3.o(str, ".SSLParametersImpl"));
                cr3.e(cls3, "paramsClass");
                return new sm7(cls, cls2, cls3);
            } catch (Exception e) {
                cr5.a.g().k("unable to load android socket classes", 5, e);
                return null;
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm7(Class cls, Class cls2, Class cls3) {
        super(cls);
        cr3.f(cls, "sslSocketClass");
        cr3.f(cls2, "sslSocketFactoryClass");
        cr3.f(cls3, "paramClass");
        this.h = cls2;
        this.i = cls3;
    }
}
