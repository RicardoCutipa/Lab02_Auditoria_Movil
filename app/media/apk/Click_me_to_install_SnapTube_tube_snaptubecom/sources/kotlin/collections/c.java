package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import o.a1;
import o.cr3;
import o.nf1;
import o.st;
import o.tb6;
import o.ut;
import o.uu0;
import o.vu0;
/* loaded from: classes5.dex */
public final class c extends a1 {
    public static final a d = new a(null);
    public static final Object[] e = new Object[0];
    public int a;
    public Object[] b;
    public int c;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public c(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = e;
        } else if (i > 0) {
            objArr = new Object[i];
        } else {
            throw new IllegalArgumentException("Illegal Capacity: " + i);
        }
        this.b = objArr;
    }

    private final void e(int i) {
        if (i >= 0) {
            Object[] objArr = this.b;
            if (i <= objArr.length) {
                return;
            }
            if (objArr == e) {
                this.b = new Object[tb6.c(i, 10)];
                return;
            } else {
                b(b.Companion.e(objArr.length, i));
                return;
            }
        }
        throw new IllegalStateException("Deque is too big.");
    }

    public final void a(int i, Collection collection) {
        Iterator it2 = collection.iterator();
        int length = this.b.length;
        while (i < length && it2.hasNext()) {
            this.b[i] = it2.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it2.hasNext(); i3++) {
            this.b[i3] = it2.next();
        }
        this.c = size() + collection.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        cr3.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        e(size() + collection.size());
        a(l(this.a + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        e(size() + 1);
        int d2 = d(this.a);
        this.a = d2;
        this.b[d2] = obj;
        this.c = size() + 1;
    }

    public final void addLast(Object obj) {
        e(size() + 1);
        this.b[l(this.a + size())] = obj;
        this.c = size() + 1;
    }

    public final void b(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.b;
        ut.e(objArr2, objArr, 0, this.a, objArr2.length);
        Object[] objArr3 = this.b;
        int length = objArr3.length;
        int i2 = this.a;
        ut.e(objArr3, objArr, length - i2, 0, i2);
        this.a = 0;
        this.b = objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int l = l(this.a + size());
        int i = this.a;
        if (i < l) {
            ut.k(this.b, null, i, l);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            ut.k(objArr, null, this.a, objArr.length);
            ut.k(this.b, null, 0, l);
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final int d(int i) {
        if (i == 0) {
            return ArraysKt___ArraysKt.A(this.b);
        }
        return i - 1;
    }

    public final Object f() {
        if (!isEmpty()) {
            return this.b[this.a];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object g() {
        if (isEmpty()) {
            return null;
        }
        return this.b[this.a];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        b.Companion.b(i, size());
        return this.b[l(this.a + i)];
    }

    @Override // o.a1
    public int getSize() {
        return this.c;
    }

    public final int h(int i) {
        if (i == ArraysKt___ArraysKt.A(this.b)) {
            return 0;
        }
        return i + 1;
    }

    public final Object i() {
        if (!isEmpty()) {
            return this.b[l(this.a + vu0.l(this))];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int l = l(this.a + size());
        int i2 = this.a;
        if (i2 < l) {
            while (i2 < l) {
                if (cr3.a(obj, this.b[i2])) {
                    i = this.a;
                } else {
                    i2++;
                }
            }
            return -1;
        } else if (i2 >= l) {
            int length = this.b.length;
            while (true) {
                if (i2 < length) {
                    if (cr3.a(obj, this.b[i2])) {
                        i = this.a;
                        break;
                    }
                    i2++;
                } else {
                    for (int i3 = 0; i3 < l; i3++) {
                        if (cr3.a(obj, this.b[i3])) {
                            i2 = i3 + this.b.length;
                            i = this.a;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final Object j() {
        if (isEmpty()) {
            return null;
        }
        return this.b[l(this.a + vu0.l(this))];
    }

    public final int k(int i) {
        if (i < 0) {
            return i + this.b.length;
        }
        return i;
    }

    public final int l(int i) {
        Object[] objArr = this.b;
        if (i >= objArr.length) {
            return i - objArr.length;
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int A;
        int i;
        int l = l(this.a + size());
        int i2 = this.a;
        if (i2 < l) {
            A = l - 1;
            if (i2 <= A) {
                while (!cr3.a(obj, this.b[A])) {
                    if (A != i2) {
                        A--;
                    }
                }
                i = this.a;
                return A - i;
            }
            return -1;
        }
        if (i2 > l) {
            int i3 = l - 1;
            while (true) {
                if (-1 < i3) {
                    if (cr3.a(obj, this.b[i3])) {
                        A = i3 + this.b.length;
                        i = this.a;
                        break;
                    }
                    i3--;
                } else {
                    A = ArraysKt___ArraysKt.A(this.b);
                    int i4 = this.a;
                    if (i4 <= A) {
                        while (!cr3.a(obj, this.b[A])) {
                            if (A != i4) {
                                A--;
                            }
                        }
                        i = this.a;
                    }
                }
            }
        }
        return -1;
    }

    public final Object m() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int l;
        cr3.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int l2 = l(this.a + size());
            int i = this.a;
            if (i < l2) {
                l = i;
                while (i < l2) {
                    Object obj = this.b[i];
                    if (!collection.contains(obj)) {
                        this.b[l] = obj;
                        l++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                ut.k(this.b, null, l, l2);
            } else {
                int length = this.b.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (!collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                l = l(i2);
                for (int i3 = 0; i3 < l2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.b[l] = obj3;
                        l = h(l);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                this.c = k(l - this.a);
            }
        }
        return z;
    }

    @Override // o.a1
    public Object removeAt(int i) {
        b.Companion.b(i, size());
        if (i == vu0.l(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int l = l(this.a + i);
        Object obj = this.b[l];
        if (i < (size() >> 1)) {
            int i2 = this.a;
            if (l >= i2) {
                Object[] objArr = this.b;
                ut.e(objArr, objArr, i2 + 1, i2, l);
            } else {
                Object[] objArr2 = this.b;
                ut.e(objArr2, objArr2, 1, 0, l);
                Object[] objArr3 = this.b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.a;
                ut.e(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.b;
            int i4 = this.a;
            objArr4[i4] = null;
            this.a = h(i4);
        } else {
            int l2 = l(this.a + vu0.l(this));
            if (l <= l2) {
                Object[] objArr5 = this.b;
                ut.e(objArr5, objArr5, l, l + 1, l2 + 1);
            } else {
                Object[] objArr6 = this.b;
                ut.e(objArr6, objArr6, l, l + 1, objArr6.length);
                Object[] objArr7 = this.b;
                objArr7[objArr7.length - 1] = objArr7[0];
                ut.e(objArr7, objArr7, 0, 1, l2 + 1);
            }
            this.b[l2] = null;
        }
        this.c = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            Object[] objArr = this.b;
            int i = this.a;
            Object obj = objArr[i];
            objArr[i] = null;
            this.a = h(i);
            this.c = size() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            int l = l(this.a + vu0.l(this));
            Object[] objArr = this.b;
            Object obj = objArr[l];
            objArr[l] = null;
            this.c = size() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int l;
        cr3.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int l2 = l(this.a + size());
            int i = this.a;
            if (i < l2) {
                l = i;
                while (i < l2) {
                    Object obj = this.b[i];
                    if (collection.contains(obj)) {
                        this.b[l] = obj;
                        l++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                ut.k(this.b, null, l, l2);
            } else {
                int length = this.b.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                l = l(i2);
                for (int i3 = 0; i3 < l2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[l] = obj3;
                        l = h(l);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                this.c = k(l - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        b.Companion.b(i, size());
        int l = l(this.a + i);
        Object[] objArr = this.b;
        Object obj2 = objArr[l];
        objArr[l] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        cr3.f(objArr, "array");
        if (objArr.length < size()) {
            objArr = st.a(objArr, size());
        }
        int l = l(this.a + size());
        int i = this.a;
        if (i < l) {
            ut.g(this.b, objArr, 0, i, l, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.b;
            ut.e(objArr2, objArr, 0, this.a, objArr2.length);
            Object[] objArr3 = this.b;
            ut.e(objArr3, objArr, objArr3.length - this.a, 0, l);
        }
        return uu0.e(size(), objArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        b.Companion.c(i, size());
        if (i == size()) {
            addLast(obj);
        } else if (i == 0) {
            addFirst(obj);
        } else {
            e(size() + 1);
            int l = l(this.a + i);
            if (i < ((size() + 1) >> 1)) {
                int d2 = d(l);
                int d3 = d(this.a);
                int i2 = this.a;
                if (d2 >= i2) {
                    Object[] objArr = this.b;
                    objArr[d3] = objArr[i2];
                    ut.e(objArr, objArr, i2, i2 + 1, d2 + 1);
                } else {
                    Object[] objArr2 = this.b;
                    ut.e(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                    Object[] objArr3 = this.b;
                    objArr3[objArr3.length - 1] = objArr3[0];
                    ut.e(objArr3, objArr3, 0, 1, d2 + 1);
                }
                this.b[d2] = obj;
                this.a = d3;
            } else {
                int l2 = l(this.a + size());
                if (l < l2) {
                    Object[] objArr4 = this.b;
                    ut.e(objArr4, objArr4, l + 1, l, l2);
                } else {
                    Object[] objArr5 = this.b;
                    ut.e(objArr5, objArr5, 1, 0, l2);
                    Object[] objArr6 = this.b;
                    objArr6[0] = objArr6[objArr6.length - 1];
                    ut.e(objArr6, objArr6, l + 1, l, objArr6.length - 1);
                }
                this.b[l] = obj;
            }
            this.c = size() + 1;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        cr3.f(collection, "elements");
        b.Companion.c(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        e(size() + collection.size());
        int l = l(this.a + size());
        int l2 = l(this.a + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.a;
            int i3 = i2 - size;
            if (l2 < i2) {
                Object[] objArr = this.b;
                ut.e(objArr, objArr, i3, i2, objArr.length);
                if (size >= l2) {
                    Object[] objArr2 = this.b;
                    ut.e(objArr2, objArr2, objArr2.length - size, 0, l2);
                } else {
                    Object[] objArr3 = this.b;
                    ut.e(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.b;
                    ut.e(objArr4, objArr4, 0, size, l2);
                }
            } else if (i3 >= 0) {
                Object[] objArr5 = this.b;
                ut.e(objArr5, objArr5, i3, i2, l2);
            } else {
                Object[] objArr6 = this.b;
                i3 += objArr6.length;
                int i4 = l2 - i2;
                int length = objArr6.length - i3;
                if (length >= i4) {
                    ut.e(objArr6, objArr6, i3, i2, l2);
                } else {
                    ut.e(objArr6, objArr6, i3, i2, i2 + length);
                    Object[] objArr7 = this.b;
                    ut.e(objArr7, objArr7, 0, this.a + length, l2);
                }
            }
            this.a = i3;
            a(k(l2 - size), collection);
        } else {
            int i5 = l2 + size;
            if (l2 < l) {
                int i6 = size + l;
                Object[] objArr8 = this.b;
                if (i6 <= objArr8.length) {
                    ut.e(objArr8, objArr8, i5, l2, l);
                } else if (i5 >= objArr8.length) {
                    ut.e(objArr8, objArr8, i5 - objArr8.length, l2, l);
                } else {
                    int length2 = l - (i6 - objArr8.length);
                    ut.e(objArr8, objArr8, 0, length2, l);
                    Object[] objArr9 = this.b;
                    ut.e(objArr9, objArr9, i5, l2, length2);
                }
            } else {
                Object[] objArr10 = this.b;
                ut.e(objArr10, objArr10, size, 0, l);
                Object[] objArr11 = this.b;
                if (i5 >= objArr11.length) {
                    ut.e(objArr11, objArr11, i5 - objArr11.length, l2, objArr11.length);
                } else {
                    ut.e(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.b;
                    ut.e(objArr12, objArr12, i5, l2, objArr12.length - size);
                }
            }
            a(l2, collection);
        }
        return true;
    }

    public c() {
        this.b = e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
