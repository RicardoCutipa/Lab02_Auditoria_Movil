package o;

import android.text.TextUtils;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.SearchResult;
import com.snaptube.search.youtube.IYoutubeWebSearchParser;
/* loaded from: classes4.dex */
public final class qy8 extends v50 {
    public final IYoutubeWebSearchParser b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy8(IYoutubeWebSearchParser iYoutubeWebSearchParser) {
        super(iYoutubeWebSearchParser);
        cr3.f(iYoutubeWebSearchParser, "parser");
        this.b = iYoutubeWebSearchParser;
    }

    @Override // o.v50
    public String c(HttpGetRequest httpGetRequest) {
        String h = q63.h(httpGetRequest, Integer.MAX_VALUE, true);
        cr3.e(h, "getString(request, Int.MAX_VALUE, true)");
        return h;
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        return "WebRemixEngine";
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public boolean isEnabled() {
        return !ib9.l();
    }

    @Override // o.v50, com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        throw new SearchException(SearchError.UNSUPPORTED_ERROR, "engine not support listChannel method");
    }

    @Override // o.v50, com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        if (gb9.h(str)) {
            SearchResult b = b(com.snaptube.search.c.a.b("search_playlists", str, str2, com.snaptube.search.a.h.c()), "search_playlists", null, !TextUtils.isEmpty(str2));
            cr3.e(b, "executeRequestWithLogRep…tils.isEmpty(nextOffset))");
            return b;
        }
        throw new SearchException(SearchError.UNSUPPORTED_ERROR, "engine not support non music url");
    }

    @Override // o.v50, com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        throw new SearchException(SearchError.UNSUPPORTED_ERROR, "engine not support query method");
    }
}
