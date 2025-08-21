package o;

import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import dagger.internal.InjectedFieldSignature;
/* loaded from: classes3.dex */
public abstract class wv5 implements yp4 {
    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerWithExtractor.localFileProvider")
    public static void a(uv5 uv5Var, u54 u54Var) {
        uv5Var.u = u54Var;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerWithExtractor.mExoCache")
    public static void b(uv5 uv5Var, Cache cache) {
        uv5Var.t = cache;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerWithExtractor.preloadState")
    public static void c(uv5 uv5Var, we3 we3Var) {
        uv5Var.s = we3Var;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerWithExtractor.youTubeDataAdapter")
    public static void d(uv5 uv5Var, IYouTubeDataAdapter iYouTubeDataAdapter) {
        uv5Var.v = iYouTubeDataAdapter;
    }
}
