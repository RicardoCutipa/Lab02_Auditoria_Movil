package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class abb implements xl {
    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        Class a = abtVar.a();
        if (Enum.class.isAssignableFrom(a) && a != Enum.class) {
            if (!a.isEnum()) {
                a = (Class<? super Object>) a.getSuperclass();
            }
            return new abo(a);
        }
        return null;
    }
}
