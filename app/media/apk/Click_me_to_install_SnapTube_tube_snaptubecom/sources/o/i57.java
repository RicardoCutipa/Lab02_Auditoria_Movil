package o;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes5.dex */
public class i57 extends h57 {
    public static Set j(Set set, Iterable iterable) {
        cr3.f(set, "<this>");
        cr3.f(iterable, "elements");
        Collection<?> z = av0.z(iterable);
        if (z.isEmpty()) {
            return CollectionsKt___CollectionsKt.O0(set);
        }
        if (z instanceof Set) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj : set) {
                if (!z.contains(obj)) {
                    linkedHashSet.add(obj);
                }
            }
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(set);
        linkedHashSet2.removeAll(z);
        return linkedHashSet2;
    }

    public static Set k(Set set, Object obj) {
        cr3.f(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(di4.d(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && cr3.a(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set l(Set set, Iterable iterable) {
        int size;
        cr3.f(set, "<this>");
        cr3.f(iterable, "elements");
        Integer u = wu0.u(iterable);
        if (u != null) {
            size = set.size() + u.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(di4.d(size));
        linkedHashSet.addAll(set);
        av0.x(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
