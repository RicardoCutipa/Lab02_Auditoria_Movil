package com.snaptube.video.videoextractor.impl;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.library.request.PubnativeAsset;
import o.do8;
import o.h08;
import o.kc7;
import o.la2;
import o.oq7;
import o.ss3;
import o.tq1;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class k extends kc7 {
    public static final Pattern h = Pattern.compile("<script.*?>\\s*?var\\s*?pageData\\s*?=\\s*?(\\{.*?\\})\\s*?</script>");
    public static final Pattern i = Pattern.compile("/p/\\w{8}");
    public static final Pattern j = Pattern.compile("<script>.*?window\\.__INITIAL_STATE__=.*?(\\{.*\\}).*?</script>");

    /* loaded from: classes4.dex */
    public static class b {
        public static final b b = new b();
        public final List a;

        public b() {
            ArrayList arrayList = new ArrayList(1);
            this.a = arrayList;
            arrayList.add(d.b);
            arrayList.add(c.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0055 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0008 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String c(java.lang.String r9, java.util.Map r10, java.util.List r11) {
            /*
                r8 = this;
                java.util.List r0 = r8.a
                java.util.Iterator r0 = r0.iterator()
                r1 = 0
                r2 = r1
            L8:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L7e
                java.lang.Object r3 = r0.next()
                com.snaptube.video.videoextractor.impl.k$e r3 = (com.snaptube.video.videoextractor.impl.k.e) r3
                org.json.JSONObject r4 = r3.b(r10)
                if (r4 == 0) goto L3c
                java.lang.String r5 = "photoId"
                java.lang.String r5 = r4.optString(r5)     // Catch: java.lang.Exception -> L3a
                java.lang.String r6 = com.snaptube.video.videoextractor.impl.k.e.a(r3)     // Catch: java.lang.Exception -> L3a
                java.lang.String r7 = r4.toString()     // Catch: java.lang.Exception -> L3a
                java.lang.String r6 = o.gz8.G(r6, r11, r7)     // Catch: java.lang.Exception -> L3a
                if (r6 != 0) goto L2f
                goto L8
            L2f:
                java.lang.String r3 = r3.c(r5, r6)     // Catch: java.lang.Exception -> L3a
                boolean r4 = o.h08.b(r3)     // Catch: java.lang.Exception -> L3a
                if (r4 != 0) goto L8
                return r3
            L3a:
                r3 = move-exception
                goto L53
            L3c:
                com.snaptube.video.videoextractor.ExtractException r3 = new com.snaptube.video.videoextractor.ExtractException     // Catch: java.lang.Exception -> L3a
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3a
                r5.<init>()     // Catch: java.lang.Exception -> L3a
                java.lang.String r6 = "params error:"
                r5.append(r6)     // Catch: java.lang.Exception -> L3a
                r5.append(r9)     // Catch: java.lang.Exception -> L3a
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L3a
                r3.<init>(r5)     // Catch: java.lang.Exception -> L3a
                throw r3     // Catch: java.lang.Exception -> L3a
            L53:
                if (r2 != 0) goto L8
                boolean r2 = r3 instanceof java.io.IOException
                if (r2 == 0) goto L70
                com.snaptube.video.videoextractor.ExtractException r2 = new com.snaptube.video.videoextractor.ExtractException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r5 = "request failed:"
                r3.append(r5)
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                goto L8
            L70:
                boolean r2 = r3 instanceof org.json.JSONException
                if (r2 == 0) goto L7c
                com.snaptube.video.videoextractor.ExtractException r2 = new com.snaptube.video.videoextractor.ExtractException
                java.lang.String r3 = "parse video url failed!"
                r2.<init>(r3)
                goto L8
            L7c:
                r2 = r3
                goto L8
            L7e:
                if (r2 != 0) goto L81
                return r1
            L81:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.video.videoextractor.impl.k.b.c(java.lang.String, java.util.Map, java.util.List):java.lang.String");
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends e {
        public static final c b = new c();

        public c() {
            super("https://hotvideo.kwai.com/rest/o/w/share/pwa/feed");
        }

        @Override // com.snaptube.video.videoextractor.impl.k.e
        public JSONObject b(Map map) {
            String str = (String) map.get("photoId");
            if (str != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("photoId", str);
                return jSONObject;
            }
            return null;
        }

        @Override // com.snaptube.video.videoextractor.impl.k.e
        public String c(String str, String str2) {
            JSONArray optJSONArray;
            JSONObject optJSONObject;
            if (str2 != null && str != null && (optJSONArray = new JSONObject(str2).optJSONArray("feeds")) != null && optJSONArray.length() != 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                    if (optJSONObject2 != null && str.equals(optJSONObject2.optString("photo_id"))) {
                        JSONArray optJSONArray2 = optJSONObject2.optJSONArray("main_mv_urls");
                        if (optJSONArray2 == null || optJSONArray2.length() == 0 || (optJSONObject = optJSONArray2.optJSONObject(0)) == null) {
                            return null;
                        }
                        return optJSONObject.optString("url");
                    }
                }
            }
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public static class d extends e {
        public static final d b = new d();

        public d() {
            super("https://m.kwai.com/rest/o/w/photo/get");
        }

        @Override // com.snaptube.video.videoextractor.impl.k.e
        public JSONObject b(Map map) {
            String str = (String) map.get("userId");
            String str2 = (String) map.get("photoId");
            String str3 = (String) map.get("cc");
            if (str != null && str2 != null && str3 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("authorId", str);
                jSONObject.put("photoId", str2);
                jSONObject.put("shareChannel", str3);
                return jSONObject;
            }
            return null;
        }

        @Override // com.snaptube.video.videoextractor.impl.k.e
        public String c(String str, String str2) {
            return new JSONObject(str2).getJSONObject("data").getString("mp4Url");
        }
    }

    /* loaded from: classes4.dex */
    public static abstract class e {
        public final String a;

        public abstract JSONObject b(Map map);

        public abstract String c(String str, String str2);

        public e(String str) {
            this.a = str;
        }
    }

    public k() {
        this("(?:.*\\.)?(?:kwai.com|m.kwaiapps.com|kwai-pro.com|snackvideo.com|kwai-video.com)", "(/old)?/photo\\/\\d+\\/\\d+\\?.*", ".*userId=\\d{15}&photoId=\\d{19}&.*", "/p/\\w{8}");
    }

    public final VideoInfo A(Document document) {
        Element elementById = document.getElementById("VideoObject");
        if (elementById == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(elementById.data());
        String optString = jSONObject.optString("contentUrl");
        if (oq7.g(optString)) {
            return null;
        }
        String o2 = ss3.o(jSONObject, "thumbnailUrl", 0);
        DownloadInfo a2 = tq1.a(optString, o2, document.baseUri(), DownloadInfo.EXT_MP4);
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(Collections.singletonList(a2));
        videoInfo.setTitle(jSONObject.optString(PubnativeAsset.DESCRIPTION));
        videoInfo.setThumbnail(o2);
        videoInfo.setArtist(ss3.o(jSONObject, "creator", "mainEntity", "name"));
        videoInfo.setExtractType("script_video_object");
        return videoInfo;
    }

    public final String B(Map map) {
        Object obj = map.get("origin_url");
        Object obj2 = map.get(SiteExtractLog.INFO_COOKIE);
        if (obj instanceof String) {
            String str = (String) obj;
            int indexOf = str.indexOf("?");
            if (indexOf != -1) {
                Map m = zb8.m(str.substring(indexOf + 1));
                if (m != null) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(new HttpHeader(HttpHeader.KEY_REFERER, str));
                    if ((obj2 instanceof String) && !h08.b((CharSequence) obj2)) {
                        linkedList.add(new HttpHeader(SiteExtractLog.INFO_COOKIE, (String) obj2));
                    }
                    linkedList.add(new HttpHeader("Content-Type", "application/json;charset=UTF-8"));
                    try {
                        return b.b.c(str, m, linkedList);
                    } catch (ExtractException e2) {
                        throw e2;
                    } catch (Exception e3) {
                        throw new ExtractException("extract failed", e3);
                    }
                }
                throw new ExtractException("No url or cookie:" + obj + ", " + obj2);
            }
            throw new ExtractException("invalid url");
        }
        return null;
    }

    public final VideoInfo C(Document document) {
        JSONObject jSONObject;
        boolean z = false;
        Matcher matcher = j.matcher(document.html());
        if (matcher.find()) {
            try {
                jSONObject = new JSONObject(matcher.group(1)).getJSONObject("initData");
            } catch (JSONException e2) {
                e2.printStackTrace();
                jSONObject = null;
            }
            if (jSONObject == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray k = ss3.k(jSONObject, "galleryInfo", "galleryPictures");
            if (k != null) {
                for (int i2 = 0; i2 < k.length(); i2++) {
                    String o2 = ss3.o(k.getJSONObject(i2), "pictureCdnUrls", 0, "url");
                    if (!oq7.g(o2)) {
                        arrayList.add(tq1.a(o2, o2, document.baseUri(), "image-" + i2));
                    }
                }
            }
            String optString = jSONObject.optString("mp4Url");
            String optString2 = jSONObject.optString("poster");
            if (!oq7.g(optString)) {
                arrayList.add(tq1.a(optString, optString2, document.baseUri(), DownloadInfo.EXT_MP4));
            }
            if (arrayList.isEmpty() && !oq7.g(optString2)) {
                arrayList.add(tq1.a(optString2, optString2, document.baseUri(), AppearanceType.IMAGE));
            }
            if (!arrayList.isEmpty()) {
                VideoInfo videoInfo = new VideoInfo();
                videoInfo.setDownloadInfoList(arrayList);
                if (arrayList.size() > 1) {
                    z = true;
                }
                videoInfo.setMultiMedia(z);
                videoInfo.setThumbnail(optString2);
                videoInfo.setTitle(jSONObject.optString("title"));
                videoInfo.setExtractType("initial_state");
                videoInfo.setSource(this.g);
                return videoInfo;
            }
        }
        return null;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = null;
        try {
            videoInfo = z(document, map);
            e = null;
        } catch (Exception e2) {
            e = e2;
        }
        if (videoInfo == null) {
            if (e == null) {
                e = new ExtractException("parse kwai dowload url error");
            }
            if (e instanceof ExtractException) {
                ExtractException extractException = (ExtractException) e;
                la2 extractInfo = extractException.getExtractInfo();
                if (extractInfo == null || extractInfo.b() == null) {
                    extractInfo = new la2();
                    extractInfo.c(new LinkedHashMap());
                    extractException.setExtractInfo(extractInfo);
                }
                extractInfo.b().put("url", document.baseUri());
                extractInfo.b().put("body", document.html());
                throw extractException;
            }
            la2 la2Var = new la2();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("url", document.baseUri());
            linkedHashMap.put("body", document.html());
            la2Var.c(linkedHashMap);
            throw new ExtractException(e.getClass().getSimpleName(), e, la2Var);
        }
        return videoInfo;
    }

    @Override // o.kc7
    public String x() {
        return "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
    }

    @Override // o.kc7
    public boolean y(String str) {
        return i.matcher(str).find();
    }

    public VideoInfo z(Document document, Map map) {
        String attr;
        JSONObject jSONObject;
        Elements select = document.select("video");
        String str = "";
        if (select == null) {
            attr = "";
        } else {
            attr = select.attr("src");
        }
        if (select != null) {
            str = select.attr("poster");
        }
        if (oq7.g(attr)) {
            attr = document.select("head>meta[property=og:video:url]").attr("content");
        }
        if (oq7.g(str)) {
            str = document.select("head>meta[property=og:image]").attr("content");
        }
        String attr2 = document.select("head>meta[property=og:title]").attr("content");
        if (oq7.g(attr)) {
            Matcher matcher = h.matcher(document.html());
            if (matcher.find()) {
                try {
                    jSONObject = new JSONObject(matcher.group(1)).getJSONObject("video");
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    attr = jSONObject.optString("mp4Url");
                    if (oq7.g(attr)) {
                        attr = jSONObject.optString("src");
                    }
                    if (oq7.g(str)) {
                        try {
                            str = jSONObject.optJSONArray("coverUrls").optString(0);
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (oq7.g(str)) {
                        str = jSONObject.optString("poster");
                    }
                } else {
                    throw new ExtractException("parse 'var pageData' error");
                }
            }
        }
        if (oq7.g(attr)) {
            VideoInfo A = A(document);
            if (do8.f(A)) {
                return A;
            }
        }
        if (oq7.g(attr)) {
            VideoInfo C = C(document);
            if (do8.f(C)) {
                return C;
            }
        }
        if (oq7.g(attr)) {
            attr = B(map);
        }
        String str2 = attr;
        if (!oq7.g(str2)) {
            DownloadInfo c2 = tq1.c(DownloadInfo.EXT_MP4.toUpperCase(), DownloadInfo.EXT_MP4, document.baseUri(), str2, 0L);
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.setDownloadInfoList(Collections.singletonList(c2));
            videoInfo.setThumbnail(str);
            videoInfo.setTitle(attr2);
            return videoInfo;
        }
        throw new ExtractException("cannot get video url");
    }

    public k(String str, String... strArr) {
        super(str, strArr);
    }
}
