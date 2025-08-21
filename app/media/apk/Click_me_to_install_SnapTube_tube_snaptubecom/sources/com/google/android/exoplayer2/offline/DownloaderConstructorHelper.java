package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.c;
import com.google.android.exoplayer2.upstream.g;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import o.if0;
import o.nf0;
import o.sc1;
/* loaded from: classes2.dex */
public final class DownloaderConstructorHelper {
    private final Cache cache;
    @Nullable
    private final nf0 cacheKeyFactory;
    private final com.google.android.exoplayer2.upstream.cache.a offlineCacheDataSourceFactory;
    private final com.google.android.exoplayer2.upstream.cache.a onlineCacheDataSourceFactory;
    @Nullable
    private final PriorityTaskManager priorityTaskManager;

    public DownloaderConstructorHelper(Cache cache, a.InterfaceC0227a interfaceC0227a) {
        this(cache, interfaceC0227a, null, null, null);
    }

    public CacheDataSource createCacheDataSource() {
        return this.onlineCacheDataSourceFactory.createDataSource();
    }

    public CacheDataSource createOfflineCacheDataSource() {
        return this.offlineCacheDataSourceFactory.createDataSource();
    }

    public Cache getCache() {
        return this.cache;
    }

    public nf0 getCacheKeyFactory() {
        nf0 nf0Var = this.cacheKeyFactory;
        if (nf0Var == null) {
            return c.a;
        }
        return nf0Var;
    }

    public PriorityTaskManager getPriorityTaskManager() {
        PriorityTaskManager priorityTaskManager = this.priorityTaskManager;
        if (priorityTaskManager == null) {
            return new PriorityTaskManager();
        }
        return priorityTaskManager;
    }

    public DownloaderConstructorHelper(Cache cache, a.InterfaceC0227a interfaceC0227a, @Nullable a.InterfaceC0227a interfaceC0227a2, @Nullable sc1.a aVar, @Nullable PriorityTaskManager priorityTaskManager) {
        this(cache, interfaceC0227a, interfaceC0227a2, aVar, priorityTaskManager, null);
    }

    public DownloaderConstructorHelper(Cache cache, a.InterfaceC0227a interfaceC0227a, @Nullable a.InterfaceC0227a interfaceC0227a2, @Nullable sc1.a aVar, @Nullable PriorityTaskManager priorityTaskManager, @Nullable nf0 nf0Var) {
        i iVar = priorityTaskManager != null ? new i(interfaceC0227a, priorityTaskManager, -1000) : interfaceC0227a;
        a.InterfaceC0227a aVar2 = interfaceC0227a2 != null ? interfaceC0227a2 : new FileDataSource.a();
        this.onlineCacheDataSourceFactory = new com.google.android.exoplayer2.upstream.cache.a(cache, iVar, aVar2, aVar == null ? new if0(cache, 5242880L) : aVar, 1, null, nf0Var);
        this.offlineCacheDataSourceFactory = new com.google.android.exoplayer2.upstream.cache.a(cache, g.b, aVar2, null, 1, null, nf0Var);
        this.cache = cache;
        this.priorityTaskManager = priorityTaskManager;
        this.cacheKeyFactory = nf0Var;
    }
}
