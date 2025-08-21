package com.snaptube.premium.app;

import com.mbridge.msdk.MBridgeConstans;
import dagger.Lazy;
import dagger.internal.InjectedFieldSignature;
import javax.inject.Named;
import o.ee5;
import o.ih3;
import o.lc3;
import o.pe3;
import o.yp4;
/* loaded from: classes4.dex */
public abstract class c implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.app.PhoenixApplication.mediaDB")
    public static void a(PhoenixApplication phoenixApplication, Lazy<lc3> lazy) {
        phoenixApplication.p = lazy;
    }

    @InjectedFieldSignature("com.snaptube.premium.app.PhoenixApplication.okHttpClient")
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    public static void b(PhoenixApplication phoenixApplication, Lazy<ee5> lazy) {
        phoenixApplication.f420o = lazy;
    }

    @InjectedFieldSignature("com.snaptube.premium.app.PhoenixApplication.userManager")
    public static void c(PhoenixApplication phoenixApplication, Lazy<ih3> lazy) {
        phoenixApplication.n = lazy;
    }

    @InjectedFieldSignature("com.snaptube.premium.app.PhoenixApplication.youTubePlayer")
    @Named("YouTubePlayer")
    public static void d(PhoenixApplication phoenixApplication, Lazy<pe3> lazy) {
        phoenixApplication.q = lazy;
    }
}
