package c;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
/* compiled from: SafeIterableMap.java */
/* loaded from: classes.dex */
public class c<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap<Object, Boolean> f342a = new WeakHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public int f343b = 0;

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> extends e<K, V> {
        public a(C0009c<K, V> c0009c, C0009c<K, V> c0009c2) {
            super(c0009c, c0009c2);
        }

        @Override // c.c.e
        public final C0009c<K, V> a(C0009c<K, V> c0009c) {
            c0009c.getClass();
            return null;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class b<K, V> extends e<K, V> {
        public b(C0009c<K, V> c0009c, C0009c<K, V> c0009c2) {
            super(c0009c, c0009c2);
        }

        @Override // c.c.e
        public final C0009c<K, V> a(C0009c<K, V> c0009c) {
            c0009c.getClass();
            return null;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: c.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0009c<K, V> implements Map.Entry<K, V> {
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public class d implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        public boolean f344a = true;

        public d() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f344a) {
                c.this.getClass();
                return false;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f344a) {
                this.f344a = false;
                c.this.getClass();
                return null;
            }
            return null;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>> {
        public e(C0009c<K, V> c0009c, C0009c<K, V> c0009c2) {
        }

        public abstract C0009c<K, V> a(C0009c<K, V> c0009c);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.hasNext() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (((c.c.e) r7).hasNext() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof c.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            c.c r7 = (c.c) r7
            int r1 = r6.f343b
            int r3 = r7.f343b
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            c.c$e r3 = (c.c.e) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            c.c$e r4 = (c.c.e) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            c.c$e r7 = (c.c.e) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = 0
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.c.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i6 = 0;
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                i6 += ((Map.Entry) eVar.next()).hashCode();
            } else {
                return i6;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(null, null);
        this.f342a.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                c6.append(((Map.Entry) eVar.next()).toString());
                if (eVar.hasNext()) {
                    c6.append(", ");
                }
            } else {
                c6.append("]");
                return c6.toString();
            }
        }
    }
}
