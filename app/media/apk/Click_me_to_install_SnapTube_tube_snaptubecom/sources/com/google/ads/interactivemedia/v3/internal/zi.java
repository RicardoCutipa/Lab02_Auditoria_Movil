package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class zi implements xl {
    private final xu a;

    public zi(xu xuVar) {
        this.a = xuVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xl
    public final <T> xj<T> a(wo woVar, abt<T> abtVar) {
        xm xmVar = (xm) abtVar.a().getAnnotation(xm.class);
        if (xmVar == null) {
            return null;
        }
        return (xj<T>) a(this.a, woVar, abtVar, xmVar);
    }

    public static xj<?> a(xu xuVar, wo woVar, abt<?> abtVar, xm xmVar) {
        xj<?> zyVar;
        Object a = xuVar.a(abt.a((Class) xmVar.a())).a();
        if (a instanceof xj) {
            zyVar = (xj) a;
        } else if (a instanceof xl) {
            zyVar = ((xl) a).a(woVar, abtVar);
        } else {
            boolean z = a instanceof xg;
            if (!z && !(a instanceof wy)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a.getClass().getName() + " as a @JsonAdapter for " + abtVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            zyVar = new zy<>(z ? (xg) a : null, a instanceof wy ? (wy) a : null, woVar, abtVar, null);
        }
        return (zyVar == null || !xmVar.b()) ? zyVar : zyVar.nullSafe();
    }
}
