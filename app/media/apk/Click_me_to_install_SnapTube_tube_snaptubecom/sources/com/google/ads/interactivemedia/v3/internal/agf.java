package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import java.util.Map;
/* loaded from: classes2.dex */
final class agf implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object[] a;
    private final Object[] b;

    public agf(age<?, ?> ageVar) {
        this.a = new Object[ageVar.size()];
        this.b = new Object[ageVar.size()];
        agt<Map.Entry<?, ?>> it2 = ageVar.entrySet().iterator();
        int i = 0;
        while (it2.hasNext()) {
            Map.Entry<?, ?> next = it2.next();
            this.a[i] = next.getKey();
            this.b[i] = next.getValue();
            i++;
        }
    }

    public final Object readResolve() {
        agj agjVar = new agj(this.a.length);
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i < objArr.length) {
                agjVar.b(objArr[i], this.b[i]);
                i++;
            } else {
                return agjVar.a();
            }
        }
    }
}
