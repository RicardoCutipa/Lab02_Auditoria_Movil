package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Type;
import java.util.Map;
/* loaded from: classes2.dex */
public final class zn implements xl {
    final boolean a;
    private final xu b;

    public zn(xu xuVar, boolean z) {
        this.b = xuVar;
        this.a = z;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        xj<Boolean> xjVar;
        Type b = abtVar.b();
        if (!Map.class.isAssignableFrom(abtVar.a())) {
            return null;
        }
        Type[] b2 = xq.b(b, xq.b(b));
        Type type = b2[0];
        if (type != Boolean.TYPE && type != Boolean.class) {
            xjVar = woVar.a((abt) abt.a(type));
        } else {
            xjVar = aac.c;
        }
        return new zo(this, woVar, b2[0], xjVar, b2[1], woVar.a((abt) abt.a(b2[1])), this.b.a(abtVar));
    }
}
