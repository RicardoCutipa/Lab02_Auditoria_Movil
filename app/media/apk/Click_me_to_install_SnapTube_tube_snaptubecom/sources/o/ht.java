package o;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class ht implements Iterator, ix3 {
    public final Object[] a;
    public int b;

    public ht(Object[] objArr) {
        cr3.f(objArr, "array");
        this.a = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.b < this.a.length) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.a;
            int i = this.b;
            this.b = i + 1;
            return objArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
