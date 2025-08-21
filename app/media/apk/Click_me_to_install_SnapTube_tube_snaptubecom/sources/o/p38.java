package o;

import android.util.SparseArray;
/* loaded from: classes2.dex */
public final class p38 {
    public final SparseArray a = new SparseArray();

    public o38 a(int i) {
        o38 o38Var = (o38) this.a.get(i);
        if (o38Var == null) {
            o38 o38Var2 = new o38(Long.MAX_VALUE);
            this.a.put(i, o38Var2);
            return o38Var2;
        }
        return o38Var;
    }

    public void b() {
        this.a.clear();
    }
}
