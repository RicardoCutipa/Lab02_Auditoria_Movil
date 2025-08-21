package com.snaptube.video.videoextractor.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.do8;
import o.h08;
import o.ju3;
import o.kc7;
import o.ss3;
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
public class w extends kc7 {
    public static final Pattern i = Pattern.compile(".*?/photos/gallery/.*?");
    public final Pattern h;

    public w() {
        super("(xhamster|xhwide5.com|xhchannel|xhopen|xhaccess|xhsoftware|xhcopy)", ".*?/(videos|moments)/.*?", ".*?/photos/gallery/.*?");
        this.h = Pattern.compile("window.initials=(\\{.*?\\});", 32);
    }

    public static void B(Document document, VideoInfo videoInfo) {
        Element first;
        Elements elementsByTag = document.getElementsByTag("video");
        if (elementsByTag == null || elementsByTag.isEmpty() || (first = elementsByTag.first()) == null) {
            return;
        }
        String attr = first.attr("src");
        if (!h08.b(attr)) {
            videoInfo.setDownloadInfoList(Collections.singletonList(tq1.g(attr, document.baseUri())));
            Element g = uw3.g(document, "amp-frame");
            if (g != null) {
                videoInfo.setTitle(g.attr("title"));
                Element g2 = uw3.g(g, "amp-img");
                if (g2 != null) {
                    videoInfo.setThumbnail(g2.attr("src"));
                }
            }
            videoInfo.setExtractType("video_tag");
        }
    }

    private void D(Document document, VideoInfo videoInfo) {
        Element elementById = document.getElementById("initials-script");
        if (elementById != null) {
            try {
                A(document, videoInfo, elementById);
            } catch (ExtractException e) {
                e = e;
            }
        }
        e = null;
        if (!do8.f(videoInfo)) {
            B(document, videoInfo);
        }
        if (!do8.f(videoInfo) && e != null) {
            throw e;
        }
    }

    public final void A(Document document, VideoInfo videoInfo, Element element) {
        String data = element.data();
        if (!h08.b(data)) {
            Matcher matcher = this.h.matcher(data);
            if (matcher.find()) {
                try {
                    JSONObject jSONObject = new JSONObject(matcher.group(1).trim());
                    if (zb8.k(document.baseUri(), i)) {
                        C(document.baseUri(), videoInfo, jSONObject);
                        return;
                    } else {
                        F(document.baseUri(), videoInfo, jSONObject);
                        return;
                    }
                } catch (JSONException e) {
                    throw new ExtractException(6, "dataString parse json error", e);
                }
            }
            throw new ExtractException(6, "matcher not find");
        }
        throw new ExtractException(4, "initials-script not find");
    }

    public final void C(String str, VideoInfo videoInfo, JSONObject jSONObject) {
        JSONObject l = ss3.l(jSONObject, "photosGalleryModel", "currentPhoto");
        if (l != null) {
            String optString = l.optString("imageURL");
            if (!h08.b(optString)) {
                videoInfo.setDownloadInfoList(Collections.singletonList(m(str, optString)));
                return;
            }
            throw new ExtractException(6, "currentPhoto imageURL is null");
        }
        JSONArray k = ss3.k(jSONObject, "galleryPage", "photoItems");
        if (k != null && k.length() != 0) {
            ArrayList arrayList = new ArrayList(k.length());
            for (int i2 = 0; i2 < k.length(); i2++) {
                String optString2 = k.getJSONObject(i2).optString("imgSrc");
                if (!h08.b(optString2)) {
                    arrayList.add(m(str, optString2));
                }
            }
            if (!arrayList.isEmpty()) {
                videoInfo.setDownloadInfoList(arrayList);
                return;
            }
            throw new ExtractException(6, "photo gallery downloadInfoList is empty");
        }
        throw new ExtractException(6, "photoItems tag is null");
    }

    public final void E(JSONObject jSONObject, VideoInfo videoInfo) {
        JSONObject optJSONObject = jSONObject.optJSONObject("videoEntity");
        if (optJSONObject != null) {
            String optString = optJSONObject.optString("title");
            String optString2 = optJSONObject.optString("thumbBig");
            int optInt = optJSONObject.optInt(IntentUtil.DURATION);
            videoInfo.setTitle(optString);
            videoInfo.setThumbnail(optString2);
            videoInfo.setDuration(optInt);
        }
    }

    public final void F(String str, VideoInfo videoInfo, JSONObject jSONObject) {
        JSONArray k = ss3.k(jSONObject, "xplayerSettings", "sources", "standard", "h264");
        if (k != null && k.length() != 0) {
            videoInfo.setDownloadInfoList(z(str, k));
            videoInfo.setExtractType("initials_script");
            E(jSONObject, videoInfo);
            return;
        }
        throw new ExtractException(6, "sourceArray not found");
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        VideoInfo videoInfo;
        try {
            videoInfo = ju3.a(map);
        } catch (Exception unused) {
            videoInfo = null;
        }
        if (!do8.f(videoInfo)) {
            videoInfo = super.b(uri, map);
        }
        if (videoInfo != null) {
            videoInfo.setSource(uri.toString());
        }
        return videoInfo;
    }

    @Override // com.snaptube.video.videoextractor.impl.a
    public String f() {
        return "(xhamsterlive|xnxxhamster.net|xhamster.tv)";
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

    public final List z(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            Object obj = jSONArray.get(i2);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("url");
                if (h08.c(optString) && optString.endsWith(".mp4")) {
                    DownloadInfo e = tq1.e(jSONObject.optString(Format.Fields.QUALITY), DownloadInfo.EXT_MP4, str, Collections.singletonList(optString), 0L);
                    e.setMime(MimeTypes.VIDEO_MP4);
                    arrayList.add(e);
                }
            }
        }
        return arrayList;
    }
}
