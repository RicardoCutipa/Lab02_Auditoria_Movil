package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.AudioFocusManager;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import o.a00;
import o.a78;
import o.b78;
import o.cw;
import o.fo8;
import o.ga4;
import o.hx8;
import o.i17;
import o.i29;
import o.it5;
import o.jh6;
import o.ju;
import o.jv;
import o.kg;
import o.ms4;
import o.ne1;
import o.ni8;
import o.nq8;
import o.nx1;
import o.og0;
import o.pm8;
import o.s44;
import o.sn8;
import o.tt5;
import o.ug;
import o.ut0;
import o.zz7;
/* loaded from: classes2.dex */
public class j extends com.google.android.exoplayer2.b implements Player, Player.a, Player.e, Player.d {
    public int A;
    public ne1 B;
    public ne1 C;
    public int D;
    public jv E;
    public float F;
    public com.google.android.exoplayer2.source.g G;
    public List H;
    public sn8 I;
    public og0 J;
    public boolean K;
    public PriorityTaskManager L;
    public boolean M;
    public boolean N;
    public ut0 O;
    public long P;
    public final long Q;
    public final Renderer[] b;
    public final e c;
    public final Handler d;
    public final b e;
    public final CopyOnWriteArraySet f;
    public final CopyOnWriteArraySet g;
    public final CopyOnWriteArraySet h;
    public final CopyOnWriteArraySet i;
    public final CopyOnWriteArraySet j;
    public final CopyOnWriteArraySet k;
    public final a00 l;
    public final kg m;
    public final com.google.android.exoplayer2.a n;

    /* renamed from: o  reason: collision with root package name */
    public final AudioFocusManager f201o;
    public final hx8 p;
    public final i29 q;
    public Format r;
    public Format s;
    public pm8 t;
    public Surface u;
    public boolean v;
    public int w;
    public SurfaceHolder x;
    public TextureView y;
    public int z;

    /* loaded from: classes2.dex */
    public static final class a {
        public final Context a;
        public final jh6 b;
        public ut0 c;
        public b78 d;
        public s44 e;
        public a00 f;
        public kg g;
        public Looper h;
        public boolean i;
        public boolean j;

        public a(Context context) {
            this(context, new DefaultRenderersFactory(context));
        }

        public j a() {
            ju.g(!this.j);
            this.j = true;
            return new j(this.a, this.b, this.d, this.e, this.f, this.g, this.c, this.h);
        }

        public a b(s44 s44Var) {
            ju.g(!this.j);
            this.e = s44Var;
            return this;
        }

        public a c(b78 b78Var) {
            ju.g(!this.j);
            this.d = b78Var;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r11, o.jh6 r12) {
            /*
                r10 = this;
                com.google.android.exoplayer2.trackselection.DefaultTrackSelector r3 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector
                r3.<init>(r11)
                o.lg1 r4 = new o.lg1
                r4.<init>()
                o.ef1 r5 = o.ef1.l(r11)
                android.os.Looper r6 = o.ni8.P()
                o.kg r7 = new o.kg
                o.ut0 r9 = o.ut0.a
                r7.<init>(r9)
                r8 = 1
                r0 = r10
                r1 = r11
                r2 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.j.a.<init>(android.content.Context, o.jh6):void");
        }

        public a(Context context, jh6 jh6Var, b78 b78Var, s44 s44Var, a00 a00Var, Looper looper, kg kgVar, boolean z, ut0 ut0Var) {
            this.a = context;
            this.b = jh6Var;
            this.d = b78Var;
            this.e = s44Var;
            this.f = a00Var;
            this.h = looper;
            this.g = kgVar;
            this.i = z;
            this.c = ut0Var;
        }
    }

    /* loaded from: classes2.dex */
    public final class b implements nq8, com.google.android.exoplayer2.audio.a, zz7, ms4, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, AudioFocusManager.b, a.b, Player.c {
        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void a(it5 it5Var) {
            tt5.c(this, it5Var);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public void b(ne1 ne1Var) {
            j.this.C = ne1Var;
            Iterator it2 = j.this.k.iterator();
            while (it2.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it2.next()).b(ne1Var);
            }
        }

        @Override // o.ms4
        public void c(Metadata metadata) {
            Iterator it2 = j.this.i.iterator();
            while (it2.hasNext()) {
                ((ms4) it2.next()).c(metadata);
            }
        }

        @Override // com.google.android.exoplayer2.a.b
        public void d() {
            j.this.setPlayWhenReady(false);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void e(ExoPlaybackException exoPlaybackException) {
            tt5.e(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void f(int i) {
            tt5.d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void g(k kVar, int i) {
            tt5.k(this, kVar, i);
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.b
        public void h(float f) {
            j.this.L0();
        }

        @Override // o.nq8
        public void i(Format format) {
            j.this.r = format;
            Iterator it2 = j.this.j.iterator();
            while (it2.hasNext()) {
                ((nq8) it2.next()).i(format);
            }
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.b
        public void j(int i) {
            j jVar = j.this;
            jVar.T0(jVar.getPlayWhenReady(), i);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public void k(ne1 ne1Var) {
            Iterator it2 = j.this.k.iterator();
            while (it2.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it2.next()).k(ne1Var);
            }
            j.this.s = null;
            j.this.C = null;
            j.this.D = 0;
        }

        @Override // o.nq8
        public void l(ne1 ne1Var) {
            j.this.B = ne1Var;
            Iterator it2 = j.this.j.iterator();
            while (it2.hasNext()) {
                ((nq8) it2.next()).l(ne1Var);
            }
        }

        @Override // com.google.android.exoplayer2.audio.a
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            Iterator it2 = j.this.k.iterator();
            while (it2.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it2.next()).onAudioDecoderInitialized(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.a
        public void onAudioSessionId(int i) {
            if (j.this.D != i) {
                j.this.D = i;
                Iterator it2 = j.this.g.iterator();
                while (it2.hasNext()) {
                    cw cwVar = (cw) it2.next();
                    if (!j.this.k.contains(cwVar)) {
                        cwVar.onAudioSessionId(i);
                    }
                }
                Iterator it3 = j.this.k.iterator();
                while (it3.hasNext()) {
                    ((com.google.android.exoplayer2.audio.a) it3.next()).onAudioSessionId(i);
                }
            }
        }

        @Override // com.google.android.exoplayer2.audio.a
        public void onAudioSinkUnderrun(int i, long j, long j2) {
            Iterator it2 = j.this.k.iterator();
            while (it2.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it2.next()).onAudioSinkUnderrun(i, j, j2);
            }
        }

        @Override // o.zz7
        public void onCues(List list) {
            j.this.H = list;
            Iterator it2 = j.this.h.iterator();
            while (it2.hasNext()) {
                ((zz7) it2.next()).onCues(list);
            }
        }

        @Override // o.nq8
        public void onDroppedFrames(int i, long j) {
            Iterator it2 = j.this.j.iterator();
            while (it2.hasNext()) {
                ((nq8) it2.next()).onDroppedFrames(i, j);
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onLoadingChanged(boolean z) {
            if (j.this.L != null) {
                if (z && !j.this.M) {
                    j.this.L.a(0);
                    j.this.M = true;
                } else if (!z && j.this.M) {
                    j.this.L.d(0);
                    j.this.M = false;
                }
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            j.this.U0();
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            tt5.g(this, i);
        }

        @Override // o.nq8
        public void onRenderedFirstFrame(Surface surface) {
            if (j.this.u == surface) {
                Iterator it2 = j.this.f.iterator();
                while (it2.hasNext()) {
                    ((fo8) it2.next()).onRenderedFirstFrame();
                }
            }
            Iterator it3 = j.this.j.iterator();
            while (it3.hasNext()) {
                ((nq8) it3.next()).onRenderedFirstFrame(surface);
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onRepeatModeChanged(int i) {
            tt5.h(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onSeekProcessed() {
            tt5.i(this);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            tt5.j(this, z);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            j.this.R0(new Surface(surfaceTexture), true);
            j.this.G0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            j.this.R0(null, true);
            j.this.G0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            j.this.G0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // o.nq8
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            Iterator it2 = j.this.j.iterator();
            while (it2.hasNext()) {
                ((nq8) it2.next()).onVideoDecoderInitialized(str, j, j2);
            }
        }

        @Override // o.nq8
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            Iterator it2 = j.this.f.iterator();
            while (it2.hasNext()) {
                fo8 fo8Var = (fo8) it2.next();
                if (!j.this.j.contains(fo8Var)) {
                    fo8Var.onVideoSizeChanged(i, i2, i3, f);
                }
            }
            Iterator it3 = j.this.j.iterator();
            while (it3.hasNext()) {
                ((nq8) it3.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void s(TrackGroupArray trackGroupArray, a78 a78Var) {
            tt5.m(this, trackGroupArray, a78Var);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            j.this.G0(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            j.this.R0(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            j.this.R0(null, false);
            j.this.G0(0, 0);
        }

        @Override // o.nq8
        public void u(ne1 ne1Var) {
            Iterator it2 = j.this.j.iterator();
            while (it2.hasNext()) {
                ((nq8) it2.next()).u(ne1Var);
            }
            j.this.r = null;
            j.this.B = null;
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void v(k kVar, Object obj, int i) {
            tt5.l(this, kVar, obj, i);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public void x(Format format) {
            j.this.s = format;
            Iterator it2 = j.this.k.iterator();
            while (it2.hasNext()) {
                ((com.google.android.exoplayer2.audio.a) it2.next()).x(format);
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void y(boolean z) {
            tt5.a(this, z);
        }

        public b() {
        }
    }

    /* loaded from: classes2.dex */
    public interface c extends fo8 {
    }

    public j(Context context, jh6 jh6Var, b78 b78Var, s44 s44Var, a00 a00Var, kg kgVar, ut0 ut0Var, Looper looper) {
        this(context, jh6Var, b78Var, s44Var, nx1.d(), a00Var, kgVar, ut0Var, looper);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void A(zz7 zz7Var) {
        if (!this.H.isEmpty()) {
            zz7Var.onCues(this.H);
        }
        this.h.add(zz7Var);
    }

    public void A0(cw cwVar) {
        this.g.add(cwVar);
    }

    public void B0(ms4 ms4Var) {
        this.i.add(ms4Var);
    }

    public void C0() {
        V0();
        O0(null);
    }

    @Override // com.google.android.exoplayer2.Player
    public int D() {
        V0();
        return this.c.D();
    }

    public void D0() {
        V0();
        K0();
        R0(null, false);
        G0(0, 0);
    }

    @Override // com.google.android.exoplayer2.Player
    public Looper E() {
        return this.c.E();
    }

    public void E0(SurfaceHolder surfaceHolder) {
        V0();
        if (surfaceHolder != null && surfaceHolder == this.x) {
            Q0(null);
        }
    }

    public boolean F0() {
        V0();
        return this.c.r0();
    }

    public final void G0(int i, int i2) {
        if (i != this.z || i2 != this.A) {
            this.z = i;
            this.A = i2;
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                ((fo8) it2.next()).n(i, i2);
            }
        }
    }

    public void H0(com.google.android.exoplayer2.source.g gVar) {
        I0(gVar, true, true);
    }

    public void I0(com.google.android.exoplayer2.source.g gVar, boolean z, boolean z2) {
        V0();
        com.google.android.exoplayer2.source.g gVar2 = this.G;
        if (gVar2 != null) {
            gVar2.f(this.m);
            this.m.J();
        }
        this.G = gVar;
        gVar.d(this.d, this.m);
        boolean playWhenReady = getPlayWhenReady();
        T0(playWhenReady, this.f201o.n(playWhenReady, 2));
        this.c.C0(gVar, z, z2);
    }

    @Override // com.google.android.exoplayer2.Player
    public void J(Player.c cVar) {
        V0();
        this.c.J(cVar);
    }

    public void J0(ug ugVar) {
        V0();
        this.m.I(ugVar);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void K(og0 og0Var) {
        Renderer[] rendererArr;
        V0();
        if (this.J != og0Var) {
            return;
        }
        for (Renderer renderer : this.b) {
            if (renderer.getTrackType() == 5) {
                this.c.l0(renderer).m(this.O).o(7).n(null).l();
            }
        }
    }

    public final void K0() {
        TextureView textureView = this.y;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.e) {
                ga4.i("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.y.setSurfaceTextureListener(null);
            }
            this.y = null;
        }
        SurfaceHolder surfaceHolder = this.x;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.e);
            this.x = null;
        }
    }

    public final void L0() {
        Renderer[] rendererArr;
        float f = this.F * this.f201o.f();
        for (Renderer renderer : this.b) {
            if (renderer.getTrackType() == 1) {
                this.c.l0(renderer).m(this.O).o(2).n(Float.valueOf(f)).l();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void M(og0 og0Var) {
        Renderer[] rendererArr;
        V0();
        this.J = og0Var;
        for (Renderer renderer : this.b) {
            if (renderer.getTrackType() == 5) {
                this.c.l0(renderer).m(this.O).o(7).n(og0Var).l();
            }
        }
    }

    public void M0(it5 it5Var) {
        V0();
        this.c.E0(it5Var);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void N(zz7 zz7Var) {
        this.h.remove(zz7Var);
    }

    public void N0(i17 i17Var) {
        V0();
        this.c.F0(i17Var);
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.a O() {
        return this;
    }

    public final void O0(pm8 pm8Var) {
        Renderer[] rendererArr;
        for (Renderer renderer : this.b) {
            if (renderer.getTrackType() == 2) {
                this.c.l0(renderer).m(this.O).o(8).n(pm8Var).l();
            }
        }
        this.t = pm8Var;
    }

    public void P0(c cVar) {
        this.f.clear();
        if (cVar != null) {
            a(cVar);
        }
    }

    public void Q0(SurfaceHolder surfaceHolder) {
        V0();
        K0();
        if (surfaceHolder != null) {
            C0();
        }
        this.x = surfaceHolder;
        if (surfaceHolder == null) {
            R0(null, false);
            G0(0, 0);
            return;
        }
        surfaceHolder.addCallback(this.e);
        Surface surface = surfaceHolder.getSurface();
        if (surface != null && surface.isValid()) {
            R0(surface, false);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            G0(surfaceFrame.width(), surfaceFrame.height());
            return;
        }
        R0(null, false);
        G0(0, 0);
    }

    public final void R0(Surface surface, boolean z) {
        Renderer[] rendererArr;
        ArrayList<i> arrayList = new ArrayList();
        for (Renderer renderer : this.b) {
            if (renderer.getTrackType() == 2) {
                arrayList.add(this.c.l0(renderer).m(this.O).o(1).n(surface).l());
            }
        }
        Surface surface2 = this.u;
        if (surface2 != null && surface2 != surface) {
            try {
                for (i iVar : arrayList) {
                    iVar.a(this.Q);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            Surface surface3 = this.u;
            if (surface3 != null && this.v) {
                surface3.release();
            }
        }
        this.u = surface;
        this.v = z;
    }

    public void S0(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.p.a(true);
                    this.q.a(true);
                    return;
                }
                return;
            }
            this.p.a(true);
            this.q.a(false);
            return;
        }
        this.p.a(false);
        this.q.a(false);
    }

    public final void T0(boolean z, int i) {
        boolean z2;
        int i2 = 0;
        if (z && i != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && i != 1) {
            i2 = 1;
        }
        this.c.D0(z2, i2);
    }

    public final void U0() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState != 2 && playbackState != 3) {
                if (playbackState != 4) {
                    throw new IllegalStateException();
                }
            } else {
                this.p.b(getPlayWhenReady());
                this.q.b(getPlayWhenReady());
                return;
            }
        }
        this.p.b(false);
        this.q.b(false);
    }

    public final void V0() {
        IllegalStateException illegalStateException;
        if (Looper.myLooper() != E()) {
            if (this.K) {
                illegalStateException = null;
            } else {
                illegalStateException = new IllegalStateException();
            }
            ga4.j("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", illegalStateException);
            this.K = true;
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public long X() {
        V0();
        return this.c.X();
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void Z(pm8 pm8Var) {
        V0();
        if (pm8Var != null) {
            D0();
        }
        O0(pm8Var);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void a(fo8 fo8Var) {
        this.f.add(fo8Var);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void a0(sn8 sn8Var) {
        Renderer[] rendererArr;
        V0();
        if (this.I != sn8Var) {
            return;
        }
        for (Renderer renderer : this.b) {
            if (renderer.getTrackType() == 2) {
                this.c.l0(renderer).m(this.O).o(6).n(null).l();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void clearVideoSurface(Surface surface) {
        V0();
        if (surface != null && surface == this.u) {
            D0();
        }
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (surfaceView == null) {
            holder = null;
        } else {
            holder = surfaceView.getHolder();
        }
        E0(holder);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void clearVideoTextureView(TextureView textureView) {
        V0();
        if (textureView != null && textureView == this.y) {
            setVideoTextureView(null);
        }
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void d(fo8 fo8Var) {
        this.f.remove(fo8Var);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
        V0();
        return this.c.getBufferedPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
        V0();
        return this.c.getContentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
        V0();
        return this.c.getCurrentAdGroupIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
        V0();
        return this.c.getCurrentAdIndexInAdGroup();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        V0();
        return this.c.getCurrentPeriodIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        V0();
        return this.c.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public k getCurrentTimeline() {
        V0();
        return this.c.getCurrentTimeline();
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray getCurrentTrackGroups() {
        V0();
        return this.c.getCurrentTrackGroups();
    }

    @Override // com.google.android.exoplayer2.Player
    public a78 getCurrentTrackSelections() {
        V0();
        return this.c.getCurrentTrackSelections();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
        V0();
        return this.c.getCurrentWindowIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        V0();
        return this.c.getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        V0();
        return this.c.getPlayWhenReady();
    }

    @Override // com.google.android.exoplayer2.Player
    public ExoPlaybackException getPlaybackError() {
        V0();
        return this.c.getPlaybackError();
    }

    @Override // com.google.android.exoplayer2.Player
    public it5 getPlaybackParameters() {
        V0();
        return this.c.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        V0();
        return this.c.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
        V0();
        return this.c.getRendererCount();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int i) {
        V0();
        return this.c.getRendererType(i);
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        V0();
        return this.c.getRepeatMode();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
        V0();
        return this.c.getShuffleModeEnabled();
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.d getTextComponent() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.e getVideoComponent() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player.a
    public float getVolume() {
        return this.F;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
        V0();
        return this.c.isPlayingAd();
    }

    @Override // com.google.android.exoplayer2.Player
    public long l() {
        V0();
        return this.c.l();
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        V0();
        this.n.b(false);
        this.p.b(false);
        this.q.b(false);
        this.f201o.h();
        this.c.release();
        K0();
        Surface surface = this.u;
        if (surface != null) {
            if (this.v) {
                surface.release();
            }
            this.u = null;
        }
        com.google.android.exoplayer2.source.g gVar = this.G;
        if (gVar != null) {
            gVar.f(this.m);
            this.G = null;
        }
        if (this.M) {
            ((PriorityTaskManager) ju.e(this.L)).d(0);
            this.M = false;
        }
        this.l.c(this.m);
        this.H = Collections.emptyList();
        this.N = true;
    }

    @Override // com.google.android.exoplayer2.Player
    public void s(Player.c cVar) {
        V0();
        this.c.s(cVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int i, long j) {
        V0();
        this.m.H();
        this.c.seekTo(i, j);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z) {
        V0();
        T0(z, this.f201o.n(z, getPlaybackState()));
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int i) {
        V0();
        this.c.setRepeatMode(i);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(boolean z) {
        V0();
        this.c.setShuffleModeEnabled(z);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void setVideoSurface(Surface surface) {
        V0();
        K0();
        if (surface != null) {
            C0();
        }
        int i = 0;
        R0(surface, false);
        if (surface != null) {
            i = -1;
        }
        G0(i, i);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (surfaceView == null) {
            holder = null;
        } else {
            holder = surfaceView.getHolder();
        }
        Q0(holder);
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void setVideoTextureView(TextureView textureView) {
        SurfaceTexture surfaceTexture;
        V0();
        K0();
        if (textureView != null) {
            C0();
        }
        this.y = textureView;
        if (textureView == null) {
            R0(null, true);
            G0(0, 0);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            ga4.i("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.e);
        if (textureView.isAvailable()) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        if (surfaceTexture == null) {
            R0(null, true);
            G0(0, 0);
            return;
        }
        R0(new Surface(surfaceTexture), true);
        G0(textureView.getWidth(), textureView.getHeight());
    }

    public void setVolume(float f) {
        V0();
        float q = ni8.q(f, 0.0f, 1.0f);
        if (this.F == q) {
            return;
        }
        this.F = q;
        L0();
        Iterator it2 = this.g.iterator();
        while (it2.hasNext()) {
            ((cw) it2.next()).p(q);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop(boolean z) {
        V0();
        this.f201o.n(getPlayWhenReady(), 1);
        this.c.stop(z);
        com.google.android.exoplayer2.source.g gVar = this.G;
        if (gVar != null) {
            gVar.f(this.m);
            this.m.J();
            if (z) {
                this.G = null;
            }
        }
        this.H = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.Player.e
    public void u(sn8 sn8Var) {
        Renderer[] rendererArr;
        V0();
        this.I = sn8Var;
        for (Renderer renderer : this.b) {
            if (renderer.getTrackType() == 2) {
                this.c.l0(renderer).m(this.O).o(6).n(sn8Var).l();
            }
        }
    }

    public void z0(ug ugVar) {
        V0();
        this.m.z(ugVar);
    }

    public j(Context context, jh6 jh6Var, b78 b78Var, s44 s44Var, com.google.android.exoplayer2.drm.a aVar, a00 a00Var, kg kgVar, ut0 ut0Var, Looper looper) {
        this.P = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        this.Q = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        this.l = a00Var;
        this.m = kgVar;
        b bVar = new b();
        this.e = bVar;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f = copyOnWriteArraySet;
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        this.g = copyOnWriteArraySet2;
        this.h = new CopyOnWriteArraySet();
        this.i = new CopyOnWriteArraySet();
        CopyOnWriteArraySet copyOnWriteArraySet3 = new CopyOnWriteArraySet();
        this.j = copyOnWriteArraySet3;
        CopyOnWriteArraySet copyOnWriteArraySet4 = new CopyOnWriteArraySet();
        this.k = copyOnWriteArraySet4;
        Handler handler = new Handler(looper);
        this.d = handler;
        Renderer[] a2 = jh6Var.a(handler, bVar, bVar, bVar, bVar, aVar);
        this.b = a2;
        this.F = 1.0f;
        this.D = 0;
        this.E = jv.f;
        this.w = 1;
        this.H = Collections.emptyList();
        e eVar = new e(a2, b78Var, s44Var, a00Var, 500L, ut0Var, looper);
        this.c = eVar;
        kgVar.K(eVar);
        eVar.J(kgVar);
        eVar.J(bVar);
        copyOnWriteArraySet3.add(kgVar);
        copyOnWriteArraySet.add(kgVar);
        copyOnWriteArraySet4.add(kgVar);
        copyOnWriteArraySet2.add(kgVar);
        B0(kgVar);
        a00Var.a(handler, kgVar);
        this.n = new com.google.android.exoplayer2.a(context, handler, bVar);
        this.f201o = new AudioFocusManager(context, handler, bVar);
        this.p = new hx8(context);
        this.q = new i29(context);
        this.O = ut0Var;
    }
}
