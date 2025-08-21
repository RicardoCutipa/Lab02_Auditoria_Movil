package o;

import com.google.android.exoplayer2.upstream.cache.Cache;
import dagger.Lazy;
import dagger.internal.InjectedFieldSignature;
import javax.inject.Named;
/* loaded from: classes3.dex */
public abstract class vu5 implements yp4 {
    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerProvider.bandwidthMeter")
    public static void a(uu5 uu5Var, Lazy<a00> lazy) {
        uu5Var.f = lazy;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerProvider.cacheDataSourceFactory")
    public static void b(uu5 uu5Var, Lazy<com.google.android.exoplayer2.upstream.cache.a> lazy) {
        uu5Var.g = lazy;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerProvider.exoCache")
    public static void c(uu5 uu5Var, Lazy<Cache> lazy) {
        uu5Var.h = lazy;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerProvider.videoFormatSelector")
    public static void d(uu5 uu5Var, Lazy<bb3> lazy) {
        uu5Var.j = lazy;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerProvider.videoUrlExtractor")
    public static void e(uu5 uu5Var, Lazy<er8> lazy) {
        uu5Var.i = lazy;
    }

    @InjectedFieldSignature("com.snaptube.exoplayer.impl.PlayerProvider.youTubePlayer")
    @Named("YouTubePlayer")
    public static void f(uu5 uu5Var, Lazy<pe3> lazy) {
        uu5Var.e = lazy;
    }
}
