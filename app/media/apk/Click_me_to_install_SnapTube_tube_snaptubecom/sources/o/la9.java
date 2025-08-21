package o;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.premium.playback.detail.YoutubePlaybackTracker;
import dagger.internal.InjectedFieldSignature;
/* loaded from: classes4.dex */
public abstract class la9 implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.playback.detail.YoutubePlaybackTracker.youtubeDataAdapter")
    public static void a(YoutubePlaybackTracker youtubePlaybackTracker, IYouTubeDataAdapter iYouTubeDataAdapter) {
        youtubePlaybackTracker.c = iYouTubeDataAdapter;
    }
}
