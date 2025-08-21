package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.random.Random;
import o.av0;
import o.ca8;
import o.cr3;
import o.cv0;
import o.d37;
import o.di4;
import o.g57;
import o.h57;
import o.pq7;
import o.tb6;
import o.ut;
import o.uu0;
import o.vu0;
import o.vu2;
import o.wu0;
import o.zu0;
/* loaded from: classes5.dex */
public class CollectionsKt___CollectionsKt extends cv0 {

    /* loaded from: classes5.dex */
    public static final class a implements d37 {
        public final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // o.d37
        public Iterator iterator() {
            return this.a.iterator();
        }
    }

    public static Set A0(Iterable iterable, Iterable iterable2) {
        cr3.f(iterable, "<this>");
        cr3.f(iterable2, "other");
        Set N0 = N0(iterable);
        av0.D(N0, iterable2);
        return N0;
    }

    public static int B0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        Iterator it2 = iterable.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((Number) it2.next()).intValue();
        }
        return i;
    }

    public static List C0(Iterable iterable, int i) {
        cr3.f(iterable, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return vu0.j();
            }
            if (iterable instanceof Collection) {
                if (i >= ((Collection) iterable).size()) {
                    return J0(iterable);
                }
                if (i == 1) {
                    return uu0.d(W(iterable));
                }
            }
            ArrayList arrayList = new ArrayList(i);
            int i2 = 0;
            for (Object obj : iterable) {
                arrayList.add(obj);
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return vu0.p(arrayList);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static List D0(List list, int i) {
        cr3.f(list, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return vu0.j();
            }
            int size = list.size();
            if (i >= size) {
                return J0(list);
            }
            if (i == 1) {
                return uu0.d(k0(list));
            }
            ArrayList arrayList = new ArrayList(i);
            if (list instanceof RandomAccess) {
                for (int i2 = size - i; i2 < size; i2++) {
                    arrayList.add(list.get(i2));
                }
            } else {
                ListIterator listIterator = list.listIterator(size - i);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static boolean[] E0(Collection collection) {
        cr3.f(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it2 = collection.iterator();
        int i = 0;
        while (it2.hasNext()) {
            zArr[i] = ((Boolean) it2.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    public static byte[] F0(Collection collection) {
        cr3.f(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator it2 = collection.iterator();
        int i = 0;
        while (it2.hasNext()) {
            bArr[i] = ((Number) it2.next()).byteValue();
            i++;
        }
        return bArr;
    }

    public static final Collection G0(Iterable iterable, Collection collection) {
        cr3.f(iterable, "<this>");
        cr3.f(collection, "destination");
        for (Object obj : iterable) {
            collection.add(obj);
        }
        return collection;
    }

    public static HashSet H0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        return (HashSet) G0(iterable, new HashSet(di4.d(wu0.t(iterable, 12))));
    }

    public static int[] I0(Collection collection) {
        cr3.f(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it2 = collection.iterator();
        int i = 0;
        while (it2.hasNext()) {
            iArr[i] = ((Number) it2.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List J0(Iterable iterable) {
        Object next;
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return M0(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = iterable.iterator().next();
                }
                return uu0.d(next);
            }
            return vu0.j();
        }
        return vu0.p(L0(iterable));
    }

    public static long[] K0(Collection collection) {
        cr3.f(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it2 = collection.iterator();
        int i = 0;
        while (it2.hasNext()) {
            jArr[i] = ((Number) it2.next()).longValue();
            i++;
        }
        return jArr;
    }

    public static final List L0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return M0((Collection) iterable);
        }
        return (List) G0(iterable, new ArrayList());
    }

    public static List M0(Collection collection) {
        cr3.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static d37 N(Iterable iterable) {
        cr3.f(iterable, "<this>");
        return new a(iterable);
    }

    public static Set N0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        return (Set) G0(iterable, new LinkedHashSet());
    }

    public static List O(Iterable iterable, int i) {
        cr3.f(iterable, "<this>");
        return P0(iterable, i, i, true);
    }

    public static Set O0(Iterable iterable) {
        Object next;
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return (Set) G0(iterable, new LinkedHashSet(di4.d(collection.size())));
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = iterable.iterator().next();
                }
                return g57.d(next);
            }
            return h57.e();
        }
        return h57.h((Set) G0(iterable, new LinkedHashSet()));
    }

    public static boolean P(Iterable iterable, Object obj) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (c0(iterable, obj) >= 0) {
            return true;
        }
        return false;
    }

    public static final List P0(Iterable iterable, int i, int i2, boolean z) {
        int i3;
        cr3.f(iterable, "<this>");
        SlidingWindowKt.a(i, i2);
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            List list = (List) iterable;
            int size = list.size();
            int i4 = size / i2;
            if (size % i2 == 0) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            ArrayList arrayList = new ArrayList(i4 + i3);
            int i5 = 0;
            while (i5 >= 0 && i5 < size) {
                int g = tb6.g(i, size - i5);
                if (g < i && !z) {
                    break;
                }
                ArrayList arrayList2 = new ArrayList(g);
                for (int i6 = 0; i6 < g; i6++) {
                    arrayList2.add(list.get(i6 + i5));
                }
                arrayList.add(arrayList2);
                i5 += i2;
            }
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator b = SlidingWindowKt.b(iterable.iterator(), i, i2, z, false);
        while (b.hasNext()) {
            arrayList3.add((List) b.next());
        }
        return arrayList3;
    }

    public static List Q(Iterable iterable, int i) {
        ArrayList arrayList;
        cr3.f(iterable, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return J0(iterable);
            }
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                int size = collection.size() - i;
                if (size <= 0) {
                    return vu0.j();
                }
                if (size == 1) {
                    return uu0.d(j0(iterable));
                }
                arrayList = new ArrayList(size);
                if (iterable instanceof List) {
                    if (iterable instanceof RandomAccess) {
                        int size2 = collection.size();
                        while (i < size2) {
                            arrayList.add(((List) iterable).get(i));
                            i++;
                        }
                    } else {
                        ListIterator listIterator = ((List) iterable).listIterator(i);
                        while (listIterator.hasNext()) {
                            arrayList.add(listIterator.next());
                        }
                    }
                    return arrayList;
                }
            } else {
                arrayList = new ArrayList();
            }
            int i2 = 0;
            for (Object obj : iterable) {
                if (i2 >= i) {
                    arrayList.add(obj);
                } else {
                    i2++;
                }
            }
            return vu0.p(arrayList);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static List Q0(Iterable iterable, Iterable iterable2) {
        cr3.f(iterable, "<this>");
        cr3.f(iterable2, "other");
        Iterator it2 = iterable.iterator();
        Iterator it3 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(wu0.t(iterable, 10), wu0.t(iterable2, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            arrayList.add(ca8.a(it2.next(), it3.next()));
        }
        return arrayList;
    }

    public static List R(List list, int i) {
        cr3.f(list, "<this>");
        if (i >= 0) {
            return C0(list, tb6.c(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final Object S(Iterable iterable, final int i) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).get(i);
        }
        return T(iterable, i, new vu2() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$elementAt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final Object invoke(int i2) {
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i + '.');
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        });
    }

    public static final Object T(Iterable iterable, int i, vu2 vu2Var) {
        cr3.f(iterable, "<this>");
        cr3.f(vu2Var, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (i >= 0 && i <= vu0.l(list)) {
                return list.get(i);
            }
            return vu2Var.invoke(Integer.valueOf(i));
        } else if (i < 0) {
            return vu2Var.invoke(Integer.valueOf(i));
        } else {
            int i2 = 0;
            for (Object obj : iterable) {
                int i3 = i2 + 1;
                if (i == i2) {
                    return obj;
                }
                i2 = i3;
            }
            return vu2Var.invoke(Integer.valueOf(i));
        }
    }

    public static List U(Iterable iterable) {
        cr3.f(iterable, "<this>");
        return (List) V(iterable, new ArrayList());
    }

    public static final Collection V(Iterable iterable, Collection collection) {
        cr3.f(iterable, "<this>");
        cr3.f(collection, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static Object W(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof List) {
            return X((List) iterable);
        }
        Iterator it2 = iterable.iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object X(List list) {
        cr3.f(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object Y(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        return it2.next();
    }

    public static Object Z(Iterable iterable, vu2 vu2Var) {
        cr3.f(iterable, "<this>");
        cr3.f(vu2Var, "predicate");
        for (Object obj : iterable) {
            if (((Boolean) vu2Var.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        return null;
    }

    public static Object a0(List list) {
        cr3.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object b0(List list, int i) {
        cr3.f(list, "<this>");
        if (i >= 0 && i <= vu0.l(list)) {
            return list.get(i);
        }
        return null;
    }

    public static final int c0(Iterable iterable, Object obj) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                vu0.s();
            }
            if (cr3.a(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int d0(List list, Object obj) {
        cr3.f(list, "<this>");
        return list.indexOf(obj);
    }

    public static Set e0(Iterable iterable, Iterable iterable2) {
        cr3.f(iterable, "<this>");
        cr3.f(iterable2, "other");
        Set N0 = N0(iterable);
        av0.J(N0, iterable2);
        return N0;
    }

    public static final Appendable f0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(iterable, "<this>");
        cr3.f(appendable, "buffer");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            pq7.a(appendable, obj, vu2Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static /* synthetic */ Appendable g0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var, int i2, Object obj) {
        CharSequence charSequence5;
        CharSequence charSequence6;
        int i3;
        CharSequence charSequence7;
        vu2 vu2Var2;
        if ((i2 & 2) != 0) {
            charSequence5 = ", ";
        } else {
            charSequence5 = charSequence;
        }
        CharSequence charSequence8 = "";
        if ((i2 & 4) != 0) {
            charSequence6 = "";
        } else {
            charSequence6 = charSequence2;
        }
        if ((i2 & 8) == 0) {
            charSequence8 = charSequence3;
        }
        if ((i2 & 16) != 0) {
            i3 = -1;
        } else {
            i3 = i;
        }
        if ((i2 & 32) != 0) {
            charSequence7 = "...";
        } else {
            charSequence7 = charSequence4;
        }
        if ((i2 & 64) != 0) {
            vu2Var2 = null;
        } else {
            vu2Var2 = vu2Var;
        }
        return f0(iterable, appendable, charSequence5, charSequence6, charSequence8, i3, charSequence7, vu2Var2);
    }

    public static final String h0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(iterable, "<this>");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        String sb = ((StringBuilder) f0(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, vu2Var)).toString();
        cr3.e(sb, "toString(...)");
        return sb;
    }

    public static /* synthetic */ String i0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var, int i2, Object obj) {
        CharSequence charSequence5;
        int i3;
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence6 = "";
        if ((i2 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        if ((i2 & 4) == 0) {
            charSequence6 = charSequence3;
        }
        if ((i2 & 8) != 0) {
            i3 = -1;
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            vu2Var = null;
        }
        return h0(iterable, charSequence, charSequence5, charSequence6, i3, charSequence7, vu2Var);
    }

    public static final Object j0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof List) {
            return k0((List) iterable);
        }
        Iterator it2 = iterable.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = it2.next();
            }
            return next;
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object k0(List list) {
        cr3.f(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(vu0.l(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object l0(List list) {
        cr3.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable m0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it2.next();
        while (it2.hasNext()) {
            Comparable comparable2 = (Comparable) it2.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable n0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        Iterator it2 = iterable.iterator();
        if (it2.hasNext()) {
            Comparable comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) < 0) {
                    comparable = comparable2;
                }
            }
            return comparable;
        }
        throw new NoSuchElementException();
    }

    public static Comparable o0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it2.next();
        while (it2.hasNext()) {
            Comparable comparable2 = (Comparable) it2.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Object p0(Iterable iterable, Comparator comparator) {
        cr3.f(iterable, "<this>");
        cr3.f(comparator, "comparator");
        Iterator it2 = iterable.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (comparator.compare(next, next2) > 0) {
                    next = next2;
                }
            }
            return next;
        }
        throw new NoSuchElementException();
    }

    public static List q0(Iterable iterable, Object obj) {
        cr3.f(iterable, "<this>");
        ArrayList arrayList = new ArrayList(wu0.t(iterable, 10));
        boolean z = false;
        for (Object obj2 : iterable) {
            boolean z2 = true;
            if (!z && cr3.a(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static List r0(Collection collection, Iterable iterable) {
        cr3.f(collection, "<this>");
        cr3.f(iterable, "elements");
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        av0.x(arrayList2, iterable);
        return arrayList2;
    }

    public static List s0(Collection collection, Object obj) {
        cr3.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object t0(Collection collection, Random random) {
        cr3.f(collection, "<this>");
        cr3.f(random, "random");
        if (!collection.isEmpty()) {
            return S(collection, random.nextInt(collection.size()));
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static List u0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return J0(iterable);
        }
        List L0 = L0(iterable);
        cv0.M(L0);
        return L0;
    }

    public static Object v0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof List) {
            return w0((List) iterable);
        }
        Iterator it2 = iterable.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (!it2.hasNext()) {
                return next;
            }
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final Object w0(List list) {
        cr3.f(list, "<this>");
        int size = list.size();
        if (size != 0) {
            if (size == 1) {
                return list.get(0);
            }
            throw new IllegalArgumentException("List has more than one element.");
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object x0(List list) {
        cr3.f(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List y0(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return J0(iterable);
            }
            Object[] array = collection.toArray(new Comparable[0]);
            ut.m((Comparable[]) array);
            return ut.c(array);
        }
        List L0 = L0(iterable);
        zu0.v(L0);
        return L0;
    }

    public static List z0(Iterable iterable, Comparator comparator) {
        cr3.f(iterable, "<this>");
        cr3.f(comparator, "comparator");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return J0(iterable);
            }
            Object[] array = collection.toArray(new Object[0]);
            ut.n(array, comparator);
            return ut.c(array);
        }
        List L0 = L0(iterable);
        zu0.w(L0, comparator);
        return L0;
    }
}
