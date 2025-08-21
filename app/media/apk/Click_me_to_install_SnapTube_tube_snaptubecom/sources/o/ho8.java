package o;

import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.LocalVideoEpisodeInfo;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class ho8 {

    /* loaded from: classes4.dex */
    public class a implements go8 {
        public final /* synthetic */ LocalVideoAlbumInfo a;

        public a(LocalVideoAlbumInfo localVideoAlbumInfo) {
            this.a = localVideoAlbumInfo;
        }

        @Override // o.go8
        public String getFilePath() {
            List<LocalVideoEpisodeInfo> list;
            LocalVideoAlbumInfo localVideoAlbumInfo = this.a;
            LocalVideoEpisodeInfo localVideoEpisodeInfo = null;
            if (localVideoAlbumInfo != null) {
                list = localVideoAlbumInfo.getVideoList();
            } else {
                list = null;
            }
            if (!ru0.c(list)) {
                localVideoEpisodeInfo = list.get(0);
            }
            if (localVideoEpisodeInfo != null) {
                return this.a.getFilePath();
            }
            return "";
        }
    }

    public static go8 a(LocalVideoAlbumInfo localVideoAlbumInfo) {
        return new a(localVideoAlbumInfo);
    }
}
