package o;

import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.proto.Video;
import com.wandoujia.em.common.proto.VideoEpisode;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes3.dex */
public abstract class dz6 {
    public static final SearchResult a(SearchResult searchResult, String str) {
        ArrayList arrayList;
        Integer num;
        VideoEpisode videoEpisode;
        String str2;
        List<VideoEpisode> videoEpisodesList;
        cr3.f(searchResult, "<this>");
        cr3.f(str, "durFilterType");
        List<SearchResult.Entity> entities = searchResult.getEntities();
        Integer num2 = null;
        if (entities != null) {
            arrayList = new ArrayList();
            for (Object obj : entities) {
                Video video = ((SearchResult.Entity) obj).getVideo();
                if (video != null && (videoEpisodesList = video.getVideoEpisodesList()) != null) {
                    cr3.e(videoEpisodesList, "videoEpisodesList");
                    videoEpisode = (VideoEpisode) CollectionsKt___CollectionsKt.b0(videoEpisodesList, 0);
                } else {
                    videoEpisode = null;
                }
                if (videoEpisode != null) {
                    str2 = videoEpisode.getDuration();
                } else {
                    str2 = null;
                }
                if (com.snaptube.premium.search.plugin.a.a(str, str2)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            num = Integer.valueOf(arrayList.size());
        } else {
            num = null;
        }
        List<SearchResult.Entity> entities2 = searchResult.getEntities();
        if (entities2 != null) {
            num2 = Integer.valueOf(entities2.size());
        }
        if (!cr3.a(num, num2)) {
            SearchResult g = searchResult.buildUpon().k(arrayList).g();
            cr3.e(g, "buildUpon().setEntities(newEntities).build()");
            return g;
        }
        return searchResult;
    }
}
