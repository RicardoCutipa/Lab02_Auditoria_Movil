package o;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.premium.shorts.ShortsPlayViewModel;
import dagger.internal.InjectedFieldSignature;
/* loaded from: classes4.dex */
public abstract class w97 implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.shorts.ShortsPlayViewModel.youtubeAdapter")
    public static void a(ShortsPlayViewModel shortsPlayViewModel, IYouTubeDataAdapter iYouTubeDataAdapter) {
        shortsPlayViewModel.b = iYouTubeDataAdapter;
    }
}
