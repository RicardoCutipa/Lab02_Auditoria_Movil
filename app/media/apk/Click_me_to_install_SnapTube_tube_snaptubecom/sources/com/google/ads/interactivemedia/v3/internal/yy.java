package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Method;
/* loaded from: classes2.dex */
final class yy extends yx {
    private final /* synthetic */ Method a;
    private final /* synthetic */ Object b;

    public yy(Method method, Object obj) {
        this.a = method;
        this.b = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.yx
    public final <T> T a(Class<T> cls) throws Exception {
        yx.b(cls);
        return (T) this.a.invoke(this.b, cls);
    }
}
