package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.pierfrancescosoffritti.youtubeplayer.YouTubePlayerView;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.exoplayer.impl.WebViewPlaybackQuality;
import com.snaptube.premium.Caption;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.net.SocketException;
import java.security.InvalidParameterException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import o.n42;
import o.pe3;
import o.x50;
/* loaded from: classes3.dex */
public class zu5 extends x50 {
    public static Handler E = new Handler();
    public be3 A;
    public int B;
    public long C;
    public long D;
    public boolean g;
    public int h;
    public Context i;
    public YouTubePlayerView j;
    public int k;
    public boolean l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f692o;
    public boolean p;
    public qr7 q;
    public View.OnClickListener r;
    public final Pattern s;
    public int t;
    public int u;
    public int v;
    public ie3 w;
    public ie3 x;
    public Runnable y;
    public Runnable z;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zu5.this.t() == null) {
                return;
            }
            uu5.B(zu5.this.i, true);
            YouTubePlayerView youTubePlayerView = zu5.this.j;
            if (youTubePlayerView != null) {
                youTubePlayerView.g(new n42.c("prepare"));
                zu5.this.j.g(new n42.b("prepare error"));
                zu5.this.C0();
            }
            zu5.this.M(ExoPlaybackException.createForRenderer(new Exception("YouTube WEB VIEW prepare error"), 0, null, 4));
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zu5.this.t() == null) {
                return;
            }
            uu5.B(zu5.this.i, true);
            YouTubePlayerView youTubePlayerView = zu5.this.j;
            if (youTubePlayerView != null) {
                youTubePlayerView.g(new n42.c("loadVideo"));
                zu5.this.j.g(new n42.b("loadVideo error"));
                zu5.this.C0();
            }
            zu5.this.M(ExoPlaybackException.createForRenderer(new Exception("YouTube WEB VIEW loadVideo error"), 0, null, 4));
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            if (!bool.booleanValue() && zu5.this.getPlaybackState() == 10003) {
                zu5.E.removeCallbacks(zu5.this.y);
                zu5.E.removeCallbacks(zu5.this.z);
                uu5.B(zu5.this.i, true);
                if (zu5.this.t() != null) {
                    zu5.this.t().retryTime++;
                }
                YouTubePlayerView youTubePlayerView = zu5.this.j;
                if (youTubePlayerView != null) {
                    youTubePlayerView.g(new n42.b("checkNetwork error"));
                    zu5.this.C0();
                }
                zu5.this.M(ExoPlaybackException.createForRenderer(new Exception("YouTube WEB VIEW no internet access"), 0, null, 4));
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
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Callable {
        public e() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(z35.z(zu5.this.i));
        }
    }

    /* loaded from: classes3.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z69.g(zu5.this.f);
        }
    }

    /* loaded from: classes3.dex */
    public class g extends com.pierfrancescosoffritti.youtubeplayer.a {
        public final YouTubePlayerView a;
        public boolean b;
        public boolean c = false;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ long e;

        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.onError(4);
                uu5.A();
            }
        }

        public g(boolean z, long j) {
            this.d = z;
            this.e = j;
            this.a = zu5.this.j;
            this.b = z;
        }

        public final boolean c(int i) {
            YouTubePlayerView youTubePlayerView;
            if (i == 4 && (youTubePlayerView = zu5.this.j) != null && !this.c) {
                this.c = true;
                youTubePlayerView.post(new a());
                return true;
            }
            return false;
        }

        @Override // com.pierfrancescosoffritti.youtubeplayer.a, com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
        public void e(int i) {
            super.e(i);
            if (zu5.this.t == i) {
                return;
            }
            zu5.this.w = new WebViewPlaybackQuality(i, true);
            zu5 zu5Var = zu5.this;
            zu5Var.x = zu5Var.w;
            zu5.this.t = i;
            ProductionEnv.d("BasePlayer", "onPlaybackQualityChange:" + i);
            zu5.i0(zu5.this);
        }

        @Override // com.pierfrancescosoffritti.youtubeplayer.a, com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
        public void m(float f) {
            super.m(f);
            zu5.this.C = f * 1000.0f;
        }

        @Override // com.pierfrancescosoffritti.youtubeplayer.a, com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
        public void onError(int i) {
            String str;
            String str2;
            super.onError(i);
            if (this.a != zu5.this.j) {
                return;
            }
            zu5.E.removeCallbacks(zu5.this.y);
            zu5.E.removeCallbacks(zu5.this.z);
            if (this.b && i != 4) {
                this.b = false;
                zu5.this.m = true;
            } else if (c(i)) {
            } else {
                YouTubePlayerView youTubePlayerView = zu5.this.j;
                if (youTubePlayerView != null) {
                    youTubePlayerView.g(new n42.b("iframe api error"));
                    zu5.this.C0();
                }
                if (i == 0) {
                    VideoPlayInfo videoPlayInfo = zu5.this.a;
                    if (videoPlayInfo == null) {
                        str = null;
                    } else {
                        str = videoPlayInfo.videoId;
                    }
                    if (videoPlayInfo == null) {
                        str2 = null;
                    } else {
                        str2 = videoPlayInfo.videoUrl;
                    }
                    ProductionEnv.throwExceptForDebugging(new InvalidParameterException("Video id is invalid! video id: " + str + ", video url: " + str2));
                }
                if (z35.B(GlobalConfig.getAppContext())) {
                    if (ProductionEnv.isLoggable()) {
                        ProductionEnv.v("BasePlayer", "WebView onError:" + i);
                    }
                    uu5.B(zu5.this.i, false);
                    if (zu5.this.t() != null && i == 2) {
                        zu5.this.t().retryTime++;
                    }
                    zu5.this.M(ExoPlaybackException.createForRenderer(new Exception("YouTube WebView Error:" + i), 0, null, 4));
                    return;
                }
                zu5.this.M(ExoPlaybackException.createForSource(new SocketException("NO_CONNECTION")));
            }
        }

        @Override // com.pierfrancescosoffritti.youtubeplayer.a, com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
        public void onReady() {
            YouTubePlayerView youTubePlayerView = zu5.this.j;
            if (youTubePlayerView != null && this.a == youTubePlayerView) {
                nf3 e = ReportPropertyBuilder.e();
                e.setEventName("VideoPlay").setAction("preload_webview_player.ready").setProperty("is_preload", Boolean.valueOf(this.b)).setProperty("elapsed", Long.valueOf(System.currentTimeMillis() - this.e));
                VideoPlayInfo videoPlayInfo = zu5.this.a;
                if (videoPlayInfo != null) {
                    zo8 zo8Var = zo8.a;
                    e.setProperty("video_collection_style", zo8Var.f(videoPlayInfo.videoUrl)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(zu5.this.a.videoUrl));
                    e.setProperty("position_source", zo8Var.b(zu5.this.a.pos));
                    ProductionEnv.debugLog("VideoPlayLogger", "action = preload_webview_player.ready, pos = " + zo8Var.b(zu5.this.a.pos));
                }
                e.reportEvent();
                if (this.b) {
                    zu5.this.j.d("", 0.0f);
                    zu5.this.j.a();
                    return;
                }
                zu5 zu5Var = zu5.this;
                zu5Var.j.setOnPlayBackClickListener(zu5Var.r);
                zu5.this.m = true;
                zu5.this.B0();
            }
        }

        @Override // com.pierfrancescosoffritti.youtubeplayer.a, com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
        public void r(int i) {
            super.r(i);
            if (i == -1) {
                zu5.this.f692o = false;
                zu5.this.K(1);
            } else if (i != 0) {
                if (i == 1) {
                    zu5.this.g = true;
                    zu5.this.K(3);
                } else if (i != 2) {
                    if (i == 3) {
                        zu5.this.f692o = false;
                        zu5.this.K(3);
                    } else if (i == 5) {
                        zu5.this.K(3);
                    }
                } else if (zu5.this.n) {
                    zu5.this.g = false;
                    zu5.this.K(3);
                }
            } else {
                zu5.this.K(4);
            }
        }

        @Override // com.pierfrancescosoffritti.youtubeplayer.a, com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.g
        public void v(float f) {
            super.v(f);
            if (zu5.this.f692o) {
                return;
            }
            zu5 zu5Var = zu5.this;
            zu5Var.D = f * 1000.0f;
            if (!zu5Var.n) {
                zu5 zu5Var2 = zu5.this;
                if (zu5Var2.D > 0) {
                    zu5Var2.n = true;
                    zu5.this.K(3);
                }
            }
            zu5.this.A.a();
        }
    }

    /* loaded from: classes3.dex */
    public class h implements be3 {
        @Override // o.be3
        public void a() {
            if (zu5.this.a != null && getDuration() > 0 && getCurrentPosition() >= getDuration()) {
                c();
            }
        }

        @Override // o.be3
        public void b() {
            if (zu5.this.t() == null) {
                return;
            }
            zu5 zu5Var = zu5.this;
            zu5Var.D = zu5Var.a.videoDetailInfo.M;
        }

        public void c() {
            zu5.this.stop(true);
            zu5.this.K(4);
        }

        @Override // o.be3
        public long getBufferedPosition() {
            return 0L;
        }

        @Override // o.be3
        public long getCurrentPosition() {
            VideoDetailInfo videoDetailInfo;
            zu5 zu5Var = zu5.this;
            VideoPlayInfo videoPlayInfo = zu5Var.a;
            if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
                return zu5Var.D - videoDetailInfo.M;
            }
            return 0L;
        }

        @Override // o.be3
        public long getDuration() {
            VideoDetailInfo videoDetailInfo;
            VideoPlayInfo videoPlayInfo = zu5.this.a;
            if (videoPlayInfo == null || (videoDetailInfo = videoPlayInfo.videoDetailInfo) == null) {
                return 0L;
            }
            long a = videoDetailInfo.a();
            if (a <= 0) {
                return zu5.this.C;
            }
            return a;
        }

        @Override // o.be3
        public void onVideoStart() {
            if (zu5.this.t() == null) {
                return;
            }
            zu5.this.t().position = zu5.this.t().videoDetailInfo.M;
        }

        @Override // o.be3
        public void seekTo(long j) {
            VideoPlayInfo videoPlayInfo;
            zu5 zu5Var = zu5.this;
            if (zu5Var.j == null || (videoPlayInfo = zu5Var.a) == null) {
                return;
            }
            long j2 = videoPlayInfo.hasPlayedTime;
            long currentPosition = getCurrentPosition();
            zu5 zu5Var2 = zu5.this;
            VideoPlayInfo videoPlayInfo2 = zu5Var2.a;
            videoPlayInfo.hasPlayedTime = j2 + (currentPosition - videoPlayInfo2.lastSoughtPosition);
            long j3 = videoPlayInfo2.videoDetailInfo.M + j;
            zu5Var2.D = j3;
            zu5Var2.j.j(((int) j3) / 1000);
            zu5.this.a.lastSoughtPosition = j;
        }

        public h() {
        }

        @Override // o.be3
        public void seekTo(int i, long j) {
        }
    }

    public zu5(Context context) {
        super(context);
        this.g = false;
        this.h = 1;
        this.k = 0;
        this.l = false;
        this.m = false;
        this.n = false;
        this.f692o = false;
        this.p = false;
        this.t = -2;
        this.y = new a();
        this.z = new b();
        this.A = new h();
        this.B = 0;
        ((x50.a) fb1.a(context.getApplicationContext())).I(this);
        this.i = context;
        this.s = Pattern.compile("^[^!*]{11,}$");
        SharedPreferences sharedPreferences = context.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        this.u = sharedPreferences.getInt("prepare_video_timeout", 30000);
        this.v = sharedPreferences.getInt("load_video_timeout", MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
    }

    public static /* bridge */ /* synthetic */ pe3.b i0(zu5 zu5Var) {
        zu5Var.getClass();
        return null;
    }

    public final void A0(boolean z) {
        E.postDelayed(new f(), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        nf3 e2 = ReportPropertyBuilder.e();
        e2.setEventName("VideoPlay").setAction("preload_webview_player.start").setProperty("is_preload", Boolean.valueOf(z));
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null) {
            zo8 zo8Var = zo8.a;
            e2.setProperty("video_collection_style", zo8Var.f(videoPlayInfo.videoUrl)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(this.a.videoUrl));
            e2.setProperty("position_source", zo8Var.b(this.a.pos));
        }
        e2.reportEvent();
        if (this.a != null) {
            ProductionEnv.debugLog("VideoPlayLogger", "action = preload_webview_player.start, pos = " + zo8.a.b(this.a.pos));
        }
        long currentTimeMillis = System.currentTimeMillis();
        YouTubePlayerView youTubePlayerView = new YouTubePlayerView(this.i);
        this.j = youTubePlayerView;
        youTubePlayerView.a();
        this.j.g(new n42.c("prepare"));
        this.j.b(new g(z, currentTimeMillis));
    }

    public final void B0() {
        if (t() == null) {
            return;
        }
        K(10003);
        if (!this.m) {
            return;
        }
        this.C = 0L;
        this.A.b();
        E.removeCallbacks(this.y);
        K(10003);
        this.n = false;
        z0();
        YouTubePlayerView youTubePlayerView = this.j;
        if (youTubePlayerView != null) {
            youTubePlayerView.g(new n42.c("prepare"));
            this.j.g(new n42.c("loadVideo"));
        }
        E.removeCallbacks(this.z);
        E.postDelayed(this.z, this.v);
        this.A.onVideoStart();
        long a2 = this.e.a(this.a);
        if (a2 > t().videoDetailInfo.M) {
            VideoPlayInfo videoPlayInfo = this.a;
            videoPlayInfo.position = videoPlayInfo.videoDetailInfo.M + a2;
            videoPlayInfo.lastSoughtPosition = a2;
        }
        String str = this.a.videoId;
        if (str == null || !this.s.matcher(str).find()) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("video url :" + this.a.videoUrl + ", invalid videoId :" + str));
        }
        this.j.d(str, (float) (t().position / 1000));
        t().position = t().videoDetailInfo.M;
    }

    @Override // o.pe3
    public boolean C() {
        return false;
    }

    public final void C0() {
        if (t() != null && this.j != null) {
            t().setEventStack(this.j.getRecords());
            this.j.a();
        }
    }

    public final void D0() {
        qr7 qr7Var = this.q;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.q = null;
        }
    }

    @Override // o.x50, o.pe3
    public void F(Caption caption) {
        YouTubePlayerView youTubePlayerView = this.j;
        if (youTubePlayerView != null) {
            youTubePlayerView.c(caption);
        }
    }

    @Override // o.pe3
    public ie3 G() {
        return this.x;
    }

    @Override // o.pe3
    public boolean I() {
        return false;
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void J(Player.c cVar) {
        super.J(cVar);
    }

    @Override // o.x50
    public void K(int i) {
        if (i == 3 && getCurrentPosition() == 0) {
            i = 2;
        }
        super.K(i);
        this.h = i;
        if (i == 3 || i == 2) {
            E.removeCallbacks(this.z);
            if (!this.p) {
                this.j.g(new n42.c("loadVideo"));
                C0();
                this.p = true;
            }
        }
    }

    @Override // o.pe3
    public String Q() {
        return "YouTubeWebView";
    }

    @Override // o.x50, o.pe3
    public int V() {
        return this.t;
    }

    @Override // o.pe3
    public void Y(int i) {
        this.B = i;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean b() {
        return false;
    }

    @Override // o.pe3
    public ie3 f() {
        return this.w;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
        return this.A.getBufferedPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return this.A.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.k getCurrentTimeline() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray getCurrentTrackGroups() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public a78 getCurrentTrackSelections() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        return this.A.getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        return this.g;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.h;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int i) {
        return 0;
    }

    @Override // o.pe3
    public List i() {
        ie3 ie3Var = this.w;
        if (ie3Var == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(ie3Var);
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isCurrentWindowSeekable() {
        return false;
    }

    @Override // o.pe3
    public boolean k() {
        return false;
    }

    @Override // o.pe3
    public void n(BasePlayerView basePlayerView) {
        ViewGroup videoContainer;
        if (basePlayerView == null || (videoContainer = basePlayerView.getVideoContainer()) == null) {
            return;
        }
        if (videoContainer instanceof AspectRatioFrameLayout) {
            ((AspectRatioFrameLayout) videoContainer).setAspectRatio(-1.0f);
        }
        videoContainer.removeAllViews();
        YouTubePlayerView youTubePlayerView = this.j;
        if (youTubePlayerView != null && this.m) {
            this.l = true;
            youTubePlayerView.setOnPlayBackClickListener(basePlayerView.getOnPlayBackClickListener());
            ViewGroup viewGroup = (ViewGroup) this.j.getParent();
            if (viewGroup == videoContainer) {
                return;
            }
            if (viewGroup != null) {
                viewGroup.removeView(this.j);
            }
            videoContainer.addView(this.j);
            this.j.f();
            return;
        }
        this.l = false;
        this.r = basePlayerView.getOnPlayBackClickListener();
        YouTubePlayerView youTubePlayerView2 = this.j;
        if (youTubePlayerView2 != null) {
            youTubePlayerView2.h();
            this.j = null;
        }
        A0(false);
        videoContainer.addView(this.j);
    }

    @Override // o.pe3
    public void o(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null) {
            return;
        }
        this.k++;
        boolean u = u(videoPlayInfo);
        c0(videoPlayInfo);
        if ((videoPlayInfo.resetPlayer && videoPlayInfo.retryTime == 0) || u) {
            this.d.E();
            cs5.a(videoPlayInfo.videoUrl + Q());
            videoPlayInfo.resetHasPlayedTime();
        }
        String H = hb9.H(videoPlayInfo.videoUrl);
        videoPlayInfo.videoId = H;
        if (!TextUtils.isEmpty(H) && videoPlayInfo.resetPlayer) {
            z0();
            E.removeCallbacks(this.y);
            E.postDelayed(this.y, this.u);
        }
        if (videoPlayInfo.resetPlayer) {
            B0();
            return;
        }
        videoPlayInfo.resetPlayer = true;
        setPlayWhenReady(true);
        K(3);
    }

    @Override // o.pe3
    public boolean p() {
        return false;
    }

    @Override // o.pe3
    public int r() {
        if (this.k == 1) {
            return !this.l ? 1 : 0;
        }
        if (this.l) {
            return 2;
        }
        return 3;
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void s(Player.c cVar) {
        super.s(cVar);
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void seekTo(long j) {
        super.seekTo(j);
        this.A.seekTo(j);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        if (t() != null) {
            t().playWhenReady = z;
        }
        YouTubePlayerView youTubePlayerView = this.j;
        if (youTubePlayerView == null) {
            return;
        }
        if (z) {
            youTubePlayerView.f();
        } else {
            youTubePlayerView.e();
        }
        if (this.h == 1) {
            K(1);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        stop(true);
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

    public final void z0() {
        D0();
        this.q = rx.c.K(new e()).x0(q18.c).W(yh.c()).s0(new c(), new d());
    }

    @Override // o.pe3, com.google.android.exoplayer2.Player
    public void stop(boolean z) {
        if (z) {
            D0();
            long currentPosition = getCurrentPosition();
            if (getPlaybackState() == 4) {
                currentPosition = getDuration();
            }
            this.e.b(this.a, currentPosition, getDuration());
            if (t() != null) {
                t().hasPlayedTime += currentPosition - t().lastSoughtPosition;
            }
            this.d.D();
            c0(null);
            this.D = 0L;
            if (this.j != null) {
                setPlayWhenReady(false);
                this.j.setOnPlayBackClickListener(null);
            }
            YouTubePlayerView youTubePlayerView = this.j;
            if (youTubePlayerView != null && !this.m) {
                youTubePlayerView.h();
                this.j = null;
            }
            this.f692o = true;
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int i, long j) {
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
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

    @Override // o.pe3
    public void setVolume(float f2) {
    }
}
