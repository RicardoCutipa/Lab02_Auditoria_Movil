package o;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.collections.builders.ListBuilder;
/* loaded from: classes5.dex */
public class uu0 {
    public static List a(List list) {
        cr3.f(list, "builder");
        return ((ListBuilder) list).build();
    }

    public static final Object[] b(Object[] objArr, boolean z) {
        cr3.f(objArr, "<this>");
        if (!z || !cr3.a(objArr.getClass(), Object[].class)) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
            cr3.e(copyOf, "copyOf(...)");
            return copyOf;
        }
        return objArr;
    }

    public static List c(int i) {
        return new ListBuilder(i);
    }

    public static List d(Object obj) {
        List singletonList = Collections.singletonList(obj);
        cr3.e(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static Object[] e(int i, Object[] objArr) {
        cr3.f(objArr, "array");
        if (i < objArr.length) {
            objArr[i] = null;
        }
        return objArr;
    }
}
