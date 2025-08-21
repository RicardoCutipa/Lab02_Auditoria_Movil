package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class abc implements xl {
    private final /* synthetic */ abt a;
    private final /* synthetic */ xj b;

    public abc(abt abtVar, xj xjVar) {
        this.a = abtVar;
        this.b = xjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        if (abtVar.equals(this.a)) {
            return this.b;
        }
        return null;
    }
}
