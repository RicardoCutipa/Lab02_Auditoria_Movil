package com.snaptube.video.videoextractor.impl;

import com.google.android.exoplayer2.offline.DownloadRequest;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.gz8;
import o.h08;
import o.kc7;
import o.la2;
import o.ss3;
import o.tq1;
import o.uw3;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class r extends kc7 {
    public static final Pattern h = Pattern.compile("poster\\s*:\\s*\"([^\"]+)\"");
    public static final Pattern i = Pattern.compile("duration\\s*:\\s*(\\d+)");

    public r() {
        super("(?:.*\\.)?(?:redtube.com|redtube.net)", "/\\d+");
    }

    public void A(VideoInfo videoInfo, Document document) {
        String str;
        int i2;
        Iterator<Element> it2 = document.getElementsByTag("SCRIPT").iterator();
        while (it2.hasNext()) {
            if (H(videoInfo, document.baseUri(), it2.next().html())) {
                return;
            }
        }
        if (I(videoInfo, document)) {
            return;
        }
        boolean C = C(document);
        HashMap hashMap = new HashMap();
        hashMap.put("url", document.baseUri());
        hashMap.put("body", document.html());
        la2 la2Var = new la2(hashMap);
        if (C) {
            str = "video was removed";
        } else {
            str = "parse html failed";
        }
        if (C) {
            i2 = 12;
        } else {
            i2 = 6;
        }
        throw new ExtractException(str, la2Var, i2);
    }

    public final void B(VideoInfo videoInfo, String str) {
        Matcher matcher = h.matcher(str);
        if (matcher.find()) {
            videoInfo.setThumbnail(zb8.c(matcher.group(1).replaceAll("\\\\", "")));
        }
        Matcher matcher2 = i.matcher(str);
        if (matcher2.find()) {
            videoInfo.setDuration(Integer.parseInt(matcher2.group(1)));
        }
    }

    public final boolean C(Document document) {
        return !document.select("div.removed-video-info").isEmpty();
    }

    public final String D(String str) {
        int indexOf = str.indexOf("mainRoll:");
        if (indexOf < 0) {
            return null;
        }
        return ss3.s(str.substring(indexOf), "mainRoll", false);
    }

    public final void E(String str, JSONObject jSONObject, List list) {
        String format;
        String G = G(jSONObject.getString("videoUrl"));
        String string = jSONObject.getString(Format.Fields.QUALITY);
        String k = gz8.k(G);
        if (string != null && string.length() != 0) {
            format = String.format("%sP %s", string, DownloadInfo.ALIAS_MP4);
        } else {
            format = String.format("%s %s", k.toUpperCase(), " MP4");
        }
        list.add(tq1.e(format, k, str, Collections.singletonList(G), 0L));
    }

    public final void F(String str, String str2, List list) {
        try {
            String A = gz8.A(str2);
            if (A != null) {
                JSONArray jSONArray = new JSONArray(A);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    E(str, jSONArray.getJSONObject(i2), list);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final String G(String str) {
        if (!h08.b(str) && !str.startsWith("http")) {
            return "https://www.redtube.com" + str;
        }
        return str;
    }

    public final boolean H(VideoInfo videoInfo, String str, String str2) {
        try {
            String D = D(str2);
            if (D == null) {
                return false;
            }
            String s = ss3.s(D, "mediaDefinition", true);
            if (h08.b(s)) {
                return false;
            }
            z(videoInfo, new JSONArray(s), str);
            B(videoInfo, D);
            videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(10L));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean I(VideoInfo videoInfo, Document document) {
        Elements select = document.select("#vr-video-player > dl8-video > source");
        if (select.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < select.size(); i2++) {
            String attr = select.get(i2).attr("src");
            arrayList.add(tq1.c(select.get(i2).attr(Format.Fields.QUALITY), gz8.k(attr), document.baseUri(), attr, 0L));
        }
        videoInfo.setDownloadInfoList(arrayList);
        videoInfo.setTitle(uw3.d(document, "meta[property=og:title]", "content"));
        videoInfo.setThumbnail(uw3.d(document, "meta[property=og:image]", "content"));
        return true;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setTitle(uw3.d(document, "meta[property=og:title]", "content"));
        A(videoInfo, document);
        return videoInfo;
    }

    public final void z(VideoInfo videoInfo, JSONArray jSONArray, String str) {
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String optString = jSONObject.optString("videoUrl");
            if (!h08.b(optString)) {
                String G = G(optString);
                if (h08.b(gz8.k(G))) {
                    String string = jSONObject.getString(SnaptubeAdModel.KEY_FORMAT);
                    if (DownloadInfo.EXT_MP4.equalsIgnoreCase(string)) {
                        str2 = G;
                    }
                    DownloadRequest.TYPE_HLS.equals(string);
                } else {
                    E(str, jSONObject, arrayList);
                }
            }
        }
        if (arrayList.isEmpty() && !h08.b(str2)) {
            F(str, str2, arrayList);
        }
        videoInfo.setDownloadInfoList(arrayList);
    }
}
