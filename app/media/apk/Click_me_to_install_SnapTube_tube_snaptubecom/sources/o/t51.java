package o;

import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.HttpCookie;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class t51 {
    public static String a(Map map) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (String str : map.keySet()) {
                i++;
                String str2 = (String) map.get(str);
                if (!h08.b(str2)) {
                    sb.append(str);
                    sb.append("=");
                    sb.append(str2);
                    if (i < map.size()) {
                        sb.append("; ");
                    }
                }
            }
            return sb.toString();
        }
        return null;
    }

    public static Map b(String str) {
        if (h08.b(str)) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(";")) {
            String trim = str2.trim();
            if (!h08.b(trim)) {
                String[] split = trim.split("=", 2);
                if (split.length >= 2) {
                    hashMap.put(split[0], split[1]);
                }
            }
        }
        return hashMap;
    }

    public static String c(List list, String str) {
        if (!su0.d(list) && !h08.b(str)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                HttpHeader httpHeader = (HttpHeader) it2.next();
                if (HttpHeader.RESPONSE_KEY_COOKIE.equalsIgnoreCase(httpHeader.getName()) && !h08.b(httpHeader.getValue())) {
                    List<HttpCookie> parse = HttpCookie.parse(httpHeader.getValue());
                    if (su0.d(parse)) {
                        continue;
                    } else {
                        for (HttpCookie httpCookie : parse) {
                            if (h08.a(httpCookie.getName(), str)) {
                                return httpCookie.getValue();
                            }
                        }
                        continue;
                    }
                }
            }
        }
        return "";
    }

    public static String d(String str, String str2) {
        if (h08.b(str)) {
            return "";
        }
        for (String str3 : str.split(";")) {
            String[] split = str3.trim().split("=");
            if (split.length == 2 && str2.equalsIgnoreCase(split[0])) {
                return split[1];
            }
        }
        return "";
    }

    public static String e(String str, String... strArr) {
        if (h08.b(str)) {
            return str;
        }
        for (String str2 : strArr) {
            if (str.contains(str2)) {
                Map b = b(str);
                if (b.isEmpty()) {
                    return str;
                }
                for (String str3 : strArr) {
                    b.remove(str3);
                }
                return a(b);
            }
        }
        return str;
    }
}
