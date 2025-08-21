package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class abe implements xl {
    private final /* synthetic */ Class a;
    private final /* synthetic */ Class b;
    private final /* synthetic */ xj c;

    public abe(Class cls, Class cls2, xj xjVar) {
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
        return "Factory[type=" + this.b.getName() + "+" + this.a.getName() + ",adapter=" + this.c + "]";
    }
}
