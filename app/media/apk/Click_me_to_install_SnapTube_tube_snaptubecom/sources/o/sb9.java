package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.search.SearchResult;
import com.snaptube.search.engine.IVideoSearchEngine;
/* loaded from: classes4.dex */
public class sb9 implements IVideoSearchEngine {
    public a a;

    /* loaded from: classes4.dex */
    public static class a {
        public final af6 a;

        public a(Object obj) {
            this.a = new af6(obj);
        }

        public String a() {
            return (String) this.a.c("getName#", new Object[0]);
        }

        public String b(String str, String str2) {
            return (String) this.a.c("listChannel#Ljava.lang.String;Ljava.lang.String;", str, str2);
        }

        public String c(String str, String str2) {
            return (String) this.a.c("listPlaylist#Ljava.lang.String;Ljava.lang.String;", str, str2);
        }

        public String d(String str, String str2, String str3, String str4, String str5, String str6) {
            return (String) this.a.c("query#Ljava.lang.String;Ljava.lang.String;Ljava.lang.String;Ljava.lang.String;Ljava.lang.String;Ljava.lang.String;", str, str2, str3, str4, str5, str6);
        }
    }

    public void a(Context context, ClassLoader classLoader) {
        b(ox5.a(ox5.b(context, classLoader), context, "search"));
    }

    public void b(Object obj) {
        this.a = new a(obj);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public String getName() {
        try {
            return this.a.a();
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public /* synthetic */ boolean isEnabled() {
        return sh3.a(this);
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listChannel(String str, String str2) {
        try {
            return (SearchResult) g03.a(this.a.b(str, str2), SearchResult.class);
        } catch (Throwable th) {
            throw u18.b(th, !TextUtils.isEmpty(str2));
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult listPlaylist(String str, String str2) {
        try {
            return (SearchResult) g03.a(this.a.c(str, str2), SearchResult.class);
        } catch (Throwable th) {
            throw u18.b(th, !TextUtils.isEmpty(str2));
        }
    }

    @Override // com.snaptube.search.engine.IVideoSearchEngine
    public SearchResult query(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            return (SearchResult) g03.a(this.a.d(str, str2, str3, str4, str5, str6), SearchResult.class);
        } catch (Throwable th) {
            throw u18.b(th, !TextUtils.isEmpty(str4));
        }
    }
}
