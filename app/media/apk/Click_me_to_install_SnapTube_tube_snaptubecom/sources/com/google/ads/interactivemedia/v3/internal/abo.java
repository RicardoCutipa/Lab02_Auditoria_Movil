package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.Enum;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
final class abo<T extends Enum<T>> extends xj<T> {
    private final Map<String, T> a = new HashMap();
    private final Map<T, String> b = new HashMap();

    public abo(Class<T> cls) {
        T[] enumConstants;
        try {
            for (T t : cls.getEnumConstants()) {
                String name = t.name();
                xn xnVar = (xn) cls.getField(name).getAnnotation(xn.class);
                if (xnVar != null) {
                    name = xnVar.a();
                    for (String str : xnVar.b()) {
                        this.a.put(str, t);
                    }
                }
                this.a.put(name, t);
                this.b.put(t, name);
            }
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Object read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        return this.a.get(abuVar.h());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Object obj) throws IOException {
        String str;
        Enum r3 = (Enum) obj;
        if (r3 == null) {
            str = null;
        } else {
            str = this.b.get(r3);
        }
        abxVar.b(str);
    }
}
