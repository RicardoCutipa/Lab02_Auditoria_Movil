package o;
/* loaded from: classes4.dex */
public abstract class wx {
    public static volatile xb0 a;

    public static boolean a(xb0 xb0Var) {
        if (xb0Var != null) {
            xb0 xb0Var2 = a;
            try {
                if (xb0Var2 == null) {
                    return xb0Var.a();
                }
                return xb0Var2.a();
            } catch (Exception e) {
                throw a62.a(e);
            }
        }
        throw new NullPointerException("defaultChecker == null");
    }
}
