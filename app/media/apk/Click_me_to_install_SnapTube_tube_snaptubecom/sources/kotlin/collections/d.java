package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import o.ci4;
import o.cr3;
import o.di4;
/* loaded from: classes5.dex */
public class d extends di4 {
    public static Map g() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        cr3.d(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static Object h(Map map, Object obj) {
        cr3.f(map, "<this>");
        return ci4.a(map, obj);
    }

    public static HashMap i(Pair... pairArr) {
        cr3.f(pairArr, "pairs");
        HashMap hashMap = new HashMap(di4.d(pairArr.length));
        n(hashMap, pairArr);
        return hashMap;
    }

    public static Map j(Pair... pairArr) {
        cr3.f(pairArr, "pairs");
        if (pairArr.length > 0) {
            return s(pairArr, new LinkedHashMap(di4.d(pairArr.length)));
        }
        return g();
    }

    public static Map k(Pair... pairArr) {
        cr3.f(pairArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(di4.d(pairArr.length));
        n(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final Map l(Map map) {
        cr3.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            if (size == 1) {
                return di4.f(map);
            }
            return map;
        }
        return g();
    }

    public static final void m(Map map, Iterable iterable) {
        cr3.f(map, "<this>");
        cr3.f(iterable, "pairs");
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            map.put(pair.component1(), pair.component2());
        }
    }

    public static final void n(Map map, Pair[] pairArr) {
        cr3.f(map, "<this>");
        cr3.f(pairArr, "pairs");
        for (Pair pair : pairArr) {
            map.put(pair.component1(), pair.component2());
        }
    }

    public static Map o(Iterable iterable) {
        Object next;
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return p(iterable, new LinkedHashMap(di4.d(collection.size())));
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = iterable.iterator().next();
                }
                return di4.e((Pair) next);
            }
            return g();
        }
        return l(p(iterable, new LinkedHashMap()));
    }

    public static final Map p(Iterable iterable, Map map) {
        cr3.f(iterable, "<this>");
        cr3.f(map, "destination");
        m(map, iterable);
        return map;
    }

    public static Map q(Map map) {
        cr3.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            if (size != 1) {
                return t(map);
            }
            return di4.f(map);
        }
        return g();
    }

    public static Map r(Pair[] pairArr) {
        cr3.f(pairArr, "<this>");
        int length = pairArr.length;
        if (length != 0) {
            if (length != 1) {
                return s(pairArr, new LinkedHashMap(di4.d(pairArr.length)));
            }
            return di4.e(pairArr[0]);
        }
        return g();
    }

    public static final Map s(Pair[] pairArr, Map map) {
        cr3.f(pairArr, "<this>");
        cr3.f(map, "destination");
        n(map, pairArr);
        return map;
    }

    public static Map t(Map map) {
        cr3.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
