package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.b;
import com.google.android.exoplayer2.e;
import com.google.android.exoplayer2.i;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.trackselection.c;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import o.a00;
import o.a78;
import o.b78;
import o.c78;
import o.c82;
import o.ga4;
import o.i17;
import o.ih6;
import o.it5;
import o.ju;
import o.ni8;
import o.s44;
import o.ut0;
/* loaded from: classes2.dex */
public final class e extends com.google.android.exoplayer2.b implements Player {
    public final c78 b;
    public final Renderer[] c;
    public final b78 d;
    public final Handler e;
    public final f f;
    public final Handler g;
    public final CopyOnWriteArrayList h;
    public final k.b i;
    public final ArrayDeque j;
    public com.google.android.exoplayer2.source.g k;
    public boolean l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f184o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;
    public it5 t;
    public i17 u;
    public h v;
    public int w;
    public int x;
    public long y;

    /* loaded from: classes2.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e.this.n0(message);
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements Runnable {
        public final h a;
        public final CopyOnWriteArrayList b;
        public final b78 c;
        public final boolean d;
        public final int e;
        public final int f;
        public final boolean g;
        public final boolean h;
        public final boolean i;
        public final boolean j;
        public final boolean k;
        public final boolean l;
        public final boolean m;
        public final boolean n;

        public b(h hVar, h hVar2, CopyOnWriteArrayList copyOnWriteArrayList, b78 b78Var, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            this.a = hVar;
            this.b = new CopyOnWriteArrayList(copyOnWriteArrayList);
            this.c = b78Var;
            this.d = z;
            this.e = i;
            this.f = i2;
            this.g = z2;
            this.m = z3;
            this.n = z4;
            if (hVar2.e != hVar.e) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.h = z5;
            ExoPlaybackException exoPlaybackException = hVar2.f;
            ExoPlaybackException exoPlaybackException2 = hVar.f;
            if (exoPlaybackException != exoPlaybackException2 && exoPlaybackException2 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.i = z6;
            if (hVar2.a != hVar.a) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.j = z7;
            if (hVar2.g != hVar.g) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.k = z8;
            this.l = hVar2.i != hVar.i;
        }

        public final /* synthetic */ void h(Player.c cVar) {
            cVar.g(this.a.a, this.f);
        }

        public final /* synthetic */ void i(Player.c cVar) {
            cVar.onPositionDiscontinuity(this.e);
        }

        public final /* synthetic */ void j(Player.c cVar) {
            cVar.e(this.a.f);
        }

        public final /* synthetic */ void k(Player.c cVar) {
            h hVar = this.a;
            cVar.s(hVar.h, hVar.i.c);
        }

        public final /* synthetic */ void l(Player.c cVar) {
            cVar.onLoadingChanged(this.a.g);
        }

        public final /* synthetic */ void m(Player.c cVar) {
            cVar.onPlayerStateChanged(this.m, this.a.e);
        }

        public final /* synthetic */ void n(Player.c cVar) {
            boolean z;
            if (this.a.e == 3) {
                z = true;
            } else {
                z = false;
            }
            cVar.y(z);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.j || this.f == 0) {
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.r72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        e.b.this.h(cVar);
                    }
                });
            }
            if (this.d) {
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.s72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        e.b.this.i(cVar);
                    }
                });
            }
            if (this.i) {
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.t72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        e.b.this.j(cVar);
                    }
                });
            }
            if (this.l) {
                this.c.d(this.a.i.d);
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.u72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        e.b.this.k(cVar);
                    }
                });
            }
            if (this.k) {
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.v72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        e.b.this.l(cVar);
                    }
                });
            }
            if (this.h) {
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.w72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        e.b.this.m(cVar);
                    }
                });
            }
            if (this.n) {
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.x72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        e.b.this.n(cVar);
                    }
                });
            }
            if (this.g) {
                e.q0(this.b, new b.InterfaceC0209b() { // from class: o.y72
                    @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                    public final void a(Player.c cVar) {
                        cVar.onSeekProcessed();
                    }
                });
            }
        }
    }

    public e(Renderer[] rendererArr, b78 b78Var, s44 s44Var, a00 a00Var, long j, ut0 ut0Var, Looper looper) {
        boolean z;
        ga4.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.8] [" + ni8.e + "]");
        if (rendererArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.c = (Renderer[]) ju.e(rendererArr);
        this.d = (b78) ju.e(b78Var);
        this.l = false;
        this.n = 0;
        this.f184o = false;
        this.h = new CopyOnWriteArrayList();
        c78 c78Var = new c78(new ih6[rendererArr.length], new c[rendererArr.length], null);
        this.b = c78Var;
        this.i = new k.b();
        this.t = it5.e;
        this.u = i17.g;
        this.m = 0;
        a aVar = new a(looper);
        this.e = aVar;
        this.v = h.h(0L, c78Var);
        this.j = new ArrayDeque();
        f fVar = new f(rendererArr, b78Var, c78Var, s44Var, a00Var, this.l, this.n, this.f184o, aVar, j, ut0Var);
        this.f = fVar;
        this.g = new Handler(fVar.t());
    }

    public static void q0(CopyOnWriteArrayList copyOnWriteArrayList, b.InterfaceC0209b interfaceC0209b) {
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            ((b.a) it2.next()).a(interfaceC0209b);
        }
    }

    public static /* synthetic */ void v0(boolean z, boolean z2, int i, boolean z3, int i2, boolean z4, boolean z5, Player.c cVar) {
        if (z) {
            cVar.onPlayerStateChanged(z2, i);
        }
        if (z3) {
            cVar.f(i2);
        }
        if (z4) {
            cVar.y(z5);
        }
    }

    public final void A0(Runnable runnable) {
        boolean z = !this.j.isEmpty();
        this.j.addLast(runnable);
        if (z) {
            return;
        }
        while (!this.j.isEmpty()) {
            ((Runnable) this.j.peekFirst()).run();
            this.j.removeFirst();
        }
    }

    public final long B0(g.a aVar, long j) {
        long b2 = C.b(j);
        this.v.a.h(aVar.a, this.i);
        return b2 + this.i.l();
    }

    public void C0(com.google.android.exoplayer2.source.g gVar, boolean z, boolean z2) {
        this.k = gVar;
        h m0 = m0(z, z2, true, 2);
        this.q = true;
        this.p++;
        this.f.Q(gVar, z, z2);
        H0(m0, false, 4, 1, false);
    }

    @Override // com.google.android.exoplayer2.Player
    public int D() {
        return this.m;
    }

    public void D0(final boolean z, final int i) {
        boolean z2;
        boolean z3;
        final boolean z4;
        final boolean z5;
        final boolean z6;
        boolean b2 = b();
        if (this.l && this.m == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != z3) {
            this.f.n0(z3);
        }
        if (this.l != z) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.m != i) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.l = z;
        this.m = i;
        final boolean b3 = b();
        if (b2 != b3) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z4 || z5 || z6) {
            final int i2 = this.v.e;
            z0(new b.InterfaceC0209b() { // from class: o.m72
                @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                public final void a(Player.c cVar) {
                    com.google.android.exoplayer2.e.v0(z4, z, i2, z5, i, z6, b3, cVar);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public Looper E() {
        return this.e.getLooper();
    }

    public void E0(final it5 it5Var) {
        if (it5Var == null) {
            it5Var = it5.e;
        }
        if (this.t.equals(it5Var)) {
            return;
        }
        this.s++;
        this.t = it5Var;
        this.f.p0(it5Var);
        z0(new b.InterfaceC0209b() { // from class: o.p72
            @Override // com.google.android.exoplayer2.b.InterfaceC0209b
            public final void a(Player.c cVar) {
                cVar.a(it5.this);
            }
        });
    }

    public void F0(i17 i17Var) {
        if (i17Var == null) {
            i17Var = i17.g;
        }
        if (!this.u.equals(i17Var)) {
            this.u = i17Var;
            this.f.t0(i17Var);
        }
    }

    public final boolean G0() {
        if (!this.v.a.q() && this.p <= 0) {
            return false;
        }
        return true;
    }

    public final void H0(h hVar, boolean z, int i, int i2, boolean z2) {
        boolean z3;
        boolean b2 = b();
        h hVar2 = this.v;
        this.v = hVar;
        boolean b3 = b();
        CopyOnWriteArrayList copyOnWriteArrayList = this.h;
        b78 b78Var = this.d;
        boolean z4 = this.l;
        if (b2 != b3) {
            z3 = true;
        } else {
            z3 = false;
        }
        A0(new b(hVar, hVar2, copyOnWriteArrayList, b78Var, z, i, i2, z2, z4, z3));
    }

    @Override // com.google.android.exoplayer2.Player
    public void J(Player.c cVar) {
        this.h.addIfAbsent(new b.a(cVar));
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.a O() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public long X() {
        if (G0()) {
            return this.y;
        }
        h hVar = this.v;
        if (hVar.j.d != hVar.b.d) {
            return hVar.a.n(getCurrentWindowIndex(), this.a).c();
        }
        long j = hVar.k;
        if (this.v.j.b()) {
            h hVar2 = this.v;
            k.b h = hVar2.a.h(hVar2.j.a, this.i);
            long f = h.f(this.v.j.b);
            if (f == Long.MIN_VALUE) {
                j = h.d;
            } else {
                j = f;
            }
        }
        return B0(this.v.j, j);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
        if (isPlayingAd()) {
            h hVar = this.v;
            if (hVar.j.equals(hVar.b)) {
                return C.b(this.v.k);
            }
            return getDuration();
        }
        return X();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
        if (isPlayingAd()) {
            h hVar = this.v;
            hVar.a.h(hVar.b.a, this.i);
            h hVar2 = this.v;
            if (hVar2.d == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                return hVar2.a.n(getCurrentWindowIndex(), this.a).a();
            }
            return this.i.l() + C.b(this.v.d);
        }
        return getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
        if (isPlayingAd()) {
            return this.v.b.b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
        if (isPlayingAd()) {
            return this.v.b.c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        if (G0()) {
            return this.x;
        }
        h hVar = this.v;
        return hVar.a.b(hVar.b.a);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        if (G0()) {
            return this.y;
        }
        if (this.v.b.b()) {
            return C.b(this.v.m);
        }
        h hVar = this.v;
        return B0(hVar.b, hVar.m);
    }

    @Override // com.google.android.exoplayer2.Player
    public k getCurrentTimeline() {
        return this.v.a;
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray getCurrentTrackGroups() {
        return this.v.h;
    }

    @Override // com.google.android.exoplayer2.Player
    public a78 getCurrentTrackSelections() {
        return this.v.i.c;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
        if (G0()) {
            return this.w;
        }
        h hVar = this.v;
        return hVar.a.h(hVar.b.a, this.i).c;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        if (isPlayingAd()) {
            h hVar = this.v;
            g.a aVar = hVar.b;
            hVar.a.h(aVar.a, this.i);
            return C.b(this.i.b(aVar.b, aVar.c));
        }
        return b0();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        return this.l;
    }

    @Override // com.google.android.exoplayer2.Player
    public ExoPlaybackException getPlaybackError() {
        return this.v.f;
    }

    @Override // com.google.android.exoplayer2.Player
    public it5 getPlaybackParameters() {
        return this.t;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.v.e;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
        return this.c.length;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int i) {
        return this.c[i].getTrackType();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        return this.n;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
        return this.f184o;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.d getTextComponent() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.e getVideoComponent() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
        if (!G0() && this.v.b.b()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.Player
    public long l() {
        return C.b(this.v.l);
    }

    public i l0(i.b bVar) {
        return new i(this.f, bVar, this.v.a, getCurrentWindowIndex(), this.g);
    }

    public final h m0(boolean z, boolean z2, boolean z3, int i) {
        g.a aVar;
        long j;
        k kVar;
        ExoPlaybackException exoPlaybackException;
        TrackGroupArray trackGroupArray;
        c78 c78Var;
        long j2 = 0;
        boolean z4 = false;
        if (z) {
            this.w = 0;
            this.x = 0;
            this.y = 0L;
        } else {
            this.w = getCurrentWindowIndex();
            this.x = getCurrentPeriodIndex();
            this.y = getCurrentPosition();
        }
        z4 = (z || z2) ? true : true;
        if (z4) {
            aVar = this.v.i(this.f184o, this.a, this.i);
        } else {
            aVar = this.v.b;
        }
        g.a aVar2 = aVar;
        if (!z4) {
            j2 = this.v.m;
        }
        long j3 = j2;
        if (z4) {
            j = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        } else {
            j = this.v.d;
        }
        long j4 = j;
        if (z2) {
            kVar = k.a;
        } else {
            kVar = this.v.a;
        }
        k kVar2 = kVar;
        if (z3) {
            exoPlaybackException = null;
        } else {
            exoPlaybackException = this.v.f;
        }
        ExoPlaybackException exoPlaybackException2 = exoPlaybackException;
        if (z2) {
            trackGroupArray = TrackGroupArray.d;
        } else {
            trackGroupArray = this.v.h;
        }
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        if (z2) {
            c78Var = this.b;
        } else {
            c78Var = this.v.i;
        }
        return new h(kVar2, aVar2, j3, j4, i, exoPlaybackException2, false, trackGroupArray2, c78Var, aVar2, j3, 0L, j3);
    }

    public void n0(Message message) {
        int i = message.what;
        boolean z = false;
        if (i != 0) {
            if (i == 1) {
                it5 it5Var = (it5) message.obj;
                if (message.arg1 != 0) {
                    z = true;
                }
                p0(it5Var, z);
                return;
            }
            throw new IllegalStateException();
        }
        h hVar = (h) message.obj;
        int i2 = message.arg1;
        int i3 = message.arg2;
        if (i3 != -1) {
            z = true;
        }
        o0(hVar, i2, z, i3);
    }

    public final void o0(h hVar, int i, boolean z, int i2) {
        int i3;
        int i4 = this.p - i;
        this.p = i4;
        if (i4 == 0) {
            if (hVar.c == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                hVar = hVar.c(hVar.b, 0L, hVar.d, hVar.l);
            }
            h hVar2 = hVar;
            if (!this.v.a.q() && hVar2.a.q()) {
                this.x = 0;
                this.w = 0;
                this.y = 0L;
            }
            if (this.q) {
                i3 = 0;
            } else {
                i3 = 2;
            }
            boolean z2 = this.r;
            this.q = false;
            this.r = false;
            H0(hVar2, z, i2, i3, z2);
        }
    }

    public final void p0(final it5 it5Var, boolean z) {
        if (z) {
            this.s--;
        }
        if (this.s == 0 && !this.t.equals(it5Var)) {
            this.t = it5Var;
            z0(new b.InterfaceC0209b() { // from class: o.i72
                @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                public final void a(Player.c cVar) {
                    cVar.a(it5.this);
                }
            });
        }
    }

    public boolean r0() {
        return this.v.g;
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        ga4.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.8] [" + ni8.e + "] [" + c82.b() + "]");
        this.k = null;
        this.f.S();
        this.e.removeCallbacksAndMessages(null);
        this.v = m0(false, false, false, 1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void s(Player.c cVar) {
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            b.a aVar = (b.a) it2.next();
            if (aVar.a.equals(cVar)) {
                aVar.b();
                this.h.remove(aVar);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int i, long j) {
        long a2;
        long j2;
        k kVar = this.v.a;
        if (i >= 0 && (kVar.q() || i < kVar.p())) {
            this.r = true;
            this.p++;
            if (isPlayingAd()) {
                ga4.i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                this.e.obtainMessage(0, 1, -1, this.v).sendToTarget();
                return;
            }
            this.w = i;
            if (kVar.q()) {
                if (j == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                    j2 = 0;
                } else {
                    j2 = j;
                }
                this.y = j2;
                this.x = 0;
            } else {
                if (j == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                    a2 = kVar.n(i, this.a).b();
                } else {
                    a2 = C.a(j);
                }
                long j3 = a2;
                Pair j4 = kVar.j(this.a, this.i, i, j3);
                this.y = C.b(j3);
                this.x = kVar.b(j4.first);
            }
            this.f.c0(kVar, i, C.a(j));
            z0(new b.InterfaceC0209b() { // from class: o.o72
                @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                public final void a(Player.c cVar) {
                    cVar.onPositionDiscontinuity(1);
                }
            });
            return;
        }
        throw new IllegalSeekPositionException(kVar, i, j);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z) {
        D0(z, 0);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(final int i) {
        if (this.n != i) {
            this.n = i;
            this.f.r0(i);
            z0(new b.InterfaceC0209b() { // from class: o.n72
                @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                public final void a(Player.c cVar) {
                    cVar.onRepeatModeChanged(i);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(final boolean z) {
        if (this.f184o != z) {
            this.f184o = z;
            this.f.v0(z);
            z0(new b.InterfaceC0209b() { // from class: o.k72
                @Override // com.google.android.exoplayer2.b.InterfaceC0209b
                public final void a(Player.c cVar) {
                    cVar.onShuffleModeEnabledChanged(z);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop(boolean z) {
        if (z) {
            this.k = null;
        }
        h m0 = m0(z, z, z, 1);
        this.p++;
        this.f.C0(z);
        H0(m0, false, 4, 1, false);
    }

    public final void z0(final b.InterfaceC0209b interfaceC0209b) {
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.h);
        A0(new Runnable() { // from class: o.q72
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.exoplayer2.e.q0(copyOnWriteArrayList, interfaceC0209b);
            }
        });
    }
}
