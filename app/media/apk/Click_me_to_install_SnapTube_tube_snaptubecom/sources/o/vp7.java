package o;

import java.util.Set;
/* loaded from: classes5.dex */
public abstract class vp7 {
    public static final Set a = h57.i(ae0.F(lb8.b).getDescriptor(), ae0.G(qb8.b).getDescriptor(), ae0.E(xa8.b).getDescriptor(), ae0.H(bc8.b).getDescriptor());

    public static final boolean a(j37 j37Var) {
        cr3.f(j37Var, "<this>");
        if (j37Var.isInline() && a.contains(j37Var)) {
            return true;
        }
        return false;
    }
}
