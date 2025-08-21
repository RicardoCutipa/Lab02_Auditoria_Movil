package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Method;
/* loaded from: classes2.dex */
final class yz extends yx {
    private final /* synthetic */ Method a;
    private final /* synthetic */ int b;

    public yz(Method method, int i) {
        this.a = method;
        this.b = i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.yx
    public final <T> T a(Class<T> cls) throws Exception {
        yx.b(cls);
        return (T) this.a.invoke(null, cls, Integer.valueOf(this.b));
    }
}
