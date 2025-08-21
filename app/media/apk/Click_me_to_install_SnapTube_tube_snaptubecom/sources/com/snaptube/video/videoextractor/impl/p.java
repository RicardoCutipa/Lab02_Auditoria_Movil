package com.snaptube.video.videoextractor.impl;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.bg4;
import o.do8;
import o.gz8;
import o.h08;
import o.kc7;
import o.l51;
import o.oq7;
import o.rq1;
import o.ss3;
import o.su0;
import o.tq1;
import o.uw3;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class p extends kc7 {
    public static final Pattern h = Pattern.compile("flashvars_\\d+\\s*=\\s*(.+\\});");
    public static final Pattern i = Pattern.compile("^/photo/[a-zA-Z0-9]+(\\?.*)?$");
    public static final Pattern j = Pattern.compile("^/shorties/([a-zA-Z0-9]+)(\\?.*)?$");
    public static final Pattern k = Pattern.compile("JSON_SHORTIES\\s*=\\s*(\\[(?=.*?\"videoId\")[\\s\\S]*?]);?\n", 2);

    public p() {
        super("(?:.*\\.)?pornhub", "/view_video.php\\?viewkey=[\\w\\-]+.*", "^/photo/[a-zA-Z0-9]+(\\?.*)?$", "^/shorties/([a-zA-Z0-9]+)(\\?.*)?$");
    }

    private DownloadInfo B(String str, String str2, String str3) {
        if (str2.startsWith("//")) {
            str2 = "http:" + str2;
        }
        return tq1.e(str.toUpperCase(), DownloadInfo.EXT_MP4, str3, Collections.singletonList(str2), 0L);
    }

    public final void A(List list, DownloadInfo downloadInfo) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String alias = ((DownloadInfo) it2.next()).getAlias();
            if (alias != null && alias.equals(downloadInfo.getAlias())) {
                return;
            }
        }
        list.add(downloadInfo);
    }

    public final String C(String str) {
        return str + "P";
    }

    public final List D(Map map, boolean z) {
        String str;
        String str2;
        if (map != null) {
            str = (String) map.get(SiteExtractLog.INFO_COOKIE);
        } else {
            str = null;
        }
        if (!z && map != null && oq7.h((String) map.get("userAgent"))) {
            str2 = (String) map.get("userAgent");
        } else {
            str2 = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
        }
        List t = gz8.t(null, str2);
        if (oq7.h(str)) {
            t.add(new HttpHeader(HttpHeader.KEY_COOKIE, str));
        }
        return t;
    }

    public final void E(String str, List list, JSONArray jSONArray, List list2) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String optString = jSONObject.optString("videoUrl");
            Object obj = jSONObject.get(Format.Fields.QUALITY);
            if (bg4.d(optString) && (obj instanceof JSONArray)) {
                try {
                    z(list, bg4.g(optString, list2));
                    if (!list.isEmpty()) {
                        return;
                    }
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
            String optString2 = jSONObject2.optString("videoUrl");
            if (!P(optString2) && !O(optString2)) {
                if (bg4.d(optString2)) {
                    try {
                        z(list, bg4.g(optString2, list2));
                    } catch (Exception unused2) {
                    }
                } else {
                    Object obj2 = jSONObject2.get(Format.Fields.QUALITY);
                    if ((obj2 instanceof String) && !((String) obj2).isEmpty()) {
                        A(list, B(C(jSONObject2.getString(Format.Fields.QUALITY)), optString2, str));
                    }
                }
            }
        }
    }

    public final void F(String str, List list, List list2, String str2) {
        JSONArray jSONArray = new JSONArray(gz8.C(str2, list2));
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            A(list, B(C(jSONObject.getString(Format.Fields.QUALITY)), jSONObject.optString("videoUrl"), str));
        }
        if (!list.isEmpty() && !gz8.L(((DownloadInfo) list.get(0)).getDownloadUrl(), true, list2)) {
            list.clear();
            throw new ExtractException(102, "mp4Url testUrlReachable fail ");
        }
    }

    public final VideoInfo G(String str, Document document, Map map) {
        Elements elementsByClass = document.getElementsByClass("centerImage");
        if (!elementsByClass.isEmpty()) {
            Elements select = elementsByClass.first().select("img");
            if (!select.isEmpty()) {
                String attr = select.first().attr("src");
                if (!h08.b(attr)) {
                    VideoInfo videoInfo = new VideoInfo();
                    videoInfo.setTitle("pornhub_photo_" + System.currentTimeMillis());
                    videoInfo.setDownloadInfoList(Collections.singletonList(m(str, attr)));
                    return videoInfo;
                }
                throw new ExtractException(6, "img src not found");
            }
            throw new ExtractException(6, "img tag not found");
        }
        throw new ExtractException(6, "centerImage not found");
    }

    public final VideoInfo H(String str, String str2, Map map) {
        String str3;
        Matcher matcher = j.matcher(new URL(str).getPath());
        JSONObject jSONObject = null;
        if (matcher.matches()) {
            str3 = matcher.group(1);
        } else {
            str3 = null;
        }
        Matcher matcher2 = k.matcher(str2);
        if (matcher2.find()) {
            try {
                JSONArray jSONArray = new JSONArray(matcher2.group(1));
                if (!ss3.g(jSONArray)) {
                    if (!h08.b(str3)) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= jSONArray.length()) {
                                break;
                            }
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                            if (str3.equals(jSONObject2.optString("vkey"))) {
                                jSONObject = jSONObject2;
                                break;
                            }
                            i2++;
                        }
                    }
                    if (jSONObject == null) {
                        jSONObject = jSONArray.getJSONObject(0);
                    }
                    return Q(str, jSONObject, map);
                }
                throw new ExtractException(9, "shorties array is empty");
            } catch (JSONException e) {
                throw new ExtractException(9, e.getMessage());
            }
        }
        throw new ExtractException(5, "shorties json not match");
    }

    public final VideoInfo I(URI uri, Map map) {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = (JSONObject) map.get("videoInfo");
            if (jSONObject == null) {
                return null;
            }
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.setTitle(jSONObject.optString("title"));
            videoInfo.setThumbnail(jSONObject.optString("thumbnailUrl"));
            videoInfo.setDuration(l51.a(jSONObject.optString(IntentUtil.DURATION)));
            ArrayList arrayList = new ArrayList();
            boolean optBoolean = jSONObject.optBoolean("isFlashMatch");
            JSONArray optJSONArray = jSONObject.optJSONArray("qualities");
            if (!optBoolean) {
                if (optJSONArray.length() != 1) {
                    return null;
                }
                JSONObject jSONObject2 = optJSONArray.getJSONObject(0);
                String optString = jSONObject2.optString("videoUrl");
                if (!P(optString)) {
                    if ("JPG".equalsIgnoreCase(jSONObject2.optString(Format.Fields.EXT))) {
                        videoInfo.setDownloadInfoList(Collections.singletonList(m(uri.toString(), optString)));
                    } else {
                        K(videoInfo, uri.toString(), optString);
                    }
                    return videoInfo;
                }
                throw new ExtractException("regular expression match html failed");
            }
            L(videoInfo, map, arrayList, optJSONArray, uri.toString());
            R(videoInfo.getDownloadInfoList());
            return videoInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    public void J(VideoInfo videoInfo, Document document, String str, Map map) {
        String d = uw3.d(document, "img.mainImage", "src");
        if (d == null || !d.startsWith("http")) {
            d = uw3.d(document, "img.mainImage", "data-src");
        }
        videoInfo.setThumbnail(d);
        Matcher matcher = h.matcher(document.html());
        if (!matcher.find()) {
            String d2 = uw3.d(document, "div#js-player > video[src]", "src");
            if (P(d2)) {
                if (!"Video is disabled".equals(str)) {
                    if (N(document)) {
                        throw new ExtractException("This page is not available");
                    }
                    throw new ExtractException("regular expression match html failed");
                }
                throw new ExtractException("Video is disabled");
            }
            if (P(videoInfo.getThumbnail())) {
                videoInfo.setThumbnail(uw3.d(document, "div#js-player > img[src]", "src"));
            }
            K(videoInfo, document.baseUri(), d2);
            return;
        }
        L(videoInfo, map, new ArrayList(), new JSONObject(matcher.group(1)).getJSONArray("mediaDefinitions"), document.baseUri());
    }

    public final void K(VideoInfo videoInfo, String str, String str2) {
        String str3;
        Matcher matcher = Pattern.compile("[/_]([0-9]+P)_").matcher(str2);
        if (matcher.find()) {
            str3 = matcher.group(1);
        } else {
            str3 = "480 P";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(B(str3, str2, str));
        videoInfo.setDownloadInfoList(arrayList);
        videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(15L));
    }

    public final void L(VideoInfo videoInfo, Map map, List list, JSONArray jSONArray, String str) {
        List D = D(map, false);
        String M = M(jSONArray);
        if (oq7.h(M)) {
            try {
                F(str, list, D, M);
                videoInfo.setExtractType("extract_media_url");
            } catch (Exception e) {
                e = e;
            }
        }
        e = null;
        if (list.isEmpty()) {
            E(str, list, jSONArray, D);
            videoInfo.setExtractType("extract_hls");
        }
        if (list.isEmpty() && e != null) {
            throw new ExtractException("extract fail", e);
        }
        videoInfo.setDownloadInfoList(list);
        videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(15L));
    }

    public final String M(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String optString = jSONArray.getJSONObject(i2).optString("videoUrl");
            if (O(optString)) {
                return optString;
            }
        }
        return "";
    }

    public final boolean N(Document document) {
        Element g;
        Element f = uw3.f(document, "geoBlocked");
        if (f == null || (g = uw3.g(f, "h1")) == null) {
            return false;
        }
        String text = g.text();
        if (!h08.a(text, "This page is not available") && !h08.b(text)) {
            return false;
        }
        return true;
    }

    public final boolean O(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return new URL(str).getPath().endsWith("get_media");
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean P(String str) {
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    public final VideoInfo Q(String str, JSONObject jSONObject, Map map) {
        JSONArray k2 = ss3.k(jSONObject, "mediaDefinitions");
        if (!ss3.g(k2)) {
            VideoInfo videoInfo = new VideoInfo();
            L(videoInfo, map, new ArrayList(), k2, str);
            videoInfo.setTitle(jSONObject.optString("videoTitle"));
            videoInfo.setThumbnail(jSONObject.optString("imageUrl"));
            return videoInfo;
        }
        throw new ExtractException(9, "shorties mediaArray is empty");
    }

    public final void R(List list) {
        if (su0.d(list)) {
            return;
        }
        Collections.sort(list, new rq1());
    }

    public final URI S(URI uri) {
        return URI.create(uri.toString().replace(uri.getHost(), "www.pornhub.com"));
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        Exception exc;
        String str;
        VideoInfo I = I(uri, map);
        if (do8.f(I)) {
            t(I);
            return I;
        }
        try {
            I = super.b(uri, map);
            exc = null;
        } catch (Exception e) {
            if (e instanceof UnknownHostException) {
                I = super.b(S(uri), map);
            }
            exc = e;
        }
        if (do8.f(I)) {
            return I;
        }
        if (!(exc instanceof ExtractException)) {
            if (exc != null) {
                str = exc.getMessage();
            } else {
                str = "videoInfo is null";
            }
            throw new ExtractException(0, str);
        }
        throw ((ExtractException) exc);
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        if (zb8.k(document.baseUri(), i)) {
            return G(document.baseUri(), document, map);
        }
        VideoInfo videoInfo = new VideoInfo();
        String h2 = uw3.h(document, "h1.floatLeft");
        videoInfo.setTitle(h2);
        videoInfo.setDuration(l51.a(uw3.h(document, "div#videoPlayerPlaceholder div.duration")));
        J(videoInfo, document, h2, map);
        R(videoInfo.getDownloadInfoList());
        return videoInfo;
    }

    @Override // o.kc7
    public VideoInfo p(String str, String str2, Map map) {
        if (zb8.k(str2, j)) {
            return H(str2, str, map);
        }
        return super.p(str, str2, map);
    }

    @Override // o.kc7
    public void r(List list) {
        HttpHeader httpHeader;
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                httpHeader = (HttpHeader) it2.next();
                if (HttpHeader.KEY_COOKIE.equalsIgnoreCase(httpHeader.getName())) {
                    break;
                }
            } else {
                httpHeader = null;
                break;
            }
        }
        if (httpHeader != null) {
            String value = httpHeader.getValue();
            if (value == null) {
                value = "";
            }
            if (value.contains("accessAgeDisclaimerPH")) {
                return;
            }
            StringBuilder sb = new StringBuilder(value);
            if (value.endsWith(";")) {
                sb.append(" ");
                sb.append("accessAgeDisclaimerPH=1; age_verified=1; accessPH=1");
            } else {
                sb.append("; ");
                sb.append("accessAgeDisclaimerPH=1; age_verified=1; accessPH=1");
            }
            httpHeader.setValue(sb.toString());
            return;
        }
        list.add(new HttpHeader(HttpHeader.KEY_COOKIE, "accessAgeDisclaimerPH=1; age_verified=1; accessPH=1"));
    }

    public final void z(List list, List list2) {
        if (list2 != null && list2.size() != 0) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                A(list, (DownloadInfo) it2.next());
            }
        }
    }
}
