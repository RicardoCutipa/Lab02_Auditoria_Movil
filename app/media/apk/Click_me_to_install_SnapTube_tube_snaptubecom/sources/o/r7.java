package o;

import com.google.android.exoplayer2.upstream.cache.Cache;
import dagger.internal.InjectedFieldSignature;
/* loaded from: classes3.dex */
public abstract class r7 implements yp4 {
    @InjectedFieldSignature("com.snaptube.ads.AdCacheLoader.mCacheDataSourceFactory")
    public static void a(q7 q7Var, com.google.android.exoplayer2.upstream.cache.a aVar) {
        q7Var.d = aVar;
    }

    @InjectedFieldSignature("com.snaptube.ads.AdCacheLoader.mExoCache")
    public static void b(q7 q7Var, Cache cache) {
        q7Var.c = cache;
    }
}
