package o;

import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class mu3 implements ba2 {
    public final boolean a(VideoInfo videoInfo) {
        List<DownloadInfo> downloadInfoList = videoInfo.getDownloadInfoList();
        Iterator<DownloadInfo> it2 = downloadInfoList.iterator();
        while (it2.hasNext()) {
            DownloadInfo next = it2.next();
            String mime = next.getMime();
            String codecStandard = next.getCodecStandard();
            if (g(mime) && !f(codecStandard)) {
                it2.remove();
            }
        }
        for (DownloadInfo downloadInfo : downloadInfoList) {
            if (g(downloadInfo.getMime())) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(VideoInfo videoInfo) {
        for (DownloadInfo downloadInfo : videoInfo.getDownloadInfoList()) {
            if ("JPG".equalsIgnoreCase(downloadInfo.getFormatExt())) {
                return true;
            }
        }
        return false;
    }

    @Override // o.ba2
    public VideoInfo d(PageContext pageContext) {
        JSONObject jSONObject;
        try {
            jSONObject = (JSONObject) pageContext.b("videoInfo");
        } catch (Exception unused) {
        }
        if (jSONObject == null) {
            return null;
        }
        VideoInfo d = do8.d(jSONObject);
        if (!do8.f(d)) {
            return null;
        }
        if (b(d)) {
            h(d, "extract_extra_js_image");
            return d;
        }
        if (pageContext.a("enable_js_video_multi_parse", true) && e(d) && a(d)) {
            h(d, "extract_extra_js_video");
            return d;
        }
        return null;
    }

    public final boolean e(VideoInfo videoInfo) {
        return videoInfo.isJsMultiFormatParsed();
    }

    public final boolean f(String str) {
        if (!h08.b(str) && str.contains("avc1")) {
            return true;
        }
        return false;
    }

    public final boolean g(String str) {
        if (!h08.b(str) && str.contains("video")) {
            return true;
        }
        return false;
    }

    @Override // o.ba2
    public String getType() {
        return "extract_extra_js";
    }

    public final void h(VideoInfo videoInfo, String str) {
        videoInfo.setExtractType(str);
    }
}
