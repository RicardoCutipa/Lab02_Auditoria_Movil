package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.b;
/* loaded from: classes2.dex */
public final class r<T> {
    public final T a;
    public final b.a b;
    public final z c;
    public boolean d;

    /* loaded from: classes2.dex */
    public interface a {
        void a(z zVar);
    }

    /* loaded from: classes2.dex */
    public interface b<T> {
        void a(T t);
    }

    private r(T t, b.a aVar) {
        this.d = false;
        this.a = t;
        this.b = aVar;
        this.c = null;
    }

    public static <T> r<T> a(T t, b.a aVar) {
        return new r<>(t, aVar);
    }

    public static <T> r<T> a(z zVar) {
        return new r<>(zVar);
    }

    public final boolean a() {
        return this.c == null;
    }

    private r(z zVar) {
        this.d = false;
        this.a = null;
        this.b = null;
        this.c = zVar;
    }
}
