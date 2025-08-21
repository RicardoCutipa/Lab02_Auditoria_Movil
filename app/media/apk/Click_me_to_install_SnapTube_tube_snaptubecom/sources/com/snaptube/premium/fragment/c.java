package com.snaptube.premium.fragment;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import dagger.internal.InjectedFieldSignature;
import o.ih3;
import o.wc3;
import o.yp4;
/* loaded from: classes4.dex */
public abstract class c implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.fragment.VideoWebViewFragment.mUserManager")
    public static void a(VideoWebViewFragment videoWebViewFragment, ih3 ih3Var) {
        videoWebViewFragment.D0 = ih3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.fragment.VideoWebViewFragment.mixedListDelegate")
    public static void b(VideoWebViewFragment videoWebViewFragment, wc3 wc3Var) {
        videoWebViewFragment.E0 = wc3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.fragment.VideoWebViewFragment.youTubeDataAdapter")
    public static void c(VideoWebViewFragment videoWebViewFragment, IYouTubeDataAdapter iYouTubeDataAdapter) {
        videoWebViewFragment.F0 = iYouTubeDataAdapter;
    }
}
