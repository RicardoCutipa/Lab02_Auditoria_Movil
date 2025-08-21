package o;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes5.dex */
public final class ya8 implements Collection, ix3 {
    public final byte[] a;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final byte[] a;
        public int b;

        public a(byte[] bArr) {
            cr3.f(bArr, "array");
            this.a = bArr;
        }

        public byte a() {
            int i = this.b;
            byte[] bArr = this.a;
            if (i < bArr.length) {
                this.b = i + 1;
                return xa8.b(bArr[i]);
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
            return xa8.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ ya8(byte[] bArr) {
        this.a = bArr;
    }

    public static final /* synthetic */ ya8 a(byte[] bArr) {
        return new ya8(bArr);
    }

    public static byte[] b(int i) {
        return d(new byte[i]);
    }

    public static byte[] d(byte[] bArr) {
        cr3.f(bArr, "storage");
        return bArr;
    }

    public static boolean f(byte[] bArr, byte b) {
        return ArraysKt___ArraysKt.p(bArr, b);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(byte[] r3, java.util.Collection r4) {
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
            boolean r2 = r0 instanceof o.xa8
            if (r2 == 0) goto L2c
            o.xa8 r0 = (o.xa8) r0
            byte r0 = r0.g()
            boolean r0 = kotlin.collections.ArraysKt___ArraysKt.p(r3, r0)
            if (r0 == 0) goto L2c
            goto L11
        L2c:
            r1 = 0
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ya8.g(byte[], java.util.Collection):boolean");
    }

    public static boolean h(byte[] bArr, Object obj) {
        if (!(obj instanceof ya8) || !cr3.a(bArr, ((ya8) obj).q())) {
            return false;
        }
        return true;
    }

    public static final byte i(byte[] bArr, int i) {
        return xa8.b(bArr[i]);
    }

    public static int k(byte[] bArr) {
        return bArr.length;
    }

    public static int l(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    public static boolean m(byte[] bArr) {
        if (bArr.length == 0) {
            return true;
        }
        return false;
    }

    public static Iterator n(byte[] bArr) {
        return new a(bArr);
    }

    public static final void o(byte[] bArr, int i, byte b) {
        bArr[i] = b;
    }

    public static String p(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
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
        if (!(obj instanceof xa8)) {
            return false;
        }
        return e(((xa8) obj).g());
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        cr3.f(collection, "elements");
        return g(this.a, collection);
    }

    public boolean e(byte b) {
        return f(this.a, b);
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

    public final /* synthetic */ byte[] q() {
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
