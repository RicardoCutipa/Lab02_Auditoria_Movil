package com.snaptube.video.videoextractor.impl;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.gz8;
import o.kc7;
import o.oq7;
import o.tq1;
import o.ya4;
import o.zb8;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
/* loaded from: classes4.dex */
public class d extends kc7 {
    public static final Pattern i = Pattern.compile("/(\\d+)");
    public static final Pattern j = Pattern.compile("/key=(.*?)%2Cend=");
    public static final Pattern k = Pattern.compile("beeg_version=(\\d+)");
    public static final Pattern l = Pattern.compile("beeg_salt=\"([^\"]+)\"");
    public static final Pattern m = Pattern.compile("(?:https?:)?//beeg\\.com/static/cpl/\\d+\\.js.*?");
    public static final String[] n = {"240p", "480p", "720p"};
    public ConcurrentHashMap h;

    /* loaded from: classes4.dex */
    public static class a {
        public String a;
        public String b;

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.a;
        }

        public void d(String str) {
            this.b = str;
        }

        public void e(String str) {
            this.a = str;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.a(this)) {
                return false;
            }
            String c = c();
            String c2 = aVar.c();
            if (c != null ? !c.equals(c2) : c2 != null) {
                return false;
            }
            String b = b();
            String b2 = aVar.b();
            if (b != null ? b.equals(b2) : b2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int hashCode;
            String c = c();
            int i = 0;
            if (c == null) {
                hashCode = 0;
            } else {
                hashCode = c.hashCode();
            }
            String b = b();
            int i2 = (hashCode + 31) * 31;
            if (b != null) {
                i = b.hashCode();
            }
            return i2 + i;
        }

        public String toString() {
            return "BeegVideoExtractor.CplContext(version=" + c() + ", salt=" + b() + ")";
        }
    }

    public d() {
        super("beeg.com", "/\\d+");
        this.h = new ConcurrentHashMap();
    }

    public static String C(String str, int i2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        while (length > 0) {
            int i3 = length - i2;
            if (i3 < 0) {
                i3 = 0;
            }
            sb.append(str.substring(i3, length));
            length = i3;
        }
        return sb.toString();
    }

    public static String z(String str, String str2) {
        String n2 = zb8.n(str);
        if (n2 == null) {
            return null;
        }
        char[] cArr = new char[n2.length()];
        for (int i2 = 0; i2 < n2.length(); i2++) {
            cArr[i2] = (char) (n2.charAt(i2) - (str2.charAt(i2 % str2.length()) % 21));
        }
        return C(new String(cArr), 3);
    }

    public final a A(String str) {
        a aVar = (a) this.h.get(str);
        if (aVar == null) {
            ya4.c("cpl %s not in cache", str);
            String A = gz8.A(str);
            Matcher matcher = k.matcher(A);
            Matcher matcher2 = l.matcher(A);
            if (matcher.find() && matcher2.find()) {
                aVar = new a();
                aVar.e(matcher.group(1));
                aVar.d(matcher2.group(1));
            }
        }
        if (aVar != null) {
            this.h.put(str, aVar);
        }
        return aVar;
    }

    public final List B(JSONObject jSONObject, String str, a aVar) {
        String[] strArr;
        String k2;
        ArrayList arrayList = new ArrayList();
        for (String str2 : n) {
            if (!jSONObject.isNull(str2)) {
                String optString = jSONObject.optString(str2);
                if (oq7.i(optString)) {
                    String replace = optString.replace("{DATA_MARKERS}", "data=mobile.XX");
                    Pattern pattern = j;
                    Matcher matcher = pattern.matcher(replace);
                    if (matcher.find()) {
                        replace = replace.replaceAll(pattern.pattern(), String.format("/key=%s%%2Cend=", z(matcher.group(1), aVar.b())));
                    }
                    if (replace.startsWith("//")) {
                        replace = "http:" + replace;
                    }
                    String str3 = replace;
                    arrayList.add(tq1.c(k2.toUpperCase() + " - " + str2.toUpperCase(), gz8.k(str3), str, str3, 0L));
                }
            }
        }
        return arrayList;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        String str;
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(5L));
        Matcher matcher = i.matcher(zb8.i(document.baseUri()));
        if (matcher.matches()) {
            String group = matcher.group(1);
            Iterator<Element> it2 = document.select("script").iterator();
            while (true) {
                if (it2.hasNext()) {
                    str = it2.next().absUrl("src");
                    if (m.matcher(str).matches()) {
                        break;
                    }
                } else {
                    str = null;
                    break;
                }
            }
            if (str != null) {
                a A = A(str);
                if (A != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(gz8.A(String.format("http://beeg.com/api/v6/%s/video/%s", A.c(), group)));
                        videoInfo.setTitle(jSONObject.getString("title"));
                        videoInfo.setDuration(Integer.parseInt(jSONObject.getString(IntentUtil.DURATION)));
                        videoInfo.setThumbnail(String.format("http://img.beeg.com/320x180/%s.jpg", group));
                        videoInfo.setDownloadInfoList(B(jSONObject, document.baseUri(), A));
                        return videoInfo;
                    } catch (JSONException e) {
                        throw new ExtractException("cannot handle video json", e);
                    }
                }
                throw new ExtractException("get cpl context failed");
            }
            throw new ExtractException("cpl script not found");
        }
        throw new ExtractException("cannot get id");
    }
}
