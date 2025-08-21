package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
public final class zy<T> extends xj<T> {
    private final xg<T> a;
    private final wy<T> b;
    private final wo c;
    private final abt<T> d;
    private final xl e;
    private final zz f = new zz(this, (byte) 0);
    private xj<T> g;

    public zy(xg<T> xgVar, wy<T> wyVar, wo woVar, abt<T> abtVar, xl xlVar) {
        this.a = xgVar;
        this.b = wyVar;
        this.c = woVar;
        this.d = abtVar;
        this.e = xlVar;
    }

    private final xj<T> a() {
        xj<T> xjVar = this.g;
        if (xjVar != null) {
            return xjVar;
        }
        xj<T> a = this.c.a(this.e, this.d);
        this.g = a;
        return a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final T read(abu abuVar) throws IOException {
        if (this.b == null) {
            return a().read(abuVar);
        }
        if (yu.a(abuVar) instanceof xb) {
            return null;
        }
        try {
            return this.b.a();
        } catch (xd e) {
            throw e;
        } catch (Exception e2) {
            throw new xd(e2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.ads.interactivemedia.v3.internal.xf, com.google.ads.interactivemedia.v3.internal.zz] */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final void write(abx abxVar, T t) throws IOException {
        xg<T> xgVar = this.a;
        if (xgVar == null) {
            a().write(abxVar, t);
        } else if (t == null) {
            abxVar.f();
        } else {
            yu.a(xgVar.a(t, this.d.b(), this.f), abxVar);
        }
    }

    public static xl a(abt<?> abtVar, Object obj) {
        return new aaa(obj, abtVar, abtVar.b() == abtVar.a(), null);
    }
}
