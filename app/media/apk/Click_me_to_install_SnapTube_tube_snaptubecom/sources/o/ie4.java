package o;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class ie4 {
    public final Map a = new LinkedHashMap(100, 0.75f, true);
    public final long b;
    public long c;
    public long d;

    /* loaded from: classes.dex */
    public static final class a {
        public final Object a;
        public final int b;

        public a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }
    }

    public ie4(long j) {
        this.b = j;
        this.c = j;
    }

    public void c() {
        m(0L);
    }

    public final void f() {
        m(this.c);
    }

    public synchronized Object g(Object obj) {
        Object obj2;
        a aVar = (a) this.a.get(obj);
        if (aVar != null) {
            obj2 = aVar.a;
        } else {
            obj2 = null;
        }
        return obj2;
    }

    public synchronized long h() {
        return this.c;
    }

    public int i(Object obj) {
        return 1;
    }

    public synchronized Object k(Object obj, Object obj2) {
        a aVar;
        int i = i(obj2);
        long j = i;
        Object obj3 = null;
        if (j >= this.c) {
            j(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.d += j;
        }
        Map map = this.a;
        if (obj2 == null) {
            aVar = null;
        } else {
            aVar = new a(obj2, i);
        }
        a aVar2 = (a) map.put(obj, aVar);
        if (aVar2 != null) {
            this.d -= aVar2.b;
            if (!aVar2.a.equals(obj2)) {
                j(obj, aVar2.a);
            }
        }
        f();
        if (aVar2 != null) {
            obj3 = aVar2.a;
        }
        return obj3;
    }

    public synchronized Object l(Object obj) {
        a aVar = (a) this.a.remove(obj);
        if (aVar == null) {
            return null;
        }
        this.d -= aVar.b;
        return aVar.a;
    }

    public synchronized void m(long j) {
        while (this.d > j) {
            Iterator it2 = this.a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it2.next();
            a aVar = (a) entry.getValue();
            this.d -= aVar.b;
            Object key = entry.getKey();
            it2.remove();
            j(key, aVar.a);
        }
    }

    public void j(Object obj, Object obj2) {
    }
}
