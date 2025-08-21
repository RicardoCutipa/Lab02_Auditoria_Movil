package com.snaptube.video.videoextractor.impl;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.kc7;
import o.tq1;
import o.uw3;
import o.ya4;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class m extends kc7 {
    public static final Pattern h = Pattern.compile("window.__INIT_PROPS__\\s=\\s(\\{\".*:id\":(\\{.*\\})\\})");

    public m() {
        super("(?:.*\\.)?(?:www.musical.ly|share.musemuse.cn)", "/v/[\\w]+.html.*?", "^/[\\w]+/?$");
    }

    public final int A(String str) {
        HttpURLConnection z = z(str);
        z.connect();
        int responseCode = z.getResponseCode();
        if (responseCode == 200) {
            for (Map.Entry<String, List<String>> entry : z.getHeaderFields().entrySet()) {
                if (entry.getKey() != null && entry.getKey().equalsIgnoreCase("Content-Length")) {
                    return Integer.parseInt(entry.getValue().get(0));
                }
            }
            throw new ExtractException("detect video size fail. not find Content-Length");
        }
        throw new ExtractException("detect video size fail. response code: " + responseCode);
    }

    public final void B(VideoInfo videoInfo, Document document, String str) {
        int parseInt;
        LinkedList linkedList = new LinkedList();
        List D = D(str);
        if (D.size() == 1) {
            parseInt = A((String) D.get(0));
        } else {
            parseInt = Integer.parseInt((String) D.get(1));
        }
        linkedList.add(tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, "https://m.tiktok.com/", (String) D.get(0), parseInt));
        videoInfo.setDownloadInfoList(linkedList);
    }

    public final void C(VideoInfo videoInfo, Document document) {
        Matcher matcher = h.matcher(document.html());
        if (matcher.find()) {
            try {
                JSONObject jSONObject = new JSONObject(matcher.group(2));
                videoInfo.setTitle(E(jSONObject));
                String string = jSONObject.getJSONObject("videoData").getJSONObject("itemInfos").getJSONObject("video").getJSONArray("urls").getString(0);
                if (!string.startsWith("http")) {
                    string = "https:" + string;
                }
                B(videoInfo, document, string);
                return;
            } catch (Exception e) {
                throw new ExtractException("video download url is not found", e);
            }
        }
        throw new ExtractException("not match video info");
    }

    public final List D(String str) {
        HttpURLConnection z = z(str);
        z.connect();
        int responseCode = z.getResponseCode();
        Map<String, List<String>> headerFields = z.getHeaderFields();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null && !entry.getValue().isEmpty()) {
                sb.append(entry.getKey() + ": " + entry.getValue().get(0) + "\n");
            }
        }
        ya4.c("%s %s %s", str, Integer.valueOf(responseCode), sb);
        LinkedList linkedList = new LinkedList();
        if (responseCode == 200) {
            linkedList.add(str);
            linkedList.add(z.getHeaderField("Content-Length"));
        } else if (responseCode == 302) {
            linkedList.add(z.getHeaderField("Location"));
        } else {
            throw new ExtractException("un-handle response code");
        }
        return linkedList;
    }

    public final String E(JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject("shareMeta").getString(CampaignEx.JSON_KEY_DESC);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        map.put("userAgent", "Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/46.0.2490.76 Mobile Safari/537.36");
        return super.b(uri, map);
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setThumbnail(uw3.c(document, "meta[property=og:image]", "content"));
        C(videoInfo, document);
        map.put("useGetForVideoSize", Boolean.TRUE);
        return videoInfo;
    }

    public final HttpURLConnection z(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.GET);
        httpURLConnection.addRequestProperty("Connection", "Close");
        httpURLConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/46.0.2490.76 Mobile Safari/537.36");
        httpURLConnection.addRequestProperty(HttpHeader.KEY_REFERER, "https://m.tiktok.com/");
        httpURLConnection.addRequestProperty(HttpHeader.KEY_ACCEPT_ENCODING, "gzip");
        httpURLConnection.addRequestProperty(HttpHeader.KEY_ACCEPT, "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8");
        return httpURLConnection;
    }
}
