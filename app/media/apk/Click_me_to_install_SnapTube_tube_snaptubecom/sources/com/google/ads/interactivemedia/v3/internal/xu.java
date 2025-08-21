package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
/* loaded from: classes2.dex */
public final class xu {
    private final Map<Type, ww<?>> a;
    private final abr b = abr.a();

    public xu(Map<Type, ww<?>> map) {
        this.a = map;
    }

    public final <T> ys<T> a(abt<T> abtVar) {
        ys<T> ysVar;
        Type b = abtVar.b();
        Class<? super T> a = abtVar.a();
        ww<?> wwVar = this.a.get(b);
        if (wwVar != null) {
            return new xv(this, wwVar, b);
        }
        ww<?> wwVar2 = this.a.get(a);
        if (wwVar2 != null) {
            return new yb(this, wwVar2, b);
        }
        ys<T> a2 = a(a);
        if (a2 != null) {
            return a2;
        }
        if (Collection.class.isAssignableFrom(a)) {
            if (SortedSet.class.isAssignableFrom(a)) {
                ysVar = new yd(this);
            } else if (EnumSet.class.isAssignableFrom(a)) {
                ysVar = new ye(this, b);
            } else if (Set.class.isAssignableFrom(a)) {
                ysVar = new yf(this);
            } else if (Queue.class.isAssignableFrom(a)) {
                ysVar = new yg(this);
            } else {
                ysVar = new yh(this);
            }
        } else if (!Map.class.isAssignableFrom(a)) {
            ysVar = null;
        } else if (ConcurrentNavigableMap.class.isAssignableFrom(a)) {
            ysVar = new yi(this);
        } else if (ConcurrentMap.class.isAssignableFrom(a)) {
            ysVar = new xw(this);
        } else if (SortedMap.class.isAssignableFrom(a)) {
            ysVar = new xx(this);
        } else if ((b instanceof ParameterizedType) && !String.class.isAssignableFrom(abt.a(((ParameterizedType) b).getActualTypeArguments()[0]).a())) {
            ysVar = new xy(this);
        } else {
            ysVar = new xz(this);
        }
        return ysVar != null ? ysVar : new ya(this, a, b);
    }

    public final String toString() {
        return this.a.toString();
    }

    private final <T> ys<T> a(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                this.b.a(declaredConstructor);
            }
            return new yc(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
