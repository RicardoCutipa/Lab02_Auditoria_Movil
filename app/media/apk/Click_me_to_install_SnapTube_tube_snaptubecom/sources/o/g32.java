package o;
/* loaded from: classes5.dex */
public interface g32 {
    void A();

    void C(int i);

    sz0 E(j37 j37Var, int i);

    void G(String str);

    e47 a();

    sz0 b(j37 j37Var);

    void g(double d);

    void h(byte b);

    void m(j37 j37Var, int i);

    void n(t37 t37Var, Object obj);

    void q(long j);

    void s();

    g32 t(j37 j37Var);

    void u(short s);

    void w(boolean z);

    void x(float f);

    void y(char c);

    /* loaded from: classes5.dex */
    public static final class a {
        public static sz0 a(g32 g32Var, j37 j37Var, int i) {
            cr3.f(j37Var, "descriptor");
            return g32Var.b(j37Var);
        }

        public static void c(g32 g32Var, t37 t37Var, Object obj) {
            cr3.f(t37Var, "serializer");
            if (t37Var.getDescriptor().b()) {
                g32Var.n(t37Var, obj);
            } else if (obj == null) {
                g32Var.s();
            } else {
                g32Var.A();
                g32Var.n(t37Var, obj);
            }
        }

        public static void d(g32 g32Var, t37 t37Var, Object obj) {
            cr3.f(t37Var, "serializer");
            t37Var.serialize(g32Var, obj);
        }

        public static void b(g32 g32Var) {
        }
    }
}
