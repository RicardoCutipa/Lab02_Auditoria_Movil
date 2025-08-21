package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.h;
import java.util.Map;
import java.util.concurrent.Executor;
import o.aq4;
import o.g06;
import o.hd2;
import o.jj6;
import o.mj6;
import o.pj5;
import o.r32;
import o.s32;
import o.t32;
import o.vm1;
import o.w16;
import o.wm1;
import o.xa4;
import o.xj6;
import o.xm1;
import o.xx2;
import o.yx3;
import o.zt3;
/* loaded from: classes.dex */
public class f implements r32, aq4.a, h.a {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final zt3 a;
    public final t32 b;
    public final aq4 c;
    public final b d;
    public final xj6 e;
    public final c f;
    public final a g;
    public final com.bumptech.glide.load.engine.a h;

    /* loaded from: classes.dex */
    public static class a {
        public final DecodeJob.e a;
        public final g06 b = hd2.d(150, new C0067a());
        public int c;

        /* renamed from: com.bumptech.glide.load.engine.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0067a implements hd2.d {
            public C0067a() {
            }

            @Override // o.hd2.d
            /* renamed from: a */
            public DecodeJob create() {
                a aVar = a.this;
                return new DecodeJob(aVar.a, aVar.b);
            }
        }

        public a(DecodeJob.e eVar) {
            this.a = eVar;
        }

        public DecodeJob a(com.bumptech.glide.c cVar, Object obj, s32 s32Var, yx3 yx3Var, int i, int i2, Class cls, Class cls2, Priority priority, xm1 xm1Var, Map map, boolean z, boolean z2, boolean z3, pj5 pj5Var, DecodeJob.b bVar) {
            DecodeJob decodeJob = (DecodeJob) w16.d((DecodeJob) this.b.a());
            int i3 = this.c;
            this.c = i3 + 1;
            return decodeJob.o(cVar, obj, s32Var, yx3Var, i, i2, cls, cls2, priority, xm1Var, map, z, z2, z3, pj5Var, bVar, i3);
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final xx2 a;
        public final xx2 b;
        public final xx2 c;
        public final xx2 d;
        public final r32 e;
        public final h.a f;
        public final g06 g = hd2.d(150, new a());

        /* loaded from: classes.dex */
        public class a implements hd2.d {
            public a() {
            }

            @Override // o.hd2.d
            /* renamed from: a */
            public g create() {
                b bVar = b.this;
                return new g(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(xx2 xx2Var, xx2 xx2Var2, xx2 xx2Var3, xx2 xx2Var4, r32 r32Var, h.a aVar) {
            this.a = xx2Var;
            this.b = xx2Var2;
            this.c = xx2Var3;
            this.d = xx2Var4;
            this.e = r32Var;
            this.f = aVar;
        }

        public g a(yx3 yx3Var, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((g) w16.d((g) this.g.a())).l(yx3Var, z, z2, z3, z4);
        }
    }

    /* loaded from: classes.dex */
    public static class c implements DecodeJob.e {
        public final vm1.a a;
        public volatile vm1 b;

        public c(vm1.a aVar) {
            this.a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public vm1 a() {
            if (this.b == null) {
                synchronized (this) {
                    try {
                        if (this.b == null) {
                            this.b = this.a.build();
                        }
                        if (this.b == null) {
                            this.b = new wm1();
                        }
                    } finally {
                    }
                }
            }
            return this.b;
        }
    }

    /* loaded from: classes.dex */
    public class d {
        public final g a;
        public final mj6 b;

        public d(mj6 mj6Var, g gVar) {
            this.b = mj6Var;
            this.a = gVar;
        }

        public void a() {
            synchronized (f.this) {
                this.a.r(this.b);
            }
        }
    }

    public f(aq4 aq4Var, vm1.a aVar, xx2 xx2Var, xx2 xx2Var2, xx2 xx2Var3, xx2 xx2Var4, boolean z) {
        this(aq4Var, aVar, xx2Var, xx2Var2, xx2Var3, xx2Var4, null, null, null, null, null, null, z);
    }

    public static void j(String str, long j, yx3 yx3Var) {
        Log.v("Engine", str + " in " + xa4.a(j) + "ms, key: " + yx3Var);
    }

    @Override // o.aq4.a
    public void a(jj6 jj6Var) {
        this.e.a(jj6Var, true);
    }

    @Override // o.r32
    public synchronized void b(g gVar, yx3 yx3Var) {
        this.a.d(yx3Var, gVar);
    }

    @Override // com.bumptech.glide.load.engine.h.a
    public void c(yx3 yx3Var, h hVar) {
        this.h.d(yx3Var);
        if (hVar.f()) {
            this.c.b(yx3Var, hVar);
        } else {
            this.e.a(hVar, false);
        }
    }

    @Override // o.r32
    public synchronized void d(g gVar, yx3 yx3Var, h hVar) {
        if (hVar != null) {
            try {
                if (hVar.f()) {
                    this.h.a(yx3Var, hVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.d(yx3Var, gVar);
    }

    public final h e(yx3 yx3Var) {
        jj6 e = this.c.e(yx3Var);
        if (e == null) {
            return null;
        }
        if (e instanceof h) {
            return (h) e;
        }
        return new h(e, true, true, yx3Var, this);
    }

    public d f(com.bumptech.glide.c cVar, Object obj, yx3 yx3Var, int i2, int i3, Class cls, Class cls2, Priority priority, xm1 xm1Var, Map map, boolean z, boolean z2, pj5 pj5Var, boolean z3, boolean z4, boolean z5, boolean z6, mj6 mj6Var, Executor executor) {
        long b2 = i ? xa4.b() : 0L;
        s32 a2 = this.b.a(obj, yx3Var, i2, i3, map, cls, cls2, pj5Var);
        synchronized (this) {
            try {
                h i4 = i(a2, z3, b2);
                if (i4 == null) {
                    return l(cVar, obj, yx3Var, i2, i3, cls, cls2, priority, xm1Var, map, z, z2, pj5Var, z3, z4, z5, z6, mj6Var, executor, a2, b2);
                }
                mj6Var.b(i4, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final h g(yx3 yx3Var) {
        h e = this.h.e(yx3Var);
        if (e != null) {
            e.b();
        }
        return e;
    }

    public final h h(yx3 yx3Var) {
        h e = e(yx3Var);
        if (e != null) {
            e.b();
            this.h.a(yx3Var, e);
        }
        return e;
    }

    public final h i(s32 s32Var, boolean z, long j) {
        if (!z) {
            return null;
        }
        h g = g(s32Var);
        if (g != null) {
            if (i) {
                j("Loaded resource from active resources", j, s32Var);
            }
            return g;
        }
        h h = h(s32Var);
        if (h == null) {
            return null;
        }
        if (i) {
            j("Loaded resource from cache", j, s32Var);
        }
        return h;
    }

    public void k(jj6 jj6Var) {
        if (jj6Var instanceof h) {
            ((h) jj6Var).g();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    public final d l(com.bumptech.glide.c cVar, Object obj, yx3 yx3Var, int i2, int i3, Class cls, Class cls2, Priority priority, xm1 xm1Var, Map map, boolean z, boolean z2, pj5 pj5Var, boolean z3, boolean z4, boolean z5, boolean z6, mj6 mj6Var, Executor executor, s32 s32Var, long j) {
        g a2 = this.a.a(s32Var, z6);
        if (a2 != null) {
            a2.a(mj6Var, executor);
            if (i) {
                j("Added to existing load", j, s32Var);
            }
            return new d(mj6Var, a2);
        }
        g a3 = this.d.a(s32Var, z3, z4, z5, z6);
        DecodeJob a4 = this.g.a(cVar, obj, s32Var, yx3Var, i2, i3, cls, cls2, priority, xm1Var, map, z, z2, z6, pj5Var, a3);
        this.a.c(s32Var, a3);
        a3.a(mj6Var, executor);
        a3.s(a4);
        if (i) {
            j("Started new load", j, s32Var);
        }
        return new d(mj6Var, a3);
    }

    public f(aq4 aq4Var, vm1.a aVar, xx2 xx2Var, xx2 xx2Var2, xx2 xx2Var3, xx2 xx2Var4, zt3 zt3Var, t32 t32Var, com.bumptech.glide.load.engine.a aVar2, b bVar, a aVar3, xj6 xj6Var, boolean z) {
        this.c = aq4Var;
        c cVar = new c(aVar);
        this.f = cVar;
        com.bumptech.glide.load.engine.a aVar4 = aVar2 == null ? new com.bumptech.glide.load.engine.a(z) : aVar2;
        this.h = aVar4;
        aVar4.f(this);
        this.b = t32Var == null ? new t32() : t32Var;
        this.a = zt3Var == null ? new zt3() : zt3Var;
        this.d = bVar == null ? new b(xx2Var, xx2Var2, xx2Var3, xx2Var4, this, this) : bVar;
        this.g = aVar3 == null ? new a(cVar) : aVar3;
        this.e = xj6Var == null ? new xj6() : xj6Var;
        aq4Var.d(this);
    }
}
