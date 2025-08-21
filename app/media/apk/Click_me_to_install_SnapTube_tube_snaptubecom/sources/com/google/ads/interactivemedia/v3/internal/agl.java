package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class agl<E> extends agb<E> {
    static final agb<Object> a = new agl(new Object[0], 0);
    private final transient Object[] b;
    private final transient int c;

    public agl(Object[] objArr, int i) {
        this.b = objArr;
        this.c = i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agb, com.google.ads.interactivemedia.v3.internal.aga
    public final int a(Object[] objArr, int i) {
        System.arraycopy(this.b, 0, objArr, i, this.c);
        return i + this.c;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final Object[] b() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int c() {
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int d() {
        return this.c;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return false;
    }

    @Override // java.util.List
    public final E get(int i) {
        afx.a(i, this.c);
        return (E) this.b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }
}
