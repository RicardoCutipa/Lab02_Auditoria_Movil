package o;
/* loaded from: classes5.dex */
public interface qz0 {

    /* loaded from: classes5.dex */
    public static final class a {
        public static int a(qz0 qz0Var, j37 j37Var) {
            cr3.f(j37Var, "descriptor");
            return -1;
        }

        public static boolean b(qz0 qz0Var) {
            return false;
        }

        public static /* synthetic */ Object c(qz0 qz0Var, j37 j37Var, int i, vk1 vk1Var, Object obj, int i2, Object obj2) {
            if (obj2 == null) {
                if ((i2 & 8) != 0) {
                    obj = null;
                }
                return qz0Var.u(j37Var, i, vk1Var, obj);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
        }
    }

    double A(j37 j37Var, int i);

    float E(j37 j37Var, int i);

    int F(j37 j37Var, int i);

    long H(j37 j37Var, int i);

    e47 a();

    void c(j37 j37Var);

    le1 g(j37 j37Var, int i);

    byte j(j37 j37Var, int i);

    int k(j37 j37Var);

    Object m(j37 j37Var, int i, vk1 vk1Var, Object obj);

    boolean n();

    short o(j37 j37Var, int i);

    String p(j37 j37Var, int i);

    int q(j37 j37Var);

    char r(j37 j37Var, int i);

    Object u(j37 j37Var, int i, vk1 vk1Var, Object obj);

    boolean v(j37 j37Var, int i);
}
