package o;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
/* loaded from: classes5.dex */
public final class kp0 implements yl5 {
    public final jv2 a;
    public final a b;

    /* loaded from: classes5.dex */
    public static final class a extends ClassValue {
        /* renamed from: a */
        public xl5 computeValue(Class cls) {
            cr3.f(cls, "type");
            return new xl5();
        }
    }

    public kp0(jv2 jv2Var) {
        cr3.f(jv2Var, "compute");
        this.a = jv2Var;
        this.b = b();
    }

    @Override // o.yl5
    public Object a(ex3 ex3Var, List list) {
        Object obj;
        ConcurrentHashMap concurrentHashMap;
        Object m508constructorimpl;
        cr3.f(ex3Var, "key");
        cr3.f(list, "types");
        obj = this.b.get(bx3.a(ex3Var));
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
            Object putIfAbsent = concurrentHashMap.putIfAbsent(list, m507boximpl);
            if (putIfAbsent == null) {
                obj2 = m507boximpl;
            } else {
                obj2 = putIfAbsent;
            }
        }
        cr3.e(obj2, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((Result) obj2).m516unboximpl();
    }

    public final a b() {
        return new a();
    }
}
