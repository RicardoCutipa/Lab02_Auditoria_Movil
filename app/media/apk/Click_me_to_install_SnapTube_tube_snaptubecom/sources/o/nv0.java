package o;

import android.text.TextUtils;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes4.dex */
public class nv0 implements IVideoSearchEngine {
    public final List a;
    public final List b;

    public nv0(List list, List list2) {
        if (list != null) {
            this.a = list;
            this.b = list2;
            return;
        }
        throw new IllegalArgumentException("SearchEngines is empty");
    }

    public static void a(SearchException searchException) {
        if (!u18.d(u18.c(searchException))) {
            return;
        }
        throw searchException;
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        StringBuilder sb = new StringBuilder();
        sb.append("combine[");
        for (IVideoSearchEngine iVideoSearchEngine : this.a) {
            sb.append(iVideoSearchEngine.getName());
            sb.append(RequestTimeModel.DELIMITER);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public /* synthetic */ boolean isEnabled() {
        return sh3.a(this);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        if (!this.a.isEmpty()) {
            SearchException searchException = null;
            for (IVideoSearchEngine iVideoSearchEngine : this.a) {
                try {
                } catch (Throwable th) {
                    searchException = u18.b(th, !TextUtils.isEmpty(str2));
                    a(searchException);
                }
                if (iVideoSearchEngine.isEnabled()) {
                    return iVideoSearchEngine.listChannel(str, str2);
                }
            }
            throw searchException;
        }
        return SearchResult.EMPTY;
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        if (!this.a.isEmpty()) {
            List<IVideoSearchEngine> list = this.a;
            if (gb9.h(str)) {
                list = this.b;
            }
            SearchException searchException = null;
            for (IVideoSearchEngine iVideoSearchEngine : list) {
                try {
                } catch (Throwable th) {
                    searchException = u18.b(th, !TextUtils.isEmpty(str2));
                    a(searchException);
                }
                if (iVideoSearchEngine.isEnabled()) {
                    return iVideoSearchEngine.listPlaylist(str, str2);
                }
            }
            throw searchException;
        }
        return SearchResult.EMPTY;
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!this.a.isEmpty()) {
            SearchException searchException = null;
            for (IVideoSearchEngine iVideoSearchEngine : this.a) {
                try {
                } catch (Throwable th) {
                    bb4.a("CombinedSearchedEngine", "query fail", th);
                    searchException = u18.b(th, !TextUtils.isEmpty(str4));
                    a(searchException);
                }
                if (iVideoSearchEngine.isEnabled()) {
                    return iVideoSearchEngine.query(str, str2, str3, str4, str5, str6);
                }
            }
            throw searchException;
        }
        return SearchResult.EMPTY;
    }
}
