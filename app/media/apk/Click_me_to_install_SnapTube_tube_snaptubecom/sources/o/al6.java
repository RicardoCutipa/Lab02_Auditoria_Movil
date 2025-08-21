package o;
/* loaded from: classes2.dex */
public abstract class al6 {
    public static Object a(int i, Object obj, fv2 fv2Var, fl6 fl6Var) {
        Object apply;
        if (i < 1) {
            return fv2Var.apply(obj);
        }
        do {
            apply = fv2Var.apply(obj);
            obj = fl6Var.a(obj, apply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return apply;
    }
}
