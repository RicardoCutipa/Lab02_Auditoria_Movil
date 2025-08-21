package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;
/* loaded from: classes2.dex */
final class ye implements ys {
    private final /* synthetic */ Type a;

    public ye(xu xuVar, Type type) {
        this.a = type;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ys
    public final Object a() {
        Type type = this.a;
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new xa("Invalid EnumSet type: " + this.a.toString());
        }
        throw new xa("Invalid EnumSet type: " + this.a.toString());
    }
}
