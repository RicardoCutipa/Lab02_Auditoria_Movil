package com.snaptube.playerv2.player;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer;
import com.pierfrancescosoffritti.youtubeplayer.YouTubePlayerView;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.exoplayer.impl.WebViewPlaybackQuality;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.playerv2.exception.LoadVideoFailedException;
import com.snaptube.playerv2.exception.MediaSourceNotFoundException;
import com.snaptube.playerv2.exception.NetworkDisconnectedException;
import com.snaptube.playerv2.exception.PlayerInitializationException;
import com.snaptube.playerv2.exception.PrepareFailedException;
import com.snaptube.playerv2.exception.VideoIncompatibleWithH5Exception;
import com.snaptube.playerv2.exception.VideoIncompatibleWithIFrameException;
import com.snaptube.playerv2.player.WebViewPlayerImpl;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.security.InvalidParameterException;
import kotlin.b;
import o.b82;
import o.cr3;
import o.cs5;
import o.ee5;
import o.fb1;
import o.hb9;
import o.i14;
import o.ie3;
import o.nf1;
import o.nf3;
import o.q18;
import o.tu2;
import o.uu5;
import o.y50;
import o.z35;
import o.z69;
import o.zo8;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class WebViewPlayerImpl extends y50 implements YouTubePlayer.g {
    public static final a C = new a(null);
    public static final i14 D = b.b(new tu2() { // from class: com.snaptube.playerv2.player.WebViewPlayerImpl$Companion$instance$2
        @Override // o.tu2
        @NotNull
        public final WebViewPlayerImpl invoke() {
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            return new WebViewPlayerImpl(appContext, null);
        }
    });
    public final Runnable A;
    public long B;
    public final Context j;
    public String k;
    public final String l;
    public YouTubePlayerView m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f390o;
    public boolean p;
    public long q;
    public boolean r;
    public boolean s;
    public int t;
    public final long u;
    public final long v;
    public long w;
    public long x;
    public ee5 y;
    public final Runnable z;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final IPlayer a() {
            return (IPlayer) WebViewPlayerImpl.D.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ WebViewPlayerImpl(Context context, nf1 nf1Var) {
        this(context);
    }

    public static final void X(WebViewPlayerImpl webViewPlayerImpl) {
        cr3.f(webViewPlayerImpl, "this$0");
        z69.g(webViewPlayerImpl.y);
    }

    public static final void Z(WebViewPlayerImpl webViewPlayerImpl) {
        cr3.f(webViewPlayerImpl, "this$0");
        ProductionEnv.debugLog(webViewPlayerImpl.l, "Load video timeout");
        uu5.B(webViewPlayerImpl.j, true);
        VideoPlayInfo A = webViewPlayerImpl.A();
        webViewPlayerImpl.E(new LoadVideoFailedException("video: " + A));
        webViewPlayerImpl.setPlayWhenReady(false);
    }

    public static final void a0(WebViewPlayerImpl webViewPlayerImpl) {
        cr3.f(webViewPlayerImpl, "this$0");
        ProductionEnv.debugLog(webViewPlayerImpl.l, "Prepare video timeout");
        uu5.B(webViewPlayerImpl.j, true);
        VideoPlayInfo A = webViewPlayerImpl.A();
        webViewPlayerImpl.E(new PrepareFailedException("video: " + A));
        webViewPlayerImpl.setPlayWhenReady(false);
    }

    @Override // o.y50
    public void G(int i) {
        super.G(i);
        if (i == 3) {
            q18.a.removeCallbacks(this.A);
        }
    }

    public final void W(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        q18.a.postDelayed(new Runnable() { // from class: o.pz8
            @Override // java.lang.Runnable
            public final void run() {
                WebViewPlayerImpl.X(WebViewPlayerImpl.this);
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.f390o = z;
        nf3 property = ReportPropertyBuilder.e().setEventName("VideoPlay").setAction("preload_webview_player.start").setProperty("is_preload", Boolean.valueOf(this.f390o));
        zo8 zo8Var = zo8.a;
        property.setProperty("position_source", zo8Var.b(this.k)).reportEvent();
        this.B = System.currentTimeMillis();
        ProductionEnv.debugLog("VideoPlayLogger", "action = preload_webview_player.start, pos = " + zo8Var.b(this.k));
        YouTubePlayerView youTubePlayerView = this.m;
        YouTubePlayerView youTubePlayerView2 = null;
        if (youTubePlayerView != null) {
            if (youTubePlayerView == null) {
                cr3.w("mPlayer");
                youTubePlayerView = null;
            }
            youTubePlayerView.a();
            YouTubePlayerView youTubePlayerView3 = this.m;
            if (youTubePlayerView3 == null) {
                cr3.w("mPlayer");
                youTubePlayerView3 = null;
            }
            youTubePlayerView3.i(this);
            YouTubePlayerView youTubePlayerView4 = this.m;
            if (youTubePlayerView4 == null) {
                cr3.w("mPlayer");
                youTubePlayerView4 = null;
            }
            youTubePlayerView4.h();
        }
        G(10003);
        YouTubePlayerView youTubePlayerView5 = new YouTubePlayerView(this.j);
        this.m = youTubePlayerView5;
        youTubePlayerView5.b(this);
        View C2 = C();
        if (C2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) C2;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        View C3 = C();
        if (C3 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) C3;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            YouTubePlayerView youTubePlayerView6 = this.m;
            if (youTubePlayerView6 == null) {
                cr3.w("mPlayer");
            } else {
                youTubePlayerView2 = youTubePlayerView6;
            }
            viewGroup2.addView(youTubePlayerView2);
        }
    }

    public final void Y() {
        VideoDetailInfo videoDetailInfo;
        Long l;
        VideoDetailInfo videoDetailInfo2;
        VideoPlayInfo A = A();
        if (A == null) {
            return;
        }
        if (!this.n) {
            Handler handler = q18.a;
            handler.removeCallbacks(this.z);
            handler.postDelayed(this.z, this.u);
            W(false);
            return;
        }
        long j = 0;
        this.x = 0L;
        this.w = A.videoDetailInfo.M;
        Handler handler2 = q18.a;
        handler2.removeCallbacks(this.z);
        handler2.removeCallbacks(this.A);
        handler2.postDelayed(this.A, this.v);
        VideoPlayInfo A2 = A();
        YouTubePlayerView youTubePlayerView = null;
        if (A2 != null) {
            VideoPlayInfo A3 = A();
            if (A3 != null && (videoDetailInfo2 = A3.videoDetailInfo) != null) {
                l = Long.valueOf(videoDetailInfo2.M);
            } else {
                l = null;
            }
            A2.position = l.longValue();
        }
        K(true);
        String H = hb9.H(A.videoUrl);
        long j2 = this.q;
        VideoPlayInfo A4 = A();
        if (A4 != null && (videoDetailInfo = A4.videoDetailInfo) != null) {
            j = videoDetailInfo.M;
        }
        long j3 = j2 + j;
        VideoPlayInfo A5 = A();
        if (A5 != null) {
            A5.lastSoughtPosition = this.q;
        }
        YouTubePlayerView youTubePlayerView2 = this.m;
        if (youTubePlayerView2 == null) {
            cr3.w("mPlayer");
        } else {
            youTubePlayerView = youTubePlayerView2;
        }
        youTubePlayerView.d(H, ((float) j3) / 1000.0f);
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void a(double d) {
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void b(String str) {
    }

    @Override // o.qh3
    public void c(long j, boolean z) {
        VideoPlayInfo A = A();
        if (A == null) {
            return;
        }
        if (z) {
            A.seekTimes++;
        }
        R();
        long j2 = A.videoDetailInfo.M + j;
        A.lastSoughtPosition = j;
        YouTubePlayerView youTubePlayerView = this.m;
        if (youTubePlayerView == null) {
            cr3.w("mPlayer");
            youTubePlayerView = null;
        }
        youTubePlayerView.j(((int) j2) / 1000);
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void e(int i) {
        L(new WebViewPlaybackQuality(i, true));
        M(z());
    }

    @Override // o.qh3
    public long getBufferedPosition() {
        return 0L;
    }

    @Override // o.qh3
    public long getCurrentPosition() {
        if (A() == null) {
            return 0L;
        }
        long j = this.w;
        VideoPlayInfo A = A();
        cr3.c(A);
        return j - A.videoDetailInfo.M;
    }

    @Override // o.y50, o.qh3
    public long getDuration() {
        long duration = super.getDuration();
        if (duration <= 0) {
            return this.x;
        }
        return duration;
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public String getName() {
        return "YouTubeWebView";
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public boolean getPlayWhenReady() {
        return this.p;
    }

    @Override // o.qh3
    public void h(ie3 ie3Var) {
        cr3.f(ie3Var, Format.Fields.QUALITY);
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void k(String str) {
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void m(float f) {
        this.x = f * 1000;
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void n() {
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void onError(int i) {
        Handler handler = q18.a;
        handler.removeCallbacks(this.z);
        handler.removeCallbacks(this.A);
        boolean z = this.f390o;
        if (z && i != 4) {
            this.f390o = false;
            this.n = true;
        } else if (z && i == 4) {
        } else {
            if (!z35.B(this.j)) {
                long j = this.w;
                E(new NetworkDisconnectedException("Network is disconnected when playing at " + j));
                return;
            }
            uu5.B(this.j, false);
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                VideoPlayInfo A = A();
                                E(new RuntimeException("Occurred unexpected exception when playing video: " + A));
                                return;
                            }
                            boolean z2 = this.n;
                            boolean z3 = this.f390o;
                            E(new PlayerInitializationException("isPlayerReady: " + z2 + ", isPlayerPreload: " + z3));
                            return;
                        }
                        VideoPlayInfo A2 = A();
                        E(new VideoIncompatibleWithIFrameException("video: " + A2));
                        return;
                    }
                    VideoPlayInfo A3 = A();
                    E(new MediaSourceNotFoundException("video: " + A3));
                    return;
                }
                VideoPlayInfo A4 = A();
                E(new VideoIncompatibleWithH5Exception("video: " + A4));
                return;
            }
            VideoPlayInfo A5 = A();
            E(new InvalidParameterException("video: " + A5));
        }
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void onReady() {
        nf3 property = ReportPropertyBuilder.e().setEventName("VideoPlay").setAction("preload_webview_player.ready").setProperty("is_preload", Boolean.valueOf(this.f390o)).setProperty("elapsed", Long.valueOf(System.currentTimeMillis() - this.B));
        zo8 zo8Var = zo8.a;
        property.setProperty("position_source", zo8Var.b(this.k)).reportEvent();
        String b = zo8Var.b(this.k);
        ProductionEnv.debugLog("VideoPlayLogger", "action = preload_webview_player.start, pos = " + b);
        if (this.f390o) {
            YouTubePlayerView youTubePlayerView = this.m;
            if (youTubePlayerView == null) {
                cr3.w("mPlayer");
                youTubePlayerView = null;
            }
            youTubePlayerView.d("", 0.0f);
            return;
        }
        this.n = true;
        Y();
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void p(String str) {
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void q(VideoPlayInfo videoPlayInfo, long j) {
        cr3.f(videoPlayInfo, "info");
        if (!b82.b(videoPlayInfo)) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("VideoPlayInfo is invalid. " + videoPlayInfo));
            return;
        }
        this.t++;
        this.s = false;
        this.q = j;
        l(videoPlayInfo);
        cs5.a(videoPlayInfo.videoUrl + getName());
        videoPlayInfo.videoId = hb9.H(videoPlayInfo.videoUrl);
        Y();
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void r(int i) {
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 5) {
                                G(2);
                                return;
                            }
                            return;
                        }
                        this.s = false;
                        G(2);
                        return;
                    } else if (this.r) {
                        this.p = false;
                        VideoPlayInfo A = A();
                        if (A != null) {
                            A.playWhenReady = false;
                        }
                        G(3);
                        return;
                    } else {
                        return;
                    }
                }
                this.p = true;
                VideoPlayInfo A2 = A();
                if (A2 != null) {
                    A2.playWhenReady = true;
                }
                G(3);
                return;
            }
            G(4);
            return;
        }
        this.s = false;
        G(1);
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void release() {
        YouTubePlayerView youTubePlayerView = this.m;
        if (youTubePlayerView == null) {
            cr3.w("mPlayer");
            youTubePlayerView = null;
        }
        youTubePlayerView.h();
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void setPlayWhenReady(boolean z) {
        this.p = z;
        VideoPlayInfo A = A();
        if (A != null) {
            A.playWhenReady = z;
        }
        YouTubePlayerView youTubePlayerView = null;
        if (z) {
            YouTubePlayerView youTubePlayerView2 = this.m;
            if (youTubePlayerView2 == null) {
                cr3.w("mPlayer");
            } else {
                youTubePlayerView = youTubePlayerView2;
            }
            youTubePlayerView.f();
        } else {
            YouTubePlayerView youTubePlayerView3 = this.m;
            if (youTubePlayerView3 == null) {
                cr3.w("mPlayer");
            } else {
                youTubePlayerView = youTubePlayerView3;
            }
            youTubePlayerView.e();
        }
        if (y() == 1) {
            G(1);
        }
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void setVolume(float f) {
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void stop() {
        this.s = true;
        R();
        I();
        setPlayWhenReady(false);
        K(false);
        N(null);
        O(null);
        L(null);
        x().clear();
        H();
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void u(ViewGroup viewGroup) {
        ViewParent viewParent;
        cr3.f(viewGroup, "container");
        View C2 = C();
        YouTubePlayerView youTubePlayerView = null;
        if (C2 != null) {
            viewParent = C2.getParent();
        } else {
            viewParent = null;
        }
        if (cr3.a(viewParent, viewGroup)) {
            return;
        }
        if (C() == null) {
            FrameLayout frameLayout = new FrameLayout(this.j);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            YouTubePlayerView youTubePlayerView2 = this.m;
            if (youTubePlayerView2 == null) {
                cr3.w("mPlayer");
            } else {
                youTubePlayerView = youTubePlayerView2;
            }
            frameLayout.addView(youTubePlayerView);
            P(frameLayout);
        }
        t();
        viewGroup.addView(C());
    }

    @Override // com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
    public void v(float f) {
        if (this.s) {
            return;
        }
        long j = f * 1000;
        this.w = j;
        if (!this.r && j > 0) {
            this.r = true;
            G(3);
        }
    }

    public WebViewPlayerImpl(Context context) {
        this.j = context;
        this.l = WebViewPlayerImpl.class.getSimpleName();
        ee5 Y = ((com.snaptube.premium.app.a) fb1.b(context)).Y();
        cr3.e(Y, "getAppComponent<AppCompo…mContext).appHttpClient()");
        this.y = Y;
        SharedPreferences sharedPreferences = context.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        this.u = sharedPreferences.getInt("prepare_video_timeout", 30000);
        this.v = sharedPreferences.getInt("load_video_timeout", MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        W(true);
        this.z = new Runnable() { // from class: o.nz8
            @Override // java.lang.Runnable
            public final void run() {
                WebViewPlayerImpl.a0(WebViewPlayerImpl.this);
            }
        };
        this.A = new Runnable() { // from class: o.oz8
            @Override // java.lang.Runnable
            public final void run() {
                WebViewPlayerImpl.Z(WebViewPlayerImpl.this);
            }
        };
    }
}
