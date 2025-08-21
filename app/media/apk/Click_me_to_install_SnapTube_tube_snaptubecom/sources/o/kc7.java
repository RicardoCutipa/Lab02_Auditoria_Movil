package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public abstract class kc7 extends com.snaptube.video.videoextractor.impl.a {
    public String g;

    public kc7(String str, String... strArr) {
        super(str, strArr);
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        String str;
        URI l = l(uri);
        String uri2 = l.toString();
        this.g = uri2;
        String str2 = (String) map.get(SiteExtractLog.INFO_COOKIE);
        String str3 = (String) map.get("userAgent");
        map.put("origin_url", uri2);
        if (oq7.f(str3)) {
            str3 = x();
        }
        List t = gz8.t(v(uri2), str3);
        if (oq7.h(str2)) {
            t.add(new HttpHeader(HttpHeader.KEY_COOKIE, str2));
        }
        r(t);
        String str4 = null;
        if (y(l.getPath())) {
            try {
                str = gz8.m(l.toString(), t);
            } catch (Throwable unused) {
                str = null;
            }
            if (!h08.b(str)) {
                map.put("origin_url", str);
                uri2 = str;
            }
        }
        j73 z = gz8.z(uri2, t, n());
        if (z != null) {
            str4 = z.j();
            ia2.b(uri2, z.g());
        }
        VideoInfo p = p(str4, uri2, map);
        if (!do8.f(p)) {
            p = o(Jsoup.parse(str4, uri2), map);
        }
        q(p, uri2);
        return p;
    }

    public DownloadInfo m(String str, String str2) {
        DownloadInfo g = tq1.g(str2, str);
        g.setMime("image/jpg");
        g.setFormatExt("JPG");
        return g;
    }

    public Map n() {
        return null;
    }

    public abstract VideoInfo o(Document document, Map map);

    public VideoInfo p(String str, String str2, Map map) {
        return null;
    }

    public void q(VideoInfo videoInfo, String str) {
        if (videoInfo != null && su0.e(videoInfo.getDownloadInfoList())) {
            t(videoInfo);
            String formatExt = videoInfo.getDownloadInfoList().get(0).getFormatExt();
            if (oq7.h(u()) && "mp3".equalsIgnoreCase(formatExt) && str != null) {
                Matcher matcher = Pattern.compile(u()).matcher(str);
                if (matcher.find()) {
                    videoInfo.setMetaKey(String.format("%s_%s", g(), matcher.group(1)));
                }
            }
        }
    }

    public void s(DownloadInfo downloadInfo, int i) {
        downloadInfo.setTag(w(downloadInfo, i));
    }

    public void t(VideoInfo videoInfo) {
        for (int i = 0; i < videoInfo.getDownloadInfoList().size(); i++) {
            s(videoInfo.getDownloadInfoList().get(i), i);
        }
    }

    public String u() {
        return null;
    }

    public String w(DownloadInfo downloadInfo, int i) {
        return tq1.m(downloadInfo, i);
    }

    public String x() {
        return "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    }

    public boolean y(String str) {
        return false;
    }

    public URI l(URI uri) {
        return uri;
    }

    public void r(List list) {
    }

    public String v(String str) {
        return str;
    }
}
