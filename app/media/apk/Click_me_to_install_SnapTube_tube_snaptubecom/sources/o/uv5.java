package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.source.MergingMediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.b;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.b;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mobiuspace.youtube.ump.UmpException;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.exoplayer.exception.LiveNotSupportedException;
import com.snaptube.exoplayer.exception.STPlaybackException;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.PlayerType;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.exoplayer.preload.PreloadFormat;
import com.snaptube.exoplayer.util.FrameSetLoadHelper;
import com.snaptube.exoplayer.util.VideoInfoExKt;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.Caption;
import com.snaptube.premium.extractor.ExtractorDiskCache;
import com.snaptube.premium.extractor.a;
import com.snaptube.premium.extractor.ktx.ExtractResultKt;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import o.pe3;
import o.uv5;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class uv5 extends x50 {
    public static boolean T = false;
    public qr7 A;
    public co1 B;
    public ie3 C;
    public ie3 D;
    public pv E;
    public WeakReference F;
    public k G;
    public final DefaultTrackSelector H;
    public long I;
    public final FrameSetLoadHelper J;
    public Player.c K;
    public be3 L;
    public int M;
    public long N;
    public final w3 O;
    public w3 P;
    public w3 Q;
    public w3 R;
    public Runnable S;
    public final Context g;
    public final Cache h;
    public final Handler i;
    public final er8 j;
    public final a.InterfaceC0227a k;
    public final ac2 l;
    public final a00 m;
    public final bb3 n;

    /* renamed from: o  reason: collision with root package name */
    public final bb3 f668o;
    public final List p;
    public List q;
    public final com.google.android.exoplayer2.j r;
    @Inject
    public we3 s;
    @Inject
    Cache t;
    @Inject
    u54 u;
    @Inject
    IYouTubeDataAdapter v;
    public int w;
    public boolean x;
    public View y;
    public qr7 z;

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public final /* synthetic */ ViewGroup a;

        public b(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (uv5.this.y != null && this.a != null) {
                if (uv5.this.y.getParent() != null) {
                    ((ViewGroup) uv5.this.y.getParent()).removeAllViews();
                }
                this.a.addView(uv5.this.y, 0);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(i iVar) {
            com.google.android.exoplayer2.source.g gVar;
            boolean z;
            VideoDetailInfo videoDetailInfo;
            VideoPlayInfo videoPlayInfo;
            VideoDetailInfo videoDetailInfo2;
            VideoPlayInfo videoPlayInfo2;
            VideoDetailInfo videoDetailInfo3;
            JSONObject json;
            String jSONObject;
            int i;
            VideoInfo videoInfo = iVar.a;
            uv5.this.p1(videoInfo);
            VideoInfoExKt.c(videoInfo, uv5.this.a);
            uv5 uv5Var = uv5.this;
            uv5Var.O0(uv5Var.a);
            try {
                gVar = uv5.this.Q0(videoInfo);
                z = false;
            } catch (LiveNotSupportedException unused) {
                gVar = null;
                z = true;
            }
            if (gVar == null) {
                uv5.this.a.retryTime++;
                if (videoInfo == null) {
                    json = null;
                } else {
                    json = videoInfo.toJson();
                }
                if (json == null) {
                    jSONObject = null;
                } else {
                    jSONObject = json.toString();
                }
                if (jSONObject != null && jSONObject.length() > 0) {
                    cs5.d(uv5.this.a.videoUrl + uv5.this.Q(), "player extract VideoInfo:", jSONObject);
                }
                String X0 = uv5.this.X0(z);
                uv5 uv5Var2 = uv5.this;
                if (z) {
                    i = 0;
                } else {
                    i = -1;
                }
                uv5Var2.M(ExoPlaybackException.createForRenderer(new STPlaybackException(i, X0), 0, null, 4));
                return;
            }
            if (videoInfo != null && (videoPlayInfo2 = uv5.this.a) != null && (videoDetailInfo3 = videoPlayInfo2.videoDetailInfo) != null && !TextUtils.equals(videoDetailInfo3.q, videoInfo.getThumbnailUrl())) {
                uv5.this.a.videoDetailInfo.q = videoInfo.getThumbnailUrl();
            }
            if (videoInfo != null && (videoPlayInfo = uv5.this.a) != null && (videoDetailInfo2 = videoPlayInfo.videoDetailInfo) != null && videoDetailInfo2.l == null) {
                videoDetailInfo2.l = videoInfo.getTitle();
            }
            VideoPlayInfo videoPlayInfo3 = uv5.this.a;
            if (videoPlayInfo3 != null && (videoDetailInfo = videoPlayInfo3.videoDetailInfo) != null && !TextUtils.equals(videoDetailInfo.k, videoInfo.getArtist())) {
                uv5.this.a.videoDetailInfo.k = videoInfo.getArtist();
            }
            uv5.this.w1(videoInfo.getFormats());
            uv5.r0(uv5.this);
            uv5.this.I = SystemClock.elapsedRealtime();
            uv5 uv5Var3 = uv5.this;
            uv5Var3.d.w(uv5Var3.N);
            uv5.this.N = -1L;
            if (iVar.b) {
                uv5.this.q1(gVar);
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
            String message;
            if (uv5.this.t() != null) {
                uv5.this.t().retryTime++;
                cs5.g(uv5.this.t().videoUrl + uv5.this.Q());
            }
            Throwable cause = th.getCause();
            StringBuilder sb = new StringBuilder();
            sb.append("EXTRACT_ERROR:");
            if (cause == null) {
                message = "";
            } else {
                message = cause.getMessage();
            }
            sb.append(message);
            String sb2 = sb.toString();
            if (uv5.this.B1()) {
                sb2 = sb2 + "_JUMP_TO_WEBVIEW";
            }
            uv5.this.M(ExoPlaybackException.createForRenderer(new Exception(sb2, cause), 0, null, 4));
        }
    }

    /* loaded from: classes3.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            uv5.this.L.a();
        }
    }

    /* loaded from: classes3.dex */
    public interface h {
        void n(uv5 uv5Var);
    }

    /* loaded from: classes3.dex */
    public static class i {
        public VideoInfo a;
        public boolean b;

        public i(VideoInfo videoInfo, boolean z) {
            this.a = videoInfo;
            this.b = z;
        }

        public static i a(VideoInfo videoInfo, boolean z) {
            return new i(videoInfo, z);
        }
    }

    /* loaded from: classes3.dex */
    public class j implements be3 {
        @Override // o.be3
        public void a() {
            VideoPlayInfo videoPlayInfo = uv5.this.a;
            if (videoPlayInfo != null && videoPlayInfo.videoDetailInfo != null && getDuration() > 0 && getCurrentPosition() >= getDuration()) {
                c();
            }
            uv5.this.i.removeCallbacks(uv5.this.S);
            if (uv5.this.w != 1 && uv5.this.w != 4) {
                uv5.this.i.postDelayed(uv5.this.S, 1000L);
            }
        }

        @Override // o.be3
        public void b() {
            uv5.this.x = true;
        }

        public void c() {
            uv5.this.C1();
            uv5.this.K(4);
        }

        @Override // o.be3
        public long getBufferedPosition() {
            uv5 uv5Var = uv5.this;
            if (uv5Var.a == null) {
                return 0L;
            }
            return uv5Var.r.getBufferedPosition() - uv5.this.a.videoDetailInfo.M;
        }

        @Override // o.be3
        public long getCurrentPosition() {
            uv5 uv5Var = uv5.this;
            if (uv5Var.a == null || uv5Var.x) {
                uv5.this.x = false;
                return 0L;
            }
            return uv5.this.r.getCurrentPosition() - uv5.this.a.videoDetailInfo.M;
        }

        @Override // o.be3
        public long getDuration() {
            VideoDetailInfo videoDetailInfo;
            VideoPlayInfo videoPlayInfo = uv5.this.a;
            if (videoPlayInfo == null || (videoDetailInfo = videoPlayInfo.videoDetailInfo) == null) {
                return 0L;
            }
            long a = videoDetailInfo.a();
            if (a <= 0) {
                return uv5.this.r.getDuration();
            }
            return a;
        }

        @Override // o.be3
        public void onVideoStart() {
            if (uv5.this.t() != null && !uv5.this.t().isAudio()) {
                uv5.this.t().position = uv5.this.t().videoDetailInfo.M;
            }
        }

        @Override // o.be3
        public void seekTo(long j) {
            uv5 uv5Var = uv5.this;
            if (uv5Var.a == null) {
                return;
            }
            uv5Var.C1();
            uv5 uv5Var2 = uv5.this;
            uv5Var2.r.seekTo(uv5Var2.a.videoDetailInfo.M + j);
            uv5.this.a.lastSoughtPosition = j;
        }

        public j() {
        }

        @Override // o.be3
        public void seekTo(int i, long j) {
            if (uv5.this.t() == null) {
                return;
            }
            uv5 uv5Var = uv5.this;
            uv5Var.r.seekTo(i, j - uv5Var.a.videoDetailInfo.M);
        }
    }

    /* loaded from: classes3.dex */
    public static class k implements zz7 {
        public WeakReference a;

        public k(SubtitleView subtitleView) {
            this.a = new WeakReference(subtitleView);
        }

        @Override // o.zz7
        public void onCues(List list) {
            SubtitleView subtitleView = (SubtitleView) this.a.get();
            if (subtitleView != null) {
                subtitleView.onCues(list);
            }
        }
    }

    public uv5(Context context, er8 er8Var, DefaultTrackSelector defaultTrackSelector, s44 s44Var, a.InterfaceC0227a interfaceC0227a, a00 a00Var, Cache cache, bb3 bb3Var, String str) {
        super(context);
        this.n = t26.a;
        this.w = 1;
        this.x = false;
        this.I = -1L;
        this.K = new a();
        this.L = new j();
        this.M = 0;
        this.N = -1L;
        this.O = new c();
        this.P = new d();
        this.Q = new e();
        this.R = new f();
        this.S = new g();
        ((h) fb1.c(GlobalConfig.getAppContext())).n(this);
        this.i = new Handler();
        this.g = context.getApplicationContext();
        this.j = er8Var;
        this.m = a00Var;
        this.f668o = bb3Var;
        this.h = cache;
        this.p = new ArrayList();
        this.H = defaultTrackSelector;
        com.google.android.exoplayer2.j a2 = new j.a(context, new DefaultRenderersFactory(context).j(1)).c(defaultTrackSelector).b(s44Var).a();
        this.r = a2;
        if (PlayerType.TYPE_ONLINE.equals(str)) {
            a2.S0(2);
        }
        a2.J(this.K);
        this.E = new pv(this, str);
        this.k = interfaceC0227a;
        wf1 wf1Var = new wf1();
        wf1Var.a(9);
        this.l = wf1Var;
        this.J = new FrameSetLoadHelper(context, this.v);
    }

    public static String M0(String str, Context context) {
        return ab2.a(str, context);
    }

    public static /* synthetic */ i b1(boolean z, VideoInfo videoInfo) {
        return i.a(videoInfo, !z);
    }

    public static /* bridge */ /* synthetic */ pe3.b r0(uv5 uv5Var) {
        uv5Var.getClass();
        return null;
    }

    private void x1(boolean z) {
        View view = this.y;
        if (view == null) {
            return;
        }
        view.setKeepScreenOn(z);
    }

    private void z1(View view) {
        if (view == null) {
            this.r.setVideoSurface(null);
        } else if (view instanceof SurfaceView) {
            this.r.setVideoSurfaceView((SurfaceView) view);
        } else if (view instanceof TextureView) {
            this.r.setVideoTextureView((TextureView) view);
        } else {
            throw new RuntimeException(view.getClass().getName() + " is neither SurfaceView nor TextureView");
        }
    }

    public final void A1(SubtitleView subtitleView) {
        if (subtitleView != null && this.r != null) {
            WeakReference weakReference = this.F;
            if (weakReference != null && weakReference.get() == subtitleView) {
                return;
            }
            this.F = new WeakReference(subtitleView);
            k kVar = this.G;
            if (kVar != null) {
                this.r.N(kVar);
            }
            k kVar2 = new k(subtitleView);
            this.G = kVar2;
            this.r.A(kVar2);
        }
    }

    @Override // o.x50, o.pe3
    public void B(float f2) {
        com.google.android.exoplayer2.j jVar = this.r;
        if (jVar == null) {
            return;
        }
        jVar.M0(new it5(Math.round(f2 * 100.0f) / 100.0f));
        RxBus.d().f(1216);
    }

    public final boolean B1() {
        VideoPlayInfo videoPlayInfo;
        if (!GlobalConfig.enableJumpToWebViewWhenPlayFail() || (videoPlayInfo = this.a) == null) {
            return false;
        }
        if (!TextUtils.equals(videoPlayInfo.pos, "bc_push_ai") && !TextUtils.equals(this.a.pos, "bc_push")) {
            return false;
        }
        return true;
    }

    @Override // o.pe3
    public boolean C() {
        return true;
    }

    public final void C1() {
        VideoPlayInfo t = t();
        if (t == null) {
            return;
        }
        t.hasPlayedTime += getCurrentPosition() - t.lastSoughtPosition;
        t.lastSoughtPosition = getCurrentPosition();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public Looper E() {
        return this.r.E();
    }

    @Override // o.x50, o.pe3
    public void F(Caption caption) {
        int W0;
        if (caption == null || (W0 = W0()) == -1) {
            return;
        }
        if (TextUtils.equals(ni8.u0(caption.c()), U())) {
            ProductionEnv.d("BasePlayer", "switch to same caption");
            return;
        }
        DefaultTrackSelector defaultTrackSelector = this.H;
        defaultTrackSelector.M(defaultTrackSelector.m().l(caption.c()).n(W0, false));
        RxBus.d().f(1218);
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null) {
            videoPlayInfo.setHadCaptionUsed(true);
        }
        rr5.a.i(true);
        ProductionEnv.d("BasePlayer", "loadCaption: " + caption.c());
    }

    @Override // o.pe3
    public ie3 G() {
        return this.D;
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
    public void K(int i2) {
        super.K(i2);
        this.w = i2;
    }

    public final void N0(Format format) {
        if (format == null || GlobalConfig.isYtLiveEnabled() || !hb9.n(format.getDownloadUrl())) {
            return;
        }
        throw new LiveNotSupportedException();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public Player.a O() {
        return this.r.O();
    }

    public final void O0(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null) {
            return;
        }
        z26 a2 = this.s.a(videoPlayInfo.videoDetailInfo);
        videoPlayInfo.hasBufferedTargetSize = a2.f();
        videoPlayInfo.hasPreresolvedUrl = a2.g();
        videoPlayInfo.prebufferedSize = a2.a() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        videoPlayInfo.preloadQuality = a2.c();
        ProductionEnv.debugLog("preload", "state before playback, hasPreresolvedUrl: " + this.a.hasPreresolvedUrl + "，hasBufferedTargetSize: " + this.a.hasBufferedTargetSize + ", prebufferedSize: " + this.a.prebufferedSize + " KB");
    }

    @Override // o.x50, o.pe3
    public void P(boolean z) {
        int W0 = W0();
        if (W0 == -1) {
            return;
        }
        if (z) {
            List x = x();
            rr5 rr5Var = rr5.a;
            F(wh0.h(x, rr5Var.b(), rr5Var.d(), qz3.a()));
        } else {
            DefaultTrackSelector defaultTrackSelector = this.H;
            defaultTrackSelector.M(defaultTrackSelector.m().n(W0, true));
        }
        rr5.a.i(z);
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null) {
            videoPlayInfo.setHadCaptionUsed(z);
        }
        ProductionEnv.d("BasePlayer", "setCaptionOn: " + z);
    }

    public final com.google.android.exoplayer2.source.g P0(Format format, List list, List list2) {
        ArrayList arrayList = new ArrayList();
        if (this.j.x(format) && list != null && this.a != null && !ub1.c(Uri.parse(format.getDownloadUrl()))) {
            String str = this.a.videoUrl;
            Format[] z = this.j.z(format, list);
            if (z.length == 2 && z[0] != null && z[1] != null) {
                y1(format, z);
                Format format2 = z[0];
                Format format3 = z[1];
                Pair b2 = a91.b(str, format2.getDownloadUrl(), format2.getAlias());
                Pair b3 = a91.b(str, format3.getDownloadUrl(), format3.getAlias());
                l1(b2);
                l1(b3);
                arrayList.add(R0((Uri) b2.first, (String) b2.second, true));
                arrayList.add(R0((Uri) b3.first, (String) b3.second, true));
            }
        } else {
            arrayList.add(S0(format));
        }
        if (!ru0.c(list2)) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                Caption caption = (Caption) it2.next();
                if (caption.f()) {
                    arrayList.add(new p.b(this.k).a(Uri.parse(caption.d()), com.google.android.exoplayer2.Format.I(null, MimeTypes.APPLICATION_TTML, 4, caption.c()), C.TIME_UNSET));
                }
            }
        }
        if (arrayList.size() == 1) {
            return (com.google.android.exoplayer2.source.g) arrayList.get(0);
        }
        return new MergingMediaSource((com.google.android.exoplayer2.source.g[]) arrayList.toArray(new com.google.android.exoplayer2.source.g[0]));
    }

    @Override // o.pe3
    public String Q() {
        return "ExoPlayerWithExtractor:2.11.8";
    }

    public final com.google.android.exoplayer2.source.g Q0(VideoInfo videoInfo) {
        Format v1 = v1(videoInfo);
        if (v1 == null) {
            return null;
        }
        return P0(v1, videoInfo.getFormats(), u1(videoInfo));
    }

    @Override // o.x50, o.pe3
    public Bitmap R(long j2) {
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo == null) {
            return null;
        }
        return this.J.i(videoPlayInfo.videoUrl, j2);
    }

    public final com.google.android.exoplayer2.source.g R0(Uri uri, String str, boolean z) {
        if (bg4.d(uri.toString())) {
            return new HlsMediaSource.b(new dg1(this.k)).createMediaSource(uri);
        }
        if (ub1.c(uri)) {
            return new b.d(this.k).createMediaSource(uri);
        }
        k.a aVar = new k.a(this.k, this.l);
        if (z || !GlobalConfig.isLoadingBytesOnlyMux()) {
            aVar.d(GlobalConfig.getContinueLoadingCheckIntervalBytes(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES));
        }
        return aVar.e(str).createMediaSource(uri);
    }

    public final com.google.android.exoplayer2.source.g S0(Format format) {
        String str = null;
        y1(format, null);
        if (t() != null) {
            t().contentLength = format.getSize();
        }
        Uri parse = Uri.parse(format.getDownloadUrl());
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null) {
            Pair b2 = a91.b(videoPlayInfo.videoUrl, format.getDownloadUrl(), format.getAlias());
            if (b2 != null) {
                str = (String) b2.second;
            }
            l1(b2);
        }
        return R0(parse, str, false);
    }

    @Override // o.x50, o.pe3
    public boolean T() {
        return !TextUtils.isEmpty(U());
    }

    public final void T0(VideoPlayInfo videoPlayInfo, boolean z) {
        String str;
        boolean z2;
        if (videoPlayInfo == null) {
            return;
        }
        w3 w3Var = this.O;
        w3 w3Var2 = this.P;
        if (z) {
            w3Var = this.Q;
            w3Var2 = this.R;
        }
        final boolean o1 = o1(videoPlayInfo);
        String M0 = M0(videoPlayInfo.videoUrl, this.g);
        if (videoPlayInfo.retryTime > 0) {
            str = "play_retry";
        } else {
            str = "play";
        }
        a.C0405a c0405a = new a.C0405a(M0, str);
        if (videoPlayInfo.retryTime > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z = this.j.s(c0405a.c(z2).a(), 1).D().S(new pu2() { // from class: o.sv5
            @Override // o.pu2
            public final Object call(Object obj) {
                uv5.i b1;
                b1 = uv5.b1(o1, (VideoInfo) obj);
                return b1;
            }
        }).x0(pu6.d()).W(yh.c()).x(new v3() { // from class: o.tv5
            @Override // o.v3
            public final void call() {
                uv5.this.c1();
            }
        }).s0(w3Var, w3Var2);
    }

    @Override // o.x50, o.pe3
    public String U() {
        int W0 = W0();
        if (W0 == -1 || this.H.w().i(W0)) {
            return "";
        }
        return this.H.w().b;
    }

    public final void U0(VideoInfo videoInfo) {
        this.z = rx.c.O(videoInfo).S(new pu2() { // from class: o.qv5
            @Override // o.pu2
            public final Object call(Object obj) {
                uv5.i a2;
                a2 = uv5.i.a((VideoInfo) obj, true);
                return a2;
            }
        }).x(new v3() { // from class: o.rv5
            @Override // o.v3
            public final void call() {
                uv5.this.e1();
            }
        }).s0(this.O, this.P);
    }

    public final List V0() {
        int W0 = W0();
        if (W0 == -1) {
            return Collections.emptyList();
        }
        b.a g2 = this.H.g();
        if (g2 == null) {
            return Collections.emptyList();
        }
        TrackGroupArray e2 = g2.e(W0);
        ArrayList arrayList = new ArrayList(e2.a);
        for (int i2 = 0; i2 < e2.a; i2++) {
            TrackGroup a2 = e2.a(i2);
            if (a2.a > 0) {
                arrayList.add(a2.a(0).A);
            }
        }
        return arrayList;
    }

    public final int W0() {
        for (int i2 = 0; i2 < this.r.getRendererCount(); i2++) {
            if (this.r.getRendererType(i2) == 3) {
                return i2;
            }
        }
        return -1;
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public long X() {
        return this.r.X();
    }

    public final String X0(boolean z) {
        String str;
        if (z) {
            str = "LIVE_NOT_SUPPORTED";
        } else {
            str = "VIDEO_SOURCE_EMPTY";
        }
        if (B1()) {
            return str + "_JUMP_TO_WEBVIEW";
        }
        return str;
    }

    @Override // o.pe3
    public void Y(int i2) {
        this.M = i2;
    }

    public final boolean Y0(ExoPlaybackException exoPlaybackException) {
        ie3 ie3Var;
        Throwable cause = exoPlaybackException.getCause();
        if (this.a != null && (cause instanceof MediaCodecRenderer.DecoderInitializationException) && ((ie3Var = this.C) == null || ie3Var.getQualityId() >= YoutubeCodec.MP4_1080P.getQualityId())) {
            VideoPlayInfo videoPlayInfo = this.a;
            int i2 = videoPlayInfo.fallbackRetryTimes;
            videoPlayInfo.fallbackRetryTimes = i2 + 1;
            if (i2 <= 4) {
                ExtractResult b2 = ib2.b.b(videoPlayInfo.videoUrl);
                if (!ExtractResult.l(b2)) {
                    return false;
                }
                boolean z = false;
                for (Format format : b2.j().getFormats()) {
                    if (format.getQuality() == this.C.getQualityId()) {
                        format.setPlayable(false);
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
                try {
                    VideoInfo j2 = ExtractResultKt.a(b2).j();
                    Format v1 = v1(j2);
                    if (v1 == null) {
                        return false;
                    }
                    com.google.android.exoplayer2.source.g P0 = P0(v1, j2.getFormats(), u1(j2));
                    if (P0 == null) {
                        return false;
                    }
                    GlobalConfig.setLastVideoQualityId(v1.getQuality());
                    q1(P0);
                    return true;
                } catch (LiveNotSupportedException unused) {
                }
            }
        }
        return false;
    }

    public final boolean Z0(ExoPlaybackException exoPlaybackException) {
        int i2;
        Uri uri;
        com.google.android.exoplayer2.source.g Q0;
        Throwable cause = exoPlaybackException.getCause();
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo == null || !(cause instanceof HttpDataSource.HttpDataSourceException) || (i2 = videoPlayInfo.retryTime) > 0) {
            return false;
        }
        videoPlayInfo.retryTime = i2 + 1;
        DataSpec dataSpec = ((HttpDataSource.HttpDataSourceException) cause).dataSpec;
        if (dataSpec != null && (uri = dataSpec.a) != null) {
            String queryParameter = uri.getQueryParameter("itag");
            ExtractResult b2 = ib2.b.b(this.a.videoUrl);
            if (!ExtractResult.l(b2)) {
                return false;
            }
            for (Format format : b2.j().getFormats()) {
                if (TextUtils.equals(format.getTag(), queryParameter)) {
                    format.setPlayable(false);
                    try {
                        Q0 = Q0(ExtractResultKt.a(b2).j());
                    } catch (LiveNotSupportedException unused) {
                    }
                    if (Q0 == null) {
                        return false;
                    }
                    q1(Q0);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // o.x50, o.pe3
    public void a(fo8 fo8Var) {
        this.r.a(fo8Var);
    }

    public final boolean a1() {
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null && videoPlayInfo.isAudio()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean b() {
        return this.r.b();
    }

    @Override // o.x50, o.pe3
    public float c() {
        it5 playbackParameters = getPlaybackParameters();
        if (playbackParameters == null) {
            return 1.0f;
        }
        return playbackParameters.a;
    }

    public final /* synthetic */ void c1() {
        this.N = SystemClock.elapsedRealtime();
    }

    @Override // o.x50, o.pe3
    public void d(fo8 fo8Var) {
        this.r.d(fo8Var);
    }

    @Override // o.x50, o.pe3
    public VideoTracker.PlayerStatus e() {
        if (this.r.getPlaybackState() == 4) {
            return VideoTracker.PlayerStatus.STOP;
        }
        if (this.r.getPlayWhenReady()) {
            return VideoTracker.PlayerStatus.PLAYING;
        }
        return VideoTracker.PlayerStatus.PAUSE;
    }

    public final /* synthetic */ void e1() {
        this.N = SystemClock.elapsedRealtime();
    }

    @Override // o.pe3
    public ie3 f() {
        return this.C;
    }

    public final /* synthetic */ String f1(VideoPlayInfo videoPlayInfo) {
        return this.u.a(videoPlayInfo.videoUrl);
    }

    public final /* synthetic */ void g1(String str) {
        if (TextUtils.isEmpty(str)) {
            r1();
        } else {
            s1(str);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public long getBufferedPosition() {
        return this.L.getBufferedPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        return this.r.getCurrentPeriodIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return this.L.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public com.google.android.exoplayer2.k getCurrentTimeline() {
        return this.r.getCurrentTimeline();
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray getCurrentTrackGroups() {
        return this.r.getCurrentTrackGroups();
    }

    @Override // com.google.android.exoplayer2.Player
    public a78 getCurrentTrackSelections() {
        return this.r.getCurrentTrackSelections();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentWindowIndex() {
        return this.r.getCurrentWindowIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        return this.L.getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        return this.r.getPlayWhenReady();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public it5 getPlaybackParameters() {
        com.google.android.exoplayer2.j jVar = this.r;
        if (jVar == null) {
            return it5.e;
        }
        return jVar.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.w;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererCount() {
        return this.r.getRendererCount();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRendererType(int i2) {
        return this.r.getRendererType(i2);
    }

    @Override // o.pe3
    public void h(ie3 ie3Var) {
        ie3 ie3Var2 = this.C;
        if (ie3Var2 != null && ie3Var2.e(ie3Var)) {
            return;
        }
        if (this.a == null) {
            ProductionEnv.w("BasePlayer", "videoPlayInfo is null");
            return;
        }
        Format c2 = ((e72) ie3Var).c();
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null) {
            videoPlayInfo.quality = c2.getAlias();
        }
        if (this.r.getPlaybackState() != 4) {
            long currentPosition = getCurrentPosition();
            this.r.H0(P0(c2, this.q, x()));
            this.r.seekTo(currentPosition);
        }
        Context context = this.g;
        q48.m(context, context.getString(R$string.switch_resolution_success_toast, c2.getAlias().toUpperCase()));
    }

    public final /* synthetic */ void h1(Throwable th) {
        r1();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public boolean hasNext() {
        return this.r.hasNext();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public boolean hasPrevious() {
        return this.r.hasPrevious();
    }

    @Override // o.pe3
    public List i() {
        return this.p;
    }

    public final /* synthetic */ void i1(wc5 wc5Var) {
        if (!wc5Var.isDisposed()) {
            VideoPlayInfo videoPlayInfo = this.a;
            if (videoPlayInfo == null) {
                wc5Var.onComplete();
            } else if (videoPlayInfo.retryTime > 0) {
                wc5Var.onError(new Throwable("cache not exist or valid"));
            } else {
                ExtractResult a2 = ExtractorDiskCache.a.a(videoPlayInfo.videoUrl, true);
                if (a2 != null && a2.j() != null && a2.j().isValid()) {
                    wc5Var.onNext(a2);
                    wc5Var.onComplete();
                    return;
                }
                wc5Var.onError(new Throwable("cache not exist or valid"));
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isCurrentWindowSeekable() {
        return this.r.isCurrentWindowSeekable();
    }

    public final /* synthetic */ void j1(ExtractResult extractResult) {
        U0(extractResult.j());
        if (!z35.B(GlobalConfig.getAppContext())) {
            return;
        }
        T0(this.a, true);
    }

    @Override // o.pe3
    public boolean k() {
        return T;
    }

    public final /* synthetic */ void k1(Throwable th) {
        if (!z35.B(GlobalConfig.getAppContext())) {
            q48.l(GlobalConfig.getAppContext(), R$string.no_network_tips2);
            RxBus.d().f(1234);
        } else if (!"cache not exist or valid".equals(th.getMessage())) {
        } else {
            T0(this.a, false);
        }
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public long l() {
        return this.r.l();
    }

    @Override // o.pe3
    public void m(boolean z) {
        T = z;
    }

    public final void m1() {
        int W0 = W0();
        WeakReference weakReference = this.F;
        if (weakReference != null && weakReference.get() != null && this.H.g() != null && W0 != -1) {
            StringBuilder sb = new StringBuilder();
            sb.append("onTextTracksChanged: ");
            rr5 rr5Var = rr5.a;
            sb.append(rr5Var.c());
            ProductionEnv.d("BasePlayer", sb.toString());
            P(rr5Var.c());
            RxBus.d().f(1218);
        }
    }

    @Override // o.pe3
    public void n(BasePlayerView basePlayerView) {
        if (basePlayerView == null) {
            z1(null);
            ViewKt.f(this.y);
            ViewKt.i(this.y);
            this.y = null;
            return;
        }
        ViewGroup videoContainer = basePlayerView.getVideoContainer();
        if (videoContainer == null) {
            return;
        }
        View view = this.y;
        if (view != null && view.getParent() != null && this.y.getParent() == videoContainer) {
            return;
        }
        if (this.y == null) {
            SurfaceView surfaceView = new SurfaceView(this.g);
            this.y = surfaceView;
            z1(surfaceView);
        }
        videoContainer.removeAllViews();
        if (this.y.getParent() != null) {
            ((ViewGroup) this.y.getParent()).removeAllViews();
        }
        this.y.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        videoContainer.post(new b(videoContainer));
        A1(basePlayerView.getSubtitleView());
    }

    public final VideoInfo n1(VideoPlayInfo videoPlayInfo) {
        ExtractResult b2;
        if (videoPlayInfo == null || videoPlayInfo.retryTime > 0 || (b2 = ib2.b.b(M0(videoPlayInfo.videoUrl, this.g))) == null || !VideoInfo.isVideoInfoValid(b2.j())) {
            return null;
        }
        return b2.j();
    }

    @Override // o.pe3
    public void o(final VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo != null && !TextUtils.isEmpty(videoPlayInfo.videoUrl)) {
            boolean u = u(videoPlayInfo);
            c0(videoPlayInfo);
            if (getPlaybackState() == 1) {
                videoPlayInfo.resetPlayer = true;
            }
            if (!videoPlayInfo.resetPlayer) {
                videoPlayInfo.resetPlayer = true;
                K(getPlaybackState());
                return;
            }
            if (videoPlayInfo.retryTime == 0 || u) {
                videoPlayInfo.reset();
                this.d.E();
                String str = videoPlayInfo.videoUrl + Q();
                cs5.a(str);
                cs5.e(str, M0(videoPlayInfo.videoUrl, this.g));
                this.L.b();
                videoPlayInfo.resetHasPlayedTime();
            }
            K(Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
            if (videoPlayInfo.videoUrl != null && videoPlayInfo.isLocalFileEnable()) {
                this.A = rx.c.K(new ou2() { // from class: o.kv5
                    @Override // o.ou2, java.util.concurrent.Callable
                    public final Object call() {
                        String f1;
                        f1 = uv5.this.f1(videoPlayInfo);
                        return f1;
                    }
                }).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.lv5
                    @Override // o.w3
                    public final void call(Object obj) {
                        uv5.this.g1((String) obj);
                    }
                }, new w3() { // from class: o.mv5
                    @Override // o.w3
                    public final void call(Object obj) {
                        uv5.this.h1((Throwable) obj);
                    }
                });
            } else {
                r1();
            }
        }
    }

    public final boolean o1(VideoPlayInfo videoPlayInfo) {
        boolean z = false;
        if (videoPlayInfo == null) {
            return false;
        }
        PreloadFormat c2 = this.s.c(M0(videoPlayInfo.videoUrl, this.g));
        if (c2 != null && c2.isValid() && this.j.x(c2)) {
            z = true;
        }
        if (z) {
            q1(S0(c2));
        }
        return z;
    }

    @Override // o.pe3
    public boolean p() {
        return false;
    }

    public final void p1(VideoInfo videoInfo) {
        if (videoInfo.isYoutube()) {
            this.J.o(videoInfo);
        }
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
        return this.E;
    }

    public final void q1(com.google.android.exoplayer2.source.g gVar) {
        this.r.H0(gVar);
        if (!t().playWhenReady) {
            setPlayWhenReady(false);
        }
        this.L.onVideoStart();
        if (!this.a.isAudio()) {
            long a2 = this.e.a(this.a);
            if (a2 > t().videoDetailInfo.M) {
                VideoPlayInfo videoPlayInfo = this.a;
                videoPlayInfo.position = a2 + videoPlayInfo.videoDetailInfo.M;
            }
        }
        if (t().position >= t().videoDetailInfo.M) {
            this.a.lastSoughtPosition = t().position;
            this.r.seekTo(t().position);
            t().position = t().videoDetailInfo.M;
        }
    }

    @Override // o.pe3
    public int r() {
        return 3;
    }

    public final void r1() {
        VideoInfo n1 = n1(this.a);
        if (n1 == null) {
            co1 co1Var = this.B;
            if (co1Var != null && !co1Var.isDisposed()) {
                this.B.dispose();
            }
            this.B = vc5.f(new jd5() { // from class: o.nv5
                @Override // o.jd5
                public final void a(wc5 wc5Var) {
                    uv5.this.i1(wc5Var);
                }
            }).B(ou6.c()).s(xh.c()).x(new l31() { // from class: o.ov5
                @Override // o.l31
                public final void accept(Object obj) {
                    uv5.this.j1((ExtractResult) obj);
                }
            }, new l31() { // from class: o.pv5
                @Override // o.l31
                public final void accept(Object obj) {
                    uv5.this.k1((Throwable) obj);
                }
            });
            return;
        }
        U0(n1);
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        this.r.release();
        this.i.removeCallbacks(this.S);
        this.J.f();
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void s(Player.c cVar) {
        super.s(cVar);
    }

    public final void s1(String str) {
        Context context = this.g;
        com.google.android.exoplayer2.upstream.c cVar = new com.google.android.exoplayer2.upstream.c(context, ni8.e0(context, context.getPackageName()));
        q1(new k.a(cVar).createMediaSource(Uri.parse(str)));
    }

    @Override // o.x50, com.google.android.exoplayer2.Player
    public void seekTo(long j2) {
        super.seekTo(j2);
        this.L.seekTo(j2);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z) {
        this.r.setPlayWhenReady(z);
        if (z) {
            this.E.u();
        } else {
            pv pvVar = this.E;
            pvVar.m(PlayerType.TYPE_MINIBAR.equals(pvVar.l()));
        }
        x1(z);
        if (t() != null) {
            t().playWhenReady = z;
        }
    }

    @Override // o.pe3
    public void setVolume(float f2) {
        com.google.android.exoplayer2.j jVar = this.r;
        if (jVar == null || jVar.getVolume() == 0.0f) {
            return;
        }
        this.r.setVolume(f2);
    }

    @Override // o.pe3, com.google.android.exoplayer2.Player
    public void stop(boolean z) {
        if (z) {
            stop();
        }
    }

    public final boolean t1(ExoPlaybackException exoPlaybackException) {
        Throwable cause = exoPlaybackException.getCause();
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo == null) {
            return false;
        }
        if (((cause instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) cause).responseCode == 403) || (cause instanceof UmpException)) {
            int i2 = videoPlayInfo.retryTime;
            videoPlayInfo.retryTime = i2 + 1;
            if (i2 < 3) {
                o(videoPlayInfo);
                return true;
            }
        }
        return false;
    }

    public final List u1(VideoInfo videoInfo) {
        VideoDetailInfo videoDetailInfo;
        List list = null;
        if (videoInfo != null && videoInfo.getSubtitles() != null && !ru0.c(videoInfo.getSubtitles())) {
            list = wh0.e(videoInfo.getSubtitles());
            VideoPlayInfo videoPlayInfo = this.a;
            if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
                videoDetailInfo.z0 = list;
            }
        }
        return list;
    }

    @Override // o.pe3
    public boolean v() {
        return true;
    }

    public final Format v1(VideoInfo videoInfo) {
        Format format;
        boolean z;
        VideoDetailInfo videoDetailInfo;
        if (videoInfo == null) {
            return null;
        }
        if (!a1()) {
            format = this.s.c(videoInfo.getSource());
        } else {
            format = null;
        }
        if (format != null && format.isValid()) {
            z = true;
        } else {
            z = false;
        }
        if (format == null || !format.isValid()) {
            format = this.f668o.a(videoInfo, this.m);
        }
        if (format == null) {
            if (!ru0.c(videoInfo.getFormats())) {
                N0(videoInfo.getFormats().get(0));
            }
            return null;
        }
        this.D = new e72(format, true);
        if (!z && !xa6.a() && !a1()) {
            format = this.n.a(videoInfo, this.m);
        }
        N0(format);
        this.q = videoInfo.getFormats();
        if (!ru0.c(videoInfo.getSubtitles())) {
            List e2 = wh0.e(videoInfo.getSubtitles());
            VideoPlayInfo videoPlayInfo = this.a;
            if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
                videoDetailInfo.z0 = e2;
            }
        }
        return format;
    }

    @Override // o.pe3
    public boolean w() {
        return true;
    }

    public final void w1(List list) {
        this.p.clear();
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Format format = (Format) it2.next();
                if (format.isVideo()) {
                    this.p.add(new e72(format));
                }
            }
        }
    }

    @Override // o.x50, o.pe3
    public List x() {
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo == null) {
            return Collections.emptyList();
        }
        VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
        if (videoDetailInfo == null) {
            return Collections.emptyList();
        }
        List list = videoDetailInfo.z0;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    @Override // o.pe3
    public boolean y() {
        return true;
    }

    public final void y1(Format format, Format[] formatArr) {
        this.C = new e72(format, formatArr);
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null) {
            videoPlayInfo.quality = format.getAlias();
        }
        RxBus.d().f(1217);
    }

    @Override // o.x50, o.pe3
    public boolean z() {
        return !V0().isEmpty();
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        qr7 qr7Var = this.z;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.z.unsubscribe();
        }
        qr7 qr7Var2 = this.A;
        if (qr7Var2 != null && !qr7Var2.isUnsubscribed()) {
            this.A.unsubscribe();
        }
        co1 co1Var = this.B;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.B.dispose();
        }
        VideoPlayInfo videoPlayInfo = this.a;
        if (videoPlayInfo != null && !videoPlayInfo.isAudio()) {
            this.e.b(this.a, getCurrentPosition(), getDuration());
        }
        this.E.m(false);
        C1();
        this.d.D();
        this.r.stop(true);
        c0(null);
        x1(false);
        this.i.removeCallbacks(this.S);
        this.C = null;
        this.p.clear();
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int i2, long j2) {
        this.L.seekTo(i2, j2);
    }

    /* loaded from: classes3.dex */
    public class a extends Player.b {
        public a() {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void e(ExoPlaybackException exoPlaybackException) {
            if (!uv5.this.t1(exoPlaybackException) && !uv5.this.Y0(exoPlaybackException) && !uv5.this.Z0(exoPlaybackException)) {
                uv5.this.M(exoPlaybackException);
            }
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onLoadingChanged(boolean z) {
            uv5.this.A(z);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            uv5.this.w = i;
            if (i == 3) {
                uv5 uv5Var = uv5.this;
                VideoPlayInfo videoPlayInfo = uv5Var.a;
                if (videoPlayInfo != null && !videoPlayInfo.hasLogStart) {
                    videoPlayInfo.lastSoughtPosition = uv5Var.getCurrentPosition();
                }
                uv5 uv5Var2 = uv5.this;
                uv5Var2.d.C(uv5Var2.I);
                uv5.this.L.a();
            }
            uv5.this.d.H(z, i);
            if (i == 4) {
                uv5.this.C1();
                uv5.this.i.removeCallbacks(uv5.this.S);
            }
            uv5.this.K(i);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPositionDiscontinuity(int i) {
            uv5.this.N(i);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void s(TrackGroupArray trackGroupArray, a78 a78Var) {
            uv5.this.a0(trackGroupArray, a78Var);
            uv5.this.m1();
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void v(com.google.android.exoplayer2.k kVar, Object obj, int i) {
            uv5.this.Z(kVar, obj, i);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void a(it5 it5Var) {
        }
    }

    /* loaded from: classes3.dex */
    public class e implements w3 {
        public e() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(i iVar) {
        }
    }

    /* loaded from: classes3.dex */
    public class f implements w3 {
        public f() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    @Override // o.pe3
    public void H(boolean z) {
    }

    @Override // o.pe3
    public void S(pe3.a aVar) {
    }

    public final void l1(Pair pair) {
    }
}
