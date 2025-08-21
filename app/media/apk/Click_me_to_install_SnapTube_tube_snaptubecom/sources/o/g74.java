package o;

import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.LocalVideoEpisodeInfo;
/* loaded from: classes4.dex */
public abstract class g74 {

    /* loaded from: classes4.dex */
    public class a implements f74 {
        public final /* synthetic */ LocalVideoAlbumInfo a;

        public a(LocalVideoAlbumInfo localVideoAlbumInfo) {
            this.a = localVideoAlbumInfo;
        }

        @Override // o.f74
        public LocalVideoEpisodeInfo j() {
            if (this.a.getVideoList() != null && !this.a.getVideoList().isEmpty()) {
                return this.a.getVideoList().get(0);
            }
            return null;
        }

        @Override // o.f74
        public LocalVideoAlbumInfo s() {
            return this.a;
        }
    }

    public static f74 a(LocalVideoAlbumInfo localVideoAlbumInfo) {
        return new a(localVideoAlbumInfo);
    }
}
