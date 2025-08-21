package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.MergingMediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.ktx.view.ViewKt;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Collections;
import java.util.List;
import net.pubnative.library.request.PubnativeRequest;
import o.pe3;
/* loaded from: classes3.dex */
public class b72 extends x50 {
    public final Context g;
    public final com.google.android.exoplayer2.j h;
    public View i;
    public int j;
    public pv k;
    public a.InterfaceC0227a l;
    public ac2 m;
    public DefaultTrackSelector n;

    /* renamed from: o  reason: collision with root package name */
    public zz7 f531o;
    public Player.c p;
    public int q;

    public b72(Context context, DefaultTrackSelector defaultTrackSelector, s44 s44Var, String str) {
        super(context);
        this.j = 1;
        this.p = new a();
        this.q = 0;
        this.g = context.getApplicationContext();
        this.n = defaultTrackSelector;
        com.google.android.exoplayer2.j b = g72.b(context, new DefaultRenderersFactory(context), defaultTrackSelector, s44Var);
        this.h = b;
        b.N0(i17.d);
        b.J(this.p);
        this.k = new pv(this, str);
        i0();
    }

    @Override // o.x50, o.pe3
    public void B(float f) {
        com.google.android.exoplayer2.j jVar = this.h;
        if (jVar == null) {
            return;
        }
        jVar.M0(new it5(Math.round(f * 100.0f) / 100.0f));
    }

    @Override // o.pe3
    public boolean C() {
        return false;
    }

    @Override // o.pe3
    public ie3 G() {
        return null;
    }

    @Override // o.pe3
    public boolean I() {
        return true;
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void J(Player.c cVar) {
        super.J(cVar);
    }

    @Override // o.x50
    public void K(int i) {
        super.K(i);
        this.j = i;
    }

    @Override // o.pe3
    public String Q() {
        return "ExoLocalPlayer:2.11.8";
    }

    @Override // o.x50, o.pe3
    public Bitmap W() {
        View view = this.i;
        if (view instanceof TextureView) {
            return ((TextureView) view).getBitmap();
        }
        return super.W();
    }

    @Override // o.pe3
    public void Y(int i) {
        this.q = i;
    }

    @Override // o.x50, o.pe3
    public void a(fo8 fo8Var) {
        this.h.a(fo8Var);
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean b() {
        return this.h.b();
    }

    @Override // o.x50, o.pe3
    public float c() {
        it5 playbackParameters = getPlaybackParameters();
        if (playbackParameters == null) {
            return 1.0f;
        }
        return playbackParameters.a;
    }

    @Override // o.x50, o.pe3
    public void d(fo8 fo8Var) {
        this.h.d(fo8Var);
    }

    @Override // o.pe3
    public ie3 f() {
        return null;
    }

    public final void f0(SubtitleView subtitleView) {
        zz7 zz7Var = this.f531o;
        if (zz7Var != null && zz7Var == subtitleView) {
            return;
        }
        this.f531o = subtitleView;
        if (this.h != null && subtitleView != null) {
            if (subtitleView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) subtitleView.getLayoutParams();
                int b = jk1.b(GlobalConfig.getAppContext(), 120);
                marginLayoutParams.rightMargin = b;
                marginLayoutParams.leftMargin = b;
                subtitleView.setLayoutParams(marginLayoutParams);
            }
            this.h.A(subtitleView);
        }
    }

    @Override // o.x50, o.pe3
    public boolean g() {
        return false;
    }

    public final com.google.android.exoplayer2.source.g g0(String str) {
        if (str == null) {
            return null;
        }
        Context context = this.g;
        com.google.android.exoplayer2.upstream.c cVar = new com.google.android.exoplayer2.upstream.c(context, ni8.e0(context, PubnativeRequest.Parameters.TEST));
        return new k.a(cVar).createMediaSource(Uri.parse(str));
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
        return this.h.getBufferedPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        return this.h.getCurrentPeriodIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return this.h.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.k getCurrentTimeline() {
        return this.h.getCurrentTimeline();
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray getCurrentTrackGroups() {
        return this.h.getCurrentTrackGroups();
    }

    @Override // com.google.android.exoplayer2.Player
    public a78 getCurrentTrackSelections() {
        return this.h.getCurrentTrackSelections();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
        return this.h.getCurrentWindowIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        long duration = this.h.getDuration();
        if (duration == C.TIME_UNSET) {
            return 0L;
        }
        return duration;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        return this.h.getPlayWhenReady();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public it5 getPlaybackParameters() {
        com.google.android.exoplayer2.j jVar = this.h;
        if (jVar == null) {
            return it5.e;
        }
        return jVar.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.j;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
        return this.h.getRendererCount();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int i) {
        return this.h.getRendererType(i);
    }

    public final boolean h0(ExoPlaybackException exoPlaybackException) {
        Throwable cause = exoPlaybackException.getCause();
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null && (cause instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) cause).responseCode == 403) {
            int i = videoPlayInfo.retryTime;
            videoPlayInfo.retryTime = i + 1;
            if (i < 3) {
                o(videoPlayInfo);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // o.pe3
    public List i() {
        return Collections.emptyList();
    }

    public final void i0() {
        this.l = new ro6();
        wf1 wf1Var = new wf1();
        wf1Var.a(9);
        this.m = wf1Var;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isCurrentWindowSeekable() {
        return this.h.isCurrentWindowSeekable();
    }

    public final void j0(boolean z) {
        int i = 0;
        while (true) {
            if (i < this.h.getRendererCount()) {
                if (this.h.getRendererType(i) == 2) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        this.n.N(i, z);
    }

    @Override // o.pe3
    public boolean k() {
        return false;
    }

    public final void k0(boolean z) {
        View view = this.i;
        if (view == null) {
            return;
        }
        view.setKeepScreenOn(z);
    }

    public final void l0(View view) {
        if (view == null) {
            this.h.setVideoSurface(null);
        } else if (view instanceof SurfaceView) {
            this.h.setVideoSurfaceView((SurfaceView) view);
        } else if (view instanceof TextureView) {
            this.h.setVideoTextureView((TextureView) view);
        } else {
            throw new RuntimeException(view.getClass().getName() + " is neither SurfaceView nor TextureView");
        }
    }

    @Override // o.pe3
    public void n(BasePlayerView basePlayerView) {
        if (basePlayerView == null) {
            zz7 zz7Var = this.f531o;
            if (zz7Var != null) {
                this.h.N(zz7Var);
                this.f531o = null;
            }
            l0(null);
            ViewKt.f(this.i);
            ViewKt.i(this.i);
            this.i = null;
            return;
        }
        j0(false);
        basePlayerView.setPlayInLocal();
        ViewGroup videoContainer = basePlayerView.getVideoContainer();
        if (videoContainer == null) {
            return;
        }
        View view = this.i;
        if (view != null && view.getParent() != null && this.i.getParent() == videoContainer) {
            return;
        }
        if (this.i == null) {
            View childAt = videoContainer.getChildAt(0);
            if (!(childAt instanceof TextureView) && !(childAt instanceof SurfaceView)) {
                this.i = new SurfaceView(this.g);
            } else {
                this.i = childAt;
            }
            l0(this.i);
        }
        if (this.i.getParent() == null || this.i.getParent() != videoContainer) {
            if (this.i.getParent() != null) {
                ((ViewGroup) this.i.getParent()).removeAllViews();
            }
            this.i.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            videoContainer.removeAllViews();
            videoContainer.addView(this.i);
        }
        f0(basePlayerView.getSubtitleView());
    }

    @Override // o.pe3
    public void o(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo != null && !TextUtils.isEmpty(videoPlayInfo.fileUrl)) {
            videoPlayInfo.resetHasPlayedTime();
            videoPlayInfo.videoUrl = videoPlayInfo.fileUrl;
            boolean u = u(videoPlayInfo);
            c0(videoPlayInfo);
            if (!videoPlayInfo.resetPlayer) {
                videoPlayInfo.resetPlayer = true;
                return;
            }
            if (videoPlayInfo.retryTime == 0 || u) {
                this.d.E();
                cs5.a(videoPlayInfo.videoUrl + Q());
            }
            K(Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
            com.google.android.exoplayer2.source.g g0 = g0(videoPlayInfo.videoUrl);
            if (g0 == null) {
                M(ExoPlaybackException.createForRenderer(new Exception("VIDEO_SOURCE_EMPTY"), 0, null, 4));
                return;
            }
            K(10003);
            com.google.android.exoplayer2.source.g a2 = er7.a(this.l, videoPlayInfo.fileUrl);
            if (a2 != null) {
                g0 = new MergingMediaSource(g0, a2);
            }
            this.h.H0(g0);
            if (!t().playWhenReady) {
                setPlayWhenReady(false);
            }
            if (videoPlayInfo.isResumeLastPosition()) {
                long a3 = this.e.a(videoPlayInfo);
                if (a3 > 0) {
                    t().position = a3;
                    t().lastSoughtPosition = t().position;
                }
            }
            if (t().position > 0) {
                this.h.seekTo(t().position);
                t().position = 0L;
                K(this.j);
            }
        }
    }

    @Override // o.pe3
    public boolean p() {
        return true;
    }

    @Override // o.x50, o.pe3
    public void pause() {
        zt5 zt5Var = this.d;
        if (zt5Var != null) {
            zt5Var.K();
        }
    }

    @Override // o.x50, o.pe3
    public pv q() {
        return this.k;
    }

    @Override // o.pe3
    public int r() {
        return 3;
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        this.h.release();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void s(Player.c cVar) {
        super.s(cVar);
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void seekTo(long j) {
        super.seekTo(j);
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null) {
            long j2 = videoPlayInfo.hasPlayedTime;
            long currentPosition = getCurrentPosition();
            VideoPlayInfo videoPlayInfo2 = this.a;
            videoPlayInfo.hasPlayedTime = j2 + (currentPosition - videoPlayInfo2.lastSoughtPosition);
            videoPlayInfo2.lastSoughtPosition = j;
        }
        this.h.seekTo(j);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z) {
        this.h.setPlayWhenReady(z);
        if (z) {
            this.k.u();
        }
        k0(z);
        if (t() != null) {
            t().playWhenReady = z;
        }
    }

    @Override // o.pe3
    public void setVolume(float f) {
        com.google.android.exoplayer2.j jVar = this.h;
        if (jVar == null || jVar.getVolume() == 0.0f) {
            return;
        }
        this.h.setVolume(f);
    }

    @Override // o.pe3, com.google.android.exoplayer2.Player
    public void stop(boolean z) {
        if (z) {
            stop();
        }
    }

    @Override // o.pe3
    public boolean v() {
        return false;
    }

    @Override // o.pe3
    public boolean w() {
        return false;
    }

    @Override // o.pe3
    public boolean y() {
        return false;
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        this.e.b(this.a, getCurrentPosition(), getDuration());
        this.k.m(false);
        if (t() != null) {
            t().hasPlayedTime += getCurrentPosition() - t().lastSoughtPosition;
        }
        this.d.D();
        this.h.stop(true);
        c0(null);
        k0(false);
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int i, long j) {
        this.h.seekTo(i, j);
    }

    /* loaded from: classes3.dex */
    public class a extends Player.b {
        public a() {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void e(ExoPlaybackException exoPlaybackException) {
            if (b72.this.h0(exoPlaybackException)) {
                return;
            }
            b72.this.M(exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onLoadingChanged(boolean z) {
            b72.this.A(z);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            b72.this.j = i;
            if (i == 3) {
                b72.this.d.C(-1L);
            }
            b72.this.d.H(z, i);
            b72.this.K(i);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPositionDiscontinuity(int i) {
            b72.this.N(i);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void s(TrackGroupArray trackGroupArray, a78 a78Var) {
            b72.this.a0(trackGroupArray, a78Var);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void v(com.google.android.exoplayer2.k kVar, Object obj, int i) {
            b72.this.Z(kVar, obj, i);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void a(it5 it5Var) {
        }
    }

    @Override // o.pe3
    public void H(boolean z) {
    }

    @Override // o.pe3
    public void S(pe3.a aVar) {
    }

    @Override // o.pe3
    public void h(ie3 ie3Var) {
    }

    @Override // o.pe3
    public void m(boolean z) {
    }
}
