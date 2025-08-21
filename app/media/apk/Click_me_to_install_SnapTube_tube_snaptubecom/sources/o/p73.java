package o;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class p73 {
    public static String a(String str, Context context) {
        if (context != null) {
            try {
                CookieSyncManager.createInstance(context).startSync();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return CookieManager.getInstance().getCookie(str);
    }

    public static String b(String str) {
        try {
            return a(str, ax5.a());
        } catch (Exception unused) {
            return null;
        }
    }

    public static Map c(String str) {
        String[] split;
        String trim;
        int indexOf;
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str) && (split = str.split(";")) != null) {
            for (String str2 : split) {
                if (str2 != null && (indexOf = (trim = str2.trim()).indexOf("=")) > 0) {
                    hashMap.put(trim.substring(0, indexOf), trim.substring(indexOf + 1));
                }
            }
        }
        return hashMap;
    }

    public static String d(String str) {
        if (oq7.g(str)) {
            return "";
        }
        int indexOf = str.indexOf(63);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        int lastIndexOf = str.lastIndexOf(47);
        int lastIndexOf2 = str.lastIndexOf(92);
        int lastIndexOf3 = str.lastIndexOf(46);
        if (lastIndexOf3 < lastIndexOf || lastIndexOf3 < lastIndexOf2) {
            return "";
        }
        return str.substring(lastIndexOf3 + 1);
    }

    public static j73 e(String str, Map map, SiteExtractLog siteExtractLog) {
        return f(str, map, null, siteExtractLog);
    }

    public static j73 f(String str, Map map, String str2, SiteExtractLog siteExtractLog) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        kh khVar = new kh();
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setMaxBodySize(4194304);
        if (str2 != null) {
            httpRequest.setMethod(FirebasePerformance.HttpMethod.POST);
            httpRequest.setData(str2);
        } else {
            httpRequest.setMethod(FirebasePerformance.HttpMethod.GET);
        }
        httpRequest.setUrl(str);
        if (map != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new HttpHeader((String) entry.getKey(), (String) entry.getValue()));
            }
            httpRequest.setHeaders(arrayList);
        }
        j73 a = khVar.a(httpRequest);
        if (siteExtractLog != null) {
            siteExtractLog.putInfo(SiteExtractLog.INFO_HTTP_CODE, Integer.valueOf(a.h()));
        }
        return a;
    }

    public static String g(PageContext pageContext, String str, SiteExtractLog siteExtractLog) {
        String j;
        if (pageContext == null) {
            j = null;
        } else {
            j = pageContext.j();
        }
        if (TextUtils.isEmpty(j)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        String i = pageContext.i(SiteExtractLog.INFO_COOKIE);
        if (TextUtils.isEmpty(i)) {
            i = b(j);
        }
        if (!TextUtils.isEmpty(i)) {
            hashMap.put(HttpHeader.KEY_COOKIE, i);
        }
        if (TextUtils.isEmpty(str)) {
            str = pageContext.i("userAgent");
        }
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("User-Agent", str);
        }
        String i2 = pageContext.i("accept");
        if (!TextUtils.isEmpty(i2)) {
            hashMap.put("sec-fetch-site", "none");
            hashMap.put("sec-fetch-user", "?1");
            hashMap.put("sec-fetch-mode", "navigate");
            hashMap.put(HttpHeader.KEY_ACCEPT, i2);
        }
        if (siteExtractLog != null) {
            siteExtractLog.putInfo("head", hashMap);
        }
        return k(pageContext.j(), hashMap, siteExtractLog);
    }

    public static String h(String str, String str2) {
        return i(str, str2, null, null);
    }

    public static String i(String str, String str2, String str3, SiteExtractLog siteExtractLog) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("User-Agent", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put(HttpHeader.KEY_COOKIE, str3);
        }
        return k(str, hashMap, siteExtractLog);
    }

    public static String j(String str, Map map) {
        return k(str, map, null);
    }

    public static String k(String str, Map map, SiteExtractLog siteExtractLog) {
        j73 e;
        if (TextUtils.isEmpty(str) || (e = e(str, map, siteExtractLog)) == null) {
            return null;
        }
        return e.j();
    }
}
