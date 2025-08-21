package com.snaptube.videoPlayer.preload;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.LruCache;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.preload.PreloadFormat;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.snaptube.videoPlayer.preload.a;
import com.wandoujia.base.config.GlobalConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.a00;
import o.a91;
import o.ac2;
import o.bb3;
import o.e08;
import o.er8;
import o.f36;
import o.fb1;
import o.fr7;
import o.gb9;
import o.m73;
import o.nf3;
import o.nm2;
import o.nr7;
import o.og8;
import o.pu2;
import o.pu6;
import o.qr7;
import o.rf0;
import o.rp2;
import o.u4;
import o.um8;
import o.uu5;
import o.v3;
import o.ve3;
import o.vu2;
import o.w3;
import o.z35;
import o.zf3;
import o.zo8;
import o.zt5;
import rx.c;
/* loaded from: classes4.dex */
public class a implements ve3 {
    public static final Map h = new HashMap();
    public static final LruCache i = new LruCache(128);
    public static volatile a j;
    @Inject
    com.google.android.exoplayer2.upstream.cache.a a;
    @Inject
    Cache b;
    @Inject
    a00 c;
    @Inject
    zf3 d;
    @Inject
    er8 e;
    @Inject
    bb3 f;
    public final ac2 g;

    /* renamed from: com.snaptube.videoPlayer.preload.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0468a {
        void B0(a aVar);
    }

    /* loaded from: classes4.dex */
    public static class b {
        public VideoDetailInfo a;
        public VideoInfo b;
        public PreloadFormat c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
    }

    /* loaded from: classes4.dex */
    public static class c {
        public final qr7 a;
        public final fr7 b;

        public c(qr7 qr7Var, fr7 fr7Var) {
            this.a = qr7Var;
            this.b = fr7Var;
        }
    }

    public a() {
        ((InterfaceC0468a) fb1.a(GlobalConfig.getAppContext())).B0(this);
        this.g = new nm2();
    }

    public static /* synthetic */ void B(VideoDetailInfo videoDetailInfo) {
        h.remove(videoDetailInfo.n);
    }

    public static ve3 r() {
        if (j == null) {
            synchronized (a.class) {
                try {
                    if (j == null) {
                        j = new a();
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public static /* synthetic */ Void t(b bVar) {
        return null;
    }

    public static /* synthetic */ b u(b bVar, VideoInfo videoInfo) {
        bVar.b = videoInfo;
        return bVar;
    }

    public static /* synthetic */ rx.c v(VideoDetailInfo videoDetailInfo, final b bVar) {
        VideoInfo a;
        ProductionEnv.debugLog("preload", "parse --> \n    title: " + e08.E(videoDetailInfo.l) + "\n    url: " + videoDetailInfo.n);
        VideoDetailInfo videoDetailInfo2 = bVar.a;
        if (videoDetailInfo2 != null && (a = um8.a(videoDetailInfo2)) != null && a.isValid()) {
            bVar.b = a;
            return rx.c.O(bVar);
        }
        return f36.e(videoDetailInfo.b, videoDetailInfo.n).S(new pu2() { // from class: o.n82
            @Override // o.pu2
            public final Object call(Object obj) {
                a.b u;
                u = com.snaptube.videoPlayer.preload.a.u(a.b.this, (VideoInfo) obj);
                return u;
            }
        });
    }

    public static /* synthetic */ Boolean x(rf0 rf0Var) {
        boolean z;
        if (rf0Var.b == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final /* synthetic */ void A(VideoDetailInfo videoDetailInfo, Throwable th) {
        h.remove(videoDetailInfo.n);
        D(videoDetailInfo, th);
    }

    public final void D(VideoDetailInfo videoDetailInfo, Throwable th) {
        String message;
        Format format;
        nf3 property = ReportPropertyBuilder.e().setEventName("VideoPlay").setAction("online_playback.preload.failed").setProperty("error", th.getMessage());
        if (th.getCause() == null) {
            message = "";
        } else {
            message = th.getCause().getMessage();
        }
        nf3 property2 = property.setProperty("cause", message);
        zo8 zo8Var = zo8.a;
        nf3 property3 = property2.setProperty("video_collection_style", zo8Var.f(videoDetailInfo.n)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(videoDetailInfo.n));
        List list = videoDetailInfo.Y;
        if (list != null && !list.isEmpty() && (format = (Format) videoDetailInfo.Y.get(0)) != null) {
            property3.setProperty("format_url", format.getCacheUrl()).setProperty(Format.Fields.QUALITY, format.getAlias()).setProperty("content_length", Long.valueOf(format.getSize())).setProperty("expire", Long.valueOf(format.getExpireTime())).setProperty(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(format.getTimeToLive()));
        }
        zt5.j(property3, videoDetailInfo);
        this.d.g(property3);
    }

    public final void E(b bVar) {
        String obj;
        if (bVar.b.getExtractFrom() == null) {
            obj = "Unknown";
        } else {
            obj = bVar.b.getExtractFrom().toString();
        }
        PreloadFormat preloadFormat = bVar.c;
        VideoDetailInfo videoDetailInfo = bVar.a;
        nf3 property = new ReportPropertyBuilder().setEventName("VideoPlay").setProperty("action", "online_playback.preload").setProperty("title", videoDetailInfo.l).setProperty("event_url", videoDetailInfo.n).setProperty("prebuffered_size", Long.valueOf(bVar.h / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("resolve_elapsed", Long.valueOf(bVar.e)).setProperty("cache_elapsed", Long.valueOf(bVar.g)).setProperty(Format.Fields.QUALITY, preloadFormat.getAlias()).setProperty("format_url", preloadFormat.getCacheUrl()).setProperty("format_from", obj).setProperty("content_length", Long.valueOf(preloadFormat.getSize())).setProperty("expire", Long.valueOf(preloadFormat.getExpireTime())).setProperty(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(preloadFormat.getTimeToLive()));
        zo8 zo8Var = zo8.a;
        nf3 property2 = property.setProperty("position_source", zo8Var.b(videoDetailInfo.g)).setProperty("video_duration", Long.valueOf(e08.A(videoDetailInfo.p))).setProperty("video_collection_style", zo8Var.f(videoDetailInfo.R)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(videoDetailInfo.R)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, videoDetailInfo.S).setProperty("query", videoDetailInfo.P).setProperty("query_from", videoDetailInfo.Q);
        if (videoDetailInfo.b() != null) {
            for (Map.Entry entry : videoDetailInfo.b().entrySet()) {
                property2.setProperty((String) entry.getKey(), entry.getValue());
            }
        }
        ProductionEnv.debugLog("VideoPlayLogger", "event=online_playback.preload, pos_source=" + zo8.a.b(videoDetailInfo.g));
        zt5.j(property2, videoDetailInfo);
        this.d.g(property2);
    }

    public final PreloadFormat F(VideoInfo videoInfo, a00 a00Var) {
        if (TextUtils.isEmpty(videoInfo.getSource()) || !z35.z(PhoenixApplication.y())) {
            return null;
        }
        Format a = this.f.a(videoInfo, a00Var);
        PreloadFormat c2 = c(videoInfo.getSource());
        if (a == null) {
            return c2;
        }
        if (c2 != null && TextUtils.equals(c2.getAlias(), a.getAlias())) {
            return c2;
        }
        if (c2 == null) {
            c2 = PreloadFormat.h(a);
        }
        c2.setDownloadUrl(m73.m(c2.getDownloadUrl()).k().N("extract_pos", "play").f().toString());
        return c2;
    }

    public synchronized rx.c G(final VideoDetailInfo videoDetailInfo) {
        if (TextUtils.isEmpty(videoDetailInfo.n)) {
            return rx.c.B(new IllegalArgumentException("video url is null"));
        } else if (!TextUtils.isEmpty(videoDetailInfo.U)) {
            return rx.c.A();
        } else {
            Map map = h;
            c cVar = (c) map.get(videoDetailInfo.n);
            if (cVar != null) {
                ProductionEnv.debugLog("preload", "Duplicated preload task: " + videoDetailInfo.n);
                return cVar.b;
            } else if (gb9.p(videoDetailInfo.n) && !Config.l()) {
                return rx.c.O(null);
            } else {
                rx.c S = rx.c.m(new c.a() { // from class: o.e82
                    @Override // o.w3
                    public final void call(Object obj) {
                        com.snaptube.videoPlayer.preload.a.this.s(videoDetailInfo, (nr7) obj);
                    }
                }).x0(pu6.d()).F(new pu2() { // from class: o.g82
                    @Override // o.pu2
                    public final Object call(Object obj) {
                        rx.c v;
                        v = com.snaptube.videoPlayer.preload.a.v(VideoDetailInfo.this, (a.b) obj);
                        return v;
                    }
                }).w(new w3() { // from class: o.h82
                    @Override // o.w3
                    public final void call(Object obj) {
                        com.snaptube.videoPlayer.preload.a.this.w(videoDetailInfo, (a.b) obj);
                    }
                }).R(new CacheOperator(videoDetailInfo, uu5.g() + rp2.a(), this.b, this.e, this.a, this.g)).w(new w3() { // from class: o.i82
                    @Override // o.w3
                    public final void call(Object obj) {
                        com.snaptube.videoPlayer.preload.a.this.y(videoDetailInfo, (a.b) obj);
                    }
                }).w(new w3() { // from class: o.j82
                    @Override // o.w3
                    public final void call(Object obj) {
                        com.snaptube.videoPlayer.preload.a.this.z(videoDetailInfo, (a.b) obj);
                    }
                }).v(new w3() { // from class: o.k82
                    @Override // o.w3
                    public final void call(Object obj) {
                        com.snaptube.videoPlayer.preload.a.this.A(videoDetailInfo, (Throwable) obj);
                    }
                }).z(new v3() { // from class: o.l82
                    @Override // o.v3
                    public final void call() {
                        com.snaptube.videoPlayer.preload.a.B(VideoDetailInfo.this);
                    }
                }).S(new pu2() { // from class: o.m82
                    @Override // o.pu2
                    public final Object call(Object obj) {
                        Void t;
                        t = com.snaptube.videoPlayer.preload.a.t((a.b) obj);
                        return t;
                    }
                });
                rx.subjects.a W0 = rx.subjects.a.W0();
                qr7 u0 = S.u0(W0);
                if (!u0.isUnsubscribed()) {
                    map.put(videoDetailInfo.n, new c(u0, W0));
                }
                ProductionEnv.debugLog("preload", "Putted a preload task. task count: " + map.size());
                return W0;
            }
        }
    }

    public void H(VideoDetailInfo videoDetailInfo) {
        f(videoDetailInfo).s0(u4.a(), new w3() { // from class: o.f82
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("PreloadVideoException", (Throwable) obj);
            }
        });
    }

    public void I(String str) {
        VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
        videoDetailInfo.n = str;
        H(videoDetailInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // o.we3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o.z26 a(com.snaptube.exoplayer.impl.VideoDetailInfo r27) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.videoPlayer.preload.a.a(com.snaptube.exoplayer.impl.VideoDetailInfo):o.z26");
    }

    @Override // o.ve3
    public boolean b(String str) {
        if (h.get(str) == null && i.get(str) == null) {
            return false;
        }
        return true;
    }

    @Override // o.we3
    public PreloadFormat c(String str) {
        LruCache lruCache = i;
        PreloadFormat preloadFormat = (PreloadFormat) lruCache.get(str);
        if (preloadFormat != null && !TextUtils.isEmpty(preloadFormat.getDownloadUrl())) {
            long e = og8.e(preloadFormat.getDownloadUrl());
            if (e > 0 && System.currentTimeMillis() > e * 1000) {
                lruCache.remove(str);
                return null;
            }
        }
        return (PreloadFormat) lruCache.get(str);
    }

    @Override // o.ve3
    public void d(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            I((String) it2.next());
        }
    }

    @Override // o.ve3
    public void e(VideoDetailInfo videoDetailInfo) {
        c cVar = (c) h.get(videoDetailInfo.n);
        if (cVar != null) {
            ProductionEnv.debugLog("preload", "Stop preload task. video url: " + videoDetailInfo.n);
            cVar.b.onCompleted();
            cVar.a.unsubscribe();
        }
    }

    @Override // o.ve3
    public rx.c f(VideoDetailInfo videoDetailInfo) {
        return G(videoDetailInfo);
    }

    public final /* synthetic */ void s(VideoDetailInfo videoDetailInfo, nr7 nr7Var) {
        if (a(videoDetailInfo).f()) {
            ProductionEnv.debugLog("preload", "Video was cached. url: " + videoDetailInfo.n);
            nr7Var.onCompleted();
            return;
        }
        b bVar = new b();
        bVar.a = videoDetailInfo;
        bVar.d = SystemClock.elapsedRealtime();
        nr7Var.onNext(bVar);
        nr7Var.onCompleted();
    }

    public final /* synthetic */ void w(VideoDetailInfo videoDetailInfo, b bVar) {
        VideoInfo videoInfo = bVar.b;
        if (videoInfo != null) {
            PreloadFormat F = F(videoInfo, this.c);
            if (F != null) {
                i.put(videoDetailInfo.n, F);
                bVar.c = F;
                bVar.e = SystemClock.elapsedRealtime() - bVar.d;
                ProductionEnv.debugLog("preload", "parse <-- elapsed: " + bVar.e + "ms\n    title: " + e08.E(videoDetailInfo.l) + "\n    url: " + videoDetailInfo.n + "\n    from: " + bVar.b.getExtractFrom() + "\n    preloaded format: " + F);
                return;
            }
            throw new IllegalStateException("Pick a null PreloadFormat");
        }
        throw new IllegalStateException("VideoInfo is null");
    }

    public final /* synthetic */ void y(VideoDetailInfo videoDetailInfo, b bVar) {
        if (!f36.m() || !TextUtils.isEmpty(videoDetailInfo.u)) {
            return;
        }
        PreloadFormat c2 = c(videoDetailInfo.n);
        rf0 rf0Var = (rf0) CollectionsKt___CollectionsKt.Z(this.b.getCachedSpans((String) a91.b(videoDetailInfo.n, c2.getCacheUrl(), c2.getAlias()).second), new vu2() { // from class: o.o82
            @Override // o.vu2
            public final Object invoke(Object obj) {
                Boolean x;
                x = com.snaptube.videoPlayer.preload.a.x((rf0) obj);
                return x;
            }
        });
    }

    public final /* synthetic */ void z(VideoDetailInfo videoDetailInfo, b bVar) {
        h.remove(videoDetailInfo.n);
        E(bVar);
    }
}
