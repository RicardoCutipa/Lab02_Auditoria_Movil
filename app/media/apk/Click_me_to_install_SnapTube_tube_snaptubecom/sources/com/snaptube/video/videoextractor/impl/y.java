package com.snaptube.video.videoextractor.impl;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.ExtractRuleException;
import com.snaptube.video.videoextractor.SourceNotFoundException;
import com.snaptube.video.videoextractor.impl.xvideos.XVideosCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.do8;
import o.h08;
import o.ju3;
import o.kc7;
import o.l51;
import o.la2;
import o.oq7;
import o.tq1;
import o.uw3;
import o.zb8;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class y extends kc7 {
    public static final Pattern h = Pattern.compile("new\\s*HTML5Player\\s*\\((.+)\\)\\s*;", 32);
    public static final Pattern i = Pattern.compile("'(.*?)'");
    public static final Pattern j = Pattern.compile(".*(xnxx2.com|xnxx.xxx)");
    public static final Pattern k = Pattern.compile(".*(xnxx-arabic.com)");
    public static final Pattern l = Pattern.compile(".*?/search-video/.*?");

    public y() {
        super("(xnxx|txnhh)", "(/video[-\\w]+/.*|/prof-video-click/.*)", ".*?/search-video/.*?");
    }

    public final URI A(Pattern pattern, URI uri) {
        if (uri != null && uri.getHost() != null) {
            String host = uri.getHost();
            Matcher matcher = pattern.matcher(host);
            if (matcher.matches()) {
                return URI.create(uri.toString().replace(host, host.replace(matcher.group(1), "xnxx.com")));
            }
        }
        return uri;
    }

    public final URI B(URI uri) {
        URI A = A(k, uri);
        if (!A.equals(uri)) {
            return A;
        }
        return null;
    }

    public final URI C(URI uri) {
        if (!l.matcher(uri.getPath()).matches()) {
            return uri;
        }
        try {
            return new URI(URLDecoder.decode(uri.toString(), "UTF-8"));
        } catch (URISyntaxException e) {
            throw new ExtractException(1, e.getMessage());
        }
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        VideoInfo a = ju3.a(map);
        if (!do8.f(a)) {
            URI C = C(uri);
            try {
                return super.b(A(j, C), map);
            } catch (Exception e) {
                URI B = B(C);
                if (B != null) {
                    return super.b(B, map);
                }
                throw e;
            }
        }
        return a;
    }

    @Override // com.snaptube.video.videoextractor.impl.a
    public String f() {
        return "(gold|alxnxxsex.com)";
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        if (!x.D(document)) {
            HashMap hashMap = new HashMap();
            hashMap.put("url", document.baseUri());
            hashMap.put("body", document.html());
            la2 la2Var = new la2(hashMap);
            VideoInfo videoInfo = new VideoInfo();
            try {
                do8.c(document, videoInfo);
                String h2 = uw3.h(document, "#video-content-metadata .clock+.value");
                if (h2 == null) {
                    h2 = uw3.h(document, "div[align=left] font:contains(length) font");
                }
                videoInfo.setDuration(l51.a(h2));
                try {
                    x.B(videoInfo, document);
                    e = null;
                } catch (Exception e) {
                    e = e;
                }
                if (e == null) {
                    return videoInfo;
                }
                try {
                    z(videoInfo, document);
                    return videoInfo;
                } catch (Exception e2) {
                    throw new ExtractException("both v3 and v2 parse failed. v3 exception : " + e.toString() + "; v2 exception : " + e2.toString(), la2Var, 6);
                }
            } catch (Throwable th) {
                throw new ExtractException("fail to parse meta info", th, la2Var, 6);
            }
        }
        throw new SourceNotFoundException("url is " + document.baseUri());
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

    public void z(VideoInfo videoInfo, Document document) {
        Matcher matcher = h.matcher(document.html());
        if (matcher.find()) {
            try {
                Matcher matcher2 = i.matcher(matcher.group(1));
                ArrayList arrayList = new ArrayList();
                while (matcher2.find()) {
                    arrayList.add(matcher2.group(1));
                }
                if (arrayList.size() >= 5) {
                    String str = (String) arrayList.get(2);
                    String str2 = (String) arrayList.get(3);
                    String str3 = (String) arrayList.get(4);
                    ArrayList arrayList2 = new ArrayList();
                    if (oq7.i(str)) {
                        arrayList2.add(tq1.b(str, document.baseUri(), DownloadInfo.EXT_MP4, XVideosCodec.MP4_LOW_QUALITY));
                    }
                    if (oq7.i(str2)) {
                        arrayList2.add(tq1.b(str2, document.baseUri(), DownloadInfo.EXT_MP4, XVideosCodec.MP4_HIGH_QUALITY));
                    }
                    videoInfo.setDownloadInfoList(arrayList2);
                    videoInfo.setThumbnail(zb8.f(document.baseUri(), str3));
                }
                videoInfo.setExpires((int) TimeUnit.MINUTES.toSeconds(15L));
                return;
            } catch (Throwable th) {
                throw new ExtractRuleException("url is : " + document.baseUri(), th);
            }
        }
        throw new ExtractRuleException("");
    }
}
