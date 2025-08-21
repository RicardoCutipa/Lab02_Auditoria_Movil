package o;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class co5 {
    public boolean a = false;
    public final Set b = new pt();
    public final Map c = new HashMap();
    public final Comparator d = new a();

    /* loaded from: classes.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(ql5 ql5Var, ql5 ql5Var2) {
            float floatValue = ((Float) ql5Var.b).floatValue();
            float floatValue2 = ((Float) ql5Var2.b).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            if (floatValue > floatValue2) {
                return -1;
            }
            return 0;
        }
    }

    public void a(String str, float f) {
        if (!this.a) {
            return;
        }
        jk4 jk4Var = (jk4) this.c.get(str);
        if (jk4Var == null) {
            jk4Var = new jk4();
            this.c.put(str, jk4Var);
        }
        jk4Var.a(f);
        if (str.equals("__container")) {
            Iterator it2 = this.b.iterator();
            if (it2.hasNext()) {
                j58.a(it2.next());
                throw null;
            }
        }
    }

    public void b(boolean z) {
        this.a = z;
    }
}
