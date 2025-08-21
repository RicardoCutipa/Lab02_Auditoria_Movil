package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class agd extends agb {
    private final transient int a;
    private final transient int b;
    private final /* synthetic */ agb c;

    public agd(agb agbVar, int i, int i2) {
        this.c = agbVar;
        this.a = i;
        this.b = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.agb, java.util.List
    /* renamed from: a */
    public final agb subList(int i, int i2) {
        afx.a(i, i2, this.b);
        agb agbVar = this.c;
        int i3 = this.a;
        return agbVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final Object[] b() {
        return this.c.b();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int c() {
        return this.c.c() + this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final int d() {
        return this.c.c() + this.a + this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aga
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        afx.a(i, this.b);
        return this.c.get(i + this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }
}
