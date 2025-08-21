package com.snaptube.video.videoextractor.impl;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.DownloadPartInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.g63;
import o.gz8;
import o.h08;
import o.hu3;
import o.kc7;
import o.la2;
import o.oq7;
import o.tq1;
import o.uw3;
import o.ya4;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
/* loaded from: classes4.dex */
public class b extends kc7 {
    public static final Pattern j = Pattern.compile("var videos = (\\{[^\\}].*\\};)");
    public static final Pattern k = Pattern.compile("src=\"([^\"]*)\"");
    public static final Pattern l = Pattern.compile("<a\\shref=\"#option\\d\".*?>([\\w]+)<//a>");
    public static final Pattern m = Pattern.compile(".*player\\.on\\('ended'.*window\\.location\\.href *= *\"(.*rapidvideo[^\"]*)\"", 32);
    public static final Pattern n = Pattern.compile("var\\s*redir\\s*=\\s*\"([^\"]*)\"");
    public final C0465b h;
    public Map i;

    /* loaded from: classes4.dex */
    public class a extends d {
        public final Pattern[] a = {Pattern.compile("var\\s+check_url\\s+=\\s+\"(.*?)\";"), Pattern.compile("var\\s+check_url\\s+=\\s+'(.*?)';")};

        public a() {
        }

        @Override // com.snaptube.video.videoextractor.impl.b.d
        public void a(String str, List list) {
            if (!str.contains("direct.php")) {
                String P = b.this.P("http://s3.animeflv.com/", str, this.a);
                if (str.contains("embed.php")) {
                    f("http://s3.animeflv.com/" + P, list);
                    return;
                } else if (str.contains("embed_hyperion.php")) {
                    e("http://s3.animeflv.com/" + P, list);
                    return;
                } else if (str.contains("efire.php")) {
                    d(str, P, list);
                    return;
                } else {
                    throw new ExtractException("s3 animeflv url not support(only support https://s3.animeflv.com/embed_hyperion.php? or https://s3.animeflv.com/embed.php?) : " + str);
                }
            }
            String i = zb8.i(str);
            list.add(tq1.c(" MP4", DownloadInfo.EXT_MP4, str, i.substring(i.indexOf("=") + 1), 0L));
        }

        public final String c(JSONObject jSONObject, String str) {
            try {
                return jSONObject.getString("error");
            } catch (JSONException e) {
                throw new ExtractException("s3.animeflv.com url api parse json failed. response json is  : " + str, e);
            }
        }

        public void d(String str, String str2, List list) {
            if (!str2.isEmpty() && str2.contains("images-blogger-opensocial.googleusercontent.com")) {
                g(str, str2, list);
            } else {
                list.add(tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, str2, uw3.c(Jsoup.parse(b.this.K(str2, "http://s3.animeflv.com")), "div.download_link > a", "href"), 0L));
            }
        }

        public void e(String str, List list) {
            String J = b.this.J(str);
            JSONObject jSONObject = new JSONObject(J);
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("streams");
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getJSONObject(i).getString("file");
                    String string2 = jSONArray.getJSONObject(i).getString("label");
                    String l = gz8.l(string);
                    if (!l.equals(string)) {
                        list.add(tq1.c(string2, DownloadInfo.EXT_MP4, str, l, 0L));
                    }
                }
                list.add(tq1.c("Default", DownloadInfo.EXT_MP4, str, jSONObject.getString(DevicePublicKeyStringDef.DIRECT), 0L));
            } catch (JSONException unused) {
                c(jSONObject, J);
            }
        }

        public void f(String str, List list) {
            String J = b.this.J(str);
            JSONObject jSONObject = null;
            try {
                JSONObject jSONObject2 = new JSONObject(J);
                try {
                    list.add(tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, null, jSONObject2.getString("file"), 0L));
                } catch (JSONException e) {
                    e = e;
                    jSONObject = jSONObject2;
                    if (jSONObject != null) {
                        c(jSONObject, J);
                        return;
                    }
                    throw new ExtractException("json parsed failed", e);
                }
            } catch (JSONException e2) {
                e = e2;
            }
        }

        public void g(String str, String str2, List list) {
            String str3 = b.this.J(str2).replace("https://download", "http://download").split("http://download")[1].split("\"")[0].split("'")[0];
            if (!str3.isEmpty()) {
                list.add(tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, str, "https://download" + str3, 0L));
                return;
            }
            throw new RuntimeException("try to parse url from googlesourcecontent failed:" + str2);
        }
    }

    /* renamed from: com.snaptube.video.videoextractor.impl.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0465b {
        public final Map a;

        public C0465b() {
            HashMap hashMap = new HashMap();
            this.a = hashMap;
            hashMap.put("streamtape.com", new h());
            hashMap.put("streamium.xyz", new g());
            hashMap.put("s3.animeflv.com", new a());
            hashMap.put("s1.animeflv.net", new a());
            hashMap.put("www.rapidvideo.com", new f());
            hashMap.put("ok.ru", new e());
            hashMap.put("embedsito.com", new c());
            hashMap.put("www.yourupload.com", new i());
        }

        public List a(String str, Map map) {
            String g = zb8.g(str);
            if (!this.a.containsKey(g)) {
                return null;
            }
            try {
                return ((d) this.a.get(g)).b(str);
            } catch (ExtractException e) {
                if (map != null) {
                    map.put(g, e);
                }
                return null;
            } catch (Throwable th) {
                ya4.e(th, "get download info failed, url : %s", str);
                if (map != null) {
                    map.put(g, new ExtractException("getDownloadInfos: " + str + RequestTimeModel.DELIMITER + th.getMessage(), th));
                }
                return null;
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c extends d {
        public final Pattern a = Pattern.compile("https?://embedsito\\.com/v/(.*)");

        public c() {
        }

        @Override // com.snaptube.video.videoextractor.impl.b.d
        public void a(String str, List list) {
            Matcher matcher = this.a.matcher(str);
            if (!matcher.find()) {
                return;
            }
            JSONArray jSONArray = new JSONObject(gz8.G(String.format("https://embedsito.com/api/source/%s", matcher.group(1)), null, null)).getJSONArray("data");
            for (int i = 0; jSONArray != null && i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                list.add(tq1.d(jSONObject.getString("label"), jSONObject.getString("type"), str, jSONObject.getString("file"), 0L, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36"));
            }
        }
    }

    /* loaded from: classes4.dex */
    public static abstract class d {
        public abstract void a(String str, List list);

        public List b(String str) {
            LinkedList linkedList = new LinkedList();
            a(str, linkedList);
            return linkedList;
        }
    }

    /* loaded from: classes4.dex */
    public class e extends d {
        public e() {
        }

        @Override // com.snaptube.video.videoextractor.impl.b.d
        public void a(String str, List list) {
            Element element;
            try {
                String d = uw3.d(Jsoup.parse(gz8.C(str, gz8.t(str, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36"))), "div[data-module=OKVideo]", "data-options");
                if (d == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(new JSONObject(g63.a(d)).getJSONObject("flashvars").getString(TtmlNode.TAG_METADATA));
                InputSource inputSource = new InputSource();
                inputSource.setCharacterStream(new StringReader(jSONObject.getString("metadataEmbedded")));
                NodeList elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputSource).getElementsByTagName("Representation");
                for (int i = 0; i < elementsByTagName.getLength(); i++) {
                    String str2 = element.getAttribute("height") + " P";
                    NodeList elementsByTagName2 = ((Element) elementsByTagName.item(i)).getElementsByTagName("BaseURL");
                    if (elementsByTagName2.getLength() != 0) {
                        list.add(tq1.d(str2, DownloadInfo.EXT_MP4, str, elementsByTagName2.item(0).getTextContent(), 0L, "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36"));
                    }
                }
            } catch (Exception e) {
                throw new ExtractException("animeflv source of ok.ru url: " + str + " cause: " + e);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f extends d {
        public final Pattern a = Pattern.compile("<a\\shref=\"(https.*?www\\.rapidvideo\\.com.*?&q=\\w+)");
        public final Pattern b = Pattern.compile("&q=(\\w+)");

        public f() {
        }

        @Override // com.snaptube.video.videoextractor.impl.b.d
        public void a(String str, List list) {
            String e = e(str, list);
            String d = d(str);
            if (d == null) {
                return;
            }
            c(e, d, list);
        }

        public final void c(String str, String str2, List list) {
            Matcher matcher = this.a.matcher(str);
            while (matcher.find()) {
                String group = matcher.group(1);
                if (!group.contains("&q=" + str2)) {
                    e(group, list);
                }
            }
        }

        public final String d(String str) {
            Matcher matcher = this.b.matcher(str);
            if (!matcher.find()) {
                return null;
            }
            return matcher.group(1);
        }

        public final String e(String str, List list) {
            String K = b.this.K(str, "url");
            Elements select = Jsoup.parse(K).select("#videojs > source");
            if (select.isEmpty()) {
                return K;
            }
            org.jsoup.nodes.Element element = select.get(0);
            String absUrl = element.absUrl("src");
            String attr = element.attr("title");
            list.add(tq1.c("MP4 " + attr, gz8.k(absUrl), str, absUrl, 0L));
            return K;
        }
    }

    /* loaded from: classes4.dex */
    public class g extends d {
        public final Pattern[] a = {Pattern.compile("\\s+checkUrl\\s+=\\s+\"(.*)\"\\+\\s+file;")};

        public g() {
        }

        @Override // com.snaptube.video.videoextractor.impl.b.d
        public void a(String str, List list) {
            int indexOf = str.indexOf("#");
            if (indexOf > 0) {
                String substring = str.substring(indexOf + 1);
                String str2 = "https://streamium.xyz/" + b.this.P("streamium.xyz", str, this.a) + substring;
                try {
                    c(str2, list);
                    return;
                } catch (ExtractException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new ExtractException("parsePHP failed:" + str + ", " + str2 + ", " + e2.getMessage(), e2);
                }
            }
            throw new ExtractException("can't find param:" + str);
        }

        public void c(String str, List list) {
            String J = b.this.J(str);
            try {
                list.add(tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, null, new JSONObject(J).getString("file"), 0L));
            } catch (JSONException e) {
                throw new ExtractException("json parsed failed:" + str + ", " + J, e);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class h extends d {
        public final Pattern[] a = {Pattern.compile("robotlink'\\)\\.innerHTML\\s+=\\s+(.*);")};
        public final Pattern[] b = {Pattern.compile("var\\s+srclink\\s+=\\s+.*'(.*)';")};

        public h() {
        }

        @Override // com.snaptube.video.videoextractor.impl.b.d
        public void a(String str, List list) {
            String str2;
            String J = b.this.J(str);
            String L = b.this.L("streamtape.com", str, J, this.a);
            String L2 = b.this.L("streamtape.com", str, J, this.b);
            if (L != null && L2 != null) {
                String c = c(L);
                if (c.startsWith("//")) {
                    str2 = "https:" + c + L2;
                } else if (c.startsWith("/")) {
                    str2 = "https:/" + c + L2;
                } else {
                    str2 = Format.DOWNLOAD_HTTPS + c + L2;
                }
                list.add(tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, null, str2, 0L));
                return;
            }
            throw new ExtractException("can't find param:" + str);
        }

        public String c(String str) {
            if (str.contains("substring")) {
                String d = hu3.b().d(str);
                if (!h08.b(d)) {
                    return d;
                }
            }
            return str.replace(" ", "").replace("\"", "").replace("'", "").replace("+", "");
        }
    }

    /* loaded from: classes4.dex */
    public class i extends d {
        public i() {
        }

        @Override // com.snaptube.video.videoextractor.impl.b.d
        public void a(String str, List list) {
            try {
                list.add(tq1.d(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, "https://www.yourupload.com", c(uw3.d(Jsoup.parse(b.this.J(c(uw3.d(Jsoup.parse(b.this.J(str.replace("embed", "watch"))), "a.btn.btn-success", "href")))), "a.btn.btn-success", "data-url")), 0L, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36"));
            } catch (Exception e) {
                throw new ExtractException("parse yourupload fail," + e.getMessage());
            }
        }

        public final String c(String str) {
            return "https://www.yourupload.com" + str;
        }
    }

    public b() {
        super("animeflv.net", "/ver/[\\w-]+\\.html", "/ver/\\d+/[\\w-]+", "/ver/[\\w-]+\\d+");
        this.h = new C0465b();
    }

    public final boolean D(DownloadInfo downloadInfo) {
        if (downloadInfo.getSize() > 0) {
            return true;
        }
        DownloadPartInfo downloadPartInfo = downloadInfo.getPartList().get(0);
        String str = downloadPartInfo.getUrlList().get(0);
        Long l2 = 0L;
        try {
            l2 = gz8.r(str, false, gz8.J(downloadPartInfo));
        } catch (IOException e2) {
            try {
                l2 = gz8.r(str, false, H(""));
            } catch (IOException unused) {
                ya4.d("request video size failure. " + downloadPartInfo.getUrlList().get(0), e2);
            }
        }
        if (l2 == null || l2.longValue() == 0) {
            return false;
        }
        downloadPartInfo.setSize(l2.longValue());
        return true;
    }

    public final VideoInfo E(Map map, Map map2) {
        Object obj = map.get("title");
        Object obj2 = map.get(AppearanceType.IMAGE);
        Object obj3 = map.get("videos");
        if ((obj instanceof String) && (obj2 instanceof String) && (obj3 instanceof String)) {
            try {
                this.i = map;
                VideoInfo videoInfo = new VideoInfo();
                videoInfo.setTitle((String) obj);
                videoInfo.setThumbnail((String) obj2);
                videoInfo.setDownloadInfoList(M(new JSONObject((String) obj3), map2));
                videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(30L));
                tq1.p(map);
                return videoInfo;
            } catch (Exception e2) {
                throw new ExtractException(e2.getMessage(), e2);
            }
        }
        throw new ExtractException("extras error: " + obj + ", " + obj2 + ", " + obj3);
    }

    public void F(VideoInfo videoInfo, Document document) {
        videoInfo.setDownloadInfoList(N(document));
    }

    public final String G() {
        Map map = this.i;
        if (map != null) {
            return (String) map.get(SiteExtractLog.INFO_COOKIE);
        }
        return null;
    }

    public final List H(String str) {
        List t = gz8.t(str, I());
        String G = G();
        if (oq7.h(G)) {
            t.add(new HttpHeader(HttpHeader.KEY_COOKIE, G));
        }
        return t;
    }

    public final String I() {
        String str;
        Map map = this.i;
        if (map != null) {
            str = (String) map.get("userAgent");
        } else {
            str = null;
        }
        if (str == null) {
            return "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
        }
        return str;
    }

    public final String J(String str) {
        return gz8.C(str, H("http://animeflv.net/"));
    }

    public final String K(String str, String str2) {
        return gz8.C(str, H(str2));
    }

    public final String L(String str, String str2, String str3, Pattern[] patternArr) {
        int length = patternArr.length;
        Matcher matcher = null;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            matcher = patternArr[i2].matcher(str3);
            if (matcher.find()) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            return matcher.group(1);
        }
        throw new ExtractException("match failed, " + str + ", " + str2 + ", " + str3);
    }

    public final List M(JSONObject jSONObject, Map map) {
        List O;
        JSONArray jSONArray = jSONObject.getJSONArray("SUB");
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String string = jSONArray.getJSONObject(i2).getString("code");
            if (string != null && string.length() > 0 && string.startsWith("http") && (O = O(string, map)) != null && !O.isEmpty()) {
                return O;
            }
        }
        la2 la2Var = new la2();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("body", jSONObject.toString());
        la2Var.c(linkedHashMap);
        throw new ExtractException("not find video download url", la2Var);
    }

    public final List N(Document document) {
        String html = document.html();
        Matcher matcher = j.matcher(html);
        if (matcher.find()) {
            return M(new JSONObject(matcher.group(1)), null);
        }
        la2 la2Var = new la2();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("body", html);
        la2Var.c(linkedHashMap);
        throw new ExtractException("not find video download url", la2Var);
    }

    public final List O(String str, Map map) {
        if (str.contains("redirector.php")) {
            try {
                str = Q(str);
            } catch (Exception unused) {
            }
        }
        List a2 = this.h.a(str, map);
        if (a2 != null && !a2.isEmpty()) {
            Iterator it2 = a2.iterator();
            while (it2.hasNext()) {
                if (!D((DownloadInfo) it2.next())) {
                    it2.remove();
                }
            }
            return a2;
        }
        return null;
    }

    public final String P(String str, String str2, Pattern[] patternArr) {
        try {
            return L(str, str2, J(str2), patternArr);
        } catch (Exception e2) {
            throw new ExtractException("request failed:" + str + ", " + str2 + ", " + e2.getMessage(), e2);
        }
    }

    public final String Q(String str) {
        String J = J(str);
        Matcher matcher = m.matcher(J);
        if (matcher.find()) {
            return matcher.group(1);
        }
        Matcher matcher2 = n.matcher(J);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        throw new ExtractException("extracted failed,s1.animeflv.net/redirector.php source page maybe had been changed;" + J);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    @Override // o.kc7, o.in8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.snaptube.video.videoextractor.model.VideoInfo b(java.net.URI r12, java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.video.videoextractor.impl.b.b(java.net.URI, java.util.Map):com.snaptube.video.videoextractor.model.VideoInfo");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        this.i = map;
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setTitle(uw3.d(document, "meta[property=og:title]", "content"));
        videoInfo.setThumbnail(uw3.c(document, "meta[property=og:image]", "content"));
        F(videoInfo, document);
        videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(30L));
        tq1.p(map);
        return videoInfo;
    }
}
