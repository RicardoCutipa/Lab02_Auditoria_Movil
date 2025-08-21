package o;

import java.util.Collection;
/* loaded from: classes5.dex */
public class wu0 extends vu0 {
    public static int t(Iterable iterable, int i) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return i;
    }

    public static final Integer u(Iterable iterable) {
        cr3.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }
}
