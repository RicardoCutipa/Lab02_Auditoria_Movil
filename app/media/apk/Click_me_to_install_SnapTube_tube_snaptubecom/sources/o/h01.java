package o;

import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes5.dex */
public final class h01 implements a47 {
    public final vu2 a;
    public final ConcurrentHashMap b;

    public h01(vu2 vu2Var) {
        cr3.f(vu2Var, "compute");
        this.a = vu2Var;
        this.b = new ConcurrentHashMap();
    }

    @Override // o.a47
    public ux3 a(ex3 ex3Var) {
        Object putIfAbsent;
        cr3.f(ex3Var, "key");
        ConcurrentHashMap concurrentHashMap = this.b;
        Class a = bx3.a(ex3Var);
        Object obj = concurrentHashMap.get(a);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a, (obj = new jf0((ux3) this.a.invoke(ex3Var))))) != null) {
            obj = putIfAbsent;
        }
        return ((jf0) obj).a;
    }
}
