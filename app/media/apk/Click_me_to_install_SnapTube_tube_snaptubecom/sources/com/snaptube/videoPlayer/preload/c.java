package com.snaptube.videoPlayer.preload;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.util.ProductionEnv;
import java.util.NavigableSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.e08;
import o.m93;
import o.nf1;
import o.rf0;
/* loaded from: classes4.dex */
public final class c implements m93 {
    public static final a h = new a(null);
    public final Uri a;
    public final long b;
    public final Cache c;
    public final com.google.android.exoplayer2.upstream.a d;
    public final String e;
    public final AtomicBoolean f;
    public final String g;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final long a(VideoDetailInfo videoDetailInfo, VideoInfo videoInfo) {
            String str;
            cr3.f(videoDetailInfo, "video");
            cr3.f(videoInfo, "info");
            if (videoInfo.getDurationInSecond() <= 0 && (str = videoDetailInfo.p) != null && str.length() != 0) {
                return e08.A(videoDetailInfo.p);
            }
            return videoInfo.getDurationInSecond();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public c(Uri uri, long j, Cache cache, com.google.android.exoplayer2.upstream.a aVar, String str) {
        cr3.f(uri, "mUri");
        cr3.f(cache, "mExoCache");
        cr3.f(aVar, "mDataSource");
        this.a = uri;
        this.b = j;
        this.c = cache;
        this.d = aVar;
        this.e = str;
        this.f = new AtomicBoolean(false);
        this.g = "FuzzyCacheLoaderImpl";
    }

    @Override // o.m93
    public void cancel() {
        this.f.set(true);
        ProductionEnv.debugLog("FuzzyCacheLoaderImpl", "Cache loader is canceled");
    }

    @Override // o.m93
    public String getName() {
        return this.g;
    }

    @Override // o.m93
    public boolean isCanceled() {
        return this.f.get();
    }

    @Override // o.m93
    public long load() {
        NavigableSet cachedSpans = this.c.getCachedSpans(this.e);
        cr3.e(cachedSpans, "spans");
        rf0 rf0Var = (rf0) CollectionsKt___CollectionsKt.Y(cachedSpans);
        if (rf0Var != null && rf0Var.c >= this.b) {
            Uri uri = this.a;
            ProductionEnv.debugLog("FuzzyCacheLoaderImpl", "Video was cached. uri: " + uri);
            return rf0Var.c;
        }
        try {
            com.google.android.exoplayer2.upstream.cache.c.c(new DataSpec(this.a, 0L, this.b, this.e), this.c, this.d, null, this.f);
            this.f.set(true);
            return this.b;
        } finally {
        }
    }
}
