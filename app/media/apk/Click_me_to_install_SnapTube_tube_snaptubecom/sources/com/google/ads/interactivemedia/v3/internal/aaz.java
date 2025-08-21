package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes2.dex */
final class aaz extends xj<wz> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    /* renamed from: a */
    public final wz read(abu abuVar) throws IOException {
        int ordinal = abuVar.f().ordinal();
        if (ordinal == 0) {
            wx wxVar = new wx();
            abuVar.a();
            while (abuVar.e()) {
                wxVar.a(read(abuVar));
            }
            abuVar.b();
            return wxVar;
        } else if (ordinal == 2) {
            xc xcVar = new xc();
            abuVar.c();
            while (abuVar.e()) {
                xcVar.a(abuVar.g(), read(abuVar));
            }
            abuVar.d();
            return xcVar;
        } else if (ordinal != 5) {
            if (ordinal != 6) {
                if (ordinal != 7) {
                    if (ordinal == 8) {
                        abuVar.j();
                        return xb.a;
                    }
                    throw new IllegalArgumentException();
                }
                return new xe(Boolean.valueOf(abuVar.i()));
            }
            return new xe(new yn(abuVar.h()));
        } else {
            return new xe(abuVar.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.ads.interactivemedia.v3.internal.xj
    /* renamed from: a */
    public final void write(abx abxVar, wz wzVar) throws IOException {
        if (wzVar != null && !(wzVar instanceof xb)) {
            if (wzVar instanceof xe) {
                xe g = wzVar.g();
                if (g.i()) {
                    abxVar.a(g.a());
                    return;
                } else if (g.h()) {
                    abxVar.a(g.f());
                    return;
                } else {
                    abxVar.b(g.b());
                    return;
                }
            }
            boolean z = wzVar instanceof wx;
            if (z) {
                abxVar.b();
                if (z) {
                    Iterator<wz> it2 = ((wx) wzVar).iterator();
                    while (it2.hasNext()) {
                        write(abxVar, it2.next());
                    }
                    abxVar.c();
                    return;
                }
                throw new IllegalStateException("Not a JSON Array: " + wzVar);
            }
            boolean z2 = wzVar instanceof xc;
            if (z2) {
                abxVar.d();
                if (z2) {
                    for (Map.Entry<String, wz> entry : ((xc) wzVar).h()) {
                        abxVar.a(entry.getKey());
                        write(abxVar, entry.getValue());
                    }
                    abxVar.e();
                    return;
                }
                throw new IllegalStateException("Not a JSON Object: " + wzVar);
            }
            throw new IllegalArgumentException("Couldn't write " + wzVar.getClass());
        }
        abxVar.f();
    }
}
