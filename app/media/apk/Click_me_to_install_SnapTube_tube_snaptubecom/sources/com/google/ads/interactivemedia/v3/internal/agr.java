package com.google.ads.interactivemedia.v3.internal;

import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class agr<E> extends agg<E> {
    static final agr<Object> a = new agr<>(new Object[0], 0, null, 0, 0);
    private final transient Object[] b;
    private final transient Object[] c;
    private final transient int d;
    private final transient int e;
    private final transient int f;

    public agr(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.b = objArr;
        this.c = objArr2;
        this.d = i2;
        this.e = i;
        this.f = i3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga
    public final agt<E> a() {
        return e().a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final Object[] b() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int c() {
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        Object[] objArr = this.c;
        if (obj == null || objArr == null) {
            return false;
        }
        int b = agj.b(obj);
        while (true) {
            int i = b & this.d;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            b = i + 1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int d() {
        return this.f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg
    public final boolean g() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg
    public final agb<E> h() {
        return agb.b(this.b, this.f);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return e().a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int a(Object[] objArr, int i) {
        System.arraycopy(this.b, 0, objArr, i, this.f);
        return i + this.f;
    }
}
