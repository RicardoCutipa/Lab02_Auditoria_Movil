package o;

import android.content.Context;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.wandoujia.base.config.GlobalConfig;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public class c8 {
    public CookieManager a;

    /* loaded from: classes3.dex */
    public static class a {
        public static c8 a = new c8();
    }

    public static c8 d() {
        return a.a;
    }

    public void a(HttpURLConnection httpURLConnection) {
        try {
            List c = c(httpURLConnection.getURL().toString());
            c.removeAll(Arrays.asList(null, ""));
            httpURLConnection.setRequestProperty(HttpHeader.KEY_COOKIE, e08.y(c, "; "));
        } catch (Throwable unused) {
        }
    }

    public final synchronized void b() {
        Context appContext = GlobalConfig.getAppContext();
        if (this.a == null && appContext != null) {
            this.a = new CookieManager(new ro5(appContext), CookiePolicy.ACCEPT_ALL);
        }
    }

    public synchronized List c(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        try {
            b();
            for (HttpCookie httpCookie : this.a.getCookieStore().get(URI.create(str))) {
                arrayList.add(httpCookie.toString());
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public synchronized void e(String str, Map map) {
        try {
            b();
            this.a.put(URI.create(str), map);
        } catch (Throwable unused) {
        }
    }

    public c8() {
    }
}
