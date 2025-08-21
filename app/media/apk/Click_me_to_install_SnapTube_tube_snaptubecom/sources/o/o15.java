package o;

import java.util.Comparator;
/* loaded from: classes5.dex */
public final class o15 implements Comparator {
    public static final o15 a = new o15();

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable comparable, Comparable comparable2) {
        cr3.f(comparable, "a");
        cr3.f(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return kl6.a;
    }
}
