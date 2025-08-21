package o;

import android.text.TextUtils;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class fb4 implements IVideoSearchEngine {
    public IVideoSearchEngine a;
    public Map b = new HashMap();

    public fb4(IVideoSearchEngine iVideoSearchEngine) {
        this.a = iVideoSearchEngine;
    }

    public final int a(String str, String str2) {
        Integer num;
        Integer num2 = (Integer) this.b.get(str);
        if (!TextUtils.isEmpty(str2) && num2 != null) {
            num = Integer.valueOf(num2.intValue() + 1);
        } else {
            num = 1;
        }
        this.b.put(str, num);
        return num.intValue();
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        return this.a.getName();
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public boolean isEnabled() {
        return this.a.isEnabled();
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        SearchException searchException;
        SearchResult searchResult = SearchResult.EMPTY;
        long currentTimeMillis = System.currentTimeMillis();
        int a = a("listChannel", str2);
        try {
            SearchResult listChannel = this.a.listChannel(str, str2);
            i07.b(getName(), "listChannel:" + str, listChannel, System.currentTimeMillis() - currentTimeMillis, a, null, null);
            return listChannel;
        } catch (Throwable th) {
            try {
                SearchException b = u18.b(th, !TextUtils.isEmpty(str2));
                try {
                    i07.a(getName(), "fake.query", "channels", "fake.listTitle", "id: " + str + ", nextOffset: " + str2, b);
                    throw b;
                } catch (Throwable th2) {
                    th = th2;
                    searchException = b;
                    i07.b(getName(), "listChannel:" + str, searchResult, System.currentTimeMillis() - currentTimeMillis, a, null, searchException);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                searchException = null;
            }
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        SearchException searchException;
        SearchResult searchResult = SearchResult.EMPTY;
        long currentTimeMillis = System.currentTimeMillis();
        int a = a("listPlaylist", str2);
        try {
            SearchResult listPlaylist = this.a.listPlaylist(str, str2);
            i07.b(getName(), "listPlaylist:" + str, listPlaylist, System.currentTimeMillis() - currentTimeMillis, a, null, null);
            return listPlaylist;
        } catch (Throwable th) {
            try {
                SearchException b = u18.b(th, !TextUtils.isEmpty(str2));
                try {
                    i07.a(getName(), "fake.query", "playlists", "fake.listTitle", "id: " + str + ", nextOffset: " + str2, b);
                    throw b;
                } catch (Throwable th2) {
                    th = th2;
                    searchException = b;
                    i07.b(getName(), "listPlaylist:" + str, searchResult, System.currentTimeMillis() - currentTimeMillis, a, null, searchException);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                searchException = null;
            }
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        SearchException searchException;
        SearchException b;
        SearchResult searchResult = SearchResult.EMPTY;
        long currentTimeMillis = System.currentTimeMillis();
        int a = a(str, str4);
        try {
            SearchResult query = this.a.query(str, str2, str3, str4, str5, str6);
            i07.b(getName(), str2, query, System.currentTimeMillis() - currentTimeMillis, a, str6, null);
            return query;
        } catch (Throwable th) {
            try {
                b = u18.b(th, !TextUtils.isEmpty(str4));
                try {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                searchException = null;
            }
            try {
                i07.c(getName(), str2, str, b);
                throw b;
            } catch (Throwable th4) {
                th = th4;
                searchException = b;
                i07.b(getName(), str2, searchResult, System.currentTimeMillis() - currentTimeMillis, a, str6, searchException);
                throw th;
            }
        }
    }
}
