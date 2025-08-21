package com.mbridge.msdk.foundation.same.net;
/* loaded from: classes3.dex */
public final class k<T> {
    public com.mbridge.msdk.foundation.same.net.b.a a;
    public com.mbridge.msdk.foundation.same.net.f.c b;
    public T c;

    private k(T t, com.mbridge.msdk.foundation.same.net.f.c cVar) {
        this.a = null;
        this.c = t;
        this.b = cVar;
    }

    public static <T> k<T> a(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        return new k<>(aVar);
    }

    public static <T> k<T> a(T t, com.mbridge.msdk.foundation.same.net.f.c cVar) {
        return new k<>(t, cVar);
    }

    private k(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        this.b = null;
        this.c = null;
        this.a = aVar;
    }
}
