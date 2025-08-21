package o;

import java.util.Arrays;
import java.util.Iterator;
/* loaded from: classes5.dex */
public abstract class mx5 {
    public static final int a(j37 j37Var, j37[] j37VarArr) {
        int i;
        cr3.f(j37Var, "<this>");
        cr3.f(j37VarArr, "typeParams");
        int hashCode = (j37Var.i().hashCode() * 31) + Arrays.hashCode(j37VarArr);
        Iterable<j37> a = l37.a(j37Var);
        Iterator it2 = a.iterator();
        int i2 = 1;
        int i3 = 1;
        while (true) {
            int i4 = 0;
            if (!it2.hasNext()) {
                break;
            }
            int i5 = i3 * 31;
            String i6 = ((j37) it2.next()).i();
            if (i6 != null) {
                i4 = i6.hashCode();
            }
            i3 = i5 + i4;
        }
        for (j37 j37Var2 : a) {
            int i7 = i2 * 31;
            o37 d = j37Var2.d();
            if (d != null) {
                i = d.hashCode();
            } else {
                i = 0;
            }
            i2 = i7 + i;
        }
        return (((hashCode * 31) + i3) * 31) + i2;
    }
}
