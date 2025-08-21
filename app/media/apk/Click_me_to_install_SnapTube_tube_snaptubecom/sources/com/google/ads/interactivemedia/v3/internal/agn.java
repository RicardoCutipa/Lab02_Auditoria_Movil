package com.google.ads.interactivemedia.v3.internal;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes2.dex */
final class agn<K, V> extends agg<Map.Entry<K, V>> {
    private final transient age<K, V> a;
    private final transient Object[] b;
    private final transient int c = 0;
    private final transient int d;

    public agn(age<K, V> ageVar, Object[] objArr, int i, int i2) {
        this.a = ageVar;
        this.b = objArr;
        this.d = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga
    public final agt<Map.Entry<K, V>> a() {
        return e().a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.a.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg
    public final agb<Map.Entry<K, V>> h() {
        return new ago(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return e().a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int a(Object[] objArr, int i) {
        return e().a(objArr, i);
    }
}
