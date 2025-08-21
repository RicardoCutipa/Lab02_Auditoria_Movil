package o;

import com.wandoujia.em.common.proto.Album2;
import com.wandoujia.em.common.proto.AlbumList2;
import com.wandoujia.em.common.proto.Channel;
import com.wandoujia.em.common.proto.HeroMix;
import com.wandoujia.em.common.proto.HorizontalList;
import com.wandoujia.em.common.proto.Mix;
import com.wandoujia.em.common.proto.PlayList;
import com.wandoujia.em.common.proto.ReelShelf;
import com.wandoujia.em.common.proto.RichHeader;
import com.wandoujia.em.common.proto.SearchRecommend;
import com.wandoujia.em.common.proto.Shelf;
import com.wandoujia.em.common.proto.SingleHeroMix;
import com.wandoujia.em.common.proto.Video;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class pc1 {
    public static final boolean a(Album2 album2) {
        String title;
        cr3.f(album2, "<this>");
        String playlistId = album2.getPlaylistId();
        if (playlistId != null && (!wq7.A(playlistId)) && (title = album2.getTitle()) != null && (!wq7.A(title))) {
            return true;
        }
        return false;
    }

    public static final boolean b(AlbumList2 albumList2) {
        List<Album2> itemsList;
        cr3.f(albumList2, "<this>");
        String title = albumList2.getTitle();
        if (title != null && (!wq7.A(title)) && (itemsList = albumList2.getItemsList()) != null && (!itemsList.isEmpty())) {
            return true;
        }
        return false;
    }

    public static final boolean c(Channel channel) {
        String url;
        cr3.f(channel, "<this>");
        String title = channel.getTitle();
        if (title != null && (!wq7.A(title)) && (url = channel.getUrl()) != null && (!wq7.A(url))) {
            return true;
        }
        return false;
    }

    public static final boolean d(HeroMix heroMix) {
        String playlistId;
        cr3.f(heroMix, "<this>");
        String url = heroMix.getUrl();
        if (url != null && (!wq7.A(url)) && (playlistId = heroMix.getPlaylistId()) != null && (!wq7.A(playlistId))) {
            return true;
        }
        return false;
    }

    public static final boolean e(HorizontalList horizontalList) {
        cr3.f(horizontalList, "<this>");
        List<SearchRecommend> cardsList = horizontalList.getCardsList();
        if (cardsList == null || !(!cardsList.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean f(Mix mix) {
        String playlistId;
        cr3.f(mix, "<this>");
        String url = mix.getUrl();
        if (url != null && (!wq7.A(url)) && (playlistId = mix.getPlaylistId()) != null && (!wq7.A(playlistId))) {
            return true;
        }
        return false;
    }

    public static final boolean g(PlayList playList) {
        cr3.f(playList, "<this>");
        String title = playList.getTitle();
        if (title == null || !(!wq7.A(title))) {
            return false;
        }
        return true;
    }

    public static final boolean h(ReelShelf reelShelf) {
        List<Video> itemsList;
        cr3.f(reelShelf, "<this>");
        String title = reelShelf.getTitle();
        if (title != null && (!wq7.A(title)) && (itemsList = reelShelf.getItemsList()) != null && (!itemsList.isEmpty())) {
            return true;
        }
        return false;
    }

    public static final boolean i(RichHeader richHeader) {
        String url;
        cr3.f(richHeader, "<this>");
        String title = richHeader.getTitle();
        if (title != null && (!wq7.A(title)) && (url = richHeader.getUrl()) != null && (!wq7.A(url))) {
            return true;
        }
        return false;
    }

    public static final boolean j(SearchRecommend searchRecommend) {
        cr3.f(searchRecommend, "<this>");
        String query = searchRecommend.getQuery();
        if (query == null || !(!wq7.A(query))) {
            return false;
        }
        return true;
    }

    public static final boolean k(Shelf shelf) {
        List<Video> itemsList;
        cr3.f(shelf, "<this>");
        String title = shelf.getTitle();
        if (title != null && (!wq7.A(title)) && (itemsList = shelf.getItemsList()) != null && (!itemsList.isEmpty())) {
            return true;
        }
        return false;
    }

    public static final boolean l(SingleHeroMix singleHeroMix) {
        String playlistId;
        cr3.f(singleHeroMix, "<this>");
        String url = singleHeroMix.getUrl();
        if (url != null && (!wq7.A(url)) && (playlistId = singleHeroMix.getPlaylistId()) != null && (!wq7.A(playlistId))) {
            return true;
        }
        return false;
    }

    public static final boolean m(Video video) {
        String downloadUrl;
        cr3.f(video, "<this>");
        String title = video.getTitle();
        if (title != null && (!wq7.A(title)) && (downloadUrl = video.getDownloadUrl()) != null && (!wq7.A(downloadUrl))) {
            return true;
        }
        return false;
    }
}
