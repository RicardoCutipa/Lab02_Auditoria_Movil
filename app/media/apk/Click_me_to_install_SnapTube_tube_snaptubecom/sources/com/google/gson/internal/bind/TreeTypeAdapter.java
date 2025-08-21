package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import o.av3;
import o.b03;
import o.bw3;
import o.ja8;
import o.ka8;
import o.s37;
import o.sw3;
import o.wp7;
import o.wv3;
import o.yu3;
import o.zu3;
/* loaded from: classes2.dex */
public final class TreeTypeAdapter extends s37 {
    public final zu3 a;
    public final b03 b;
    public final TypeToken c;
    public final ka8 d;
    public final b e;
    public final boolean f;
    public volatile ja8 g;

    /* loaded from: classes2.dex */
    public static final class SingleTypeFactory implements ka8 {
        public final TypeToken a;
        public final boolean b;
        public final Class c;
        public final zu3 d;

        public SingleTypeFactory(Object obj, TypeToken typeToken, boolean z, Class cls) {
            zu3 zu3Var;
            boolean z2;
            if (obj instanceof zu3) {
                zu3Var = (zu3) obj;
            } else {
                zu3Var = null;
            }
            this.d = zu3Var;
            if (zu3Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            o.a.a(z2);
            this.a = typeToken;
            this.b = z;
            this.c = cls;
        }

        @Override // o.ka8
        public ja8 a(b03 b03Var, TypeToken typeToken) {
            boolean isAssignableFrom;
            TypeToken typeToken2 = this.a;
            if (typeToken2 != null) {
                if (!typeToken2.equals(typeToken) && (!this.b || this.a.getType() != typeToken.getRawType())) {
                    isAssignableFrom = false;
                } else {
                    isAssignableFrom = true;
                }
            } else {
                isAssignableFrom = this.c.isAssignableFrom(typeToken.getRawType());
            }
            if (isAssignableFrom) {
                return new TreeTypeAdapter(null, this.d, b03Var, typeToken, this);
            }
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public final class b implements yu3 {
        public b() {
        }

        @Override // o.yu3
        public Object a(av3 av3Var, Type type) {
            return TreeTypeAdapter.this.b.o(av3Var, type);
        }
    }

    public TreeTypeAdapter(bw3 bw3Var, zu3 zu3Var, b03 b03Var, TypeToken typeToken, ka8 ka8Var, boolean z) {
        this.e = new b();
        this.a = zu3Var;
        this.b = b03Var;
        this.c = typeToken;
        this.d = ka8Var;
        this.f = z;
    }

    private ja8 f() {
        ja8 ja8Var = this.g;
        if (ja8Var == null) {
            ja8 t = this.b.t(this.d, this.c);
            this.g = t;
            return t;
        }
        return ja8Var;
    }

    public static ka8 g(TypeToken typeToken, Object obj) {
        boolean z;
        if (typeToken.getType() == typeToken.getRawType()) {
            z = true;
        } else {
            z = false;
        }
        return new SingleTypeFactory(obj, typeToken, z, null);
    }

    @Override // o.ja8
    public Object b(wv3 wv3Var) {
        if (this.a == null) {
            return f().b(wv3Var);
        }
        av3 a2 = wp7.a(wv3Var);
        if (this.f && a2.m()) {
            return null;
        }
        return this.a.deserialize(a2, this.c.getType(), this.e);
    }

    @Override // o.ja8
    public void d(sw3 sw3Var, Object obj) {
        f().d(sw3Var, obj);
    }

    @Override // o.s37
    public ja8 e() {
        return f();
    }

    public TreeTypeAdapter(bw3 bw3Var, zu3 zu3Var, b03 b03Var, TypeToken typeToken, ka8 ka8Var) {
        this(bw3Var, zu3Var, b03Var, typeToken, ka8Var, true);
    }
}
