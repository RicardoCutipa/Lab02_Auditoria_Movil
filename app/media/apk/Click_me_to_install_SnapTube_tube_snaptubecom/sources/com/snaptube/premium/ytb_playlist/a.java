package com.snaptube.premium.ytb_playlist;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import dagger.internal.InjectedFieldSignature;
import o.yp4;
/* loaded from: classes4.dex */
public abstract class a implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.ytb_playlist.WatchHistoryAction.youTubeDataAdapter")
    public static void a(WatchHistoryAction watchHistoryAction, IYouTubeDataAdapter iYouTubeDataAdapter) {
        watchHistoryAction.e = iYouTubeDataAdapter;
    }
}
