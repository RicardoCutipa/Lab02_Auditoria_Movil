package com.dywx.hybrid.handler;

import dagger.internal.InjectedFieldSignature;
import o.o7;
import o.yp4;
import o.zc3;
/* loaded from: classes2.dex */
public abstract class a implements yp4 {
    @InjectedFieldSignature("com.dywx.hybrid.handler.AdHandler.adCache")
    public static void a(AdHandler adHandler, o7 o7Var) {
        adHandler.k = o7Var;
    }

    @InjectedFieldSignature("com.dywx.hybrid.handler.AdHandler.adPreloadAgent")
    public static void b(AdHandler adHandler, com.snaptube.premium.ads.a aVar) {
        adHandler.i = aVar;
    }

    @InjectedFieldSignature("com.dywx.hybrid.handler.AdHandler.nativeAdManager")
    public static void c(AdHandler adHandler, zc3 zc3Var) {
        adHandler.j = zc3Var;
    }
}
