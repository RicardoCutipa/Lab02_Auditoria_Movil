package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Type;
import java.util.Collection;
/* loaded from: classes2.dex */
public final class ze implements xl {
    private final xu a;

    public ze(xu xuVar) {
        this.a = xuVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        Type b = abtVar.b();
        Class<? super T> a = abtVar.a();
        if (!Collection.class.isAssignableFrom(a)) {
            return null;
        }
        Type a2 = xq.a(b, (Class<?>) a);
        return new zf(woVar, a2, woVar.a((abt) abt.a(a2)), this.a.a(abtVar));
    }
}
