package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Method;
/* loaded from: classes2.dex */
final class za extends yx {
    private final /* synthetic */ Method a;

    public za(Method method) {
        this.a = method;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.yx
    public final <T> T a(Class<T> cls) throws Exception {
        yx.b(cls);
        return (T) this.a.invoke(null, cls, Object.class);
    }
}
