package o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes5.dex */
public final class rb8 implements Collection, ix3 {
    public final long[] a;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final long[] a;
        public int b;

        public a(long[] jArr) {
            cr3.f(jArr, "array");
            this.a = jArr;
        }

        public long a() {
            int i = this.b;
            long[] jArr = this.a;
            if (i < jArr.length) {
                this.b = i + 1;
                return qb8.b(jArr[i]);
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
            return qb8.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ rb8(long[] jArr) {
        this.a = jArr;
    }

    public static final /* synthetic */ rb8 a(long[] jArr) {
        return new rb8(jArr);
    }

    public static long[] b(int i) {
        return d(new long[i]);
    }

    public static long[] d(long[] jArr) {
        cr3.f(jArr, "storage");
        return jArr;
    }

    public static boolean f(long[] jArr, long j) {
        return ArraysKt___ArraysKt.r(jArr, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(long[] r4, java.util.Collection r5) {
        /*
            java.lang.String r0 = "elements"
            o.cr3.f(r5, r0)
            boolean r0 = r5.isEmpty()
            r1 = 1
            if (r0 == 0) goto Ld
            goto L2d
        Ld:
            java.util.Iterator r5 = r5.iterator()
        L11:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r5.next()
            boolean r2 = r0 instanceof o.qb8
            if (r2 == 0) goto L2c
            o.qb8 r0 = (o.qb8) r0
            long r2 = r0.g()
            boolean r0 = kotlin.collections.ArraysKt___ArraysKt.r(r4, r2)
            if (r0 == 0) goto L2c
            goto L11
        L2c:
            r1 = 0
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.rb8.g(long[], java.util.Collection):boolean");
    }

    public static boolean h(long[] jArr, Object obj) {
        if (!(obj instanceof rb8) || !cr3.a(jArr, ((rb8) obj).q())) {
            return false;
        }
        return true;
    }

    public static final long i(long[] jArr, int i) {
        return qb8.b(jArr[i]);
    }

    public static int k(long[] jArr) {
        return jArr.length;
    }

    public static int l(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    public static boolean m(long[] jArr) {
        if (jArr.length == 0) {
            return true;
        }
        return false;
    }

    public static Iterator n(long[] jArr) {
        return new a(jArr);
    }

    public static final void o(long[] jArr, int i, long j) {
        jArr[i] = j;
    }

    public static String p(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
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
        if (!(obj instanceof qb8)) {
            return false;
        }
        return e(((qb8) obj).g());
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        cr3.f(collection, "elements");
        return g(this.a, collection);
    }

    public boolean e(long j) {
        return f(this.a, j);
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

    public final /* synthetic */ long[] q() {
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
