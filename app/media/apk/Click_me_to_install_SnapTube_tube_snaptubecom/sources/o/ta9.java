package o;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
/* loaded from: classes4.dex */
public class ta9 extends rb9 implements IVideoSearchEngine {
    public IVideoSearchEngine a;

    public ta9() {
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        IVideoSearchEngine iVideoSearchEngine = this.a;
        if (iVideoSearchEngine != null) {
            return iVideoSearchEngine.getName();
        }
        return "emptyEngine";
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public /* synthetic */ boolean isEnabled() {
        return sh3.a(this);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        IVideoSearchEngine iVideoSearchEngine = this.a;
        if (iVideoSearchEngine != null) {
            return iVideoSearchEngine.listChannel(str, str2);
        }
        throw new IllegalStateException("YoutubeWebSearchParserImpl: listChannel without searchEngine!");
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        IVideoSearchEngine iVideoSearchEngine = this.a;
        if (iVideoSearchEngine != null) {
            return iVideoSearchEngine.listPlaylist(str, str2);
        }
        throw new IllegalStateException("YoutubeWebSearchParserImpl: listPlaylist without searchEngine!");
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.a != null) {
            Pair a = y59.a(str3, str5);
            if (TextUtils.equals(str, "all")) {
                mo7.f();
            }
            return this.a.query(str, str2, (String) a.first, str4, (String) a.second, str6);
        }
        throw new IllegalStateException("YoutubeWebSearchParserImpl: query without searchEngine!");
    }

    public ta9(Context context) {
        if (context != null) {
            a51.b(context);
        }
        this.a = uw6.i(new k53());
    }
}
