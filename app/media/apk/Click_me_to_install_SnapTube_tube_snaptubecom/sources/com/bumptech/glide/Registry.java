package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.engine.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o.a54;
import o.cv4;
import o.dv4;
import o.ev4;
import o.fj3;
import o.fv4;
import o.g06;
import o.h32;
import o.hd2;
import o.j32;
import o.jj6;
import o.oj6;
import o.pj6;
import o.q78;
import o.rj6;
import o.sj6;
import o.yj6;
/* loaded from: classes.dex */
public class Registry {
    public final ev4 a;
    public final j32 b;
    public final pj6 c;
    public final sj6 d;
    public final com.bumptech.glide.load.data.b e;
    public final q78 f;
    public final fj3 g;
    public final fv4 h = new fv4();
    public final a54 i = new a54();
    public final g06 j;

    /* loaded from: classes.dex */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    /* loaded from: classes.dex */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<cv4> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* loaded from: classes.dex */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* loaded from: classes.dex */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        g06 e = hd2.e();
        this.j = e;
        this.a = new ev4(e);
        this.b = new j32();
        this.c = new pj6();
        this.d = new sj6();
        this.e = new com.bumptech.glide.load.data.b();
        this.f = new q78();
        this.g = new fj3();
        u(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    public Registry a(Class cls, Class cls2, dv4 dv4Var) {
        this.a.a(cls, cls2, dv4Var);
        return this;
    }

    public Registry b(Class cls, Class cls2, oj6 oj6Var) {
        e("legacy_append", cls, cls2, oj6Var);
        return this;
    }

    public Registry c(Class cls, h32 h32Var) {
        this.b.a(cls, h32Var);
        return this;
    }

    public Registry d(Class cls, rj6 rj6Var) {
        this.d.a(cls, rj6Var);
        return this;
    }

    public Registry e(String str, Class cls, Class cls2, oj6 oj6Var) {
        this.c.a(str, oj6Var, cls, cls2);
        return this;
    }

    public final List f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.c.d(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.e(cls, cls4, cls5, this.c.b(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    public List g() {
        List b = this.g.b();
        if (!b.isEmpty()) {
            return b;
        }
        throw new NoImageHeaderParserException();
    }

    public i h(Class cls, Class cls2, Class cls3) {
        i a = this.i.a(cls, cls2, cls3);
        if (this.i.c(a)) {
            return null;
        }
        if (a == null) {
            List f = f(cls, cls2, cls3);
            if (f.isEmpty()) {
                a = null;
            } else {
                a = new i(cls, cls2, cls3, f, this.j);
            }
            this.i.d(cls, cls2, cls3, a);
        }
        return a;
    }

    public List i(Object obj) {
        return this.a.d(obj);
    }

    public List j(Class cls, Class cls2, Class cls3) {
        List a = this.h.a(cls, cls2, cls3);
        if (a == null) {
            a = new ArrayList();
            for (Class cls4 : this.a.c(cls)) {
                for (Class cls5 : this.c.d(cls4, cls2)) {
                    if (!this.f.b(cls5, cls3).isEmpty() && !a.contains(cls5)) {
                        a.add(cls5);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(a));
        }
        return a;
    }

    public rj6 k(jj6 jj6Var) {
        rj6 b = this.d.b(jj6Var.e());
        if (b != null) {
            return b;
        }
        throw new NoResultEncoderAvailableException(jj6Var.e());
    }

    public com.bumptech.glide.load.data.a l(Object obj) {
        return this.e.a(obj);
    }

    public h32 m(Object obj) {
        h32 b = this.b.b(obj.getClass());
        if (b != null) {
            return b;
        }
        throw new NoSourceEncoderAvailableException(obj.getClass());
    }

    public boolean n(jj6 jj6Var) {
        if (this.d.b(jj6Var.e()) != null) {
            return true;
        }
        return false;
    }

    public Registry o(Class cls, Class cls2, dv4 dv4Var) {
        this.a.f(cls, cls2, dv4Var);
        return this;
    }

    public Registry p(String str, Class cls, Class cls2, oj6 oj6Var) {
        this.c.e(str, oj6Var, cls, cls2);
        return this;
    }

    public Registry q(ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    public Registry r(a.InterfaceC0063a interfaceC0063a) {
        this.e.b(interfaceC0063a);
        return this;
    }

    public Registry s(Class cls, Class cls2, yj6 yj6Var) {
        this.f.c(cls, cls2, yj6Var);
        return this;
    }

    public Registry t(Class cls, Class cls2, dv4 dv4Var) {
        this.a.g(cls, cls2, dv4Var);
        return this;
    }

    public final Registry u(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add((String) it2.next());
        }
        arrayList.add("legacy_append");
        this.c.f(arrayList);
        return this;
    }
}
