package o;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes5.dex */
public class av0 extends zu0 {
    public static final boolean A(Iterable iterable, vu2 vu2Var, boolean z) {
        Iterator it2 = iterable.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            if (((Boolean) vu2Var.invoke(it2.next())).booleanValue() == z) {
                it2.remove();
                z2 = true;
            }
        }
        return z2;
    }

    public static final boolean B(List list, vu2 vu2Var, boolean z) {
        if (!(list instanceof RandomAccess)) {
            cr3.d(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return A(ma8.b(list), vu2Var, z);
        }
        lp3 it2 = new pp3(0, vu0.l(list)).iterator();
        int i = 0;
        while (it2.hasNext()) {
            int a = it2.a();
            Object obj = list.get(a);
            if (((Boolean) vu2Var.invoke(obj)).booleanValue() != z) {
                if (i != a) {
                    list.set(i, obj);
                }
                i++;
            }
        }
        if (i >= list.size()) {
            return false;
        }
        int l = vu0.l(list);
        if (i > l) {
            return true;
        }
        while (true) {
            list.remove(l);
            if (l != i) {
                l--;
            } else {
                return true;
            }
        }
    }

    public static boolean C(Iterable iterable, vu2 vu2Var) {
        cr3.f(iterable, "<this>");
        cr3.f(vu2Var, "predicate");
        return A(iterable, vu2Var, true);
    }

    public static final boolean D(Collection collection, Iterable iterable) {
        cr3.f(collection, "<this>");
        cr3.f(iterable, "elements");
        return collection.removeAll(z(iterable));
    }

    public static boolean E(List list, vu2 vu2Var) {
        cr3.f(list, "<this>");
        cr3.f(vu2Var, "predicate");
        return B(list, vu2Var, true);
    }

    public static Object F(List list) {
        cr3.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static Object G(List list) {
        cr3.f(list, "<this>");
        if (!list.isEmpty()) {
            return list.remove(vu0.l(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object H(List list) {
        cr3.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(vu0.l(list));
    }

    public static boolean I(Iterable iterable, vu2 vu2Var) {
        cr3.f(iterable, "<this>");
        cr3.f(vu2Var, "predicate");
        return A(iterable, vu2Var, false);
    }

    public static final boolean J(Collection collection, Iterable iterable) {
        cr3.f(collection, "<this>");
        cr3.f(iterable, "elements");
        return collection.retainAll(z(iterable));
    }

    public static boolean x(Collection collection, Iterable iterable) {
        cr3.f(collection, "<this>");
        cr3.f(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z = false;
        for (Object obj : iterable) {
            if (collection.add(obj)) {
                z = true;
            }
        }
        return z;
    }

    public static boolean y(Collection collection, Object[] objArr) {
        cr3.f(collection, "<this>");
        cr3.f(objArr, "elements");
        return collection.addAll(ut.c(objArr));
    }

    public static final Collection z(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return (Collection) iterable;
        }
        return CollectionsKt___CollectionsKt.J0(iterable);
    }
}
