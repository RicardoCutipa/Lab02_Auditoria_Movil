package com.google.ads.interactivemedia.v3.internal;

import java.util.Iterator;
/* loaded from: classes2.dex */
final class ags<E> extends agg<E> {
    private final transient E a;
    private transient int b;

    public ags(E e) {
        this.a = (E) afx.a(e);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga
    public final agt<E> a() {
        return agj.a(this.a);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.a.equals(obj);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg
    public final boolean g() {
        if (this.b != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg
    public final agb<E> h() {
        return agb.a(this.a);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int hashCode = this.a.hashCode();
            this.b = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agg, com.google.ads.interactivemedia.v3.internal.aga, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return agj.a(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String obj = this.a.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int a(Object[] objArr, int i) {
        objArr[i] = this.a;
        return i + 1;
    }

    public ags(E e, int i) {
        this.a = e;
        this.b = i;
    }
}
