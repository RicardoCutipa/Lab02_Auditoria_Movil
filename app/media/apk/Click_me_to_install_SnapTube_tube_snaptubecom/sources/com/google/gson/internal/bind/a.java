package com.google.gson.internal.bind;

import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import o.b03;
import o.ja8;
import o.s37;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class a extends ja8 {
    public final b03 a;
    public final ja8 b;
    public final Type c;

    public a(b03 b03Var, ja8 ja8Var, Type type) {
        this.a = b03Var;
        this.b = ja8Var;
        this.c = type;
    }

    public static Type e(Type type, Object obj) {
        if (obj != null) {
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return obj.getClass();
            }
            return type;
        }
        return type;
    }

    public static boolean f(ja8 ja8Var) {
        ja8 e;
        while ((ja8Var instanceof s37) && (e = ((s37) ja8Var).e()) != ja8Var) {
            ja8Var = e;
        }
        return ja8Var instanceof ReflectiveTypeAdapterFactory.b;
    }

    @Override // o.ja8
    public Object b(wv3 wv3Var) {
        return this.b.b(wv3Var);
    }

    @Override // o.ja8
    public void d(sw3 sw3Var, Object obj) {
        ja8 ja8Var = this.b;
        Type e = e(this.c, obj);
        if (e != this.c) {
            ja8Var = this.a.r(TypeToken.get(e));
            if ((ja8Var instanceof ReflectiveTypeAdapterFactory.b) && !f(this.b)) {
                ja8Var = this.b;
            }
        }
        ja8Var.d(sw3Var, obj);
    }
}
