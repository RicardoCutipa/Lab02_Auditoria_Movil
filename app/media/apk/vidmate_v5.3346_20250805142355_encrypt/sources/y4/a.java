package y4;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: ArrayIterator.kt */
/* loaded from: classes.dex */
public final class a<T> implements Iterator<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T[] f4795a;

    /* renamed from: b  reason: collision with root package name */
    public int f4796b;

    public a(T[] tArr) {
        this.f4795a = tArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4796b < this.f4795a.length) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        try {
            T[] tArr = this.f4795a;
            int i6 = this.f4796b;
            this.f4796b = i6 + 1;
            return tArr[i6];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f4796b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
