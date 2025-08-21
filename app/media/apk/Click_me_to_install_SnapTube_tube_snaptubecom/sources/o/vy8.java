package o;

import android.webkit.URLUtil;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.IHttpHelper;
import com.snaptube.search.SearchResult;
import com.snaptube.search.youtube.IYoutubeWebSearchParser;
/* loaded from: classes4.dex */
public class vy8 extends v50 {
    public final IHttpHelper b;

    public vy8(IYoutubeWebSearchParser iYoutubeWebSearchParser, IHttpHelper iHttpHelper) {
        super(iYoutubeWebSearchParser);
        this.b = iHttpHelper;
    }

    @Override // o.v50
    public String c(HttpGetRequest httpGetRequest) {
        return this.b.httpGetString(httpGetRequest.getUrl(), httpGetRequest.getHeaders());
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        return "WebApiEngine";
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public boolean isEnabled() {
        return !ib9.l();
    }

    @Override // o.v50, com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        if (URLUtil.isNetworkUrl(str)) {
            if (str.startsWith("https://m.youtube.com/playlist?")) {
                str = str.replaceAll("^https://m.youtube.com", "https://www.youtube.com");
            } else if (str.startsWith("https://music.youtube.com/playlist?")) {
                throw new SearchException(SearchError.UNSUPPORTED_ERROR, "music playlist not supported in this engine");
            }
        }
        return super.listPlaylist(str, str2);
    }
}
