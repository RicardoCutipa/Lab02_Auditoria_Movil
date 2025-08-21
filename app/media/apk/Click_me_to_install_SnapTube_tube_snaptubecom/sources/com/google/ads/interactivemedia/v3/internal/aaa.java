package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class aaa implements xl {
    private final abt<?> a;
    private final boolean b;
    private final Class<?> c;
    private final xg<?> d;
    private final wy<?> e;

    public aaa(Object obj, abt<?> abtVar, boolean z, Class<?> cls) {
        xg<?> xgVar;
        wy<?> wyVar;
        boolean z2;
        if (obj instanceof xg) {
            xgVar = (xg) obj;
        } else {
            xgVar = null;
        }
        this.d = xgVar;
        if (obj instanceof wy) {
            wyVar = (wy) obj;
        } else {
            wyVar = null;
        }
        this.e = wyVar;
        if (xgVar == null && wyVar == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        tt.a(z2);
        this.a = abtVar;
        this.b = z;
        this.c = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        boolean isAssignableFrom;
        abt<?> abtVar2 = this.a;
        if (abtVar2 != null) {
            if (!abtVar2.equals(abtVar) && (!this.b || this.a.b() != abtVar.a())) {
                isAssignableFrom = false;
            } else {
                isAssignableFrom = true;
            }
        } else {
            isAssignableFrom = this.c.isAssignableFrom(abtVar.a());
        }
        if (isAssignableFrom) {
            return new zy(this.d, this.e, woVar, abtVar, this);
        }
        return null;
    }
}
