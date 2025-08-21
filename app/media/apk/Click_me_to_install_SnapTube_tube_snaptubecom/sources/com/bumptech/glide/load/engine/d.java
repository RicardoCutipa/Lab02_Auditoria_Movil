package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DecodeJob;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.cv4;
import o.h32;
import o.jd8;
import o.jj6;
import o.nt;
import o.pj5;
import o.rj6;
import o.vm1;
import o.w78;
import o.xm1;
import o.yx3;
/* loaded from: classes.dex */
public final class d {
    public final List a = new ArrayList();
    public final List b = new ArrayList();
    public com.bumptech.glide.c c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public DecodeJob.e h;
    public pj5 i;
    public Map j;
    public Class k;
    public boolean l;
    public boolean m;
    public yx3 n;

    /* renamed from: o  reason: collision with root package name */
    public Priority f78o;
    public xm1 p;
    public boolean q;
    public boolean r;

    public void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.f78o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    public nt b() {
        return this.c.b();
    }

    public List c() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List g = g();
            int size = g.size();
            for (int i = 0; i < size; i++) {
                cv4.a aVar = (cv4.a) g.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add(aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public vm1 d() {
        return this.h.a();
    }

    public xm1 e() {
        return this.p;
    }

    public int f() {
        return this.f;
    }

    public List g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List i = this.c.i().i(this.d);
            int size = i.size();
            for (int i2 = 0; i2 < size; i2++) {
                cv4.a b = ((cv4) i.get(i2)).b(this.d, this.e, this.f, this.i);
                if (b != null) {
                    this.a.add(b);
                }
            }
        }
        return this.a;
    }

    public i h(Class cls) {
        return this.c.i().h(cls, this.g, this.k);
    }

    public Class i() {
        return this.d.getClass();
    }

    public List j(File file) {
        return this.c.i().i(file);
    }

    public pj5 k() {
        return this.i;
    }

    public Priority l() {
        return this.f78o;
    }

    public List m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    public rj6 n(jj6 jj6Var) {
        return this.c.i().k(jj6Var);
    }

    public com.bumptech.glide.load.data.a o(Object obj) {
        return this.c.i().l(obj);
    }

    public yx3 p() {
        return this.n;
    }

    public h32 q(Object obj) {
        return this.c.i().m(obj);
    }

    public Class r() {
        return this.k;
    }

    public w78 s(Class cls) {
        w78 w78Var = (w78) this.j.get(cls);
        if (w78Var == null) {
            Iterator it2 = this.j.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    w78Var = (w78) entry.getValue();
                    break;
                }
            }
        }
        if (w78Var == null) {
            if (this.j.isEmpty() && this.q) {
                throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
            }
            return jd8.a();
        }
        return w78Var;
    }

    public int t() {
        return this.e;
    }

    public boolean u(Class cls) {
        if (h(cls) != null) {
            return true;
        }
        return false;
    }

    public void v(com.bumptech.glide.c cVar, Object obj, yx3 yx3Var, int i, int i2, xm1 xm1Var, Class cls, Class cls2, Priority priority, pj5 pj5Var, Map map, boolean z, boolean z2, DecodeJob.e eVar) {
        this.c = cVar;
        this.d = obj;
        this.n = yx3Var;
        this.e = i;
        this.f = i2;
        this.p = xm1Var;
        this.g = cls;
        this.h = eVar;
        this.k = cls2;
        this.f78o = priority;
        this.i = pj5Var;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    public boolean w(jj6 jj6Var) {
        return this.c.i().n(jj6Var);
    }

    public boolean x() {
        return this.r;
    }

    public boolean y(yx3 yx3Var) {
        List g = g();
        int size = g.size();
        for (int i = 0; i < size; i++) {
            if (((cv4.a) g.get(i)).a.equals(yx3Var)) {
                return true;
            }
        }
        return false;
    }
}
