package com.snaptube.videoPlayer.preload;

import com.google.android.exoplayer2.upstream.cache.Cache;
import dagger.internal.InjectedFieldSignature;
import o.a00;
import o.bb3;
import o.er8;
import o.yp4;
import o.zf3;
/* loaded from: classes4.dex */
public abstract class b implements yp4 {
    @InjectedFieldSignature("com.snaptube.videoPlayer.preload.ExoPlayerPreloadController.mBandwidthMeter")
    public static void a(a aVar, a00 a00Var) {
        aVar.c = a00Var;
    }

    @InjectedFieldSignature("com.snaptube.videoPlayer.preload.ExoPlayerPreloadController.mDataSourceFactory")
    public static void b(a aVar, com.google.android.exoplayer2.upstream.cache.a aVar2) {
        aVar.a = aVar2;
    }

    @InjectedFieldSignature("com.snaptube.videoPlayer.preload.ExoPlayerPreloadController.mExoCache")
    public static void c(a aVar, Cache cache) {
        aVar.b = cache;
    }

    @InjectedFieldSignature("com.snaptube.videoPlayer.preload.ExoPlayerPreloadController.mExtractor")
    public static void d(a aVar, er8 er8Var) {
        aVar.e = er8Var;
    }

    @InjectedFieldSignature("com.snaptube.videoPlayer.preload.ExoPlayerPreloadController.mFormatSelector")
    public static void e(a aVar, bb3 bb3Var) {
        aVar.f = bb3Var;
    }

    @InjectedFieldSignature("com.snaptube.videoPlayer.preload.ExoPlayerPreloadController.mSensorsTracker")
    public static void f(a aVar, zf3 zf3Var) {
        aVar.d = zf3Var;
    }
}
