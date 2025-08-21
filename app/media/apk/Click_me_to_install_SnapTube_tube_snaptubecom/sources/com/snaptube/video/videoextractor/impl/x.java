package com.snaptube.video.videoextractor.impl;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.ExtractRuleException;
import com.snaptube.video.videoextractor.SourceNotFoundException;
import com.snaptube.video.videoextractor.impl.xvideos.XVideosCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.do8;
import o.gz8;
import o.h08;
import o.ju3;
import o.kc7;
import o.l51;
import o.oq7;
import o.ss3;
import o.tq1;
import o.uw3;
import o.zb8;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class x extends kc7 {
    public static final Pattern h = Pattern.compile("(var\\s*html5player.*?)</script>", 32);
    public static final Pattern i = Pattern.compile("html5player\\.set([^(]+)\\((.*?)\\);");
    public static final Set j = new HashSet();
    public static final Pattern k = Pattern.compile("/[^#]*#quickies/v/([a-zA-Z0-9]+)(?:[/?#].*)?$");

    public x() {
        super("(xvideos|xvv1deos)", "/(video[\\w.]*|prof-video-click)/.*", "/[^#]*#quickies/v/([a-zA-Z0-9]+)(?:[/?#].*)?$");
        j.addAll(Arrays.asList("VideoUrlHigh", "VideoUrlLow", "ThumbUrl", "VideoTitle"));
    }

    public static void B(VideoInfo videoInfo, Document document) {
        Matcher matcher = h.matcher(document.html());
        if (matcher.find()) {
            JSONObject z = z(matcher.group(1));
            String optString = z.optString("VideoUrlLow");
            String optString2 = z.optString("VideoUrlHigh");
            String optString3 = z.optString("ThumbUrl");
            ArrayList arrayList = new ArrayList();
            if (oq7.i(optString)) {
                arrayList.add(tq1.b(optString, document.baseUri(), DownloadInfo.EXT_MP4, XVideosCodec.MP4_LOW_QUALITY));
            }
            if (oq7.i(optString2)) {
                arrayList.add(tq1.b(optString2, document.baseUri(), DownloadInfo.EXT_MP4, XVideosCodec.MP4_HIGH_QUALITY));
            }
            videoInfo.setDownloadInfoList(arrayList);
            videoInfo.setThumbnail(zb8.f(document.baseUri(), optString3));
            videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(15L));
            return;
        }
        throw new ExtractRuleException("html html elements has changed, the html url is: " + document.baseUri());
    }

    public static boolean D(Document document) {
        String d = uw3.d(document, "meta[name=description]", "content");
        if (d != null && (d.contains("deleted") || d.contains("unavailable"))) {
            return true;
        }
        return false;
    }

    public static JSONObject z(String str) {
        Matcher matcher = i.matcher(str);
        StringBuilder sb = new StringBuilder("{");
        boolean z = false;
        boolean z2 = true;
        while (matcher.find()) {
            String group = matcher.group(1);
            if (j.contains(group)) {
                if (!z2) {
                    sb.append(RequestTimeModel.DELIMITER);
                } else {
                    z2 = false;
                }
                sb.append(String.format("\"%s\": %s", group, matcher.group(2)));
            }
            z = true;
        }
        if (z) {
            sb.append('}');
            return new JSONObject(sb.toString());
        }
        throw new ExtractRuleException(i + "" + str);
    }

    public final VideoInfo A(URI uri, Map map) {
        Matcher matcher = k.matcher(zb8.j(uri));
        if (matcher.matches()) {
            JSONObject l = ss3.l(new JSONObject(gz8.A(C(matcher.group(1)))), "videos", 0);
            if (l != null) {
                String o2 = ss3.o(l, "mp4_url");
                if (h08.b(o2)) {
                    o2 = ss3.o(l, "hls_url");
                }
                if (!h08.b(o2)) {
                    DownloadInfo b = tq1.b(o2, uri.toString(), DownloadInfo.EXT_MP4, XVideosCodec.MP4_HIGH_QUALITY);
                    VideoInfo videoInfo = new VideoInfo();
                    videoInfo.setTitle(ss3.o(l, "display_name"));
                    videoInfo.setThumbnail(ss3.o(l, "thumb_url"));
                    videoInfo.setDownloadInfoList(Collections.singletonList(b));
                    return videoInfo;
                }
                throw new ExtractException(6, "quickies videoUrl is null");
            }
            throw new ExtractException(6, "quickies video tag is null");
        }
        return null;
    }

    public final String C(String str) {
        return String.format("https://www.xvideos.com/quickies-api/load/%s/profile", str);
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        try {
            VideoInfo a = ju3.a(map);
            if (do8.f(a)) {
                return a;
            }
            VideoInfo A = A(uri, map);
            if (do8.f(A)) {
                return A;
            }
            return super.b(uri, map);
        } catch (Exception e) {
            if (uri.getHost().contains("xvideos2.com")) {
                try {
                    return super.b(new URI(uri.toString().replace("xvideos2.com", "xvideos.com")), map);
                } catch (ExtractException e2) {
                    throw e2;
                } catch (IOException e3) {
                    throw e3;
                } catch (Exception e4) {
                    throw new ExtractException("Extract with xvideos2 and xvideos failed!", e4);
                }
            } else if (!(e instanceof ExtractException)) {
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                throw new ExtractException("Extract with xvideos failed!", e);
            } else {
                throw ((ExtractException) e);
            }
        }
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        if (!D(document)) {
            try {
                VideoInfo videoInfo = new VideoInfo();
                videoInfo.setTitle(document.select("#main>h2").first().ownText());
                String h2 = uw3.h(document, "#main .duration");
                if (oq7.i(h2) && h2.charAt(0) == '-') {
                    h2 = h2.substring(1).trim();
                }
                videoInfo.setDuration(l51.a(h2));
                B(videoInfo, document);
                return videoInfo;
            } catch (NullPointerException e) {
                throw new ExtractRuleException("Select the html elements is failure. the url is: " + document.baseUri() + ";===== content is:" + document.toString(), e);
            } catch (JSONException unused) {
                throw new ExtractRuleException("json format has changed. the url is: " + document.baseUri() + ";===== content is:" + document.toString());
            }
        }
        throw new SourceNotFoundException("video source had been deleted, url : " + document.baseUri());
    }

    @Override // o.kc7
    public void t(VideoInfo videoInfo) {
        for (int i2 = 0; i2 < videoInfo.getDownloadInfoList().size(); i2++) {
            DownloadInfo downloadInfo = videoInfo.getDownloadInfoList().get(i2);
            if (h08.b(downloadInfo.getTag())) {
                downloadInfo.setTag(w(downloadInfo, i2));
            }
        }
    }
}
