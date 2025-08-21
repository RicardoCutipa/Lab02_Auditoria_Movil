package o;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class y05 extends na implements zc3 {
    public Map b = new HashMap();
    public final Context c;

    public y05(Context context) {
        this.c = context.getApplicationContext();
    }

    public abstract void G(String str, Object obj);

    @Override // o.i83
    public void b(List list) {
        this.b.clear();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                b8 b8Var = (b8) it2.next();
                this.b.put(b8Var.a, b8Var);
            }
        }
    }

    @Override // o.zc3
    public final void e(String str, Object obj) {
        G(str, obj);
    }
}
