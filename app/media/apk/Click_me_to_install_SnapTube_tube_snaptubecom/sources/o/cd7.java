package o;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class cd7 {
    public static Pattern a;

    public static Pattern a() {
        if (a == null) {
            try {
                a = Pattern.compile(gm3.d().g().e());
            } catch (Exception unused) {
            }
        }
        return a;
    }

    public static boolean b(String str) {
        Pattern a2 = a();
        if (a2 == null) {
            return false;
        }
        try {
            return a2.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("sessionid")) {
            return true;
        }
        return false;
    }

    public static WebResourceResponse d(WebResourceRequest webResourceRequest) {
        String str;
        Uri url = webResourceRequest.getUrl();
        String cookie = CookieManager.getInstance().getCookie(url.toString());
        if (webResourceRequest.isForMainFrame() && b(url.getHost()) && c(cookie)) {
            HttpRequest httpRequest = new HttpRequest();
            httpRequest.setUrl(url.toString());
            httpRequest.setMethod(FirebasePerformance.HttpMethod.GET);
            ArrayList arrayList = new ArrayList();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders != null) {
                for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        arrayList.add(new HttpHeader(entry.getKey(), entry.getValue()));
                    }
                }
            }
            arrayList.add(new HttpHeader(Headers.ACCEPT_LANGUAGE, String.format(Locale.getDefault().getLanguage(), new Object[0])));
            arrayList.add(new HttpHeader("sec-fetch-site", "none"));
            arrayList.add(new HttpHeader("sec-fetch-mode", "navigate"));
            arrayList.add(new HttpHeader("sec-fetch-user", "?1"));
            arrayList.add(new HttpHeader("sec-fetch-dest", "document"));
            arrayList.add(new HttpHeader(HttpHeader.KEY_COOKIE, cookie));
            httpRequest.addAllHeaders(arrayList);
            try {
                j73 a2 = kn8.j().i().a(httpRequest);
                HashMap hashMap = new HashMap();
                for (HttpHeader httpHeader : a2.e()) {
                    if (!"content-security-policy".equalsIgnoreCase(httpHeader.getName())) {
                        hashMap.put(httpHeader.getName(), httpHeader.getValue());
                    }
                }
                if (!TextUtils.isEmpty(a2.i())) {
                    str = a2.i();
                } else {
                    str = "OK";
                }
                return new WebResourceResponse("text/html", "utf-8", a2.h(), str, hashMap, new ByteArrayInputStream(a2.j().getBytes()));
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }
}
