package o;

import android.text.TextUtils;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.IHttpHelper;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
import com.snaptube.search.server.Pagination;
/* loaded from: classes4.dex */
public class i47 implements IVideoSearchEngine {
    public final int a = 10;
    public IHttpHelper b;

    public i47(IHttpHelper iHttpHelper) {
        this.b = iHttpHelper;
    }

    public final SearchResult a(String str, String str2, String str3) {
        try {
            return kk6.d(this.b.httpGetByteStream(aj6.a(str, str2, str3), null));
        } catch (Throwable th) {
            SearchException a = u18.a(th, SearchError.SERVER_ERROR);
            a.setLoadMore(!TextUtils.isEmpty(str3));
            throw a;
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        return "ServerEngine";
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public /* synthetic */ boolean isEnabled() {
        return sh3.a(this);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        return a("channels", str, str2);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        return a("playlists", str, str2);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        Pagination pagination;
        if (!TextUtils.isEmpty(str4)) {
            pagination = (Pagination) g03.a(str4, Pagination.class);
        } else {
            pagination = new Pagination();
            pagination.count = 10;
        }
        if (TextUtils.equals(str, "all")) {
            str = "videos";
        }
        try {
            SearchResult c = kk6.c(str, this.b.httpGetByteStream(aj6.b(str2, pagination.start, pagination.count, str3, str5, str, pagination.nextOffset, str6), null));
            if (c.getEntities() != null && !TextUtils.isEmpty(c.getNextOffset())) {
                pagination.nextOffset = c.getNextOffset();
                pagination.start += c.getEntities().size();
                return c.buildUpon().m(g03.e(pagination)).g();
            }
            return c;
        } catch (Throwable th) {
            SearchException a = u18.a(th, SearchError.SERVER_ERROR);
            a.setLoadMore(!TextUtils.isEmpty(str4));
            throw a;
        }
    }
}
