package com.snaptube.videoPlayer.preload;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.util.ProductionEnv;
import o.ac2;
import o.bf1;
import o.cr3;
import o.e08;
import o.er8;
import o.f36;
import o.i14;
import o.m93;
import o.nf1;
import o.nr7;
import o.og8;
import o.qr7;
import o.rp2;
import o.tu2;
import o.x52;
import rx.c;
/* loaded from: classes4.dex */
public final class CacheOperator implements c.b {
    public static final c i = new c(null);
    public final VideoDetailInfo a;
    public final long b;
    public final Cache c;
    public final er8 d;
    public final a.InterfaceC0227a e;
    public final ac2 f;
    public m93 g;
    public final i14 h;

    /* loaded from: classes4.dex */
    public final class a extends nr7 {
        public final nr7 a;
        public final /* synthetic */ CacheOperator b;

        public a(CacheOperator cacheOperator, nr7 nr7Var) {
            cr3.f(nr7Var, "mDownstream");
            this.b = cacheOperator;
            this.a = nr7Var;
        }

        public final m93 c(Format format, long j, String str) {
            long j2;
            long j3;
            m93 x52Var;
            Uri build = og8.n(Uri.parse(format.getCacheUrl()), "extract_pos").buildUpon().appendQueryParameter("extract_pos", "preload").build();
            if (f36.s() && format.getFirstSecondOffset() > 0) {
                j3 = format.getFirstSecondOffset();
                cr3.e(build, "uri");
                x52Var = new com.snaptube.videoPlayer.preload.c(build, format.getFirstSecondOffset(), this.b.c, this.b.k(), str);
            } else if (f36.i()) {
                if (format.getSize() > 0 && j > 0) {
                    j2 = (((format.getSize() / j) * this.b.b) / 1000) * 3;
                } else {
                    j2 = -1;
                }
                long j4 = j2;
                long j5 = this.b.b;
                cr3.e(build, "uri");
                j3 = j4;
                x52Var = new x52(j5, j4, build, this.b.k(), new bf1(true, 65536), this.b.f, str);
            } else {
                cr3.e(build, "uri");
                return new com.snaptube.videoPlayer.preload.c(build, rp2.d(format, j, this.b.b), this.b.c, this.b.k(), str);
            }
            String simpleName = x52Var.getClass().getSimpleName();
            String playUrl = format.getPlayUrl();
            long size = format.getSize();
            String alias = format.getAlias();
            long j6 = this.b.b;
            ProductionEnv.debugLog("CacheOperator", "Choose loader: " + simpleName + ",\n    play url: " + playUrl + ", \n    video size: " + size + ", \n    alias: " + alias + ", \n    duration: " + j + ", \n    maxRange: " + j3 + ", \n    BufferDurationMs: " + j6 + "\n    customCacheKey: " + str);
            return x52Var;
        }

        public final long d(Format format, VideoInfo videoInfo, String str) {
            String str2;
            if (this.a.isUnsubscribed()) {
                return 0L;
            }
            m93 c = c(format, com.snaptube.videoPlayer.preload.c.h.a(this.b.a, videoInfo), str);
            this.b.g = c;
            long load = c.load();
            m93 m93Var = this.b.g;
            if (m93Var != null) {
                str2 = m93Var.getName();
            } else {
                str2 = null;
            }
            String mime = format.getMime();
            String m = e08.m(load);
            String alias = format.getAlias();
            String source = videoInfo.getSource();
            ProductionEnv.debugLog("preload", "format loaded from network. \n    loader: " + str2 + ", \n    mime: " + mime + ", \n    cachedBytes: " + m + ", \n    alias: " + alias + ", \n    url: " + source);
            return load;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x017a, code lost:
            if (r4 == null) goto L54;
         */
        @Override // o.qd5
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onNext(com.snaptube.videoPlayer.preload.a.b r23) {
            /*
                Method dump skipped, instructions count: 611
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.videoPlayer.preload.CacheOperator.a.onNext(com.snaptube.videoPlayer.preload.a$b):void");
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.onError(th);
        }
    }

    /* loaded from: classes4.dex */
    public final class b implements qr7 {
        public boolean a;

        public b() {
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            boolean z;
            m93 m93Var = CacheOperator.this.g;
            if (m93Var != null) {
                z = m93Var.isCanceled();
            } else {
                z = true;
            }
            if (z && this.a) {
                return true;
            }
            return false;
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (!this.a) {
                m93 m93Var = CacheOperator.this.g;
                if (m93Var != null) {
                    m93Var.cancel();
                }
                CacheOperator.this.g = null;
                this.a = true;
                ProductionEnv.debugLog("CacheOperator", "CacheOperator had unsubscribe");
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(nf1 nf1Var) {
            this();
        }
    }

    public CacheOperator(VideoDetailInfo videoDetailInfo, long j, Cache cache, er8 er8Var, a.InterfaceC0227a interfaceC0227a, ac2 ac2Var) {
        cr3.f(videoDetailInfo, "mVideo");
        cr3.f(cache, "mExoCache");
        cr3.f(er8Var, "mExtractor");
        cr3.f(interfaceC0227a, "mDataSourceFactory");
        cr3.f(ac2Var, "mExtractorsFactory");
        this.a = videoDetailInfo;
        this.b = j;
        this.c = cache;
        this.d = er8Var;
        this.e = interfaceC0227a;
        this.f = ac2Var;
        this.h = kotlin.b.b(new tu2() { // from class: com.snaptube.videoPlayer.preload.CacheOperator$mDataSource$2
            {
                super(0);
            }

            @Override // o.tu2
            public final com.google.android.exoplayer2.upstream.a invoke() {
                a.InterfaceC0227a interfaceC0227a2;
                interfaceC0227a2 = CacheOperator.this.e;
                return interfaceC0227a2.createDataSource();
            }
        });
    }

    @Override // o.pu2
    /* renamed from: j */
    public nr7 call(nr7 nr7Var) {
        cr3.f(nr7Var, "child");
        a aVar = new a(this, nr7Var);
        aVar.add(new b());
        nr7Var.add(aVar);
        return aVar;
    }

    public final com.google.android.exoplayer2.upstream.a k() {
        Object value = this.h.getValue();
        cr3.e(value, "<get-mDataSource>(...)");
        return (com.google.android.exoplayer2.upstream.a) value;
    }
}
