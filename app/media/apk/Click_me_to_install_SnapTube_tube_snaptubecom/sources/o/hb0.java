package o;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import io.intercom.android.sdk.models.Part;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class hb0 extends kc7 {
    public hb0() {
        super("bsky.app", "^/profile/([\\w.:-]+)/post/(\\w+)(?:/.*)?(?:\\?.*)?$");
    }

    public final void A(JSONObject jSONObject, VideoInfo videoInfo, String str) {
        JSONArray k = ss3.k(jSONObject, "embed", "images");
        if (!ss3.g(k)) {
            ArrayList arrayList = new ArrayList(k.length());
            String str2 = null;
            for (int i = 0; i < k.length(); i++) {
                String q = ss3.q(k.getJSONObject(i), "fullsize", "thumb");
                if (!h08.b(q)) {
                    arrayList.add(m(str, q));
                    if (str2 == null) {
                        str2 = q;
                    }
                }
            }
            videoInfo.setDownloadInfoList(arrayList);
            videoInfo.setTitle(ss3.o(jSONObject, "record", "text"));
            videoInfo.setThumbnail(str2);
        }
    }

    public final void B(String str, VideoInfo videoInfo, String str2) {
        if (bg4.d(str)) {
            videoInfo.setDownloadInfoList(bg4.f(str));
        } else if (!h08.a(gz8.k(str), "gif")) {
            DownloadInfo c = tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, str2, str, 0L);
            c.setMime(MimeTypes.VIDEO_MP4);
            videoInfo.setDownloadInfoList(Collections.singletonList(c));
        }
    }

    public final void C(JSONObject jSONObject, VideoInfo videoInfo, String str) {
        String o2 = ss3.o(jSONObject, "embed", "playlist");
        if (h08.b(o2)) {
            o2 = ss3.o(jSONObject, "embed", "external", "uri");
        }
        if (!h08.b(o2)) {
            B(o2, videoInfo, str);
            String o3 = ss3.o(jSONObject, "record", "text");
            String o4 = ss3.o(jSONObject, "embed", Format.Fields.THUMBNAIL);
            if (h08.b(o4)) {
                o4 = ss3.o(jSONObject, "embed", "external", "thumb");
            }
            videoInfo.setTitle(o3);
            videoInfo.setThumbnail(o4);
        }
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        VideoInfo videoInfo;
        String uri2 = uri.toString();
        Matcher matcher = Pattern.compile("^/profile/([\\w.:-]+)/post/(\\w+)(?:/.*)?(?:\\?.*)?$").matcher(uri.getPath());
        if (matcher.matches()) {
            try {
                JSONObject jSONObject = new JSONObject(z(matcher.group(1), matcher.group(2)));
                JSONObject l = ss3.l(jSONObject, "thread", Part.POST_MESSAGE_STYLE);
                if (l != null) {
                    videoInfo = new VideoInfo();
                    C(l, videoInfo, uri2);
                    if (!do8.f(videoInfo)) {
                        A(l, videoInfo, uri2);
                    }
                } else {
                    String optString = jSONObject.optString("error");
                    throw new ExtractException(12, "post = null,msg = " + optString);
                }
            } catch (Throwable th) {
                if (!(th instanceof IOException)) {
                    if (!(th instanceof JSONException)) {
                        if (th instanceof ExtractException) {
                            throw th;
                        }
                        throw new ExtractException(0, th.getMessage(), th);
                    }
                    throw new ExtractException(9, "json error", th);
                }
                throw new ExtractException(14, th.getMessage());
            }
        } else {
            videoInfo = null;
        }
        if (do8.f(videoInfo)) {
            q(videoInfo, uri2);
            return videoInfo;
        }
        throw new ExtractException(6, "videoInfo is inValid");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        return null;
    }

    public final String z(String str, String str2) {
        return gz8.A("https://public.api.bsky.app/xrpc/app.bsky.feed.getPostThread?" + ("uri=" + URLEncoder.encode(String.format("at://%s/app.bsky.feed.post/%s", str, str2), "UTF-8") + "&depth=0&parentHeight=0"));
    }
}
