package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Type;
/* loaded from: classes2.dex */
final class ya implements ys {
    private final yx a = yx.a();
    private final /* synthetic */ Class b;
    private final /* synthetic */ Type c;

    public ya(xu xuVar, Class cls, Type type) {
        this.b = cls;
        this.c = type;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ys
    public final Object a() {
        try {
            return this.a.a(this.b);
        } catch (Exception e) {
            throw new RuntimeException("Unable to invoke no-args constructor for " + this.c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
        }
    }
}
