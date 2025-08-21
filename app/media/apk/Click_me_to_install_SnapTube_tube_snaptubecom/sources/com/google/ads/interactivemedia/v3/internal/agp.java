package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class agp<K> extends agg<K> {
    private final transient age<K, ?> a;
    private final transient agb<K> b;

    public agp(age<K, ?> ageVar, agb<K> agbVar) {
        this.a = ageVar;
        this.b = agbVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: a */
    public final agt<K> iterator() {
        return this.b.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (this.a.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga
    public final agb<K> e() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int a(Object[] objArr, int i) {
        return this.b.a(objArr, i);
    }
}
