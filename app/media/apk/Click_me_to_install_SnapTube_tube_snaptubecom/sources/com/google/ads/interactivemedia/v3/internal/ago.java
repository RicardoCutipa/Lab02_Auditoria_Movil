package com.google.ads.interactivemedia.v3.internal;

import java.util.AbstractMap;
/* loaded from: classes2.dex */
final class ago extends agb {
    private final /* synthetic */ agn a;

    public ago(agn agnVar) {
        this.a = agnVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        int i2;
        Object[] objArr;
        int i3;
        Object[] objArr2;
        int i4;
        i2 = this.a.d;
        afx.a(i, i2);
        objArr = this.a.b;
        int i5 = i * 2;
        i3 = this.a.c;
        Object obj = objArr[i3 + i5];
        objArr2 = this.a.b;
        i4 = this.a.c;
        return new AbstractMap.SimpleImmutableEntry(obj, objArr2[i5 + (i4 ^ 1)]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i;
        i = this.a.d;
        return i;
    }
}
