package com.snaptube.premium.activity;

import dagger.Lazy;
import dagger.internal.InjectedFieldSignature;
import o.ih3;
import o.tb;
import o.th3;
import o.vf3;
import o.wc3;
import o.yp4;
/* loaded from: classes3.dex */
public abstract class f implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.activity.ExploreActivity.adRepositoryService")
    public static void a(ExploreActivity exploreActivity, Lazy<tb> lazy) {
        exploreActivity.k = lazy;
    }

    @InjectedFieldSignature("com.snaptube.premium.activity.ExploreActivity.engine")
    public static void b(ExploreActivity exploreActivity, Lazy<th3> lazy) {
        exploreActivity.f413o = lazy;
    }

    @InjectedFieldSignature("com.snaptube.premium.activity.ExploreActivity.mixedListDelegate")
    public static void c(ExploreActivity exploreActivity, wc3 wc3Var) {
        exploreActivity.m = wc3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.activity.ExploreActivity.screenViewReportInterceptor")
    public static void d(ExploreActivity exploreActivity, vf3 vf3Var) {
        exploreActivity.n = vf3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.activity.ExploreActivity.userManagerLazy")
    public static void e(ExploreActivity exploreActivity, Lazy<ih3> lazy) {
        exploreActivity.l = lazy;
    }
}
