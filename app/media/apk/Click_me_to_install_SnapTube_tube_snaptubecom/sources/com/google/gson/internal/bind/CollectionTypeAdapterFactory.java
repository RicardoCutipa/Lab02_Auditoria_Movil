package com.google.gson.internal.bind;

import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Type;
import java.util.Collection;
import o.b03;
import o.j31;
import o.ja8;
import o.ka8;
import o.pc5;
import o.sw3;
import o.wv3;
/* loaded from: classes2.dex */
public final class CollectionTypeAdapterFactory implements ka8 {
    public final j31 a;

    /* loaded from: classes2.dex */
    public static final class a extends ja8 {
        public final ja8 a;
        public final pc5 b;

        public a(b03 b03Var, Type type, ja8 ja8Var, pc5 pc5Var) {
            this.a = new com.google.gson.internal.bind.a(b03Var, ja8Var, type);
            this.b = pc5Var;
        }

        @Override // o.ja8
        /* renamed from: e */
        public Collection b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            Collection collection = (Collection) this.b.a();
            wv3Var.a();
            while (wv3Var.r()) {
                collection.add(this.a.b(wv3Var));
            }
            wv3Var.g();
            return collection;
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Collection collection) {
            if (collection == null) {
                sw3Var.v();
                return;
            }
            sw3Var.c();
            for (Object obj : collection) {
                this.a.d(sw3Var, obj);
            }
            sw3Var.g();
        }
    }

    public CollectionTypeAdapterFactory(j31 j31Var) {
        this.a = j31Var;
    }

    @Override // o.ka8
    public ja8 a(b03 b03Var, TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type h = C$Gson$Types.h(type, rawType);
        return new a(b03Var, h, b03Var.r(TypeToken.get(h)), this.a.b(typeToken));
    }
}
