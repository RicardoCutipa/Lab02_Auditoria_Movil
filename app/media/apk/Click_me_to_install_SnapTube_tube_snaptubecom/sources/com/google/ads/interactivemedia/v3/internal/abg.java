package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class abg implements xl {
    final /* synthetic */ xj a;
    private final /* synthetic */ Class b;

    public abg(Class cls, xj xjVar) {
        this.b = cls;
        this.a = xjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T2> xj<T2> a(wo woVar, abt<T2> abtVar) {
        Class<? super T2> a = abtVar.a();
        if (!this.b.isAssignableFrom(a)) {
            return null;
        }
        return new abh(this, a);
    }

    public final String toString() {
        return "Factory[typeHierarchy=" + this.b.getName() + ",adapter=" + this.a + "]";
    }
}
