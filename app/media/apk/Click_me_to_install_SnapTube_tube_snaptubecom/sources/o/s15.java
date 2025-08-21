package o;

import androidx.lifecycle.n;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class s15 extends gt8 implements c25 {
    public static final b b = new b(null);
    public static final n.b c = new a();
    public final Map a = new LinkedHashMap();

    /* loaded from: classes.dex */
    public static final class a implements n.b {
        @Override // androidx.lifecycle.n.b
        public /* synthetic */ gt8 create(Class cls, x71 x71Var) {
            return jt8.b(this, cls, x71Var);
        }

        @Override // androidx.lifecycle.n.b
        public gt8 create(Class cls) {
            cr3.f(cls, "modelClass");
            return new s15();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public b() {
        }

        public final s15 a(mt8 mt8Var) {
            cr3.f(mt8Var, "viewModelStore");
            gt8 a = new androidx.lifecycle.n(mt8Var, s15.c).a(s15.class);
            cr3.e(a, "get(VM::class.java)");
            return (s15) a;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.c25
    public mt8 c(String str) {
        cr3.f(str, "backStackEntryId");
        mt8 mt8Var = (mt8) this.a.get(str);
        if (mt8Var == null) {
            mt8 mt8Var2 = new mt8();
            this.a.put(str, mt8Var2);
            return mt8Var2;
        }
        return mt8Var;
    }

    @Override // o.gt8
    public void onCleared() {
        for (mt8 mt8Var : this.a.values()) {
            mt8Var.a();
        }
        this.a.clear();
    }

    public final void t(String str) {
        cr3.f(str, "backStackEntryId");
        mt8 mt8Var = (mt8) this.a.remove(str);
        if (mt8Var != null) {
            mt8Var.a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator it2 = this.a.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String sb2 = sb.toString();
        cr3.e(sb2, "sb.toString()");
        return sb2;
    }
}
