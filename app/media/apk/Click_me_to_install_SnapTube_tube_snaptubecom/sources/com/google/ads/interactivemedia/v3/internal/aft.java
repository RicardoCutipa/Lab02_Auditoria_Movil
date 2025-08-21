package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class aft implements xl {
    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        Class a = abtVar.a();
        afs afsVar = (afs) a.getAnnotation(afs.class);
        if (afsVar != null && a != afsVar.a()) {
            return woVar.a(afsVar.a());
        }
        return null;
    }
}
