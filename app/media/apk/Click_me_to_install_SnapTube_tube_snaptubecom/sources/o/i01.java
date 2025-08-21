package o;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
/* loaded from: classes5.dex */
public final class i01 implements yl5 {
    public final jv2 a;
    public final ConcurrentHashMap b;

    public i01(jv2 jv2Var) {
        cr3.f(jv2Var, "compute");
        this.a = jv2Var;
        this.b = new ConcurrentHashMap();
    }

    @Override // o.yl5
    public Object a(ex3 ex3Var, List list) {
        ConcurrentHashMap concurrentHashMap;
        Object m508constructorimpl;
        Object putIfAbsent;
        cr3.f(ex3Var, "key");
        cr3.f(list, "types");
        ConcurrentHashMap concurrentHashMap2 = this.b;
        Class a = bx3.a(ex3Var);
        Object obj = concurrentHashMap2.get(a);
        if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new xl5()))) != null) {
            obj = putIfAbsent;
        }
        concurrentHashMap = ((xl5) obj).a;
        Object obj2 = concurrentHashMap.get(list);
        if (obj2 == null) {
            try {
                Result.a aVar = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl((ux3) this.a.invoke(ex3Var, list));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
            }
            Result m507boximpl = Result.m507boximpl(m508constructorimpl);
            Object putIfAbsent2 = concurrentHashMap.putIfAbsent(list, m507boximpl);
            if (putIfAbsent2 == null) {
                obj2 = m507boximpl;
            } else {
                obj2 = putIfAbsent2;
            }
        }
        cr3.e(obj2, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((Result) obj2).m516unboximpl();
    }
}
