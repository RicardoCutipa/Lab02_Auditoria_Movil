package o;

import android.text.TextUtils;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
import com.snaptube.search.youtube.IYoutubeWebSearchParser;
/* loaded from: classes4.dex */
public abstract class v50 implements IVideoSearchEngine {
    public final IYoutubeWebSearchParser a;

    public v50(IYoutubeWebSearchParser iYoutubeWebSearchParser) {
        this.a = iYoutubeWebSearchParser;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[Catch: all -> 0x0042, LOOP:0: B:3:0x0020->B:17:0x0051, LOOP_END, TryCatch #0 {all -> 0x0042, blocks: (B:2:0x0000, B:5:0x0023, B:7:0x0032, B:10:0x003b, B:14:0x004a, B:17:0x0051, B:13:0x0044, B:18:0x0055, B:19:0x006d), top: B:22:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.search.SearchResult a(com.snaptube.search.HttpGetRequest r4, java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r3.getName()     // Catch: java.lang.Throwable -> L42
            r0.append(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = " Request "
            r0.append(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r4.getUrl()     // Catch: java.lang.Throwable -> L42
            r0.append(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L42
            o.k68.c(r0)     // Catch: java.lang.Throwable -> L42
            r0 = 0
        L20:
            r1 = 5
            if (r0 >= r1) goto L55
            java.lang.String r1 = r3.c(r4)     // Catch: java.lang.Throwable -> L42
            o.k68.a(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "search_playlists"
            boolean r2 = android.text.TextUtils.equals(r5, r2)     // Catch: java.lang.Throwable -> L42
            if (r2 != 0) goto L44
            java.lang.String r2 = "search_users"
            boolean r2 = android.text.TextUtils.equals(r5, r2)     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L3b
            goto L44
        L3b:
            com.snaptube.search.youtube.IYoutubeWebSearchParser r2 = r3.a     // Catch: java.lang.Throwable -> L42
            com.snaptube.search.SearchResult r4 = r2.c(r4, r5, r1)     // Catch: java.lang.Throwable -> L42
            goto L4a
        L42:
            r4 = move-exception
            goto L6e
        L44:
            com.snaptube.search.youtube.IYoutubeWebSearchParser r2 = r3.a     // Catch: java.lang.Throwable -> L42
            com.snaptube.search.SearchResult r4 = r2.a(r4, r5, r6, r1)     // Catch: java.lang.Throwable -> L42
        L4a:
            com.snaptube.search.HttpGetRequest r1 = r4.getRedirectRequest()     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L51
            return r4
        L51:
            int r0 = r0 + 1
            r4 = r1
            goto L20
        L55:
            com.snaptube.premium.search.plugin.log.SearchException r4 = new com.snaptube.premium.search.plugin.log.SearchException     // Catch: java.lang.Throwable -> L42
            com.snaptube.premium.search.plugin.log.SearchError r6 = com.snaptube.premium.search.plugin.log.SearchError.NETWORK_ERROR     // Catch: java.lang.Throwable -> L42
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "too many redirect | query, searchType="
            r0.append(r1)     // Catch: java.lang.Throwable -> L42
            r0.append(r5)     // Catch: java.lang.Throwable -> L42
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L42
            r4.<init>(r6, r5)     // Catch: java.lang.Throwable -> L42
            throw r4     // Catch: java.lang.Throwable -> L42
        L6e:
            com.snaptube.premium.search.plugin.log.SearchError r5 = com.snaptube.premium.search.plugin.log.SearchError.SERVER_ERROR
            com.snaptube.premium.search.plugin.log.SearchException r4 = o.u18.a(r4, r5)
            r4.setLoadMore(r7)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o.v50.a(com.snaptube.search.HttpGetRequest, java.lang.String, java.lang.String, boolean):com.snaptube.search.SearchResult");
    }

    public SearchResult b(HttpGetRequest httpGetRequest, String str, String str2, boolean z) {
        SearchResult a = a(httpGetRequest, str, str2, z);
        if (a != null) {
            if (a.isResultEmpty()) {
                oo6.d(str, new SearchException(SearchError.PARSE_ERROR));
            } else if (TextUtils.isEmpty(a.getNextOffset())) {
                oo6.c(str, new SearchException(SearchError.PARSE_ERROR));
            }
        }
        return a;
    }

    public abstract String c(HttpGetRequest httpGetRequest);

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        return b(this.a.d("search_users", str, str2), "search_users", str, !TextUtils.isEmpty(str2));
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        return b(this.a.d("search_playlists", str, str2), "search_playlists", str, !TextUtils.isEmpty(str2));
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        return b(this.a.b(str, str2, str3, str5, str4), str, null, !TextUtils.isEmpty(str4));
    }
}
