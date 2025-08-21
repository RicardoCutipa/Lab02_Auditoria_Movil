package com.google.ads.interactivemedia.v3.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* loaded from: classes2.dex */
public final class yo<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> d = new yp();
    int a;
    int b;
    final d<K, V> c;
    private Comparator<? super K> e;
    private d<K, V> f;
    private a g;
    private b h;

    /* loaded from: classes2.dex */
    public class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            yo.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if ((obj instanceof Map.Entry) && yo.this.a((Map.Entry) obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new yq(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            d<K, V> a;
            if (!(obj instanceof Map.Entry) || (a = yo.this.a((Map.Entry) obj)) == null) {
                return false;
            }
            yo.this.a((d) a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return yo.this.a;
        }
    }

    /* loaded from: classes2.dex */
    public final class b extends AbstractSet<K> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            yo.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return yo.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new yr(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (yo.this.a(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return yo.this.a;
        }
    }

    /* loaded from: classes2.dex */
    public abstract class c<T> implements Iterator<T> {
        private d<K, V> a;
        private d<K, V> b = null;
        private int c;

        public c() {
            this.a = yo.this.c.d;
            this.c = yo.this.b;
        }

        public final d<K, V> a() {
            d<K, V> dVar = this.a;
            yo yoVar = yo.this;
            if (dVar != yoVar.c) {
                if (yoVar.b == this.c) {
                    this.a = dVar.d;
                    this.b = dVar;
                    return dVar;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.a != yo.this.c) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.b;
            if (dVar != null) {
                yo.this.a((d) dVar, true);
                this.b = null;
                this.c = yo.this.b;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public yo() {
        this(d);
    }

    private final d<K, V> a(K k, boolean z) {
        int i;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.e;
        d<K, V> dVar2 = this.f;
        if (dVar2 != null) {
            Comparable comparable = comparator == d ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i = comparable.compareTo(dVar2.f);
                } else {
                    i = comparator.compare(k, (K) dVar2.f);
                }
                if (i != 0) {
                    d<K, V> dVar3 = i < 0 ? dVar2.b : dVar2.c;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar2 = dVar3;
                } else {
                    return dVar2;
                }
            }
        } else {
            i = 0;
        }
        if (z) {
            d<K, V> dVar4 = this.c;
            if (dVar2 == null) {
                if (comparator == d && !(k instanceof Comparable)) {
                    throw new ClassCastException(k.getClass().getName() + " is not Comparable");
                }
                dVar = new d<>(dVar2, k, dVar4, dVar4.e);
                this.f = dVar;
            } else {
                dVar = new d<>(dVar2, k, dVar4, dVar4.e);
                if (i < 0) {
                    dVar2.b = dVar;
                } else {
                    dVar2.c = dVar;
                }
                b(dVar2, true);
            }
            this.a++;
            this.b++;
            return dVar;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final d<K, V> b(Object obj) {
        if (obj != 0) {
            try {
                return a((yo<K, V>) obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f = null;
        this.a = 0;
        this.b++;
        d<K, V> dVar = this.c;
        dVar.e = dVar;
        dVar.d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (b(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        a aVar = this.g;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.g = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        d<K, V> b2 = b(obj);
        if (b2 != null) {
            return b2.g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        b bVar = this.h;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.h = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        if (k != null) {
            d<K, V> a2 = a((yo<K, V>) k, true);
            V v2 = a2.g;
            a2.g = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d<K, V> a2 = a(obj);
        if (a2 != null) {
            return a2.g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.a;
    }

    private yo(Comparator<? super K> comparator) {
        this.a = 0;
        this.b = 0;
        this.c = new d<>();
        this.e = comparator == null ? d : comparator;
    }

    private final void b(d<K, V> dVar, boolean z) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.b;
            d<K, V> dVar3 = dVar.c;
            int i = dVar2 != null ? dVar2.h : 0;
            int i2 = dVar3 != null ? dVar3.h : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                d<K, V> dVar4 = dVar3.b;
                d<K, V> dVar5 = dVar3.c;
                int i4 = (dVar4 != null ? dVar4.h : 0) - (dVar5 != null ? dVar5.h : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    b((d) dVar3);
                    a((d) dVar);
                } else {
                    a((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                d<K, V> dVar6 = dVar2.b;
                d<K, V> dVar7 = dVar2.c;
                int i5 = (dVar6 != null ? dVar6.h : 0) - (dVar7 != null ? dVar7.h : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    a((d) dVar2);
                    b((d) dVar);
                } else {
                    b((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                dVar.h = i + 1;
                if (z) {
                    return;
                }
            } else {
                dVar.h = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            dVar = dVar.a;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d<K, V> implements Map.Entry<K, V> {
        d<K, V> a;
        d<K, V> b;
        d<K, V> c;
        d<K, V> d;
        d<K, V> e;
        final K f;
        V g;
        int h;

        public d() {
            this.f = null;
            this.e = this;
            this.d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k = this.f;
                if (k != null ? k.equals(entry.getKey()) : entry.getKey() == null) {
                    V v = this.g;
                    if (v == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int hashCode;
            K k = this.f;
            int i = 0;
            if (k == null) {
                hashCode = 0;
            } else {
                hashCode = k.hashCode();
            }
            V v = this.g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = this.g;
            this.g = v;
            return v2;
        }

        public final String toString() {
            return this.f + "=" + this.g;
        }

        public d(d<K, V> dVar, K k, d<K, V> dVar2, d<K, V> dVar3) {
            this.a = dVar;
            this.f = k;
            this.h = 1;
            this.d = dVar2;
            this.e = dVar3;
            dVar3.d = this;
            dVar2.e = this;
        }
    }

    public final d<K, V> a(Map.Entry<?, ?> entry) {
        d<K, V> b2 = b(entry.getKey());
        if (b2 != null) {
            V v = b2.g;
            Object value = entry.getValue();
            if (v == value || (v != null && v.equals(value))) {
                return b2;
            }
            return null;
        }
        return null;
    }

    public final void a(d<K, V> dVar, boolean z) {
        d<K, V> dVar2;
        d<K, V> dVar3;
        int i;
        if (z) {
            d<K, V> dVar4 = dVar.e;
            dVar4.d = dVar.d;
            dVar.d.e = dVar4;
        }
        d<K, V> dVar5 = dVar.b;
        d<K, V> dVar6 = dVar.c;
        d<K, V> dVar7 = dVar.a;
        int i2 = 0;
        if (dVar5 != null && dVar6 != null) {
            if (dVar5.h > dVar6.h) {
                d<K, V> dVar8 = dVar5.c;
                while (true) {
                    d<K, V> dVar9 = dVar8;
                    dVar3 = dVar5;
                    dVar5 = dVar9;
                    if (dVar5 == null) {
                        break;
                    }
                    dVar8 = dVar5.c;
                }
            } else {
                d<K, V> dVar10 = dVar6.b;
                while (true) {
                    dVar2 = dVar6;
                    dVar6 = dVar10;
                    if (dVar6 == null) {
                        break;
                    }
                    dVar10 = dVar6.b;
                }
                dVar3 = dVar2;
            }
            a((d) dVar3, false);
            d<K, V> dVar11 = dVar.b;
            if (dVar11 != null) {
                i = dVar11.h;
                dVar3.b = dVar11;
                dVar11.a = dVar3;
                dVar.b = null;
            } else {
                i = 0;
            }
            d<K, V> dVar12 = dVar.c;
            if (dVar12 != null) {
                i2 = dVar12.h;
                dVar3.c = dVar12;
                dVar12.a = dVar3;
                dVar.c = null;
            }
            dVar3.h = Math.max(i, i2) + 1;
            a(dVar, dVar3);
            return;
        }
        if (dVar5 != null) {
            a(dVar, dVar5);
            dVar.b = null;
        } else if (dVar6 != null) {
            a(dVar, dVar6);
            dVar.c = null;
        } else {
            a(dVar, (d) null);
        }
        b(dVar7, false);
        this.a--;
        this.b++;
    }

    private final void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.b;
        d<K, V> dVar3 = dVar.c;
        d<K, V> dVar4 = dVar2.b;
        d<K, V> dVar5 = dVar2.c;
        dVar.b = dVar5;
        if (dVar5 != null) {
            dVar5.a = dVar;
        }
        a(dVar, dVar2);
        dVar2.c = dVar;
        dVar.a = dVar2;
        int max = Math.max(dVar3 != null ? dVar3.h : 0, dVar5 != null ? dVar5.h : 0) + 1;
        dVar.h = max;
        dVar2.h = Math.max(max, dVar4 != null ? dVar4.h : 0) + 1;
    }

    public final d<K, V> a(Object obj) {
        d<K, V> b2 = b(obj);
        if (b2 != null) {
            a((d) b2, true);
        }
        return b2;
    }

    private final void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.a;
        dVar.a = null;
        if (dVar2 != null) {
            dVar2.a = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.b == dVar) {
                dVar3.b = dVar2;
                return;
            } else {
                dVar3.c = dVar2;
                return;
            }
        }
        this.f = dVar2;
    }

    private final void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.b;
        d<K, V> dVar3 = dVar.c;
        d<K, V> dVar4 = dVar3.b;
        d<K, V> dVar5 = dVar3.c;
        dVar.c = dVar4;
        if (dVar4 != null) {
            dVar4.a = dVar;
        }
        a(dVar, dVar3);
        dVar3.b = dVar;
        dVar.a = dVar3;
        int max = Math.max(dVar2 != null ? dVar2.h : 0, dVar4 != null ? dVar4.h : 0) + 1;
        dVar.h = max;
        dVar3.h = Math.max(max, dVar5 != null ? dVar5.h : 0) + 1;
    }
}
