package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class do8 {
    public static final String[] a = {"meta[property=og:title]", "meta[name=title]", "meta[name=twitter:title]"};
    public static final String[] b = {"meta[property=og:image]", "meta[name=twitter:image]"};
    public static final String[] c = {"meta[property=video:duration]", "meta[property=music:duration]"};

    public static void a(VideoInfo videoInfo) {
        if (videoInfo != null) {
            if (videoInfo.getDownloadInfoList() != null) {
                if (!videoInfo.getDownloadInfoList().isEmpty()) {
                    return;
                }
                throw new ExtractException(17, "downloadInfoList is empty");
            }
            throw new ExtractException(17, "downloadInfoList is null");
        }
        throw new ExtractException(17, "VidoeInfo is null");
    }

    public static boolean b(VideoInfo videoInfo) {
        List<DownloadInfo> downloadInfoList;
        if (videoInfo == null || (downloadInfoList = videoInfo.getDownloadInfoList()) == null) {
            return false;
        }
        for (DownloadInfo downloadInfo : downloadInfoList) {
            if (zs4.a(downloadInfo.getMime())) {
                return true;
            }
        }
        return false;
    }

    public static void c(Document document, VideoInfo videoInfo) {
        videoInfo.setTitle(e(document, a));
        videoInfo.setThumbnail(e(document, b));
        videoInfo.setDuration(l51.a(e(document, c)));
    }

    public static VideoInfo d(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("formats");
        String optString = jSONObject.optString("source");
        if (optJSONArray != null && optString != null) {
            ArrayList arrayList = new ArrayList(optJSONArray.length());
            for (int i = 0; i < optJSONArray.length(); i++) {
                DownloadInfo j = tq1.j(optJSONArray.getJSONObject(i), optString);
                if (tq1.o(j)) {
                    arrayList.add(j);
                }
            }
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.setTitle(jSONObject.optString("title"));
            videoInfo.setThumbnail(jSONObject.optString("thumbnailUrl"));
            videoInfo.setDuration(jSONObject.optInt("durationInSecond"));
            videoInfo.setMetaKey(jSONObject.optString("metaKey"));
            videoInfo.setExtractType(jSONObject.optString("extractorType"));
            videoInfo.setJsMultiFormatParsed(jSONObject.optBoolean("jsMultiFormatParsed"));
            videoInfo.setDownloadInfoList(arrayList);
            return videoInfo;
        }
        return null;
    }

    public static String e(Document document, String[] strArr) {
        String str = null;
        for (String str2 : strArr) {
            str = uw3.d(document, str2, "content");
            if (str != null) {
                break;
            }
        }
        return str;
    }

    public static boolean f(VideoInfo videoInfo) {
        if (videoInfo != null && videoInfo.getDownloadInfoList() != null && !videoInfo.getDownloadInfoList().isEmpty()) {
            return true;
        }
        return false;
    }
}
