package o;

import android.content.Context;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.snaptube.exoplayer.impl.AspectRatio;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.musicPlayer.AudioNoisyHelper;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import o.ps5;
/* loaded from: classes3.dex */
public class z54 implements ps5 {
    public static final String p = "z54";
    public final Context a;
    public final WifiManager.WifiLock b;
    public int c;
    public boolean d;
    public volatile long f;
    public volatile String g;
    public volatile Uri h;
    public qf7 k;
    public BasePlayerView l;
    public final AudioNoisyHelper n;
    public final CopyOnWriteArraySet e = new CopyOnWriteArraySet();
    public boolean i = false;
    public boolean j = false;
    public AspectRatio m = AspectRatio.AR_ASPECT_FILL_PARENT;

    /* renamed from: o  reason: collision with root package name */
    public Player.c f690o = new b();

    /* loaded from: classes3.dex */
    public class a extends kb7 {
        public a() {
        }

        @Override // o.kb7, o.ee3
        public void onRenderedFirstFrame() {
            Iterator it2 = z54.this.e.iterator();
            while (it2.hasNext()) {
                ((ps5.a) it2.next()).onRenderedFirstFrame();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b extends Player.b {
        public b() {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void e(ExoPlaybackException exoPlaybackException) {
            z54.this.c = 7;
            Iterator it2 = z54.this.e.iterator();
            while (it2.hasNext()) {
                ((ps5.a) it2.next()).a(exoPlaybackException);
            }
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            String str = z54.p;
            ProductionEnv.d(str, "onPlayerStateChanged exo state: " + i);
            if (i == 1) {
                z54.this.c = 0;
            } else if (i == 2) {
                z54.this.c = 6;
            } else if (i != 3) {
                if (i == 4) {
                    z54.this.c = 2;
                    z54.this.v();
                }
            } else if (z) {
                z54.this.c = 3;
            } else {
                z54.this.c = 2;
            }
            z54.this.s();
        }
    }

    public z54(Context context) {
        qf7 qf7Var = new qf7(context);
        this.k = qf7Var;
        qf7Var.P(this.f690o);
        this.k.i(new a());
        this.a = context;
        this.b = ((WifiManager) context.getSystemService("wifi")).createWifiLock(1, "snaptube_music_palyer_wifi_lock");
        this.n = new AudioNoisyHelper(context, new tu2() { // from class: o.y54
            @Override // o.tu2
            public final Object invoke() {
                dd8 t;
                t = z54.this.t();
                return t;
            }
        });
    }

    @Override // o.ps5
    public boolean a() {
        return this.d;
    }

    @Override // o.ps5
    public boolean b() {
        qf7 qf7Var = this.k;
        if (qf7Var != null && qf7Var.p()) {
            return true;
        }
        return false;
    }

    @Override // o.ps5
    public void c(AspectRatio aspectRatio) {
        this.m = aspectRatio;
        BasePlayerView basePlayerView = this.l;
        if (basePlayerView != null) {
            basePlayerView.W(aspectRatio);
        }
    }

    @Override // o.ps5
    public void d(BasePlayerView basePlayerView) {
        this.l = basePlayerView;
        this.k.Q(basePlayerView);
        if (basePlayerView != null) {
            basePlayerView.setVisibility(0);
            basePlayerView.setPlayer(this.k.q());
        } else if (this.k.q() != null) {
            this.k.q().n(null);
        }
    }

    @Override // o.ps5
    public float e() {
        return this.k.t();
    }

    @Override // o.ps5
    public AspectRatio f() {
        return this.m;
    }

    @Override // o.ps5
    public void g(MediaSessionCompat.QueueItem queueItem, boolean z, long j, Bundle bundle, boolean z2, boolean z3, boolean z4) {
        String str;
        this.d = false;
        this.i = true;
        this.j = z4;
        this.n.c();
        String mediaId = queueItem.getDescription().getMediaId();
        boolean z5 = !TextUtils.equals(mediaId, this.g);
        if (z5 || z) {
            this.f = 0L;
            this.g = mediaId;
        }
        Uri mediaUri = queueItem.getDescription().getMediaUri();
        if ((!og8.b(this.h, mediaUri)) || z) {
            this.f = 0L;
            this.h = mediaUri;
        }
        w87.a.a();
        int i = this.c;
        if ((i == 3 || i == 2 || i == 6) && !z2 && !z5 && this.k != null) {
            s();
            return;
        }
        this.c = 1;
        w(false);
        if (queueItem.getDescription() != null && queueItem.getDescription().getExtras() != null) {
            str = queueItem.getDescription().getExtras().getString(MediaMetadataCompat.METADATA_KEY_COMPILATION);
        } else {
            str = "";
        }
        VideoPlayInfo videoPlayInfo = new VideoPlayInfo();
        videoPlayInfo.fileUrl = str;
        videoPlayInfo.setReportParams(bundle);
        videoPlayInfo.setAudio(z3);
        videoPlayInfo.playWhenReady = z4;
        if (j > 0) {
            videoPlayInfo.position = j;
        }
        videoPlayInfo.setResumeLastPosition(!z);
        if (bundle != null) {
            String string = bundle.getString("position_source");
            if (!TextUtils.isEmpty(string)) {
                videoPlayInfo.pos = string;
            }
        }
        if (this.k == null) {
            return;
        }
        this.c = 6;
        this.b.acquire();
        u(this.c);
        PhoenixApplication.B().C().j(str, false);
        y(videoPlayInfo);
    }

    @Override // o.ps5
    public long getCurrentPosition() {
        qf7 qf7Var = this.k;
        if (qf7Var != null) {
            return qf7Var.l();
        }
        return this.f;
    }

    @Override // o.ps5
    public long getDuration() {
        qf7 qf7Var = this.k;
        if (qf7Var == null) {
            return -1L;
        }
        return qf7Var.m();
    }

    @Override // o.ps5
    public int getState() {
        return this.c;
    }

    @Override // o.ps5
    public void h(int i) {
        this.c = i;
    }

    @Override // o.ps5
    public void i(long j) {
        this.f = j;
    }

    @Override // o.ps5
    public boolean isConnected() {
        return true;
    }

    @Override // o.ps5
    public boolean isCurrentWindowSeekable() {
        pe3 q = this.k.q();
        if (q == null) {
            return false;
        }
        return q.isCurrentWindowSeekable();
    }

    @Override // o.ps5
    public void j(int i) {
        ProductionEnv.d(p, "seekTo called with " + i);
        qf7 qf7Var = this.k;
        if (qf7Var == null) {
            this.f = i;
            return;
        }
        if (qf7Var.p()) {
            this.c = 6;
        }
        long j = i;
        this.f = j;
        this.k.L(j);
        u(this.c);
    }

    @Override // o.ps5
    public void k(ps5.a aVar) {
        this.e.add(aVar);
    }

    @Override // o.ps5
    public void l(float f) {
        this.k.S(f);
    }

    @Override // o.ps5
    public void onDestroy() {
        this.k.E();
    }

    @Override // o.ps5
    public void pause() {
        int i = this.c;
        if (i != 1 && i != 0) {
            if (i == 3 || i == 6) {
                qf7 qf7Var = this.k;
                if (qf7Var != null && qf7Var.p()) {
                    this.k.F();
                    this.f = this.k.l();
                }
                w(false);
            }
            this.c = 2;
            u(2);
            this.n.b();
        }
    }

    public final void s() {
        if (this.i) {
            x();
            this.i = false;
            this.j = false;
        }
        u(this.c);
    }

    @Override // o.ps5
    public void stop(boolean z) {
        this.c = 1;
        if (z) {
            u(1);
        }
        this.f = getCurrentPosition();
        this.n.d();
        w(true);
        if (this.b.isHeld()) {
            this.b.release();
        }
    }

    public final /* synthetic */ dd8 t() {
        if (b()) {
            pause();
            return null;
        }
        return null;
    }

    public final void u(int i) {
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((ps5.a) it2.next()).c(i);
        }
    }

    public final void v() {
        ProductionEnv.d(p, "onCompletion from MediaPlayer");
        this.d = true;
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((ps5.a) it2.next()).onCompletion();
        }
    }

    public final void w(boolean z) {
        qf7 qf7Var;
        String str = p;
        ProductionEnv.d(str, "relaxResources. releaseMediaPlayer=" + z);
        if (z && (qf7Var = this.k) != null) {
            qf7Var.U(true);
        }
        if (this.b.isHeld()) {
            this.b.release();
        }
    }

    public final void x() {
        qf7 qf7Var = this.k;
        if (qf7Var != null) {
            if (!qf7Var.p() || this.c == 2) {
                if (this.f != this.k.l()) {
                    this.k.L(this.f);
                    this.c = 6;
                }
                if (this.j) {
                    this.k.G();
                }
            }
        }
    }

    public final void y(VideoPlayInfo videoPlayInfo) {
        this.k.T(videoPlayInfo);
    }
}
