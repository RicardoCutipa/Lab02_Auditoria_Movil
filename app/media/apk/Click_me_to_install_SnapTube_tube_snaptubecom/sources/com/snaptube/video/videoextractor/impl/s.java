package com.snaptube.video.videoextractor.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.do8;
import o.h08;
import o.kc7;
import o.ss3;
import o.tq1;
import o.uw3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class s extends kc7 {
    public static final Pattern h = Pattern.compile("stream_data\\s*=\\s*(\\{.*?\\});", 32);

    public s() {
        super("spankbang.com", ".*?/(video|playlist)/.*?");
    }

    private DownloadInfo A(String str, String str2) {
        DownloadInfo c = tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, str, str2, 0L);
        c.setMime(MimeTypes.VIDEO_MP4);
        return c;
    }

    private void D(Document document, VideoInfo videoInfo) {
        String str;
        Element f = uw3.f(document, "main-container");
        if (f == null) {
            f = document.getElementById("inner_content");
        }
        if (f != null) {
            Elements select = f.select("script[type=\"text/javascript\"]");
            if (select != null && !select.isEmpty()) {
                Iterator<Element> it2 = select.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Matcher matcher = h.matcher(it2.next().data());
                        if (matcher.find()) {
                            str = matcher.group(1);
                            break;
                        }
                    } else {
                        str = null;
                        break;
                    }
                }
                if (!h08.b(str)) {
                    try {
                        E(document.baseUri(), videoInfo, new JSONObject(str.replace("'", "\"")));
                        if (do8.f(videoInfo)) {
                            C(document, videoInfo);
                            return;
                        }
                        return;
                    } catch (JSONException e) {
                        throw new ExtractException(6, "dataString parse json error", e);
                    }
                }
                throw new ExtractException(5, "jsonData not found");
            }
            throw new ExtractException(5, "scripts not found");
        }
        throw new ExtractException(5, "mainContainer not found");
    }

    public final boolean B(String str) {
        if (h08.b(str) || str.contains("m3u8")) {
            return false;
        }
        return Pattern.compile("\\b\\d+[pk]\\b").matcher(str).find();
    }

    public final void C(Document document, VideoInfo videoInfo) {
        Element g;
        Element g2 = uw3.g(document, "head");
        if (g2 == null || (g = uw3.g(g2, "title")) == null) {
            return;
        }
        videoInfo.setTitle(g.text());
    }

    public final void E(String str, VideoInfo videoInfo, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : jSONObject.keySet()) {
            Object obj = jSONObject.get(str2);
            if (B(str2) && (obj instanceof JSONArray)) {
                JSONArray jSONArray = (JSONArray) obj;
                if (!ss3.g(jSONArray)) {
                    String optString = jSONArray.optString(0);
                    if (!h08.b(optString)) {
                        arrayList.add(z(str, str2, optString));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            String optString2 = jSONObject.optString("main");
            if (!h08.b(optString2)) {
                arrayList.add(A(str, optString2));
            }
        }
        videoInfo.setDownloadInfoList(arrayList);
        videoInfo.setThumbnail(jSONObject.optString(Format.Fields.THUMBNAIL));
    }

    @Override // o.kc7
    public Map n() {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpRequest.KEY_USE_HOST_APP_REQUEST, Boolean.TRUE);
        return hashMap;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        try {
            if (document != null) {
                VideoInfo videoInfo = new VideoInfo();
                D(document, videoInfo);
                if (do8.f(videoInfo)) {
                    return videoInfo;
                }
                throw new ExtractException(0, "videoInfo is InValid");
            }
            throw new ExtractException(5, "document is null");
        } catch (Exception e) {
            if (e instanceof ExtractException) {
                throw e;
            }
            throw new ExtractException(6, "extractFromDocument error", e);
        }
    }

    public final DownloadInfo z(String str, String str2, String str3) {
        return tq1.e(str2, DownloadInfo.EXT_MP4, str, Collections.singletonList(str3), 0L);
    }
}
