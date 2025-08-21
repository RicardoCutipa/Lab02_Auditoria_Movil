package o;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.util.ProductionEnv;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import o.p56;
import o.pe3;
import o.uu5;
/* loaded from: classes3.dex */
public class qf7 extends Player.b implements uu5.b, fo8 {
    @Inject
    public uu5 a;
    @Inject
    a00 b;
    public boolean c;
    public pe3 d;
    public Player.c e;
    public ve3 f;
    public final List g;
    public ds1 h;
    public pe3.a i;
    public final p56 j;
    public rx.e k;
    public boolean l;
    public ne3 m;
    public AbstractMediaControlView n;

    /* renamed from: o  reason: collision with root package name */
    public Context f639o;
    public boolean p;
    public ReceiverMonitor.c q;
    public qr7 r;

    /* loaded from: classes3.dex */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            boolean z;
            if (com.phoenix.download.b.c() > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements p56.a {
        public b() {
        }

        @Override // o.p56.a
        public void a(int i, long j) {
            qf7.this.C(i, j);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            gn6.g("checkD");
            if (bool.booleanValue() && qf7.this.d != null && qf7.this.d.t() != null) {
                qf7.this.d.t().isDownloadingWhenStart = true;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void J0(qf7 qf7Var);
    }

    public qf7(Context context) {
        this(context, false);
    }

    public final void A() {
        for (ee3 ee3Var : this.g) {
            if (ee3Var != null) {
                ee3Var.b();
            }
        }
    }

    public final void B(ExoPlaybackException exoPlaybackException) {
        for (ee3 ee3Var : this.g) {
            if (ee3Var != null) {
                ee3Var.e(exoPlaybackException);
            }
        }
    }

    public final void C(int i, long j) {
        for (ee3 ee3Var : this.g) {
            if (ee3Var != null) {
                ee3Var.j(i, j);
            }
        }
    }

    public final void D(int i, int i2) {
        for (ee3 ee3Var : this.g) {
            if (ee3Var != null) {
                ee3Var.a(i, i2);
            }
        }
    }

    public void E() {
        ProductionEnv.d("SnapTubePlayManager", "onDestroy");
        this.j.g(null);
        this.j.j();
        Runnable m = this.a.m(this.d);
        if (m != null) {
            PhoenixApplication.L().post(m);
        }
    }

    public void F() {
        pe3 pe3Var = this.d;
        if (pe3Var == null) {
            return;
        }
        pe3Var.setPlayWhenReady(false);
        pe3Var.pause();
    }

    public void G() {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            pe3Var.setPlayWhenReady(true);
        }
    }

    public final void H() {
        boolean isInPictureInPictureMode;
        AbstractMediaControlView abstractMediaControlView = this.n;
        if (abstractMediaControlView != null) {
            abstractMediaControlView.setPlayer(null);
        }
        ne3 ne3Var = this.m;
        if (ne3Var != null) {
            ne3Var.setControlView(null);
            this.m.setPlayer(null);
            ((View) this.m).setVisibility(8);
            View view = (View) this.m;
            Activity j = vv7.j(view);
            if (j != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    isInPictureInPictureMode = j.isInPictureInPictureMode();
                    if (!isInPictureInPictureMode) {
                        return;
                    }
                } else {
                    return;
                }
            }
            view.setVisibility(0);
        }
    }

    public void I(ee3 ee3Var) {
        this.g.remove(ee3Var);
    }

    public final void J() {
        ProductionEnv.d("SnapTubePlayManager", "removeReleaseRunnable");
        Runnable m = this.a.m(this.d);
        if (m != null) {
            PhoenixApplication.L().removeCallbacks(m);
        }
    }

    public void K() {
        rr5.a.e();
        if (w()) {
            return;
        }
        this.d.B(PlaySpeed.NORMAL.getSpeed());
    }

    public void L(long j) {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            pe3Var.seekTo(j);
        }
    }

    public void M(AbstractMediaControlView abstractMediaControlView) {
        AbstractMediaControlView abstractMediaControlView2 = this.n;
        if (abstractMediaControlView2 != null) {
            abstractMediaControlView2.setPlayer(null);
            this.n.setVisibility(8);
        }
        this.n = abstractMediaControlView;
        ne3 ne3Var = this.m;
        if (ne3Var != null) {
            ne3Var.setControlView(abstractMediaControlView);
        }
    }

    public void N(boolean z) {
        this.c = z;
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            pe3Var.H(z);
        }
    }

    public void O(pe3.a aVar) {
        this.i = aVar;
    }

    public void P(Player.c cVar) {
        this.e = cVar;
    }

    public void Q(ne3 ne3Var) {
        this.m = ne3Var;
    }

    public final void R() {
        if (!w() && rf7.a() && (this.f instanceof uv5)) {
            this.f = com.snaptube.videoPlayer.preload.a.r();
        }
    }

    public void S(float f) {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            pe3Var.B(f);
            if (this.d.g()) {
                rr5.a.g(PlaySpeed.from(f));
            }
        }
    }

    public void T(VideoPlayInfo videoPlayInfo) {
        String Q;
        if (videoPlayInfo == null) {
            return;
        }
        pe3 k = this.a.k();
        this.d = this.a.l(videoPlayInfo);
        J();
        if (k != null && k == this.d) {
            k.stop(videoPlayInfo.resetPlayer);
            this.a.z();
        }
        this.l = false;
        this.a.G(this);
        StringBuilder sb = new StringBuilder();
        sb.append("use player: ");
        sb.append(this.d.Q());
        sb.append("; last player: ");
        if (k == null) {
            Q = "null";
        } else {
            Q = k.Q();
        }
        sb.append(Q);
        ProductionEnv.debugLog("player", sb.toString());
        R();
        u();
        this.d.S(this.i);
        this.d.Y(videoPlayInfo.screenMode);
        ne3 ne3Var = this.m;
        if (ne3Var != null) {
            ne3Var.setPlayer(this.d);
            this.m.setControlView(this.n);
        }
        this.d.setPlayWhenReady(videoPlayInfo.playWhenReady);
        this.d.J(this);
        this.d.a(this);
        ne3 ne3Var2 = this.m;
        if (ne3Var2 instanceof View) {
            ((View) ne3Var2).setVisibility(0);
        }
        this.j.h(this.d);
        this.j.g(new b());
        k();
        x(videoPlayInfo);
        this.d.o(videoPlayInfo);
    }

    public void U(boolean z) {
        if (w()) {
            return;
        }
        this.d.stop(z);
        b();
    }

    public final void V() {
        qr7 qr7Var = this.r;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.r = null;
        }
    }

    @Override // o.uu5.b
    public void b() {
        this.a.G(null);
        if (this.q != null) {
            ReceiverMonitor.d().i(this.q);
        }
        this.d.S(null);
        this.d.s(this);
        this.d.d(this);
        H();
        this.l = true;
        A();
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void e(ExoPlaybackException exoPlaybackException) {
        Player.c cVar = this.e;
        if (cVar != null) {
            cVar.e(exoPlaybackException);
        }
        B(exoPlaybackException);
        this.a.E(this.d);
        U(true);
    }

    public void i(ee3 ee3Var) {
        if (!this.g.contains(ee3Var)) {
            this.g.add(ee3Var);
        }
    }

    public boolean j() {
        return uu5.I();
    }

    public final void k() {
        V();
        this.r = this.k.g(pu6.d()).d(new c(), new d());
    }

    public long l() {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            return pe3Var.getCurrentPosition();
        }
        return 0L;
    }

    public long m() {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            return pe3Var.getDuration();
        }
        return 0L;
    }

    @Override // o.fo8
    public /* synthetic */ void n(int i, int i2) {
        eo8.a(this, i, i2);
    }

    public int o() {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            return pe3Var.getPlaybackState();
        }
        return 1;
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onPlayerStateChanged(boolean z, int i) {
        Player.c cVar = this.e;
        if (cVar != null) {
            cVar.onPlayerStateChanged(z, i);
        }
        this.j.f(z, i);
        z(z, i);
        if (i == 1) {
            N(this.c);
        }
        if (!w() && this.d.t() != null) {
            VideoPlayInfo t = this.d.t();
            if (i == 2) {
                t.blockStart();
            } else {
                t.blockStop();
            }
        }
    }

    @Override // o.fo8
    public void onRenderedFirstFrame() {
        for (ee3 ee3Var : this.g) {
            ee3Var.onRenderedFirstFrame();
        }
    }

    @Override // o.fo8
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        D(i, i2);
    }

    public boolean p() {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            return pe3Var.getPlayWhenReady();
        }
        return true;
    }

    public pe3 q() {
        return this.d;
    }

    public ve3 r() {
        return this.f;
    }

    public float t() {
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            return pe3Var.c();
        }
        return 1.0f;
    }

    public final void u() {
        pe3 pe3Var = this.d;
        if (pe3Var instanceof uv5) {
            this.h = new d72(this.p, this.b);
        } else if (pe3Var.g()) {
            this.h = new mf5(this.p);
        } else {
            this.h = new sf1();
        }
    }

    public boolean w() {
        if (this.d != null && !this.l) {
            return false;
        }
        return true;
    }

    public final void x(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null) {
            return;
        }
        this.q = new ap8(videoPlayInfo);
        ReceiverMonitor.d().c(this.q);
    }

    public final void z(boolean z, int i) {
        for (ee3 ee3Var : this.g) {
            if (ee3Var != null) {
                ee3Var.i(z, i);
            }
        }
    }

    public qf7(Context context, boolean z) {
        this.g = new LinkedList();
        this.j = new p56();
        this.k = rx.e.b(new a());
        this.l = true;
        this.f639o = context;
        ((e) fb1.a(context.getApplicationContext())).J0(this);
        Activity i = vv7.i(context);
        if (i != null) {
            i.setVolumeControlStream(3);
        }
        this.p = z;
    }
}
