package com.snaptube.plugin.util;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import o.ab4;
import o.b03;
import o.nx5;
/* loaded from: classes3.dex */
public class WebViewHeadConfigure {
    public static final WebViewUrlConfig b;
    public WebViewUrlConfig a = null;

    @Keep
    /* loaded from: classes3.dex */
    public static class UrlHeadMap {
        private boolean enable = true;
        private String urlRegex = null;
        private Map<String, String> headMap = null;

        public Map<String, String> getHeadMap() {
            return this.headMap;
        }

        public String getUrlRegex() {
            return this.urlRegex;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public void setEnable(boolean z) {
            this.enable = z;
        }

        public void setHeadMap(Map<String, String> map) {
            this.headMap = map;
        }

        public void setUrlRegex(String str) {
            this.urlRegex = str;
        }
    }

    @Keep
    /* loaded from: classes3.dex */
    public static class WebViewUrlConfig {
        private boolean enable = true;
        private List<UrlHeadMap> headMapList;

        public List<UrlHeadMap> getHeadMapList() {
            return this.headMapList;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public void setEnable(boolean z) {
            this.enable = z;
        }

        public void setHeadMapList(List<UrlHeadMap> list) {
            this.headMapList = list;
        }
    }

    static {
        WebViewUrlConfig webViewUrlConfig = new WebViewUrlConfig();
        b = webViewUrlConfig;
        ArrayList arrayList = new ArrayList();
        UrlHeadMap urlHeadMap = new UrlHeadMap();
        HashMap hashMap = new HashMap();
        hashMap.put("x-requested-with", "com.android.browser");
        urlHeadMap.urlRegex = ".*?xhamster.com.*?";
        urlHeadMap.headMap = hashMap;
        arrayList.add(urlHeadMap);
        webViewUrlConfig.headMapList = arrayList;
    }

    public Map a(String str) {
        WebViewUrlConfig b2 = b();
        if (!b2.enable) {
            return null;
        }
        for (UrlHeadMap urlHeadMap : b2.headMapList) {
            if (urlHeadMap.urlRegex != null && Pattern.compile(urlHeadMap.urlRegex).matcher(str).find()) {
                return urlHeadMap.headMap;
            }
        }
        return null;
    }

    public final WebViewUrlConfig b() {
        String string;
        if (this.a == null && (string = nx5.b().getString("key.web_view_url_config", null)) != null) {
            try {
                this.a = (WebViewUrlConfig) new b03().k(string, WebViewUrlConfig.class);
            } catch (Exception e) {
                ab4.a("WebViewHeadConfigure", e.getMessage());
            }
        }
        WebViewUrlConfig webViewUrlConfig = this.a;
        if (webViewUrlConfig == null) {
            return b;
        }
        return webViewUrlConfig;
    }
}
