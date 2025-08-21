package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class xr implements Serializable, GenericArrayType {
    private static final long serialVersionUID = 0;
    private final Type a;

    public xr(Type type) {
        this.a = xq.a(type);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof GenericArrayType) && xq.a(this, (GenericArrayType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return xq.c(this.a) + "[]";
    }
}
