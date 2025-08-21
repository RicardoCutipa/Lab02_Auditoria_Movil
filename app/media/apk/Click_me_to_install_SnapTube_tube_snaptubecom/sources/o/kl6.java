package o;

import java.util.Comparator;
/* loaded from: classes5.dex */
public final class kl6 implements Comparator {
    public static final kl6 a = new kl6();

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable comparable, Comparable comparable2) {
        cr3.f(comparable, "a");
        cr3.f(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return o15.a;
    }
}
