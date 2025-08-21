package kotlin.collections;

import java.util.Iterator;
import o.cr3;
import o.g37;
import o.q22;
/* loaded from: classes5.dex */
public abstract class SlidingWindowKt {
    public static final void a(int i, int i2) {
        String str;
        if (i > 0 && i2 > 0) {
            return;
        }
        if (i != i2) {
            str = "Both size " + i + " and step " + i2 + " must be greater than zero.";
        } else {
            str = "size " + i + " must be greater than zero.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public static final Iterator b(Iterator it2, int i, int i2, boolean z, boolean z2) {
        cr3.f(it2, "iterator");
        if (!it2.hasNext()) {
            return q22.a;
        }
        return g37.a(new SlidingWindowKt$windowedIterator$1(i, i2, it2, z2, z, null));
    }
}
