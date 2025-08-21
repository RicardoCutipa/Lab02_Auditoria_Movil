package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class abf implements xl {
    private final /* synthetic */ Class a;
    private final /* synthetic */ Class b;
    private final /* synthetic */ xj c;

    public abf(Class cls, Class cls2, xj xjVar) {
        this.a = cls;
        this.b = cls2;
        this.c = xjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        Class<? super T> a = abtVar.a();
        if (a != this.a && a != this.b) {
            return null;
        }
        return this.c;
    }

    public final String toString() {
        return "Factory[type=" + this.a.getName() + "+" + this.b.getName() + ",adapter=" + this.c + "]";
    }
}
