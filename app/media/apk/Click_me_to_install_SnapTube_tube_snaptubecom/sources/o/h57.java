package o;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.EmptySet;
/* loaded from: classes5.dex */
public class h57 extends g57 {
    public static Set e() {
        return EmptySet.INSTANCE;
    }

    public static HashSet f(Object... objArr) {
        cr3.f(objArr, "elements");
        return (HashSet) ArraysKt___ArraysKt.S(objArr, new HashSet(di4.d(objArr.length)));
    }

    public static Set g(Object... objArr) {
        cr3.f(objArr, "elements");
        return (Set) ArraysKt___ArraysKt.S(objArr, new LinkedHashSet(di4.d(objArr.length)));
    }

    public static final Set h(Set set) {
        cr3.f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            if (size == 1) {
                return g57.d(set.iterator().next());
            }
            return set;
        }
        return e();
    }

    public static Set i(Object... objArr) {
        cr3.f(objArr, "elements");
        if (objArr.length > 0) {
            return ArraysKt___ArraysKt.W(objArr);
        }
        return e();
    }
}
