package o;

import java.util.ArrayList;
import kotlinx.serialization.MissingFieldException;
/* loaded from: classes5.dex */
public abstract class ix5 {
    public static final void a(int i, int i2, j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(j37Var.f(i4));
            }
            i3 >>>= 1;
        }
        throw new MissingFieldException(arrayList, j37Var.i());
    }
}
