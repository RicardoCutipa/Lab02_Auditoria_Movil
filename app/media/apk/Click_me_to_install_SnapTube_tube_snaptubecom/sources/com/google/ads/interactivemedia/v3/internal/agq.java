package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class agq extends agb<Object> {
    private final transient Object[] a;
    private final transient int b;
    private final transient int c;

    public agq(Object[] objArr, int i, int i2) {
        this.a = objArr;
        this.b = i;
        this.c = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        afx.a(i, this.c);
        return this.a[(i * 2) + this.b];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }
}
