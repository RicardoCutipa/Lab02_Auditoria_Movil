package o;

import com.snaptube.search.SearchHostHelper;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
import java.lang.reflect.Proxy;
/* loaded from: classes4.dex */
public class qb9 implements th3 {
    public final IVideoSearchEngine a;
    public final String b;

    /* loaded from: classes4.dex */
    public static class b implements IVideoSearchEngine {
        public final IVideoSearchEngine a;

        @Override // com.snaptube.search.engine.IVideoSearchEngine
        public String getName() {
            return this.a.getName();
        }

        @Override // com.snaptube.search.engine.IVideoSearchEngine
        public /* synthetic */ boolean isEnabled() {
            return sh3.a(this);
        }

        @Override // com.snaptube.search.engine.IVideoSearchEngine
        public SearchResult listChannel(String str, String str2) {
            return this.a.listChannel(str, str2);
        }

        @Override // com.snaptube.search.engine.IVideoSearchEngine
        public SearchResult listPlaylist(String str, String str2) {
            return this.a.listPlaylist(str, str2);
        }

        @Override // com.snaptube.search.engine.IVideoSearchEngine
        public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
            return this.a.query(str, str2, str3, str4, str5, str6);
        }

        public b(IVideoSearchEngine iVideoSearchEngine) {
            this.a = iVideoSearchEngine;
        }
    }

    public qb9(ee5 ee5Var, IVideoSearchEngine iVideoSearchEngine) {
        String str;
        SearchHostHelper.getInstance().init(ee5Var);
        this.a = c(iVideoSearchEngine);
        if (iVideoSearchEngine instanceof sb9) {
            str = "plugin";
        } else {
            str = "native";
        }
        this.b = str;
    }

    public static th3 b(ee5 ee5Var, IVideoSearchEngine iVideoSearchEngine) {
        return (th3) Proxy.newProxyInstance(iVideoSearchEngine.getClass().getClassLoader(), qb9.class.getInterfaces(), new m68(new qb9(ee5Var, iVideoSearchEngine)));
    }

    @Override // o.th3
    public SearchResult a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return this.a.query(str, str2, str3, str4, str5, str6);
    }

    public final IVideoSearchEngine c(IVideoSearchEngine iVideoSearchEngine) {
        return new b(iVideoSearchEngine);
    }

    @Override // o.th3
    public String getName() {
        return this.b + "|" + this.a.getName();
    }

    @Override // o.th3
    public SearchResult listChannel(String str, String str2) {
        return this.a.listChannel(str, str2);
    }

    @Override // o.th3
    public SearchResult listPlaylist(String str, String str2) {
        return this.a.listPlaylist(str, str2);
    }
}
