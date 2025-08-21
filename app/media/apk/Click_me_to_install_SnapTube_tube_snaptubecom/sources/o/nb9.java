package o;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.IHttpHelper;
import com.snaptube.search.SearchResult;
import com.snaptube.search.youtube.IYoutubeWebSearchParser;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class nb9 extends v50 {
    public static final a d = new a(null);
    public final IYoutubeWebSearchParser b;
    public final IHttpHelper c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb9(IYoutubeWebSearchParser iYoutubeWebSearchParser, IHttpHelper iHttpHelper) {
        super(iYoutubeWebSearchParser);
        cr3.f(iYoutubeWebSearchParser, "parser");
        cr3.f(iHttpHelper, "httpHelper");
        this.b = iYoutubeWebSearchParser;
        this.c = iHttpHelper;
    }

    @Override // o.v50
    public String c(HttpGetRequest httpGetRequest) {
        String str;
        String str2;
        Map<String, List<String>> map = null;
        if (httpGetRequest != null) {
            str = httpGetRequest.getUrl();
        } else {
            str = null;
        }
        if (d(str)) {
            IHttpHelper iHttpHelper = this.c;
            if (httpGetRequest != null) {
                str2 = httpGetRequest.getUrl();
            } else {
                str2 = null;
            }
            if (httpGetRequest != null) {
                map = httpGetRequest.getHeaders();
            }
            String httpGetString = iHttpHelper.httpGetString(str2, map);
            cr3.e(httpGetString, "httpHelper.httpGetString…t?.url, request?.headers)");
            return httpGetString;
        }
        String h = q63.h(httpGetRequest, Integer.MAX_VALUE, true);
        cr3.e(h, "getString(request, Int.MAX_VALUE, true)");
        return h;
    }

    public final boolean d(String str) {
        if (str == null) {
            return false;
        }
        Uri parse = Uri.parse(str);
        String path = parse.getPath();
        if (path != null && wq7.w(path, Constants.PATH_HISTORY, false, 2, null)) {
            return true;
        }
        if (path != null && wq7.w(path, "/playlist", false, 2, null)) {
            if (!cr3.a("LL", parse.getQueryParameter("list")) && !cr3.a("WL", parse.getQueryParameter("list"))) {
                return false;
            }
            return true;
        } else if (path == null) {
            return false;
        } else {
            return wq7.w(path, "/watch", false, 2, null);
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        return "YoutubeWebApiSearchEngine";
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public boolean isEnabled() {
        return !ib9.l();
    }

    @Override // o.v50, com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        SearchResult b = b(com.snaptube.search.c.a.b("search_users", str, str2, com.snaptube.search.a.h.a()), "search_users", null, !TextUtils.isEmpty(str2));
        cr3.e(b, "executeRequestWithLogRep…tils.isEmpty(nextOffset))");
        return b;
    }

    @Override // o.v50, com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        if (d(str)) {
            SearchResult listPlaylist = super.listPlaylist(str, str2);
            cr3.e(listPlaylist, "super.listPlaylist(id, nextOffset)");
            return listPlaylist;
        }
        SearchResult b = b(com.snaptube.search.c.a.b("search_playlists", str, str2, com.snaptube.search.a.h.a()), "search_playlists", null, !TextUtils.isEmpty(str2));
        cr3.e(b, "executeRequestWithLogRep…tils.isEmpty(nextOffset))");
        return b;
    }

    @Override // o.v50, com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        SearchResult b = b(com.snaptube.search.c.a.c(fx6.h(str), str2, fx6.a(str3), str5, str4), str, null, !TextUtils.isEmpty(str4));
        cr3.e(b, "executeRequestWithLogRep…tils.isEmpty(nextOffset))");
        return b;
    }
}
