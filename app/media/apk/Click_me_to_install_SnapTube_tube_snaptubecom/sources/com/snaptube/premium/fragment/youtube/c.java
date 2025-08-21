package com.snaptube.premium.fragment.youtube;

import com.snaptube.dataadapter.plugin.login.IYTWebViewSignInPlugin;
import dagger.internal.InjectedFieldSignature;
import o.ih3;
import o.yp4;
import o.zf3;
/* loaded from: classes4.dex */
public abstract class c implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.fragment.youtube.YouTubeLoginFragment.sensorsTracker")
    public static void a(YouTubeLoginFragment youTubeLoginFragment, zf3 zf3Var) {
        youTubeLoginFragment.z = zf3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.fragment.youtube.YouTubeLoginFragment.userManager")
    public static void b(YouTubeLoginFragment youTubeLoginFragment, ih3 ih3Var) {
        youTubeLoginFragment.x = ih3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.fragment.youtube.YouTubeLoginFragment.ytWebViewSignInPlugin")
    public static void c(YouTubeLoginFragment youTubeLoginFragment, IYTWebViewSignInPlugin iYTWebViewSignInPlugin) {
        youTubeLoginFragment.y = iYTWebViewSignInPlugin;
    }
}
