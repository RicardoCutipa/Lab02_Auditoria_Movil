package com.snaptube.search.http;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.search.HttpGetRequest;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class HttpProfile {
    public static final Map e;
    public static ConcurrentHashMap f;
    public final Map a;
    public final String b;
    public final String c;
    public final String d;

    /* loaded from: classes4.dex */
    public enum Header {
        PAGE_LABEL(Headers.YOUTUBE_PAGE_LABEL),
        PAGE_CL(Headers.YOUTUBE_PAGE_CL),
        CLIENT_VERSION(Headers.YOUTUBE_CLIENT_VERSION),
        VARIANTS_CHECKSUM(Headers.YOUTUBE_VARIANTS_CHECKSUM),
        CLIENT_NAME(Headers.YOUTUBE_CLIENT_NAME),
        YOUTUBE_ID_TOKEN(Headers.YOUTUBE_ID_TOKEN),
        ACCEPT_LANGUAGE(Headers.ACCEPT_LANGUAGE);
        
        private String header;

        Header(String str) {
            this.header = str;
        }

        public String getHeader() {
            return this.header;
        }
    }

    /* loaded from: classes4.dex */
    public static class a {
        public final Map a = new HashMap();
        public String b;
        public String c;
        public String d;

        public HttpProfile a() {
            return new HttpProfile(this.a, this.b, this.c, this.d);
        }

        public a b(Header header, String str) {
            this.a.put(header, str);
            return this;
        }

        public a c(Map map) {
            this.a.putAll(map);
            return this;
        }

        public a d(String str) {
            this.c = str;
            return this;
        }

        public a e(String str) {
            this.d = str;
            return this;
        }

        public a f(String str) {
            this.b = str;
            return this;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        e = hashMap;
        hashMap.put("Mozilla/5.0 (Linux; Android 6.0; en-us; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/48.0.2564.23 Mobile Safari/537.36", Constants.MOBILE_BASE_URL);
        hashMap.put("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/81.0.4044.92 Safari/537.36", "https://www.youtube.com");
        f = new ConcurrentHashMap(2);
    }

    public HttpProfile(Map map, String str, String str2, String str3) {
        this.a = map;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public static String c() {
        return (String) j(CookieManager.getInstance().getCookie("https://www.youtube.com")).get("LOGIN_INFO");
    }

    public static HttpProfile f() {
        return g("Mozilla/5.0 (Linux; Android 6.0; en-us; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/48.0.2564.23 Mobile Safari/537.36");
    }

    public static HttpProfile g(String str) {
        HttpProfile httpProfile = (HttpProfile) f.get(str);
        if (httpProfile != null) {
            HttpProfile a2 = httpProfile.a();
            if (a2 != null) {
                return a2;
            }
            return httpProfile;
        }
        try {
            f.putIfAbsent(str, new com.snaptube.search.http.a().a(str));
            return (HttpProfile) f.get(str);
        } catch (IOException e2) {
            throw new RuntimeException("Create HttpProfile failed", e2);
        }
    }

    public static Map j(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(";")) {
            String trim = str2.trim();
            if (!TextUtils.isEmpty(trim)) {
                String[] split = trim.split("=", 2);
                if (split.length >= 2) {
                    hashMap.put(split[0], split[1]);
                }
            }
        }
        return hashMap;
    }

    public HttpProfile a() {
        HttpProfile b;
        if (!TextUtils.equals(c(), this.d) && (b = com.snaptube.search.http.a.b(this)) != null) {
            f.put(b.b, b);
            return b;
        }
        return null;
    }

    public HttpGetRequest b(HttpGetRequest httpGetRequest) {
        for (Map.Entry entry : this.a.entrySet()) {
            if (entry.getValue() != null) {
                httpGetRequest.getHeaders().put(((Header) entry.getKey()).getHeader(), Collections.singletonList((String) entry.getValue()));
            }
        }
        return httpGetRequest;
    }

    public Map d() {
        return this.a;
    }

    public String e() {
        return this.c;
    }

    public String h() {
        return this.b;
    }

    public boolean i() {
        return TextUtils.equals(this.b, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/81.0.4044.92 Safari/537.36");
    }
}
