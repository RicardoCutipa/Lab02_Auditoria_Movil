package o;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import dagger.internal.InjectedFieldSignature;
/* loaded from: classes4.dex */
public abstract class vp8 implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.playback.detail.VideoPlaybackFragment.adRepositoryService")
    public static void a(VideoPlaybackFragment videoPlaybackFragment, tb tbVar) {
        videoPlaybackFragment.i = tbVar;
    }

    @InjectedFieldSignature("com.snaptube.premium.playback.detail.VideoPlaybackFragment.detailDataProvider")
    public static void b(VideoPlaybackFragment videoPlaybackFragment, dl1 dl1Var) {
        videoPlaybackFragment.k = dl1Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.playback.detail.VideoPlaybackFragment.mUserManager")
    public static void c(VideoPlaybackFragment videoPlaybackFragment, ih3 ih3Var) {
        videoPlaybackFragment.l = ih3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.playback.detail.VideoPlaybackFragment.mixedListDelegate")
    public static void d(VideoPlaybackFragment videoPlaybackFragment, wc3 wc3Var) {
        videoPlaybackFragment.j = wc3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.playback.detail.VideoPlaybackFragment.youTubeDataAdapter")
    public static void e(VideoPlaybackFragment videoPlaybackFragment, IYouTubeDataAdapter iYouTubeDataAdapter) {
        videoPlaybackFragment.m = iYouTubeDataAdapter;
    }
}
