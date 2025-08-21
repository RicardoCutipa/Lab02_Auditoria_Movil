package o;

import java.util.Map;
/* loaded from: classes5.dex */
public final class uk1 {
    public final Map a = r71.a(1);

    /* loaded from: classes5.dex */
    public static final class a {
    }

    public final Object a(j37 j37Var, a aVar) {
        Object obj;
        cr3.f(j37Var, "descriptor");
        cr3.f(aVar, "key");
        Map map = (Map) this.a.get(j37Var);
        if (map != null) {
            obj = map.get(aVar);
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final Object b(j37 j37Var, a aVar, tu2 tu2Var) {
        cr3.f(j37Var, "descriptor");
        cr3.f(aVar, "key");
        cr3.f(tu2Var, "defaultValue");
        Object a2 = a(j37Var, aVar);
        if (a2 != null) {
            return a2;
        }
        Object invoke = tu2Var.invoke();
        c(j37Var, aVar, invoke);
        return invoke;
    }

    public final void c(j37 j37Var, a aVar, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(aVar, "key");
        cr3.f(obj, "value");
        Map map = this.a;
        Object obj2 = map.get(j37Var);
        if (obj2 == null) {
            obj2 = r71.a(1);
            map.put(j37Var, obj2);
        }
        ((Map) obj2).put(aVar, obj);
    }
}
