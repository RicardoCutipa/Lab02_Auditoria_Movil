package com.snaptube.premium.app;

import com.snaptube.premium.activity.a;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.home.viewmodel.SearchHomeViewModel;
import com.snaptube.premium.playback.detail.YoutubePlaybackTracker;
import com.snaptube.premium.playback.window.PlayerWindowController;
import com.snaptube.premium.shorts.ShortsPlayViewModel;
import o.bh8;
import o.ic9;
import o.jf2;
import o.l66;
import o.rh8;
import o.sg8;
/* loaded from: classes4.dex */
public interface d extends sg8 {

    /* loaded from: classes4.dex */
    public interface a {
        a a(rh8 rh8Var);

        a b(bh8 bh8Var);

        d build();
    }

    /* loaded from: classes4.dex */
    public interface b {
        d b();
    }

    void C0(com.snaptube.premium.playback.window.c cVar);

    void L(YoutubePlaybackTracker youtubePlaybackTracker);

    void Z(ShortsPlayViewModel shortsPlayViewModel);

    void e0(VideoWebViewFragment videoWebViewFragment);

    a.InterfaceC0400a k0();

    l66 m();

    void w(PlayerWindowController playerWindowController);

    jf2.a w0();

    void x(SearchHomeViewModel searchHomeViewModel);

    void y0(ic9 ic9Var);
}
