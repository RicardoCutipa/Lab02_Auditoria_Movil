package com.google.gson.internal.bind;

import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import o.b03;
import o.ja8;
import o.ka8;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class ArrayTypeAdapter extends ja8 {
    public static final ka8 c = new ka8() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // o.ka8
        public ja8 a(b03 b03Var, TypeToken typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type g = C$Gson$Types.g(type);
            return new ArrayTypeAdapter(b03Var, b03Var.r(TypeToken.get(g)), C$Gson$Types.k(g));
        }
    };
    public final Class a;
    public final ja8 b;

    public ArrayTypeAdapter(b03 b03Var, ja8 ja8Var, Class cls) {
        this.b = new a(b03Var, ja8Var, cls);
        this.a = cls;
    }

    @Override // o.ja8
    public Object b(wv3 wv3Var) {
        if (wv3Var.n0() == JsonToken.NULL) {
            wv3Var.d0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        wv3Var.a();
        while (wv3Var.r()) {
            arrayList.add(this.b.b(wv3Var));
        }
        wv3Var.g();
        int size = arrayList.size();
        if (this.a.isPrimitive()) {
            Object newInstance = Array.newInstance(this.a, size);
            for (int i = 0; i < size; i++) {
                Array.set(newInstance, i, arrayList.get(i));
            }
            return newInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance(this.a, size));
    }

    @Override // o.ja8
    public void d(sw3 sw3Var, Object obj) {
        if (obj == null) {
            sw3Var.v();
            return;
        }
        sw3Var.c();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.b.d(sw3Var, Array.get(obj, i));
        }
        sw3Var.g();
    }
}
