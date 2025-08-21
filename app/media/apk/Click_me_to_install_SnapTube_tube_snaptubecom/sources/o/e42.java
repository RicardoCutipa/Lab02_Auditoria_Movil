package o;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
/* loaded from: classes4.dex */
public class e42 extends kc7 {
    public e42() {
        super("eporner.com", ".*?(/video-).*?", ".*?/dload/.*?\\.mp4.*?");
    }

    public static String D(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 8;
            sb.append(E(Long.parseLong(str.substring(i, Math.min(i2, str.length())), 16), 36));
            i = i2;
        }
        return sb.toString();
    }

    public static String E(long j, int i) {
        String z = z(i);
        StringBuilder sb = new StringBuilder();
        int length = z.length();
        if (j == 0) {
            return String.valueOf(z.charAt(0));
        }
        while (j > 0) {
            long j2 = length;
            sb.insert(0, z.charAt((int) (j % j2)));
            j /= j2;
        }
        return sb.toString();
    }

    public static String z(int i) {
        if (i > 0) {
            if (i <= 62) {
                return "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".substring(0, i);
            }
            throw new ExtractException(6, "Base " + i + " exceeds table length 62");
        }
        throw new ExtractException(6, "Base must be greater than 0");
    }

    public final VideoInfo A(URI uri) {
        String uri2 = uri.toString();
        DownloadInfo c = tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, uri2, uri2, 0L);
        c.setMime(MimeTypes.VIDEO_MP4);
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(Collections.singletonList(c));
        videoInfo.setTitle(L(uri2));
        return videoInfo;
    }

    public final DownloadInfo B(String str, String str2, String str3) {
        DownloadInfo e = tq1.e(str2, DownloadInfo.EXT_MP4, str, Collections.singletonList(str3), 0L);
        e.setMime(MimeTypes.VIDEO_MP4);
        return e;
    }

    public final String C(String str, String str2) {
        try {
            return ("https://www.eporner.com/xhr/video/" + str) + "?hash=" + D(str2) + "&device=generic&fallback=false";
        } catch (Exception unused) {
            return "";
        }
    }

    public final boolean F(URI uri) {
        if (uri != null && uri.getHost() != null && uri.getPath() != null) {
            return Pattern.compile(".*?/dload/.*?\\.mp4.*?").matcher(uri.getPath()).find();
        }
        return false;
    }

    public final void G(Document document, VideoInfo videoInfo) {
        Element g = uw3.g(document, "video");
        if (g != null) {
            videoInfo.setThumbnail(g.attr("poster"));
        }
    }

    public final void H(String str, VideoInfo videoInfo) {
        String str2;
        Matcher matcher = Pattern.compile("<title>(.+?) - EPORNER").matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        } else {
            str2 = "";
        }
        videoInfo.setTitle(str2);
    }

    public final void I(Document document, String str, VideoInfo videoInfo) {
        String K = K(str);
        if (!h08.b(K)) {
            String html = document.html();
            String M = M(html);
            if (!h08.b(M)) {
                String C = C(K, M);
                if (!h08.b(C)) {
                    try {
                        J(str, new JSONObject(gz8.A(C)), videoInfo);
                        H(html, videoInfo);
                        G(document, videoInfo);
                        return;
                    } catch (JSONException e) {
                        throw new ExtractException(6, "videoJsonString parse json error", e);
                    }
                }
                throw new ExtractException(6, "videoJsonUrl is null, vidHash = " + M);
            }
            throw new ExtractException(6, "vidHash is null");
        }
        throw new ExtractException(1, "videoId is null");
    }

    public final void J(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        if (jSONObject.optBoolean("available", true)) {
            JSONObject l = ss3.l(jSONObject, "sources", DownloadInfo.EXT_MP4);
            if (l != null) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : l.keySet()) {
                    String o2 = ss3.o(l, str2, "src");
                    if (!h08.b(o2)) {
                        arrayList.add(B(str, str2, o2));
                    }
                }
                videoInfo.setDownloadInfoList(arrayList);
                return;
            }
            throw new ExtractException(6, "source = null");
        }
        String optString = jSONObject.optString("message");
        throw new ExtractException(6, "not available msg = " + optString);
    }

    public final String K(String str) {
        Matcher matcher = Pattern.compile("/video-(.*?)(?=\\/)").matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }

    public final String L(String str) {
        Matcher matcher = Pattern.compile("([^/]+)\\.mp4").matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "Eporner_" + System.currentTimeMillis();
    }

    public final String M(String str) {
        Matcher matcher = Pattern.compile("hash\\s*[:=]\\s*[\"\\']([\\da-f]{32})").matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        if (F(uri)) {
            return A(uri);
        }
        return super.b(uri, map);
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        try {
            VideoInfo videoInfo = new VideoInfo();
            I(document, document.baseUri(), videoInfo);
            if (do8.f(videoInfo)) {
                return videoInfo;
            }
            throw new ExtractException(0, "videoInfo is InValid");
        } catch (Exception e) {
            if (e instanceof ExtractException) {
                throw e;
            }
            throw new ExtractException(6, "extractFromDocument error", e);
        }
    }
}
