package o;

import java.util.Iterator;
/* loaded from: classes5.dex */
public final class rl3 implements Iterator, ix3 {
    public final Iterator a;
    public int b;

    public rl3(Iterator it2) {
        cr3.f(it2, "iterator");
        this.a = it2;
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public final pl3 next() {
        int i = this.b;
        this.b = i + 1;
        if (i < 0) {
            vu0.s();
        }
        return new pl3(i, this.a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
