package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.a;
import com.bumptech.glide.load.engine.f;
import java.util.List;
import java.util.Map;
import o.cx2;
import o.cy2;
import o.g88;
import o.kk3;
import o.mu8;
import o.nt;
import o.xi6;
/* loaded from: classes.dex */
public class c extends ContextWrapper {
    public static final g88 k = new cx2();
    public final nt a;
    public final cy2.b b;
    public final kk3 c;
    public final a.InterfaceC0060a d;
    public final List e;
    public final Map f;
    public final f g;
    public final d h;
    public final int i;
    public xi6 j;

    public c(Context context, nt ntVar, cy2.b bVar, kk3 kk3Var, a.InterfaceC0060a interfaceC0060a, Map map, List list, f fVar, d dVar, int i) {
        super(context.getApplicationContext());
        this.a = ntVar;
        this.c = kk3Var;
        this.d = interfaceC0060a;
        this.e = list;
        this.f = map;
        this.g = fVar;
        this.h = dVar;
        this.i = i;
        this.b = cy2.a(bVar);
    }

    public mu8 a(ImageView imageView, Class cls) {
        return this.c.a(imageView, cls);
    }

    public nt b() {
        return this.a;
    }

    public List c() {
        return this.e;
    }

    public synchronized xi6 d() {
        try {
            if (this.j == null) {
                this.j = (xi6) this.d.build().V();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    public g88 e(Class cls) {
        g88 g88Var = (g88) this.f.get(cls);
        if (g88Var == null) {
            for (Map.Entry entry : this.f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    g88Var = (g88) entry.getValue();
                }
            }
        }
        if (g88Var == null) {
            return k;
        }
        return g88Var;
    }

    public f f() {
        return this.g;
    }

    public d g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public Registry i() {
        return (Registry) this.b.get();
    }
}
