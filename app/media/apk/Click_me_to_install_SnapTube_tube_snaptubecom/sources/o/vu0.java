package o;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.EmptyList;
/* loaded from: classes5.dex */
public class vu0 extends uu0 {
    public static ArrayList f(Object... objArr) {
        cr3.f(objArr, "elements");
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new et(objArr, true));
    }

    public static final Collection g(Object[] objArr) {
        cr3.f(objArr, "<this>");
        return new et(objArr, false);
    }

    public static final int h(List list, Comparable comparable, int i, int i2) {
        cr3.f(list, "<this>");
        q(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int a = fx0.a((Comparable) list.get(i4), comparable);
            if (a < 0) {
                i = i4 + 1;
            } else if (a > 0) {
                i3 = i4 - 1;
            } else {
                return i4;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int i(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return h(list, comparable, i, i2);
    }

    public static List j() {
        return EmptyList.INSTANCE;
    }

    public static pp3 k(Collection collection) {
        cr3.f(collection, "<this>");
        return new pp3(0, collection.size() - 1);
    }

    public static int l(List list) {
        cr3.f(list, "<this>");
        return list.size() - 1;
    }

    public static List m(Object... objArr) {
        cr3.f(objArr, "elements");
        if (objArr.length > 0) {
            return ut.c(objArr);
        }
        return j();
    }

    public static List n(Object... objArr) {
        cr3.f(objArr, "elements");
        return ArraysKt___ArraysKt.v(objArr);
    }

    public static List o(Object... objArr) {
        cr3.f(objArr, "elements");
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new et(objArr, true));
    }

    public static final List p(List list) {
        cr3.f(list, "<this>");
        int size = list.size();
        if (size != 0) {
            if (size == 1) {
                return uu0.d(list.get(0));
            }
            return list;
        }
        return j();
    }

    public static final void q(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i2 >= 0) {
                if (i3 <= i) {
                    return;
                }
                throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
            }
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
    }

    public static void r() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void s() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
