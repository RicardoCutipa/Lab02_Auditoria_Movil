package o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes5.dex */
public final class mb8 implements Collection, ix3 {
    public final int[] a;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final int[] a;
        public int b;

        public a(int[] iArr) {
            cr3.f(iArr, "array");
            this.a = iArr;
        }

        public int a() {
            int i = this.b;
            int[] iArr = this.a;
            if (i < iArr.length) {
                this.b = i + 1;
                return lb8.b(iArr[i]);
            }
            throw new NoSuchElementException(String.valueOf(this.b));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < this.a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return lb8.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ mb8(int[] iArr) {
        this.a = iArr;
    }

    public static final /* synthetic */ mb8 a(int[] iArr) {
        return new mb8(iArr);
    }

    public static int[] b(int i) {
        return d(new int[i]);
    }

    public static int[] d(int[] iArr) {
        cr3.f(iArr, "storage");
        return iArr;
    }

    public static boolean f(int[] iArr, int i) {
        return ArraysKt___ArraysKt.q(iArr, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(int[] r3, java.util.Collection r4) {
        /*
            java.lang.String r0 = "elements"
            o.cr3.f(r4, r0)
            boolean r0 = r4.isEmpty()
            r1 = 1
            if (r0 == 0) goto Ld
            goto L2d
        Ld:
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r4.next()
            boolean r2 = r0 instanceof o.lb8
            if (r2 == 0) goto L2c
            o.lb8 r0 = (o.lb8) r0
            int r0 = r0.g()
            boolean r0 = kotlin.collections.ArraysKt___ArraysKt.q(r3, r0)
            if (r0 == 0) goto L2c
            goto L11
        L2c:
            r1 = 0
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.mb8.g(int[], java.util.Collection):boolean");
    }

    public static boolean h(int[] iArr, Object obj) {
        if (!(obj instanceof mb8) || !cr3.a(iArr, ((mb8) obj).q())) {
            return false;
        }
        return true;
    }

    public static final int i(int[] iArr, int i) {
        return lb8.b(iArr[i]);
    }

    public static int k(int[] iArr) {
        return iArr.length;
    }

    public static int l(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    public static boolean m(int[] iArr) {
        if (iArr.length == 0) {
            return true;
        }
        return false;
    }

    public static Iterator n(int[] iArr) {
        return new a(iArr);
    }

    public static final void o(int[] iArr, int i, int i2) {
        iArr[i] = i2;
    }

    public static String p(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof lb8)) {
            return false;
        }
        return e(((lb8) obj).g());
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        cr3.f(collection, "elements");
        return g(this.a, collection);
    }

    public boolean e(int i) {
        return f(this.a, i);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return h(this.a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return l(this.a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return n(this.a);
    }

    @Override // java.util.Collection
    /* renamed from: j */
    public int size() {
        return k(this.a);
    }

    public final /* synthetic */ int[] q() {
        return this.a;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return qu0.a(this);
    }

    public String toString() {
        return p(this.a);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        cr3.f(objArr, "array");
        return qu0.b(this, objArr);
    }
}
