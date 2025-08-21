package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
/* loaded from: classes2.dex */
public abstract class age<K, V> implements Serializable, Map<K, V> {
    private transient agg<Map.Entry<K, V>> a;
    private transient agg<K> b;
    private transient aga<V> c;

    public static <K, V> age<K, V> a(Map<? extends K, ? extends V> map) {
        if ((map instanceof age) && !(map instanceof SortedMap)) {
            age<K, V> ageVar = (age) map;
            ageVar.e();
            return ageVar;
        }
        Set<Map.Entry<? extends K, ? extends V>> entrySet = map.entrySet();
        agj agjVar = new agj(entrySet instanceof Collection ? entrySet.size() : 4);
        agjVar.a((Iterable) entrySet);
        return agjVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Map
    /* renamed from: f */
    public final aga<V> values() {
        aga<V> agaVar = this.c;
        if (agaVar == null) {
            aga<V> d = d();
            this.c = d;
            return d;
        }
        return agaVar;
    }

    public abstract agg<Map.Entry<K, V>> b();

    public abstract agg<K> c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract aga<V> d();

    public abstract boolean e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return agj.a((Map<?, ?>) this, obj);
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        if (v2 != null) {
            return v2;
        }
        return v;
    }

    @Override // java.util.Map
    public int hashCode() {
        return agk.a(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public /* synthetic */ Set keySet() {
        agg<K> aggVar = this.b;
        if (aggVar == null) {
            agg<K> c = c();
            this.b = c;
            return c;
        }
        return aggVar;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return agj.a((Map<?, ?>) this);
    }

    public Object writeReplace() {
        return new agf(this);
    }

    @Override // java.util.Map
    /* renamed from: a */
    public final agg<Map.Entry<K, V>> entrySet() {
        agg<Map.Entry<K, V>> aggVar = this.a;
        if (aggVar == null) {
            agg<Map.Entry<K, V>> b = b();
            this.a = b;
            return b;
        }
        return aggVar;
    }
}
