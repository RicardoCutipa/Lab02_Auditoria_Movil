package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public final class zp extends xj<Object> {
    public static final xl a = new zq();
    private final wo b;

    public zp(wo woVar) {
        this.b = woVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final Object read(abu abuVar) throws IOException {
        int ordinal = abuVar.f().ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal != 5) {
                    if (ordinal != 6) {
                        if (ordinal != 7) {
                            if (ordinal == 8) {
                                abuVar.j();
                                return null;
                            }
                            throw new IllegalStateException();
                        }
                        return Boolean.valueOf(abuVar.i());
                    }
                    return Double.valueOf(abuVar.k());
                }
                return abuVar.h();
            }
            yo yoVar = new yo();
            abuVar.c();
            while (abuVar.e()) {
                yoVar.put(abuVar.g(), read(abuVar));
            }
            abuVar.d();
            return yoVar;
        }
        ArrayList arrayList = new ArrayList();
        abuVar.a();
        while (abuVar.e()) {
            arrayList.add(read(abuVar));
        }
        abuVar.b();
        return arrayList;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final void write(abx abxVar, Object obj) throws IOException {
        if (obj == null) {
            abxVar.f();
            return;
        }
        xj a2 = this.b.a((Class) obj.getClass());
        if (a2 instanceof zp) {
            abxVar.d();
            abxVar.e();
            return;
        }
        a2.write(abxVar, obj);
    }
}
