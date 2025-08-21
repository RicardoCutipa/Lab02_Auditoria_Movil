package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
/* loaded from: classes2.dex */
final class aab<T> extends xj<T> {
    private final wo a;
    private final xj<T> b;
    private final Type c;

    public aab(wo woVar, xj<T> xjVar, Type type) {
        this.a = woVar;
        this.b = xjVar;
        this.c = type;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final T read(abu abuVar) throws IOException {
        return this.b.read(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final void write(abx abxVar, T t) throws IOException {
        xj<T> xjVar = this.b;
        Type type = this.c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.c) {
            xjVar = this.a.a((abt) abt.a(type));
            if (xjVar instanceof zs) {
                xj<T> xjVar2 = this.b;
                if (!(xjVar2 instanceof zs)) {
                    xjVar = xjVar2;
                }
            }
        }
        xjVar.write(abxVar, t);
    }
}
