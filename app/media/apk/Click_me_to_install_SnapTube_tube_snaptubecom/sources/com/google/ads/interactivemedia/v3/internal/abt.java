package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
/* loaded from: classes2.dex */
public final class abt<T> {
    private final Class<? super T> a;
    private final Type b;
    private final int c;

    public abt() {
        Type genericSuperclass = abt.class.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            Type a = xq.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
            this.b = a;
            this.a = (Class<? super T>) xq.b(a);
            this.c = a.hashCode();
            return;
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final Class<? super T> a() {
        return this.a;
    }

    public final Type b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof abt) && xq.a(this.b, ((abt) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return xq.c(this.b);
    }

    public static abt<?> a(Type type) {
        return new abt<>(type);
    }

    public static <T> abt<T> a(Class<T> cls) {
        return new abt<>(cls);
    }

    private abt(Type type) {
        Type a = xq.a((Type) tt.a(type));
        this.b = a;
        this.a = (Class<? super T>) xq.b(a);
        this.c = a.hashCode();
    }
}
