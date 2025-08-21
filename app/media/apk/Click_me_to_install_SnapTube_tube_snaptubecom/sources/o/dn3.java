package o;

import android.webkit.CookieManager;
import androidx.core.app.NotificationCompat;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import o.an3;
/* loaded from: classes4.dex */
public final class dn3 implements cn3 {
    public final an3 a;

    public dn3(an3 an3Var) {
        cr3.f(an3Var, NotificationCompat.CATEGORY_SERVICE);
        this.a = an3Var;
    }

    @Override // o.cn3
    public Object a(String str, Continuation continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String cookie = CookieManager.getInstance().getCookie("https://www.instagram.com");
        if (cookie != null) {
            linkedHashMap.put(HttpHeader.KEY_COOKIE, cookie);
        }
        String a = pg8.a();
        cr3.e(a, "getDefaultUserAgent()");
        linkedHashMap.put("User-Agent", a);
        String format = String.format("%s,en;q=0.9", Arrays.copyOf(new Object[]{rz3.a()}, 1));
        cr3.e(format, "format(...)");
        linkedHashMap.put(HttpHeader.KEY_ACCEPT_LANGUAGE, format);
        return an3.a.a(this.a, str, linkedHashMap, null, false, null, continuation, 28, null);
    }
}
