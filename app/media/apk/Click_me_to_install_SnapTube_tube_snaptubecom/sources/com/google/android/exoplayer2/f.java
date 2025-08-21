package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import com.google.android.exoplayer2.d;
import com.google.android.exoplayer2.i;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import o.a00;
import o.ar6;
import o.b78;
import o.c78;
import o.ga4;
import o.hh6;
import o.i17;
import o.ih6;
import o.it5;
import o.j13;
import o.ju;
import o.ni8;
import o.pn4;
import o.qn4;
import o.s44;
import o.ut0;
/* loaded from: classes2.dex */
public final class f implements Handler.Callback, f.a, b78.a, g.b, d.a, i.a {
    public boolean A;
    public int B;
    public boolean C;
    public boolean D;
    public int E;
    public C0214f F;
    public long G;
    public int H;
    public boolean I;
    public final Renderer[] a;
    public final RendererCapabilities[] b;
    public final b78 c;
    public final c78 d;
    public final s44 e;
    public final a00 f;
    public final j13 g;
    public final HandlerThread h;
    public final Handler i;
    public final k.c j;
    public final k.b k;
    public final long l;
    public final boolean m;
    public final com.google.android.exoplayer2.d n;
    public final ArrayList p;
    public final ut0 q;
    public final long s;
    public h u;
    public com.google.android.exoplayer2.source.g v;
    public Renderer[] w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final g r = new g();
    public i17 t = i17.g;

    /* renamed from: o  reason: collision with root package name */
    public final e f200o = new e();

    /* loaded from: classes2.dex */
    public interface b {
        Object get();
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final com.google.android.exoplayer2.source.g a;
        public final k b;

        public c(com.google.android.exoplayer2.source.g gVar, k kVar) {
            this.a = gVar;
            this.b = kVar;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements Comparable {
        public final i a;
        public int b;
        public long c;
        public Object d;

        public d(i iVar) {
            this.a = iVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(d dVar) {
            boolean z;
            boolean z2;
            Object obj = this.d;
            if (obj == null) {
                z = true;
            } else {
                z = false;
            }
            if (dVar.d == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                if (obj == null) {
                    return 1;
                }
                return -1;
            } else if (obj == null) {
                return 0;
            } else {
                int i = this.b - dVar.b;
                if (i != 0) {
                    return i;
                }
                return ni8.p(this.c, dVar.c);
            }
        }

        public void b(int i, long j, Object obj) {
            this.b = i;
            this.c = j;
            this.d = obj;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e {
        public h a;
        public int b;
        public boolean c;
        public int d;

        public e() {
        }

        public boolean d(h hVar) {
            if (hVar == this.a && this.b <= 0 && !this.c) {
                return false;
            }
            return true;
        }

        public void e(int i) {
            this.b += i;
        }

        public void f(h hVar) {
            this.a = hVar;
            this.b = 0;
            this.c = false;
        }

        public void g(int i) {
            boolean z = true;
            if (this.c && this.d != 4) {
                if (i != 4) {
                    z = false;
                }
                ju.a(z);
                return;
            }
            this.c = true;
            this.d = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.f$f  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0214f {
        public final k a;
        public final int b;
        public final long c;

        public C0214f(k kVar, int i, long j) {
            this.a = kVar;
            this.b = i;
            this.c = j;
        }
    }

    public f(Renderer[] rendererArr, b78 b78Var, c78 c78Var, s44 s44Var, a00 a00Var, boolean z, int i, boolean z2, Handler handler, long j, ut0 ut0Var) {
        this.a = rendererArr;
        this.c = b78Var;
        this.d = c78Var;
        this.e = s44Var;
        this.f = a00Var;
        this.y = z;
        this.B = i;
        this.C = z2;
        this.i = handler;
        this.s = j;
        this.q = ut0Var;
        this.l = s44Var.getBackBufferDurationUs();
        this.m = s44Var.retainBackBufferFromKeyframe();
        this.u = h.h(com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET, c78Var);
        this.b = new RendererCapabilities[rendererArr.length];
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].setIndex(i2);
            this.b[i2] = rendererArr[i2].getCapabilities();
        }
        this.n = new com.google.android.exoplayer2.d(this, ut0Var);
        this.p = new ArrayList();
        this.w = new Renderer[0];
        this.j = new k.c();
        this.k = new k.b();
        b78Var.b(this, a00Var);
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.h = handlerThread;
        handlerThread.start();
        this.g = ut0Var.createHandler(handlerThread.getLooper(), this);
        this.I = true;
    }

    private void J() {
        if (this.r.i() != null) {
            for (Renderer renderer : this.w) {
                if (!renderer.hasReadStreamToEnd()) {
                    return;
                }
            }
        }
        this.v.maybeThrowSourceInfoRefreshError();
    }

    public static Format[] q(com.google.android.exoplayer2.trackselection.c cVar) {
        int i;
        if (cVar != null) {
            i = cVar.length();
        } else {
            i = 0;
        }
        Format[] formatArr = new Format[i];
        for (int i2 = 0; i2 < i; i2++) {
            formatArr[i2] = cVar.getFormat(i2);
        }
        return formatArr;
    }

    public final void A() {
        if (this.u.e != 1) {
            x0(4);
        }
        V(false, false, true, false, true);
    }

    public final boolean A0(boolean z) {
        if (this.w.length == 0) {
            return E();
        }
        if (!z) {
            return false;
        }
        if (!this.u.g) {
            return true;
        }
        pn4 i = this.r.i();
        if ((!i.q() || !i.f.g) && !this.e.shouldStartPlayback(u(), this.n.getPlaybackParameters().a, this.z)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0118 A[LOOP:0: B:48:0x0118->B:62:0x0118, LOOP_START, PHI: r12 
      PHI: (r12v20 o.pn4) = (r12v17 o.pn4), (r12v21 o.pn4) binds: [B:47:0x0116, B:62:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(com.google.android.exoplayer2.f.c r12) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.f.B(com.google.android.exoplayer2.f$c):void");
    }

    public final void B0() {
        this.z = false;
        this.n.f();
        for (Renderer renderer : this.w) {
            renderer.start();
        }
    }

    public final boolean C() {
        pn4 o2 = this.r.o();
        if (!o2.d) {
            return false;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.a;
            if (i < rendererArr.length) {
                Renderer renderer = rendererArr[i];
                ar6 ar6Var = o2.c[i];
                if (renderer.getStream() != ar6Var || (ar6Var != null && !renderer.hasReadStreamToEnd())) {
                    break;
                }
                i++;
            } else {
                return true;
            }
        }
        return false;
    }

    public void C0(boolean z) {
        this.g.obtainMessage(6, z ? 1 : 0, 0).sendToTarget();
    }

    public final boolean D() {
        pn4 i = this.r.i();
        if (i == null || i.k() == Long.MIN_VALUE) {
            return false;
        }
        return true;
    }

    public final void D0(boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!z && this.D) {
            z4 = false;
        } else {
            z4 = true;
        }
        V(z4, true, z2, z2, z2);
        this.f200o.e(this.E + (z3 ? 1 : 0));
        this.E = 0;
        this.e.onStopped();
        x0(1);
    }

    public final boolean E() {
        pn4 n = this.r.n();
        long j = n.f.e;
        if (n.d && (j == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET || this.u.m < j)) {
            return true;
        }
        return false;
    }

    public final void E0() {
        this.n.g();
        for (Renderer renderer : this.w) {
            o(renderer);
        }
    }

    public final /* synthetic */ Boolean F() {
        return Boolean.valueOf(this.x);
    }

    public final void F0() {
        boolean z;
        pn4 i = this.r.i();
        if (!this.A && (i == null || !i.a.isLoading())) {
            z = false;
        } else {
            z = true;
        }
        h hVar = this.u;
        if (z != hVar.g) {
            this.u = hVar.a(z);
        }
    }

    public final /* synthetic */ void G(i iVar) {
        try {
            j(iVar);
        } catch (ExoPlaybackException e2) {
            ga4.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    public final void G0(TrackGroupArray trackGroupArray, c78 c78Var) {
        this.e.a(this.a, trackGroupArray, c78Var.c);
    }

    public final void H() {
        boolean z0 = z0();
        this.A = z0;
        if (z0) {
            this.r.i().d(this.G);
        }
        F0();
    }

    public final void H0() {
        com.google.android.exoplayer2.source.g gVar = this.v;
        if (gVar == null) {
            return;
        }
        if (this.E > 0) {
            gVar.maybeThrowSourceInfoRefreshError();
            return;
        }
        L();
        N();
        M();
    }

    public final void I() {
        int i;
        if (this.f200o.d(this.u)) {
            Handler handler = this.i;
            int i2 = this.f200o.b;
            if (this.f200o.c) {
                i = this.f200o.d;
            } else {
                i = -1;
            }
            handler.obtainMessage(0, i2, i, this.u).sendToTarget();
            this.f200o.f(this.u);
        }
    }

    public final void I0() {
        long j;
        boolean z;
        pn4 n = this.r.n();
        if (n == null) {
            return;
        }
        if (n.d) {
            j = n.a.readDiscontinuity();
        } else {
            j = -9223372036854775807L;
        }
        if (j != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            W(j);
            if (j != this.u.m) {
                h hVar = this.u;
                this.u = g(hVar.b, j, hVar.d);
                this.f200o.g(4);
            }
        } else {
            com.google.android.exoplayer2.d dVar = this.n;
            if (n != this.r.o()) {
                z = true;
            } else {
                z = false;
            }
            long h = dVar.h(z);
            this.G = h;
            long y = n.y(h);
            K(this.u.m, y);
            this.u.m = y;
        }
        this.u.k = this.r.i().i();
        this.u.l = u();
    }

    public final void J0(pn4 pn4Var) {
        boolean z;
        pn4 n = this.r.n();
        if (n != null && pn4Var != n) {
            boolean[] zArr = new boolean[this.a.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                Renderer[] rendererArr = this.a;
                if (i < rendererArr.length) {
                    Renderer renderer = rendererArr[i];
                    if (renderer.getState() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zArr[i] = z;
                    if (n.o().c(i)) {
                        i2++;
                    }
                    if (zArr[i] && (!n.o().c(i) || (renderer.isCurrentStreamFinal() && renderer.getStream() == pn4Var.c[i]))) {
                        k(renderer);
                    }
                    i++;
                } else {
                    this.u = this.u.g(n.n(), n.o());
                    n(zArr, i2);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[LOOP:1: B:31:0x007f->B:41:0x009b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00de A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x007e -> B:31:0x007f). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K(long r9, long r11) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.f.K(long, long):void");
    }

    public final void K0(float f) {
        com.google.android.exoplayer2.trackselection.c[] b2;
        for (pn4 n = this.r.n(); n != null; n = n.j()) {
            for (com.google.android.exoplayer2.trackselection.c cVar : n.o().c.b()) {
                if (cVar != null) {
                    cVar.onPlaybackSpeed(f);
                }
            }
        }
    }

    public final void L() {
        this.r.t(this.G);
        if (this.r.z()) {
            qn4 m = this.r.m(this.G, this.u);
            if (m == null) {
                J();
            } else {
                pn4 f = this.r.f(this.b, this.c, this.e.getAllocator(), this.v, m, this.d);
                f.a.f(this, m.b);
                if (this.r.n() == f) {
                    W(f.m());
                }
                x(false);
            }
        }
        if (this.A) {
            this.A = D();
            F0();
            return;
        }
        H();
    }

    public final synchronized void L0(b bVar, long j) {
        long elapsedRealtime = this.q.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) bVar.get()).booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = elapsedRealtime - this.q.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final void M() {
        int i;
        boolean z = false;
        while (y0()) {
            if (z) {
                I();
            }
            pn4 n = this.r.n();
            if (n == this.r.o()) {
                l0();
            }
            pn4 a2 = this.r.a();
            J0(n);
            qn4 qn4Var = a2.f;
            this.u = g(qn4Var.a, qn4Var.b, qn4Var.c);
            if (n.f.f) {
                i = 0;
            } else {
                i = 3;
            }
            this.f200o.g(i);
            I0();
            z = true;
        }
    }

    public final void N() {
        boolean z;
        pn4 o2 = this.r.o();
        if (o2 == null) {
            return;
        }
        int i = 0;
        if (o2.j() == null) {
            if (!o2.f.g) {
                return;
            }
            while (true) {
                Renderer[] rendererArr = this.a;
                if (i < rendererArr.length) {
                    Renderer renderer = rendererArr[i];
                    ar6 ar6Var = o2.c[i];
                    if (ar6Var != null && renderer.getStream() == ar6Var && renderer.hasReadStreamToEnd()) {
                        renderer.setCurrentStreamFinal();
                    }
                    i++;
                } else {
                    return;
                }
            }
        } else if (!C() || !o2.j().d) {
        } else {
            c78 o3 = o2.o();
            pn4 b2 = this.r.b();
            c78 o4 = b2.o();
            if (b2.a.readDiscontinuity() != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                l0();
                return;
            }
            int i2 = 0;
            while (true) {
                Renderer[] rendererArr2 = this.a;
                if (i2 < rendererArr2.length) {
                    Renderer renderer2 = rendererArr2[i2];
                    if (o3.c(i2) && !renderer2.isCurrentStreamFinal()) {
                        com.google.android.exoplayer2.trackselection.c a2 = o4.c.a(i2);
                        boolean c2 = o4.c(i2);
                        if (this.b[i2].getTrackType() == 6) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ih6 ih6Var = o3.b[i2];
                        ih6 ih6Var2 = o4.b[i2];
                        if (c2 && ih6Var2.equals(ih6Var) && !z) {
                            renderer2.e(q(a2), b2.c[i2], b2.l());
                        } else {
                            renderer2.setCurrentStreamFinal();
                        }
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final void O() {
        com.google.android.exoplayer2.trackselection.c[] b2;
        for (pn4 n = this.r.n(); n != null; n = n.j()) {
            for (com.google.android.exoplayer2.trackselection.c cVar : n.o().c.b()) {
                if (cVar != null) {
                    cVar.a();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.n.a
    /* renamed from: P */
    public void e(com.google.android.exoplayer2.source.f fVar) {
        this.g.obtainMessage(10, fVar).sendToTarget();
    }

    public void Q(com.google.android.exoplayer2.source.g gVar, boolean z, boolean z2) {
        this.g.obtainMessage(0, z ? 1 : 0, z2 ? 1 : 0, gVar).sendToTarget();
    }

    public final void R(com.google.android.exoplayer2.source.g gVar, boolean z, boolean z2) {
        this.E++;
        V(false, true, z, z2, true);
        this.e.onPrepared();
        this.v = gVar;
        x0(2);
        gVar.m(this, this.f.d());
        this.g.sendEmptyMessage(2);
    }

    public synchronized boolean S() {
        if (!this.x && this.h.isAlive()) {
            this.g.sendEmptyMessage(7);
            L0(new b() { // from class: o.z72
                @Override // com.google.android.exoplayer2.f.b
                public final Object get() {
                    Boolean F;
                    F = com.google.android.exoplayer2.f.this.F();
                    return F;
                }
            }, this.s);
            return this.x;
        }
        return true;
    }

    public final void T() {
        V(true, true, true, true, false);
        this.e.onReleased();
        x0(1);
        this.h.quit();
        synchronized (this) {
            this.x = true;
            notifyAll();
        }
    }

    public final void U() {
        pn4 pn4Var;
        boolean[] zArr;
        boolean z;
        float f = this.n.getPlaybackParameters().a;
        pn4 o2 = this.r.o();
        boolean z2 = true;
        for (pn4 n = this.r.n(); n != null && n.d; n = n.j()) {
            c78 v = n.v(f, this.u.a);
            if (!v.a(n.o())) {
                if (z2) {
                    pn4 n2 = this.r.n();
                    boolean u = this.r.u(n2);
                    boolean[] zArr2 = new boolean[this.a.length];
                    long b2 = n2.b(v, this.u.m, u, zArr2);
                    h hVar = this.u;
                    if (hVar.e != 4 && b2 != hVar.m) {
                        h hVar2 = this.u;
                        pn4Var = n2;
                        zArr = zArr2;
                        this.u = g(hVar2.b, b2, hVar2.d);
                        this.f200o.g(4);
                        W(b2);
                    } else {
                        pn4Var = n2;
                        zArr = zArr2;
                    }
                    boolean[] zArr3 = new boolean[this.a.length];
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        Renderer[] rendererArr = this.a;
                        if (i >= rendererArr.length) {
                            break;
                        }
                        Renderer renderer = rendererArr[i];
                        if (renderer.getState() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zArr3[i] = z;
                        ar6 ar6Var = pn4Var.c[i];
                        if (ar6Var != null) {
                            i2++;
                        }
                        if (z) {
                            if (ar6Var != renderer.getStream()) {
                                k(renderer);
                            } else if (zArr[i]) {
                                renderer.resetPosition(this.G);
                            }
                        }
                        i++;
                    }
                    this.u = this.u.g(pn4Var.n(), pn4Var.o());
                    n(zArr3, i2);
                } else {
                    this.r.u(n);
                    if (n.d) {
                        n.a(v, Math.max(n.f.b, n.y(this.G)), false);
                    }
                }
                x(true);
                if (this.u.e != 4) {
                    H();
                    I0();
                    this.g.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (n == o2) {
                z2 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(boolean r27, boolean r28, boolean r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.f.V(boolean, boolean, boolean, boolean, boolean):void");
    }

    public final void W(long j) {
        pn4 n = this.r.n();
        if (n != null) {
            j = n.z(j);
        }
        this.G = j;
        this.n.d(j);
        for (Renderer renderer : this.w) {
            renderer.resetPosition(this.G);
        }
        O();
    }

    public final boolean X(d dVar) {
        Object obj = dVar.d;
        if (obj == null) {
            Pair Z = Z(new C0214f(dVar.a.g(), dVar.a.i(), C.a(dVar.a.e())), false);
            if (Z == null) {
                return false;
            }
            dVar.b(this.u.a.b(Z.first), ((Long) Z.second).longValue(), Z.first);
            return true;
        }
        int b2 = this.u.a.b(obj);
        if (b2 == -1) {
            return false;
        }
        dVar.b = b2;
        return true;
    }

    public final void Y() {
        for (int size = this.p.size() - 1; size >= 0; size--) {
            if (!X((d) this.p.get(size))) {
                ((d) this.p.get(size)).a.k(false);
                this.p.remove(size);
            }
        }
        Collections.sort(this.p);
    }

    public final Pair Z(C0214f c0214f, boolean z) {
        Pair j;
        Object a0;
        k kVar = this.u.a;
        k kVar2 = c0214f.a;
        if (kVar.q()) {
            return null;
        }
        if (kVar2.q()) {
            kVar2 = kVar;
        }
        try {
            j = kVar2.j(this.j, this.k, c0214f.b, c0214f.c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (kVar == kVar2) {
            return j;
        }
        if (kVar.b(j.first) != -1) {
            return j;
        }
        if (z && (a0 = a0(j.first, kVar2, kVar)) != null) {
            return s(kVar, kVar.h(a0, this.k).c, com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.d.a
    public void a(it5 it5Var) {
        k0(it5Var, false);
    }

    public final Object a0(Object obj, k kVar, k kVar2) {
        int b2 = kVar.b(obj);
        int i = kVar.i();
        int i2 = b2;
        int i3 = -1;
        for (int i4 = 0; i4 < i && i3 == -1; i4++) {
            i2 = kVar.d(i2, this.k, this.j, this.B, this.C);
            if (i2 == -1) {
                break;
            }
            i3 = kVar2.b(kVar.m(i2));
        }
        if (i3 == -1) {
            return null;
        }
        return kVar2.m(i3);
    }

    @Override // com.google.android.exoplayer2.source.g.b
    public void b(com.google.android.exoplayer2.source.g gVar, k kVar) {
        this.g.obtainMessage(8, new c(gVar, kVar)).sendToTarget();
    }

    public final void b0(long j, long j2) {
        this.g.removeMessages(2);
        this.g.sendEmptyMessageAtTime(2, j + j2);
    }

    @Override // com.google.android.exoplayer2.i.a
    public synchronized void c(i iVar) {
        if (!this.x && this.h.isAlive()) {
            this.g.obtainMessage(15, iVar).sendToTarget();
            return;
        }
        ga4.i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        iVar.k(false);
    }

    public void c0(k kVar, int i, long j) {
        this.g.obtainMessage(3, new C0214f(kVar, i, j)).sendToTarget();
    }

    public final void d0(boolean z) {
        g.a aVar = this.r.n().f.a;
        long g0 = g0(aVar, this.u.m, true);
        if (g0 != this.u.m) {
            this.u = g(aVar, g0, this.u.d);
            if (z) {
                this.f200o.g(4);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e0(com.google.android.exoplayer2.f.C0214f r17) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.f.e0(com.google.android.exoplayer2.f$f):void");
    }

    public final long f0(g.a aVar, long j) {
        boolean z;
        if (this.r.n() != this.r.o()) {
            z = true;
        } else {
            z = false;
        }
        return g0(aVar, j, z);
    }

    public final h g(g.a aVar, long j, long j2) {
        this.I = true;
        return this.u.c(aVar, j, j2, u());
    }

    public final long g0(g.a aVar, long j, boolean z) {
        E0();
        this.z = false;
        h hVar = this.u;
        if (hVar.e != 1 && !hVar.a.q()) {
            x0(2);
        }
        pn4 n = this.r.n();
        pn4 pn4Var = n;
        while (true) {
            if (pn4Var == null) {
                break;
            }
            if (aVar.equals(pn4Var.f.a) && pn4Var.d) {
                this.r.u(pn4Var);
                break;
            }
            pn4Var = this.r.a();
        }
        if (z || n != pn4Var || (pn4Var != null && pn4Var.z(j) < 0)) {
            for (Renderer renderer : this.w) {
                k(renderer);
            }
            this.w = new Renderer[0];
            if (pn4Var != null) {
                pn4Var.x(0L);
            }
            n = null;
        }
        if (pn4Var != null) {
            J0(n);
            if (pn4Var.e) {
                j = pn4Var.a.seekToUs(j);
                pn4Var.a.discardBuffer(j - this.l, this.m);
            }
            W(j);
            H();
        } else {
            this.r.e(true);
            this.u = this.u.g(TrackGroupArray.d, this.d);
            W(j);
        }
        x(false);
        this.g.sendEmptyMessage(2);
        return j;
    }

    public final void h0(i iVar) {
        if (iVar.e() == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            i0(iVar);
        } else if (this.v != null && this.E <= 0) {
            d dVar = new d(iVar);
            if (X(dVar)) {
                this.p.add(dVar);
                Collections.sort(this.p);
                return;
            }
            iVar.k(false);
        } else {
            this.p.add(new d(iVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleMessage(android.os.Message r6) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.f.handleMessage(android.os.Message):boolean");
    }

    @Override // com.google.android.exoplayer2.source.f.a
    public void i(com.google.android.exoplayer2.source.f fVar) {
        this.g.obtainMessage(9, fVar).sendToTarget();
    }

    public final void i0(i iVar) {
        if (iVar.c().getLooper() == this.g.getLooper()) {
            j(iVar);
            int i = this.u.e;
            if (i == 3 || i == 2) {
                this.g.sendEmptyMessage(2);
                return;
            }
            return;
        }
        this.g.obtainMessage(16, iVar).sendToTarget();
    }

    public final void j(i iVar) {
        if (iVar.j()) {
            return;
        }
        try {
            iVar.f().handleMessage(iVar.h(), iVar.d());
        } finally {
            iVar.k(true);
        }
    }

    public final void j0(final i iVar) {
        Handler c2 = iVar.c();
        if (!c2.getLooper().getThread().isAlive()) {
            ga4.i("TAG", "Trying to send message on a dead thread.");
            iVar.k(false);
            return;
        }
        c2.post(new Runnable() { // from class: o.a82
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.exoplayer2.f.this.G(iVar);
            }
        });
    }

    public final void k(Renderer renderer) {
        this.n.a(renderer);
        o(renderer);
        renderer.disable();
    }

    public final void k0(it5 it5Var, boolean z) {
        this.g.obtainMessage(17, z ? 1 : 0, 0, it5Var).sendToTarget();
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.f.l():void");
    }

    public final void l0() {
        Renderer[] rendererArr;
        for (Renderer renderer : this.a) {
            if (renderer.getStream() != null) {
                renderer.setCurrentStreamFinal();
            }
        }
    }

    public final void m(int i, boolean z, int i2) {
        boolean z2;
        boolean z3;
        pn4 n = this.r.n();
        Renderer renderer = this.a[i];
        this.w[i2] = renderer;
        if (renderer.getState() == 0) {
            c78 o2 = n.o();
            ih6 ih6Var = o2.b[i];
            Format[] q = q(o2.c.a(i));
            if (this.y && this.u.e == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            renderer.c(ih6Var, q, n.c[i], this.G, z3, n.l());
            this.n.c(renderer);
            if (z2) {
                renderer.start();
            }
        }
    }

    public final void m0(boolean z, AtomicBoolean atomicBoolean) {
        Renderer[] rendererArr;
        if (this.D != z) {
            this.D = z;
            if (!z) {
                for (Renderer renderer : this.a) {
                    if (renderer.getState() == 0) {
                        renderer.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void n(boolean[] zArr, int i) {
        this.w = new Renderer[i];
        c78 o2 = this.r.n().o();
        for (int i2 = 0; i2 < this.a.length; i2++) {
            if (!o2.c(i2)) {
                this.a[i2].reset();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4++) {
            if (o2.c(i4)) {
                m(i4, zArr[i4], i3);
                i3++;
            }
        }
    }

    public void n0(boolean z) {
        this.g.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
    }

    public final void o(Renderer renderer) {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    public final void o0(boolean z) {
        this.z = false;
        this.y = z;
        if (!z) {
            E0();
            I0();
            return;
        }
        int i = this.u.e;
        if (i == 3) {
            B0();
            this.g.sendEmptyMessage(2);
        } else if (i == 2) {
            this.g.sendEmptyMessage(2);
        }
    }

    @Override // o.b78.a
    public void onTrackSelectionsInvalidated() {
        this.g.sendEmptyMessage(11);
    }

    public final String p(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException.type != 1) {
            return "Playback error.";
        }
        return "Renderer error: index=" + exoPlaybackException.rendererIndex + ", type=" + ni8.d0(this.a[exoPlaybackException.rendererIndex].getTrackType()) + ", format=" + exoPlaybackException.rendererFormat + ", rendererSupport=" + hh6.e(exoPlaybackException.rendererFormatSupport);
    }

    public void p0(it5 it5Var) {
        this.g.obtainMessage(4, it5Var).sendToTarget();
    }

    public final void q0(it5 it5Var) {
        this.n.b(it5Var);
        k0(this.n.getPlaybackParameters(), true);
    }

    public final long r() {
        pn4 o2 = this.r.o();
        if (o2 == null) {
            return 0L;
        }
        long l = o2.l();
        if (!o2.d) {
            return l;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.a;
            if (i < rendererArr.length) {
                if (rendererArr[i].getState() != 0 && this.a[i].getStream() == o2.c[i]) {
                    long f = this.a[i].f();
                    if (f == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    l = Math.max(f, l);
                }
                i++;
            } else {
                return l;
            }
        }
    }

    public void r0(int i) {
        this.g.obtainMessage(12, i, 0).sendToTarget();
    }

    public final Pair s(k kVar, int i, long j) {
        return kVar.j(this.j, this.k, i, j);
    }

    public final void s0(int i) {
        this.B = i;
        if (!this.r.C(i)) {
            d0(true);
        }
        x(false);
    }

    public Looper t() {
        return this.h.getLooper();
    }

    public void t0(i17 i17Var) {
        this.g.obtainMessage(5, i17Var).sendToTarget();
    }

    public final long u() {
        return v(this.u.k);
    }

    public final void u0(i17 i17Var) {
        this.t = i17Var;
    }

    public final long v(long j) {
        pn4 i = this.r.i();
        if (i == null) {
            return 0L;
        }
        return Math.max(0L, j - i.y(this.G));
    }

    public void v0(boolean z) {
        this.g.obtainMessage(13, z ? 1 : 0, 0).sendToTarget();
    }

    public final void w(com.google.android.exoplayer2.source.f fVar) {
        if (!this.r.s(fVar)) {
            return;
        }
        this.r.t(this.G);
        H();
    }

    public final void w0(boolean z) {
        this.C = z;
        if (!this.r.D(z)) {
            d0(true);
        }
        x(false);
    }

    public final void x(boolean z) {
        g.a aVar;
        long i;
        pn4 i2 = this.r.i();
        if (i2 == null) {
            aVar = this.u.b;
        } else {
            aVar = i2.f.a;
        }
        boolean z2 = !this.u.j.equals(aVar);
        if (z2) {
            this.u = this.u.b(aVar);
        }
        h hVar = this.u;
        if (i2 == null) {
            i = hVar.m;
        } else {
            i = i2.i();
        }
        hVar.k = i;
        this.u.l = u();
        if ((z2 || z) && i2 != null && i2.d) {
            G0(i2.n(), i2.o());
        }
    }

    public final void x0(int i) {
        h hVar = this.u;
        if (hVar.e != i) {
            this.u = hVar.e(i);
        }
    }

    public final void y(com.google.android.exoplayer2.source.f fVar) {
        if (!this.r.s(fVar)) {
            return;
        }
        pn4 i = this.r.i();
        i.p(this.n.getPlaybackParameters().a, this.u.a);
        G0(i.n(), i.o());
        if (i == this.r.n()) {
            W(i.f.b);
            J0(null);
        }
        H();
    }

    public final boolean y0() {
        pn4 n;
        pn4 j;
        if (!this.y || (n = this.r.n()) == null || (j = n.j()) == null) {
            return false;
        }
        if ((n == this.r.o() && !C()) || this.G < j.m()) {
            return false;
        }
        return true;
    }

    public final void z(it5 it5Var, boolean z) {
        Renderer[] rendererArr;
        this.i.obtainMessage(1, z ? 1 : 0, 0, it5Var).sendToTarget();
        K0(it5Var.a);
        for (Renderer renderer : this.a) {
            if (renderer != null) {
                renderer.d(it5Var.a);
            }
        }
    }

    public final boolean z0() {
        if (!D()) {
            return false;
        }
        return this.e.shouldContinueLoading(v(this.r.i().k()), this.n.getPlaybackParameters().a);
    }
}
