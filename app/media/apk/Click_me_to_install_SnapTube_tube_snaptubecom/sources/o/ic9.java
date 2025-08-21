package o;

import android.app.Application;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ic9 extends bi {
    @Inject
    public IYouTubeDataAdapter b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic9(@NotNull Application application) {
        super(application);
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        ((com.snaptube.premium.app.d) fb1.c(application)).y0(this);
    }

    public final IYouTubeDataAdapter s() {
        IYouTubeDataAdapter iYouTubeDataAdapter = this.b;
        if (iYouTubeDataAdapter != null) {
            return iYouTubeDataAdapter;
        }
        cr3.w("youtubeAdapter");
        return null;
    }

    public final ListPageResponse t(String str) {
        Continuation continuation;
        if (str != null) {
            continuation = (Continuation) d03.b(str, Continuation.class);
        } else {
            continuation = null;
        }
        PagedList<ContentCollection> feedMusic = s().getFeedMusic(continuation);
        cr3.e(feedMusic, "youtubeAdapter.getFeedMusic(continuation)");
        return ra9.i(feedMusic, "youtube_music");
    }

    public final ListPageResponse y(String str) {
        Continuation continuation;
        if (str != null) {
            continuation = (Continuation) d03.b(str, Continuation.class);
        } else {
            continuation = null;
        }
        PagedList<ContentCollection> ytbMusicHome = s().getYtbMusicHome(continuation);
        cr3.e(ytbMusicHome, "youtubeAdapter.getYtbMusicHome(continuation)");
        return ra9.i(ytbMusicHome, "youtube_music_home");
    }
}
