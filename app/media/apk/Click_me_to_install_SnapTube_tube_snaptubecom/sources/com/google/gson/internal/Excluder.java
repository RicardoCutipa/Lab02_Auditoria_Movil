package com.google.gson.internal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o.b03;
import o.j58;
import o.ja8;
import o.ka8;
import o.sw3;
import o.wv3;
import o.yg2;
/* loaded from: classes2.dex */
public final class Excluder implements ka8, Cloneable {
    public static final Excluder g = new Excluder();
    public boolean d;
    public double a = -1.0d;
    public int b = 136;
    public boolean c = true;
    public List e = Collections.emptyList();
    public List f = Collections.emptyList();

    /* loaded from: classes2.dex */
    public class a extends ja8 {
        public ja8 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ b03 d;
        public final /* synthetic */ TypeToken e;

        public a(boolean z, boolean z2, b03 b03Var, TypeToken typeToken) {
            this.b = z;
            this.c = z2;
            this.d = b03Var;
            this.e = typeToken;
        }

        @Override // o.ja8
        public Object b(wv3 wv3Var) {
            if (this.b) {
                wv3Var.C0();
                return null;
            }
            return e().b(wv3Var);
        }

        @Override // o.ja8
        public void d(sw3 sw3Var, Object obj) {
            if (this.c) {
                sw3Var.v();
            } else {
                e().d(sw3Var, obj);
            }
        }

        public final ja8 e() {
            ja8 ja8Var = this.a;
            if (ja8Var == null) {
                ja8 t = this.d.t(Excluder.this, this.e);
                this.a = t;
                return t;
            }
            return ja8Var;
        }
    }

    @Override // o.ka8
    public ja8 a(b03 b03Var, TypeToken typeToken) {
        boolean z;
        boolean z2;
        Class rawType = typeToken.getRawType();
        boolean e = e(rawType);
        if (!e && !f(rawType, true)) {
            z = false;
        } else {
            z = true;
        }
        if (!e && !f(rawType, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2) {
            return null;
        }
        return new a(z2, z, b03Var, typeToken);
    }

    /* renamed from: b */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean c(Class cls, boolean z) {
        if (!e(cls) && !f(cls, z)) {
            return false;
        }
        return true;
    }

    public final boolean e(Class cls) {
        if (this.a != -1.0d && !m((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return true;
        }
        if (!this.c && i(cls)) {
            return true;
        }
        return h(cls);
    }

    public final boolean f(Class cls, boolean z) {
        List list;
        if (z) {
            list = this.e;
        } else {
            list = this.f;
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        j58.a(it2.next());
        throw null;
    }

    public boolean g(Field field, boolean z) {
        List list;
        Expose expose;
        if ((this.b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.a != -1.0d && !m((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.d && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z ? !expose.deserialize() : !expose.serialize()))) {
            return true;
        }
        if ((!this.c && i(field.getType())) || h(field.getType())) {
            return true;
        }
        if (z) {
            list = this.e;
        } else {
            list = this.f;
        }
        if (!list.isEmpty()) {
            new yg2(field);
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                j58.a(it2.next());
                throw null;
            }
            return false;
        }
        return false;
    }

    public final boolean h(Class cls) {
        if (!Enum.class.isAssignableFrom(cls) && !j(cls) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return true;
        }
        return false;
    }

    public final boolean i(Class cls) {
        if (cls.isMemberClass() && !j(cls)) {
            return true;
        }
        return false;
    }

    public final boolean j(Class cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean k(Since since) {
        if (since == null) {
            return true;
        }
        if (this.a >= since.value()) {
            return true;
        }
        return false;
    }

    public final boolean l(Until until) {
        if (until == null) {
            return true;
        }
        if (this.a < until.value()) {
            return true;
        }
        return false;
    }

    public final boolean m(Since since, Until until) {
        if (k(since) && l(until)) {
            return true;
        }
        return false;
    }
}
