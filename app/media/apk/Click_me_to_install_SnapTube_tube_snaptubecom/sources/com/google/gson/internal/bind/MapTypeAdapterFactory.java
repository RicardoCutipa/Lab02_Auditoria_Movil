package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import o.av3;
import o.b03;
import o.j31;
import o.ja8;
import o.ka8;
import o.pc5;
import o.sv3;
import o.sw3;
import o.wp7;
import o.wv3;
import o.xv3;
/* loaded from: classes2.dex */
public final class MapTypeAdapterFactory implements ka8 {
    public final j31 a;
    public final boolean b;

    /* loaded from: classes2.dex */
    public final class a extends ja8 {
        public final ja8 a;
        public final ja8 b;
        public final pc5 c;

        public a(b03 b03Var, Type type, ja8 ja8Var, Type type2, ja8 ja8Var2, pc5 pc5Var) {
            this.a = new com.google.gson.internal.bind.a(b03Var, ja8Var, type);
            this.b = new com.google.gson.internal.bind.a(b03Var, ja8Var2, type2);
            this.c = pc5Var;
        }

        public final String e(av3 av3Var) {
            if (av3Var.o()) {
                sv3 h = av3Var.h();
                if (h.s()) {
                    return String.valueOf(h.p());
                }
                if (h.q()) {
                    return Boolean.toString(h.a());
                }
                if (h.t()) {
                    return h.k();
                }
                throw new AssertionError();
            } else if (av3Var.m()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }

        @Override // o.ja8
        /* renamed from: f */
        public Map b(wv3 wv3Var) {
            JsonToken n0 = wv3Var.n0();
            if (n0 == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            Map map = (Map) this.c.a();
            if (n0 == JsonToken.BEGIN_ARRAY) {
                wv3Var.a();
                while (wv3Var.r()) {
                    wv3Var.a();
                    Object b = this.a.b(wv3Var);
                    if (map.put(b, this.b.b(wv3Var)) == null) {
                        wv3Var.g();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + b);
                    }
                }
                wv3Var.g();
            } else {
                wv3Var.b();
                while (wv3Var.r()) {
                    xv3.a.a(wv3Var);
                    Object b2 = this.a.b(wv3Var);
                    if (map.put(b2, this.b.b(wv3Var)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + b2);
                    }
                }
                wv3Var.k();
            }
            return map;
        }

        @Override // o.ja8
        /* renamed from: g */
        public void d(sw3 sw3Var, Map map) {
            boolean z;
            if (map == null) {
                sw3Var.v();
            } else if (!MapTypeAdapterFactory.this.b) {
                sw3Var.d();
                for (Map.Entry entry : map.entrySet()) {
                    sw3Var.t(String.valueOf(entry.getKey()));
                    this.b.d(sw3Var, entry.getValue());
                }
                sw3Var.k();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z2 = false;
                for (Map.Entry entry2 : map.entrySet()) {
                    av3 c = this.a.c(entry2.getKey());
                    arrayList.add(c);
                    arrayList2.add(entry2.getValue());
                    if (!c.l() && !c.n()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    z2 |= z;
                }
                if (z2) {
                    sw3Var.c();
                    int size = arrayList.size();
                    while (i < size) {
                        sw3Var.c();
                        wp7.b((av3) arrayList.get(i), sw3Var);
                        this.b.d(sw3Var, arrayList2.get(i));
                        sw3Var.g();
                        i++;
                    }
                    sw3Var.g();
                    return;
                }
                sw3Var.d();
                int size2 = arrayList.size();
                while (i < size2) {
                    sw3Var.t(e((av3) arrayList.get(i)));
                    this.b.d(sw3Var, arrayList2.get(i));
                    i++;
                }
                sw3Var.k();
            }
        }
    }

    public MapTypeAdapterFactory(j31 j31Var, boolean z) {
        this.a = j31Var;
        this.b = z;
    }

    @Override // o.ka8
    public ja8 a(b03 b03Var, TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] j = C$Gson$Types.j(type, rawType);
        return new a(b03Var, j[0], b(b03Var, j[0]), j[1], b03Var.r(TypeToken.get(j[1])), this.a.b(typeToken));
    }

    public final ja8 b(b03 b03Var, Type type) {
        if (type != Boolean.TYPE && type != Boolean.class) {
            return b03Var.r(TypeToken.get(type));
        }
        return TypeAdapters.f;
    }
}
