package o;

import android.util.Pair;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.SearchResult;
import com.snaptube.search.youtube.IYoutubeWebSearchParser;
/* loaded from: classes4.dex */
public class rb9 implements IYoutubeWebSearchParser {
    @Override // com.snaptube.search.youtube.IYoutubeWebSearchParser
    public SearchResult a(HttpGetRequest httpGetRequest, String str, String str2, String str3) {
        if ("search_playlists".equals(str)) {
            return kw5.h(str3);
        }
        if ("search_users".equals(str)) {
            return ok0.e(str3);
        }
        throw new RuntimeException("unknown searchType: " + str);
    }

    @Override // com.snaptube.search.youtube.IYoutubeWebSearchParser
    public HttpGetRequest b(String str, String str2, String str3, String str4, String str5) {
        Pair a = y59.a(str3, str4);
        return rz6.a(fx6.h(str), str2, fx6.a((String) a.first), (String) a.second, str5);
    }

    @Override // com.snaptube.search.youtube.IYoutubeWebSearchParser
    public SearchResult c(HttpGetRequest httpGetRequest, String str, String str2) {
        return rz6.g(fx6.h(str), str2, null);
    }

    @Override // com.snaptube.search.youtube.IYoutubeWebSearchParser
    public HttpGetRequest d(String str, String str2, String str3) {
        if ("search_playlists".equals(str)) {
            return kw5.a(str2, str3);
        }
        if ("search_users".equals(str)) {
            return ok0.a(str2, str3);
        }
        throw new RuntimeException("unknown searchType: " + str);
    }

    public HttpGetRequest e(String str, String str2, String str3, String str4) {
        return rz6.a(fx6.h(str), str2, fx6.a(str3), null, str4);
    }

    public SearchResult f(HttpGetRequest httpGetRequest, String str, String str2, String str3) {
        return rz6.g(fx6.h(str), str2, str3);
    }
}
