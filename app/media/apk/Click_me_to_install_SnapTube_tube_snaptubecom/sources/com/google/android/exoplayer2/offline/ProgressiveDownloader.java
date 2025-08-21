package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.Downloader;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.c;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import o.nf0;
/* loaded from: classes2.dex */
public final class ProgressiveDownloader implements Downloader {
    private static final int BUFFER_SIZE_BYTES = 131072;
    private final Cache cache;
    private final nf0 cacheKeyFactory;
    private final CacheDataSource dataSource;
    private final DataSpec dataSpec;
    private final AtomicBoolean isCanceled = new AtomicBoolean();
    private final PriorityTaskManager priorityTaskManager;

    /* loaded from: classes2.dex */
    public static final class a implements c.a {
        public final Downloader.ProgressListener a;

        public a(Downloader.ProgressListener progressListener) {
            this.a = progressListener;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.c.a
        public void a(long j, long j2, long j3) {
            float f;
            if (j != -1 && j != 0) {
                f = (((float) j2) * 100.0f) / ((float) j);
            } else {
                f = -1.0f;
            }
            this.a.onProgress(j, j2, f);
        }
    }

    public ProgressiveDownloader(Uri uri, @Nullable String str, DownloaderConstructorHelper downloaderConstructorHelper) {
        this.dataSpec = new DataSpec(uri, 0L, -1L, str, 4);
        this.cache = downloaderConstructorHelper.getCache();
        this.dataSource = downloaderConstructorHelper.createCacheDataSource();
        this.cacheKeyFactory = downloaderConstructorHelper.getCacheKeyFactory();
        this.priorityTaskManager = downloaderConstructorHelper.getPriorityTaskManager();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void cancel() {
        this.isCanceled.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void download(@Nullable Downloader.ProgressListener progressListener) throws InterruptedException, IOException {
        a aVar;
        this.priorityTaskManager.a(-1000);
        try {
            DataSpec dataSpec = this.dataSpec;
            Cache cache = this.cache;
            nf0 nf0Var = this.cacheKeyFactory;
            CacheDataSource cacheDataSource = this.dataSource;
            byte[] bArr = new byte[131072];
            PriorityTaskManager priorityTaskManager = this.priorityTaskManager;
            if (progressListener == null) {
                aVar = null;
            } else {
                aVar = new a(progressListener);
            }
            c.d(dataSpec, cache, nf0Var, cacheDataSource, bArr, priorityTaskManager, -1000, aVar, this.isCanceled, true);
        } finally {
            this.priorityTaskManager.d(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void remove() {
        c.k(this.dataSpec, this.cache, this.cacheKeyFactory);
    }
}
