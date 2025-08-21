package com.snaptube.playerv2.player;

import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.source.MergingMediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.dash.b;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.exoplayer.util.VideoInfoExKt;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.playerv2.exception.ExtractFailedException;
import com.snaptube.playerv2.exception.MediaSourceException;
import com.snaptube.playerv2.exception.MediaSourceNotFoundException;
import com.snaptube.playerv2.exception.RendererException;
import com.snaptube.playerv2.exception.Response403Exception;
import com.snaptube.playerv2.player.ExoPlayerImpl;
import com.snaptube.premium.extractor.a;
import com.snaptube.premium.utils.ImmersiveUtils;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import o.a00;
import o.a78;
import o.a91;
import o.ac2;
import o.b82;
import o.bb3;
import o.bg4;
import o.cr3;
import o.cs5;
import o.dd8;
import o.dg1;
import o.e72;
import o.eo8;
import o.er8;
import o.fo8;
import o.ie3;
import o.it5;
import o.je3;
import o.ke3;
import o.nf1;
import o.nm2;
import o.pu6;
import o.qh3;
import o.qr7;
import o.qv;
import o.tt5;
import o.ub1;
import o.um8;
import o.ve3;
import o.vu2;
import o.w3;
import o.y50;
import o.yh;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class ExoPlayerImpl extends y50 implements qv.b {
    public static final a D = new a(null);
    public final b A;
    public final c B;
    public final d C;
    public final Context j;
    public final Cache k;
    public final er8 l;
    public final a.InterfaceC0227a m;
    public final a00 n;

    /* renamed from: o  reason: collision with root package name */
    public final ve3 f388o;
    public final bb3 p;
    public final boolean q;
    public final String r;
    public final ProxyExoPlayerImpl s;
    public final ac2 t;
    public qr7 u;
    public List v;
    public long w;
    public boolean x;
    public qv y;
    public VideoInfo z;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends Player.b {
        public b() {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void e(ExoPlaybackException exoPlaybackException) {
            cr3.f(exoPlaybackException, "error");
            if (ExoPlayerImpl.this.j0(exoPlaybackException)) {
                return;
            }
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.E(exoPlayerImpl.f0(exoPlaybackException));
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            qv qvVar;
            if (i == 1) {
                if (ExoPlayerImpl.this.x) {
                    return;
                }
                if (ExoPlayerImpl.this.y() == 10001 || ExoPlayerImpl.this.y() == 10003) {
                    i = ExoPlayerImpl.this.y();
                }
            }
            if (z && (qvVar = ExoPlayerImpl.this.y) != null) {
                qvVar.c();
            }
            ExoPlayerImpl.this.G(i);
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements fo8 {
        public c() {
        }

        @Override // o.fo8
        public /* synthetic */ void n(int i, int i2) {
            eo8.a(this, i, i2);
        }

        @Override // o.fo8
        public void onRenderedFirstFrame() {
            ExoPlayerImpl.this.l0();
        }

        @Override // o.fo8
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            ExoPlayerImpl.this.m0(i, i2);
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements Player.c {
        public d() {
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void a(it5 it5Var) {
            tt5.c(this, it5Var);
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

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onLoadingChanged(boolean z) {
            tt5.b(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            if (i == 1) {
                ExoPlayerImpl.this.x = false;
                ExoPlayerImpl.this.s.s(this);
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            tt5.g(this, i);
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

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void s(TrackGroupArray trackGroupArray, a78 a78Var) {
            tt5.m(this, trackGroupArray, a78Var);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void v(k kVar, Object obj, int i) {
            tt5.l(this, kVar, obj, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void y(boolean z) {
            tt5.a(this, z);
        }
    }

    public ExoPlayerImpl(Context context, Cache cache, er8 er8Var, a.InterfaceC0227a interfaceC0227a, a00 a00Var, ve3 ve3Var, bb3 bb3Var, boolean z) {
        cr3.f(context, "mContext");
        cr3.f(cache, "mExoCache");
        cr3.f(er8Var, "mExtractor");
        cr3.f(interfaceC0227a, "mDataSourceFactory");
        cr3.f(a00Var, "mBandwidthMeter");
        cr3.f(ve3Var, "mPreloadController");
        cr3.f(bb3Var, "mFormatSelector");
        this.j = context;
        this.k = cache;
        this.l = er8Var;
        this.m = interfaceC0227a;
        this.n = a00Var;
        this.f388o = ve3Var;
        this.p = bb3Var;
        this.q = z;
        this.r = ExoPlayerImpl.class.getSimpleName();
        b bVar = new b();
        this.A = bVar;
        c cVar = new c();
        this.B = cVar;
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(new a.d(a00Var));
        DefaultRenderersFactory defaultRenderersFactory = new DefaultRenderersFactory(context);
        defaultRenderersFactory.k(com.google.android.exoplayer2.mediacodec.b.a);
        defaultRenderersFactory.i(true);
        ProxyExoPlayerImpl proxyExoPlayerImpl = new ProxyExoPlayerImpl(context, defaultRenderersFactory, defaultTrackSelector, z);
        this.s = proxyExoPlayerImpl;
        proxyExoPlayerImpl.J(bVar);
        proxyExoPlayerImpl.a(cVar);
        this.t = new nm2();
        this.y = new qv(this);
        this.C = new d();
    }

    public static final void s0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void t0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    @Override // o.qh3
    public void c(long j, boolean z) {
        VideoPlayInfo A = A();
        if (A == null) {
            return;
        }
        if (z) {
            A.seekTimes++;
            long j2 = j - A.lastSoughtPosition;
            if (j2 >= 0) {
                A.seekBarTotalDragBackwardDuration += j2;
            } else {
                A.seekBarTotalDragForwardDuration += 0 - j2;
            }
        }
        R();
        this.s.seekTo(A.videoDetailInfo.M + j);
        A.lastSoughtPosition = j;
    }

    public final void e0() {
        String str;
        e72 e72Var;
        VideoPlayInfo A = A();
        if (A == null || (str = A.videoUrl) == null) {
            return;
        }
        ie3 z = z();
        if (z instanceof e72) {
            e72Var = (e72) z;
        } else {
            e72Var = null;
        }
        if (e72Var == null) {
            return;
        }
        Format[] b2 = e72Var.b();
        if (b2 != null) {
            for (Format format : b2) {
                Pair b3 = a91.b(str, format.getCacheUrl(), format.getAlias());
                cr3.e(b3, "generateCacheKey(\n      …\n        it.alias\n      )");
                String str2 = (String) b3.second;
                ProductionEnv.debugLog(this.r, "Clear video cache: " + str2);
                com.google.android.exoplayer2.upstream.cache.c.l(this.k, str2);
            }
        }
        q(A, this.s.getCurrentPosition());
    }

    public final Exception f0(Exception exc) {
        String str;
        Uri uri;
        Throwable cause = exc.getCause();
        if (k0(exc)) {
            return new Response403Exception("play info: " + A(), cause);
        } else if (exc instanceof ExoPlaybackException) {
            if ((cause instanceof UnrecognizedInputFormatException) && (uri = ((UnrecognizedInputFormatException) cause).uri) != null) {
                str = "error uri: " + uri;
            } else {
                str = "none";
            }
            int i = ((ExoPlaybackException) exc).type;
            if (i != 0) {
                if (i != 1) {
                    return new RuntimeException("Occurred unexpected exception when playing video. extra {" + ((Object) str) + "} " + A(), cause);
                }
                return new RendererException("Render video failed. extra {" + ((Object) str) + "} " + A(), cause);
            }
            return new MediaSourceException("Load video failed. extra {" + ((Object) str) + "} " + A(), cause);
        } else {
            return new RuntimeException("Occurred unexpected exception when playing video. " + A(), exc);
        }
    }

    public final g g0(Format format, List list) {
        String str;
        Format format2;
        Format format3;
        if (bg4.d(format.getDownloadUrl())) {
            q0(format, new Format[]{format});
            HlsMediaSource.b bVar = new HlsMediaSource.b(new dg1(this.m));
            String downloadUrl = format.getDownloadUrl();
            cr3.e(downloadUrl, "format.downloadUrl");
            Uri parse = Uri.parse(downloadUrl);
            cr3.e(parse, "parse(this)");
            HlsMediaSource createMediaSource = bVar.createMediaSource(parse);
            cr3.e(createMediaSource, "Factory(\n        Default…rmat.downloadUrl.toUri())");
            return createMediaSource;
        }
        String downloadUrl2 = format.getDownloadUrl();
        cr3.e(downloadUrl2, "format.downloadUrl");
        Uri parse2 = Uri.parse(downloadUrl2);
        cr3.e(parse2, "parse(this)");
        if (ub1.c(parse2)) {
            q0(format, new Format[]{format});
            com.google.android.exoplayer2.source.dash.b createMediaSource2 = new b.d(this.m).createMediaSource(parse2);
            cr3.e(createMediaSource2, "Factory(mDataSourceFacto…  .createMediaSource(uri)");
            return createMediaSource2;
        }
        VideoPlayInfo A = A();
        if (A != null) {
            str = A.videoUrl;
        } else {
            str = null;
        }
        if (this.l.x(format)) {
            Format[] z = this.l.z(format, list);
            if (z.length == 2 && (format2 = z[0]) != null && (format3 = z[1]) != null) {
                Pair b2 = a91.b(str, format2.getCacheUrl(), format2.getAlias());
                cr3.e(b2, "generateCacheKey(\n      …deoFormat.alias\n        )");
                Pair b3 = a91.b(str, format3.getDownloadUrl(), format3.getAlias());
                cr3.e(b3, "generateCacheKey(\n      …dioFormat.alias\n        )");
                cr3.e(format2, "videoFormat");
                cr3.e(format3, "audioFormat");
                q0(format, new Format[]{format2, format3});
                return new MergingMediaSource(new k.a(this.m, this.t).e((String) b2.second).createMediaSource((Uri) b2.first), new k.a(this.m, this.t).e((String) b3.second).createMediaSource((Uri) b3.first));
            }
        }
        q0(format, new Format[]{format});
        Pair b4 = a91.b(str, format.getCacheUrl(), format.getAlias());
        cr3.e(b4, "generateCacheKey(\n      …\n      format.alias\n    )");
        Uri uri = (Uri) b4.first;
        String str2 = (String) b4.second;
        ProductionEnv.debugLog("preload", "Play video: " + uri + " \n    with cache key: " + str2);
        com.google.android.exoplayer2.source.k createMediaSource3 = new k.a(this.m, this.t).e(str2).createMediaSource(uri);
        cr3.e(createMediaSource3, "Factory(mDataSourceFacto…eateMediaSource(videoUri)");
        return createMediaSource3;
    }

    @Override // o.qh3
    public long getBufferedPosition() {
        VideoDetailInfo videoDetailInfo;
        VideoPlayInfo A = A();
        if (A != null) {
            videoDetailInfo = A.videoDetailInfo;
        } else {
            videoDetailInfo = null;
        }
        if (videoDetailInfo == null) {
            return 0L;
        }
        long bufferedPosition = this.s.getBufferedPosition() - videoDetailInfo.M;
        if (bufferedPosition < 0) {
            return 0L;
        }
        return bufferedPosition;
    }

    @Override // o.qh3
    public long getCurrentPosition() {
        VideoDetailInfo videoDetailInfo;
        VideoPlayInfo A = A();
        if (A != null) {
            videoDetailInfo = A.videoDetailInfo;
        } else {
            videoDetailInfo = null;
        }
        if (videoDetailInfo == null) {
            return 0L;
        }
        if (D()) {
            Q(false);
            return 0L;
        }
        long currentPosition = this.s.getCurrentPosition() - videoDetailInfo.M;
        if (currentPosition < 0) {
            return 0L;
        }
        return currentPosition;
    }

    @Override // o.y50, o.qh3
    public long getDuration() {
        long duration = super.getDuration();
        if (duration < 0) {
            duration = 0;
        }
        long duration2 = this.s.getDuration();
        if (duration2 < 0) {
            duration2 = 0;
        }
        int i = (duration2 > 0L ? 1 : (duration2 == 0L ? 0 : -1));
        if (i > 0 && duration > 0) {
            return Math.min(duration2, duration);
        }
        if (i > 0) {
            return duration2;
        }
        return duration;
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public String getName() {
        return "ExoPlayerWithExtractor: 2.11.8";
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public boolean getPlayWhenReady() {
        return this.s.getPlayWhenReady();
    }

    @Override // o.qh3
    public void h(ie3 ie3Var) {
        cr3.f(ie3Var, Format.Fields.QUALITY);
        ie3 z = z();
        if ((z != null && z.e(ie3Var)) || !(ie3Var instanceof e72)) {
            return;
        }
        VideoPlayInfo A = A();
        if (A != null) {
            A.quality = ((e72) ie3Var).c().getAlias();
        }
        long currentPosition = getCurrentPosition();
        ProxyExoPlayerImpl proxyExoPlayerImpl = this.s;
        Format c2 = ((e72) ie3Var).c();
        cr3.e(c2, "quality.format");
        proxyExoPlayerImpl.X0(g0(c2, this.v));
        qh3.a.a(this, currentPosition, false, 2, null);
    }

    public final g h0(VideoInfo videoInfo) {
        Integer num;
        VideoInfo.ExtractFrom extractFrom;
        Format a2 = this.p.a(videoInfo, this.n);
        videoInfo.setBitrateEstimate(this.n.getBitrateEstimate());
        videoInfo.setPlayingFormat(a2);
        this.z = videoInfo;
        VideoPlayInfo A = A();
        if (A != null) {
            A.networkSpeedEstimate = (int) ((this.n.getBitrateEstimate() / 8) / 1024);
        }
        String str = null;
        if (a2 == null) {
            return null;
        }
        String alias = a2.getAlias();
        String source = videoInfo.getSource();
        VideoPlayInfo A2 = A();
        if (A2 != null) {
            num = Integer.valueOf(A2.networkSpeedEstimate);
        } else {
            num = null;
        }
        ProductionEnv.debugLog("preload", "format used: " + alias + ", \n    video url = " + source + ", \n    networkSpeedEstimate = " + num + "KB/s");
        VideoPlayInfo A3 = A();
        if (A3 != null) {
            A3.downloadUrl = a2.getDownloadUrl();
        }
        VideoPlayInfo A4 = A();
        if (A4 != null) {
            A4.playUrl = a2.getCacheUrl();
        }
        VideoPlayInfo A5 = A();
        if (A5 != null) {
            A5.formatFrom = videoInfo.getExtractFrom();
        }
        VideoPlayInfo A6 = A();
        if (A6 != null) {
            extractFrom = A6.formatFrom;
        } else {
            extractFrom = null;
        }
        VideoPlayInfo A7 = A();
        if (A7 != null) {
            str = A7.downloadUrl;
        }
        ProductionEnv.debugLog("Distributed", "play format form: " + extractFrom + ", download url: " + str);
        M(new e72(a2, true));
        p0(videoInfo.getFormats());
        this.v = new ArrayList(videoInfo.getFormats());
        return g0(a2, videoInfo.getFormats());
    }

    public final boolean i0(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException) {
        VideoDetailInfo videoDetailInfo;
        VideoPlayInfo A = A();
        if (A == null) {
            return false;
        }
        ProductionEnv.printStacktrace(invalidResponseCodeException);
        int i = invalidResponseCodeException.responseCode;
        if (i != 403 && i != 416) {
            return false;
        }
        int i2 = A.retryTime;
        int i3 = i2 + 1;
        A.retryTime = i3;
        if (i2 >= 1) {
            return false;
        }
        ProductionEnv.debugLog(this.r, "Handled " + i + " and try at " + i3 + " times");
        VideoPlayInfo A2 = A();
        if (A2 != null) {
            videoDetailInfo = A2.videoDetailInfo;
        } else {
            videoDetailInfo = null;
        }
        if (videoDetailInfo != null) {
            videoDetailInfo.Y = null;
        }
        e0();
        return true;
    }

    public final boolean j0(ExoPlaybackException exoPlaybackException) {
        boolean z;
        boolean z2;
        boolean z3;
        Throwable cause = exoPlaybackException.getCause();
        if (!(cause instanceof MediaCodecRenderer.DecoderInitializationException)) {
            if (cause instanceof ParserException) {
                z = true;
            } else {
                z = cause instanceof IllegalStateException;
            }
            if (z) {
                z2 = true;
            } else {
                z2 = cause instanceof UnrecognizedInputFormatException;
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = cause instanceof Loader.UnexpectedLoaderException;
            }
            if (z3) {
                VideoPlayInfo A = A();
                if (A != null) {
                    int i = A.retryTime;
                    A.retryTime = i + 1;
                    if (i < 1) {
                        String str = this.r;
                        String simpleName = ExoPlaybackException.class.getSimpleName();
                        String message = exoPlaybackException.getMessage();
                        ProductionEnv.debugLog(str, "Handled " + simpleName + ": " + message);
                        ProductionEnv.printStacktrace(exoPlaybackException);
                        e0();
                        return true;
                    }
                    return false;
                }
                return false;
            } else if (cause instanceof HttpDataSource.InvalidResponseCodeException) {
                return i0((HttpDataSource.InvalidResponseCodeException) cause);
            } else {
                return false;
            }
        }
        return false;
    }

    public final boolean k0(Exception exc) {
        Throwable cause = exc.getCause();
        if ((cause instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) cause).responseCode == 403) {
            return true;
        }
        return false;
    }

    public final void l0() {
        for (ke3 ke3Var : B()) {
            ke3Var.d(this.z);
        }
    }

    public final void m0(int i, int i2) {
        for (ke3 ke3Var : B()) {
            ke3Var.a(i, i2);
        }
    }

    public final void n0(VideoInfo videoInfo) {
        boolean z;
        JSONObject jSONObject;
        String str;
        String str2;
        g h0 = h0(videoInfo);
        if (h0 == null) {
            String str3 = null;
            if (videoInfo != null) {
                jSONObject = videoInfo.toJson();
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                str = jSONObject.toString();
            } else {
                str = null;
            }
            if (str != null && str.length() > 0) {
                VideoPlayInfo A = A();
                if (A != null) {
                    str2 = A.videoUrl;
                } else {
                    str2 = null;
                }
                cs5.d(str2 + getName(), "player extract VideoInfo:", str);
            }
            VideoPlayInfo A2 = A();
            if (A2 != null) {
                str3 = A2.videoUrl;
            }
            E(new MediaSourceNotFoundException("Media source: " + str3 + " is not found"));
            return;
        }
        G(10003);
        VideoPlayInfo A3 = A();
        if (A3 != null) {
            z = A3.playWhenReady;
        } else {
            z = false;
        }
        setPlayWhenReady(z);
        this.s.Y0(h0, true, true);
        if (this.q) {
            ImmersiveUtils immersiveUtils = ImmersiveUtils.a;
            immersiveUtils.f(immersiveUtils.d() + 1);
        }
        qh3.a.a(this, this.w, false, 2, null);
    }

    @Override // o.qv.b
    public void o(int i) {
        if (i != -3) {
            if (i != -2 && i != -1) {
                if (i == 1) {
                    r0(1.0f);
                    return;
                }
                return;
            }
            this.s.setPlayWhenReady(false);
            return;
        }
        r0(0.2f);
    }

    public final void o0(Throwable th) {
        String str;
        VideoPlayInfo A = A();
        if (A != null) {
            str = A.videoUrl;
        } else {
            str = null;
        }
        String name = getName();
        cs5.g(str + name);
        String message = th.getMessage();
        VideoPlayInfo A2 = A();
        E(new ExtractFailedException("Extract failed. reason: " + message + ". video: " + A2, th));
    }

    public final void p0(List list) {
        x().clear();
        if (list != null) {
            ArrayList<Format> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Format) obj).isVideo()) {
                    arrayList.add(obj);
                }
            }
            for (Format format : arrayList) {
                x().add(new e72(format));
            }
        }
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void q(final VideoPlayInfo videoPlayInfo, long j) {
        String str;
        String str2;
        List list;
        boolean z;
        VideoDetailInfo videoDetailInfo;
        VideoInfo a2;
        cr3.f(videoPlayInfo, "info");
        if (!b82.b(videoPlayInfo)) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("VideoPlayInfo is invalid. " + videoPlayInfo));
            return;
        }
        String str3 = null;
        O(null);
        this.w = j;
        Q(true);
        l(videoPlayInfo);
        K(true);
        G(Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
        String str4 = videoPlayInfo.videoUrl + getName();
        cs5.a(str4);
        String str5 = videoPlayInfo.videoUrl;
        if (str5 != null) {
            str = b82.a(str5, this.j);
        } else {
            str = null;
        }
        cs5.e(str4, str);
        VideoDetailInfo videoDetailInfo2 = videoPlayInfo.videoDetailInfo;
        if (videoDetailInfo2 != null) {
            str2 = videoDetailInfo2.U;
        } else {
            str2 = null;
        }
        if (((str2 != null && str2.length() != 0) || ((list = videoPlayInfo.videoDetailInfo.Y) != null && !list.isEmpty())) && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null && (a2 = um8.a(videoDetailInfo)) != null && a2.isValid()) {
            n0(a2);
            return;
        }
        String str6 = videoPlayInfo.videoUrl;
        if (str6 != null) {
            str3 = b82.a(str6, this.j);
        }
        a.C0405a c0405a = new a.C0405a(str3, "play");
        if (videoPlayInfo.retryTime > 0) {
            z = true;
        } else {
            z = false;
        }
        rx.c W = this.l.s(c0405a.c(z).a(), 1).D().x0(pu6.d()).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.playerv2.player.ExoPlayerImpl$start$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((VideoInfo) obj);
                return dd8.a;
            }

            public final void invoke(VideoInfo videoInfo) {
                cr3.e(videoInfo, "v");
                VideoInfoExKt.b(videoInfo, VideoPlayInfo.this.videoDetailInfo);
            }
        };
        rx.c w = W.w(new w3() { // from class: o.h72
            @Override // o.w3
            public final void call(Object obj) {
                ExoPlayerImpl.s0(vu2.this, obj);
            }
        });
        final ExoPlayerImpl$start$3 exoPlayerImpl$start$3 = new ExoPlayerImpl$start$3(this);
        this.u = w.s0(new w3() { // from class: o.j72
            @Override // o.w3
            public final void call(Object obj) {
                ExoPlayerImpl.t0(vu2.this, obj);
            }
        }, new w3() { // from class: o.l72
            @Override // o.w3
            public final void call(Object obj) {
                ExoPlayerImpl.this.o0((Throwable) obj);
            }
        });
    }

    public final void q0(Format format, Format[] formatArr) {
        VideoPlayInfo A = A();
        if (A != null) {
            A.contentLength = format.getSize();
        }
        ie3 z = z();
        e72 e72Var = new e72(format, formatArr);
        L(e72Var);
        VideoPlayInfo A2 = A();
        if (A2 != null) {
            A2.quality = format.getAlias();
        }
        F(z, e72Var);
    }

    public final void r0(float f) {
        this.s.setVolume(f);
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void release() {
        if (this.q) {
            ImmersiveUtils immersiveUtils = ImmersiveUtils.a;
            immersiveUtils.f(immersiveUtils.d() - 1);
        }
        this.s.release();
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void setPlayWhenReady(boolean z) {
        qv qvVar;
        VideoPlayInfo A = A();
        if (A != null) {
            A.playWhenReady = z;
        }
        if (!z && (qvVar = this.y) != null) {
            qvVar.b();
        }
        if (getPlayWhenReady() == z) {
            return;
        }
        this.s.setPlayWhenReady(z);
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void setVolume(float f) {
        r0(f);
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void stop() {
        if (je3.a(this)) {
            return;
        }
        R();
        I();
        qr7 qr7Var = this.u;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        qv qvVar = this.y;
        if (qvVar != null) {
            qvVar.b();
        }
        this.x = true;
        this.s.J(this.C);
        this.s.stop(true);
        K(false);
        N(null);
        O(null);
        L(null);
        x().clear();
        G(1);
        H();
    }

    @Override // com.snaptube.playerv2.player.IPlayer
    public void u(ViewGroup viewGroup) {
        ViewParent viewParent;
        cr3.f(viewGroup, "container");
        View C = C();
        TextureView textureView = null;
        if (C != null) {
            viewParent = C.getParent();
        } else {
            viewParent = null;
        }
        if (cr3.a(viewParent, viewGroup)) {
            return;
        }
        t();
        View childAt = viewGroup.getChildAt(0);
        if (childAt instanceof TextureView) {
            textureView = (TextureView) childAt;
        }
        if (textureView == null) {
            textureView = this.s.T0(this.j);
            textureView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView(textureView, 0);
        }
        this.s.O0(textureView);
        this.s.setVideoTextureView(textureView);
        P(textureView);
    }
}
