package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import o.cr3;
import o.tb6;
import o.ut;
import o.uu0;
/* loaded from: classes5.dex */
public final class e extends b implements RandomAccess {
    public final Object[] a;
    public final int b;
    public int c;
    public int d;

    /* loaded from: classes5.dex */
    public static final class a extends kotlin.collections.a {
        public int c;
        public int d;

        public a() {
            this.c = e.this.size();
            this.d = e.this.c;
        }

        @Override // kotlin.collections.a
        public void a() {
            if (this.c == 0) {
                b();
                return;
            }
            d(e.this.a[this.d]);
            this.d = (this.d + 1) % e.this.b;
            this.c--;
        }
    }

    public e(Object[] objArr, int i) {
        cr3.f(objArr, "buffer");
        this.a = objArr;
        if (i >= 0) {
            if (i <= objArr.length) {
                this.b = objArr.length;
                this.d = i;
                return;
            }
            throw new IllegalArgumentException(("ring buffer filled size: " + i + " cannot be larger than the buffer size: " + objArr.length).toString());
        }
        throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i).toString());
    }

    public final void e(Object obj) {
        if (!g()) {
            this.a[(this.c + size()) % this.b] = obj;
            this.d = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    public final e f(int i) {
        Object[] array;
        int i2 = this.b;
        int g = tb6.g(i2 + (i2 >> 1) + 1, i);
        if (this.c == 0) {
            array = Arrays.copyOf(this.a, g);
            cr3.e(array, "copyOf(...)");
        } else {
            array = toArray(new Object[g]);
        }
        return new e(array, size());
    }

    public final boolean g() {
        if (size() == this.b) {
            return true;
        }
        return false;
    }

    @Override // kotlin.collections.b, java.util.List
    public Object get(int i) {
        b.Companion.b(i, size());
        return this.a[(this.c + i) % this.b];
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.d;
    }

    public final void h(int i) {
        if (i >= 0) {
            if (i <= size()) {
                if (i > 0) {
                    int i2 = this.c;
                    int i3 = (i2 + i) % this.b;
                    if (i2 > i3) {
                        ut.k(this.a, null, i2, this.b);
                        ut.k(this.a, null, 0, i3);
                    } else {
                        ut.k(this.a, null, i2, i3);
                    }
                    this.c = i3;
                    this.d = size() - i;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i + ", size = " + size()).toString());
        }
        throw new IllegalArgumentException(("n shouldn't be negative but it is " + i).toString());
    }

    @Override // kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new a();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        cr3.f(objArr, "array");
        if (objArr.length < size()) {
            objArr = Arrays.copyOf(objArr, size());
            cr3.e(objArr, "copyOf(...)");
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.c; i2 < size && i3 < this.b; i3++) {
            objArr[i2] = this.a[i3];
            i2++;
        }
        while (i2 < size) {
            objArr[i2] = this.a[i];
            i2++;
            i++;
        }
        return uu0.e(size, objArr);
    }

    public e(int i) {
        this(new Object[i], 0);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
