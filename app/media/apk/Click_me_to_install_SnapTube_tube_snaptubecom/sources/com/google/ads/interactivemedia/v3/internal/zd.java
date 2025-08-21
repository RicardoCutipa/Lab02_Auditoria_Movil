package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
/* loaded from: classes2.dex */
final class zd implements xl {
    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        Type componentType;
        Type b = abtVar.b();
        boolean z = b instanceof GenericArrayType;
        if (!z && (!(b instanceof Class) || !((Class) b).isArray())) {
            return null;
        }
        if (z) {
            componentType = ((GenericArrayType) b).getGenericComponentType();
        } else {
            componentType = ((Class) b).getComponentType();
        }
        return new zc(woVar, woVar.a((abt) abt.a(componentType)), xq.b(componentType));
    }
}
