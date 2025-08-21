package o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes5.dex */
public final class cc8 implements Collection, ix3 {
    public final short[] a;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final short[] a;
        public int b;

        public a(short[] sArr) {
            cr3.f(sArr, "array");
            this.a = sArr;
        }

        public short a() {
            int i = this.b;
            short[] sArr = this.a;
            if (i < sArr.length) {
                this.b = i + 1;
                return bc8.b(sArr[i]);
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
            return bc8.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ cc8(short[] sArr) {
        this.a = sArr;
    }

    public static final /* synthetic */ cc8 a(short[] sArr) {
        return new cc8(sArr);
    }

    public static short[] b(int i) {
        return d(new short[i]);
    }

    public static short[] d(short[] sArr) {
        cr3.f(sArr, "storage");
        return sArr;
    }

    public static boolean f(short[] sArr, short s) {
        return ArraysKt___ArraysKt.t(sArr, s);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(short[] r3, java.util.Collection r4) {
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
            boolean r2 = r0 instanceof o.bc8
            if (r2 == 0) goto L2c
            o.bc8 r0 = (o.bc8) r0
            short r0 = r0.g()
            boolean r0 = kotlin.collections.ArraysKt___ArraysKt.t(r3, r0)
            if (r0 == 0) goto L2c
            goto L11
        L2c:
            r1 = 0
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.cc8.g(short[], java.util.Collection):boolean");
    }

    public static boolean h(short[] sArr, Object obj) {
        if (!(obj instanceof cc8) || !cr3.a(sArr, ((cc8) obj).q())) {
            return false;
        }
        return true;
    }

    public static final short i(short[] sArr, int i) {
        return bc8.b(sArr[i]);
    }

    public static int k(short[] sArr) {
        return sArr.length;
    }

    public static int l(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    public static boolean m(short[] sArr) {
        if (sArr.length == 0) {
            return true;
        }
        return false;
    }

    public static Iterator n(short[] sArr) {
        return new a(sArr);
    }

    public static final void o(short[] sArr, int i, short s) {
        sArr[i] = s;
    }

    public static String p(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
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
        if (!(obj instanceof bc8)) {
            return false;
        }
        return e(((bc8) obj).g());
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        cr3.f(collection, "elements");
        return g(this.a, collection);
    }

    public boolean e(short s) {
        return f(this.a, s);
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

    public final /* synthetic */ short[] q() {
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
