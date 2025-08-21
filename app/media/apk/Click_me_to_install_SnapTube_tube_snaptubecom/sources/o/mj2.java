package o;

import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
/* loaded from: classes4.dex */
public class mj2 implements IVideoSearchEngine {
    public IVideoSearchEngine a;
    public a b;

    /* loaded from: classes4.dex */
    public interface a {
        void a(String str, String str2);
    }

    public mj2(IVideoSearchEngine iVideoSearchEngine, a aVar) {
        this.a = iVideoSearchEngine;
        this.b = aVar;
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
        this.b.a(str, str2);
        return this.a.listChannel(str, str2);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        this.b.a(str, str2);
        return this.a.listPlaylist(str, str2);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        this.b.a(str2, str4);
        return this.a.query(str, str2, str3, str4, str5, str6);
    }
}
