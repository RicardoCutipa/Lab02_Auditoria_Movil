package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
/* loaded from: classes2.dex */
public final class cn extends aq implements cd {
    private final ci[] b;
    private final ay c;
    private final Handler d;
    private final cp e;
    private final CopyOnWriteArraySet<vt> f;
    private final CopyOnWriteArraySet<di> g;
    private final CopyOnWriteArraySet<Object> h;
    private final CopyOnWriteArraySet<vu> i;
    private final CopyOnWriteArraySet<dl> j;
    private final sh k;
    private final cu l;
    private final df m;
    private Surface n;

    /* renamed from: o */
    private boolean f134o;
    private SurfaceHolder p;
    private int q;
    private int r;
    private int s;
    private float t;
    private ln u;
    private boolean v;

    public cn(Context context, cl clVar, rz rzVar, bw bwVar, fe<fg> feVar, sh shVar, cv cvVar, Looper looper) {
        this(context, clVar, rzVar, bwVar, feVar, shVar, cvVar, ua.a, looper);
    }

    private final void f() {
        SurfaceHolder surfaceHolder = this.p;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.e);
            this.p = null;
        }
    }

    public final void m() {
        ci[] ciVarArr;
        float a = this.t * this.m.a();
        for (ci ciVar : this.b) {
            if (ciVar.a() == 1) {
                this.c.a(ciVar).a(2).a(Float.valueOf(a)).i();
            }
        }
    }

    private final void n() {
        IllegalStateException illegalStateException;
        if (Looper.myLooper() != this.c.a()) {
            if (this.v) {
                illegalStateException = null;
            } else {
                illegalStateException = new IllegalStateException();
            }
            uk.a("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://google.github.io/ExoPlayer/faqs.html#what-do-player-is-accessed-on-the-wrong-thread-warnings-mean", illegalStateException);
            this.v = true;
        }
    }

    public final void a(Surface surface) {
        n();
        f();
        a((Surface) null, false);
        a(0, 0);
    }

    public final void b(SurfaceHolder surfaceHolder) {
        n();
        if (surfaceHolder == null || surfaceHolder != this.p) {
            return;
        }
        a((SurfaceHolder) null);
    }

    public final void c() {
        n();
        this.m.b();
        this.c.d();
        f();
        Surface surface = this.n;
        if (surface != null) {
            if (this.f134o) {
                surface.release();
            }
            this.n = null;
        }
        ln lnVar = this.u;
        if (lnVar != null) {
            lnVar.a(this.l);
            this.u = null;
        }
        this.k.a(this.l);
        Collections.emptyList();
    }

    public final long d() {
        n();
        return this.c.f();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final int e() {
        n();
        return this.c.e();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final long g() {
        n();
        return this.c.g();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final long h() {
        n();
        return this.c.h();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final int i() {
        n();
        return this.c.i();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final int j() {
        n();
        return this.c.j();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final long k() {
        n();
        return this.c.k();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final cq l() {
        n();
        return this.c.l();
    }

    private cn(Context context, cl clVar, rz rzVar, bw bwVar, fe<fg> feVar, sh shVar, cv cvVar, ua uaVar, Looper looper) {
        this.k = shVar;
        cp cpVar = new cp(this, (byte) 0);
        this.e = cpVar;
        CopyOnWriteArraySet<vt> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.f = copyOnWriteArraySet;
        CopyOnWriteArraySet<di> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
        this.g = copyOnWriteArraySet2;
        new CopyOnWriteArraySet();
        CopyOnWriteArraySet<Object> copyOnWriteArraySet3 = new CopyOnWriteArraySet<>();
        this.h = copyOnWriteArraySet3;
        CopyOnWriteArraySet<vu> copyOnWriteArraySet4 = new CopyOnWriteArraySet<>();
        this.i = copyOnWriteArraySet4;
        CopyOnWriteArraySet<dl> copyOnWriteArraySet5 = new CopyOnWriteArraySet<>();
        this.j = copyOnWriteArraySet5;
        Handler handler = new Handler(looper);
        this.d = handler;
        ci[] a = clVar.a(handler, cpVar, cpVar);
        this.b = a;
        this.t = 1.0f;
        this.s = 0;
        Collections.emptyList();
        ay ayVar = new ay(a, rzVar, bwVar, shVar, uaVar, looper);
        this.c = ayVar;
        cu a2 = cv.a(ayVar, uaVar);
        this.l = a2;
        a((cf) a2);
        copyOnWriteArraySet4.add(a2);
        copyOnWriteArraySet.add(a2);
        copyOnWriteArraySet5.add(a2);
        copyOnWriteArraySet2.add(a2);
        copyOnWriteArraySet3.add(a2);
        shVar.a(handler, a2);
        if (!(feVar instanceof ey)) {
            this.m = new df(context, cpVar);
            return;
        }
        throw new NoSuchMethodError();
    }

    public final void b(vt vtVar) {
        this.f.remove(vtVar);
    }

    public final void a(SurfaceHolder surfaceHolder) {
        n();
        f();
        this.p = surfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.addCallback(this.e);
            Surface surface = surfaceHolder.getSurface();
            if (surface != null && surface.isValid()) {
                a(surface, false);
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                a(surfaceFrame.width(), surfaceFrame.height());
                return;
            }
        }
        a((Surface) null, false);
        a(0, 0);
    }

    public final void b(cf cfVar) {
        n();
        this.c.b(cfVar);
    }

    public final void b(boolean z) {
        n();
        a(z, this.m.a(z, a()));
    }

    public final boolean b() {
        n();
        return this.c.c();
    }

    public final void a(vt vtVar) {
        this.f.add(vtVar);
    }

    public final void a(cf cfVar) {
        n();
        this.c.a(cfVar);
    }

    public final int a() {
        n();
        return this.c.b();
    }

    public final void a(ln lnVar) {
        n();
        ln lnVar2 = this.u;
        if (lnVar2 != null) {
            lnVar2.a(this.l);
            this.l.c();
        }
        this.u = lnVar;
        lnVar.a(this.d, this.l);
        a(b(), this.m.a(b()));
        this.c.a(lnVar, true, true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final void a(int i, long j) {
        n();
        this.l.b();
        this.c.a(i, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cd
    public final void a(boolean z) {
        n();
        this.c.a(z);
        ln lnVar = this.u;
        if (lnVar != null) {
            lnVar.a(this.l);
            this.l.c();
            if (z) {
                this.u = null;
            }
        }
        this.m.b();
        Collections.emptyList();
    }

    public final void a(Surface surface, boolean z) {
        ci[] ciVarArr;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (ci ciVar : this.b) {
            if (ciVar.a() == 2) {
                arrayList.add(this.c.a(ciVar).a(1).a(surface).i());
            }
        }
        Surface surface2 = this.n;
        if (surface2 != null && surface2 != surface) {
            try {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cg) obj).k();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.f134o) {
                this.n.release();
            }
        }
        this.n = surface;
        this.f134o = z;
    }

    public final void a(int i, int i2) {
        if (i == this.q && i2 == this.r) {
            return;
        }
        this.q = i;
        this.r = i2;
        Iterator<vt> it2 = this.f.iterator();
        while (it2.hasNext()) {
            it2.next().a(i, i2);
        }
    }

    public final void a(boolean z, int i) {
        this.c.a(z && i != -1, i != 1);
    }
}
