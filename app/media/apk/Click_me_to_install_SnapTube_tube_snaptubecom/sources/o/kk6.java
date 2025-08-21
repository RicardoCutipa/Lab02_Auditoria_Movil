package o;

import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.proto.SearchChannelResult;
import com.wandoujia.em.common.proto.SearchPlayListResult;
import com.wandoujia.em.common.proto.SearchVideoResult;
import java.io.InputStream;
/* loaded from: classes4.dex */
public abstract class kk6 {
    public static z37 a = new vf7();

    public static SearchResult a(InputStream inputStream) {
        SearchResult.a aVar = new SearchResult.a();
        SearchChannelResult searchChannelResult = (SearchChannelResult) a.a(SearchChannelResult.class, inputStream);
        if (searchChannelResult != null && searchChannelResult.getItemList() != null) {
            for (int i = 0; i < searchChannelResult.getItemList().size(); i++) {
                aVar.f(SearchResult.entityBuilder().c(searchChannelResult.getItemList().get(i)).b());
            }
        }
        if (searchChannelResult != null) {
            aVar.m(searchChannelResult.getNextPageToken());
        }
        return aVar.g();
    }

    public static SearchResult b(InputStream inputStream) {
        SearchResult.a aVar = new SearchResult.a();
        SearchPlayListResult searchPlayListResult = (SearchPlayListResult) a.a(SearchPlayListResult.class, inputStream);
        if (searchPlayListResult != null && searchPlayListResult.getItemList() != null) {
            for (int i = 0; i < searchPlayListResult.getItemList().size(); i++) {
                aVar.f(SearchResult.entityBuilder().h(searchPlayListResult.getItemList().get(i)).b());
            }
        }
        if (searchPlayListResult != null) {
            aVar.m(searchPlayListResult.getNextPageToken());
        }
        return aVar.g();
    }

    public static SearchResult c(String str, InputStream inputStream) {
        if ("videos".equals(str)) {
            return d(inputStream);
        }
        if ("playlists".equals(str)) {
            return b(inputStream);
        }
        if ("channels".equals(str)) {
            return a(inputStream);
        }
        throw new IllegalArgumentException("Unknown search type: " + str);
    }

    public static SearchResult d(InputStream inputStream) {
        SearchResult.a aVar = new SearchResult.a();
        SearchVideoResult searchVideoResult = (SearchVideoResult) a.a(SearchVideoResult.class, inputStream);
        if (searchVideoResult != null && searchVideoResult.getItemList() != null) {
            for (int i = 0; i < searchVideoResult.getItemList().size(); i++) {
                aVar.f(SearchResult.entityBuilder().o(searchVideoResult.getItemList().get(i)).b());
            }
        }
        if (searchVideoResult != null) {
            aVar.m(searchVideoResult.getNextPageToken());
        }
        return aVar.g();
    }
}
