package o;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import io.intercom.android.sdk.models.Part;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class r18 extends kc7 {
    public final Pattern h;

    public r18() {
        super("(threads.net|threads.com)", ".*?/(post|t)/.*?", "^/@([^/]+)$");
        this.h = Pattern.compile("data-sjs>(.*?\"edges\".*?)</script>");
    }

    private DownloadInfo B(String str, String str2) {
        DownloadInfo c = tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, str, str2, 0L);
        c.setMime(MimeTypes.VIDEO_MP4);
        return c;
    }

    public final DownloadInfo A(String str, String str2) {
        DownloadInfo g = tq1.g(str2, str);
        g.setMime("image/jpg");
        g.setFormatExt("JPG");
        return g;
    }

    public final boolean C(String str) {
        try {
            URI uri = new URI(str);
            Pattern compile = Pattern.compile("^/@([^/]+)$");
            String path = uri.getPath();
            if (!h08.b(path)) {
                return compile.matcher(path).matches();
            }
            return false;
        } catch (URISyntaxException unused) {
            return false;
        }
    }

    public final DownloadInfo D(String str, JSONObject jSONObject) {
        String o2 = ss3.o(jSONObject, MimeTypes.BASE_TYPE_AUDIO, "audio_src");
        if (!h08.b(o2)) {
            return z(str, o2);
        }
        return null;
    }

    public final void E(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        boolean z = true;
        JSONArray k = ss3.k(jSONObject, "carousel_media");
        if (ss3.g(k)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < k.length(); i++) {
            DownloadInfo G = G(str, k.optJSONObject(i));
            if (G != null) {
                arrayList.add(G);
            }
        }
        videoInfo.setDownloadInfoList(arrayList);
        if (arrayList.size() <= 1) {
            z = false;
        }
        videoInfo.setMultiMedia(z);
    }

    public final DownloadInfo F(String str, JSONObject jSONObject) {
        JSONArray k = ss3.k(jSONObject, "image_versions2", "candidates");
        if (ss3.g(k)) {
            return null;
        }
        for (int i = 0; i < k.length(); i++) {
            String optString = k.optJSONObject(i).optString("url");
            if (!h08.b(optString)) {
                return A(str, optString);
            }
        }
        return null;
    }

    public final DownloadInfo G(String str, JSONObject jSONObject) {
        DownloadInfo O = O(str, jSONObject);
        if (O == null) {
            O = F(str, jSONObject);
        }
        if (O == null) {
            return D(str, jSONObject);
        }
        return O;
    }

    public final void H(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        DownloadInfo G = G(str, jSONObject);
        if (G != null) {
            videoInfo.setDownloadInfoList(Collections.singletonList(G));
        }
    }

    public final void I(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        E(str, jSONObject, videoInfo);
        if (!do8.f(videoInfo)) {
            H(str, jSONObject, videoInfo);
        }
    }

    public final void J(String str, String str2, VideoInfo videoInfo) {
        Elements select = Jsoup.parse(str2, str).select("meta[property=og:image]");
        if (!select.isEmpty()) {
            String attr = select.first().attr("content");
            if (!h08.b(attr)) {
                videoInfo.setDownloadInfoList(Collections.singletonList(A(str, attr)));
            }
        }
    }

    public final void K(JSONObject jSONObject, VideoInfo videoInfo) {
        JSONArray k = ss3.k(jSONObject, "image_versions2", "candidates");
        if (ss3.g(k)) {
            return;
        }
        for (int i = 0; i < k.length(); i++) {
            JSONObject optJSONObject = k.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("url");
                if (!h08.b(optString)) {
                    videoInfo.setThumbnail(optString);
                    return;
                }
            }
        }
    }

    public final void L(JSONObject jSONObject, VideoInfo videoInfo) {
        JSONArray k = ss3.k(jSONObject, "text_post_app_info", "text_fragments", "fragments");
        if (!ss3.g(k)) {
            for (int i = 0; i < k.length(); i++) {
                JSONObject optJSONObject = k.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("plaintext");
                    if (!h08.b(optString)) {
                        videoInfo.setTitle(optString);
                        return;
                    }
                }
            }
        }
    }

    public final void M(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONObject l;
        JSONArray h = ss3.h(jSONObject, "edges");
        if (ss3.g(h) || (l = ss3.l(h, 0, "node", "thread_items", 0, Part.POST_MESSAGE_STYLE)) == null) {
            return;
        }
        I(str, l, videoInfo);
        if (do8.f(videoInfo)) {
            K(l, videoInfo);
            L(l, videoInfo);
        }
    }

    public final void N(String str, String str2, VideoInfo videoInfo) {
        Matcher matcher = this.h.matcher(str2);
        if (matcher.find()) {
            String group = matcher.group(1);
            if (!h08.b(group)) {
                try {
                    M(str, new JSONObject(group), videoInfo);
                    return;
                } catch (JSONException e) {
                    throw new ExtractException(6, "dataString parse json error", e);
                }
            }
            throw new ExtractException(5, "dataString content is empty");
        }
        throw new ExtractException(5, "jsonPattern not find");
    }

    public final DownloadInfo O(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("video_versions");
        if (ss3.g(optJSONArray)) {
            return null;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            String optString = optJSONArray.optJSONObject(i).optString("url");
            if (!h08.b(optString)) {
                return B(str, optString);
            }
        }
        return null;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        return null;
    }

    @Override // o.kc7
    public VideoInfo p(String str, String str2, Map map) {
        try {
            VideoInfo videoInfo = new VideoInfo();
            if (C(str2)) {
                J(str2, str, videoInfo);
            } else {
                N(str2, str, videoInfo);
            }
            if (do8.f(videoInfo)) {
                return videoInfo;
            }
            throw new ExtractException(0, "videoInfo is InValid");
        } catch (Exception e) {
            if (e instanceof ExtractException) {
                throw ((ExtractException) e);
            }
            throw new ExtractException(6, "extractFromHtml error", e);
        }
    }

    public final DownloadInfo z(String str, String str2) {
        DownloadInfo g = tq1.g(str2, str);
        g.setMime("audio/mp3");
        g.setFormatExt(DownloadInfo.ALIAS_MP3);
        return g;
    }
}
