package o;

import com.google.android.exoplayer2.offline.DownloadRequest;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class s69 extends kc7 {
    public final Pattern h;

    public s69() {
        super("youporn.com", "/(?:watch|embed)/(\\d+)(?:/[^/?#&]+)?/?(?:[?#].*)?");
        this.h = Pattern.compile("/(?:watch|embed)/(\\d+)(?:/[^/?#&]+)?/?(?:[?#].*)?");
    }

    public final List A(String str, String str2) {
        String A = gz8.A(str2);
        if (!h08.b(A)) {
            JSONArray jSONArray = new JSONArray(A);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                String optString = optJSONObject.optString("videoUrl");
                int optInt = optJSONObject.optInt(Format.Fields.QUALITY);
                String optString2 = optJSONObject.optString(SnaptubeAdModel.KEY_FORMAT);
                if (!h08.b(optString)) {
                    DownloadInfo c = tq1.c(optInt + "P", str, optString2, optString, 0L);
                    c.setMime(MimeTypes.VIDEO_MP4);
                    c.setFormatExt(DownloadInfo.EXT_MP4);
                    arrayList.add(c);
                }
            }
            return arrayList;
        }
        throw new ExtractException(9, "formatJson is null");
    }

    public final List B(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String downloadUrl = ((DownloadInfo) it2.next()).getDownloadUrl();
                if (!h08.b(downloadUrl) && downloadUrl.contains(".m3u8")) {
                    List f = bg4.f(downloadUrl);
                    if (!f.isEmpty()) {
                        arrayList.add(f.get(0));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // o.kc7
    public URI l(URI uri) {
        Matcher matcher = this.h.matcher(uri.getPath());
        if (matcher.find()) {
            try {
                return new URI(String.format("https://www.youporn.com/watch/%s", matcher.group(1)));
            } catch (URISyntaxException unused) {
                return uri;
            }
        }
        return uri;
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        return null;
    }

    @Override // o.kc7
    public VideoInfo p(String str, String str2, Map map) {
        List<DownloadInfo> A;
        String s = ss3.s(str, "playervars:", false);
        if (!h08.b(s)) {
            JSONObject jSONObject = new JSONObject(s);
            JSONArray k = ss3.k(jSONObject, "mediaDefinitions");
            if (!ss3.g(k)) {
                VideoInfo videoInfo = new VideoInfo();
                String z = z(k, DownloadInfo.EXT_MP4);
                if (h08.b(z)) {
                    z = z(k, DownloadRequest.TYPE_HLS);
                }
                if (!h08.b(z)) {
                    if (bg4.d(z)) {
                        A = B(bg4.f(z));
                    } else {
                        A = A(str2, z);
                    }
                    videoInfo.setDownloadInfoList(A);
                    if (do8.f(videoInfo)) {
                        videoInfo.setThumbnail(ss3.o(jSONObject, CampaignEx.JSON_KEY_IMAGE_URL));
                        videoInfo.setTitle(ss3.o(jSONObject, IntentUtil.VIDEO_TITLE));
                        videoInfo.setDuration(mc5.a(ss3.o(jSONObject, "video_duration")));
                        return videoInfo;
                    }
                    throw new ExtractException(9, "videoInfo is null");
                }
                throw new ExtractException(6, "videoUrl not found");
            }
            throw new ExtractException(6, "mediaDefinitions is empty");
        }
        throw new ExtractException(6, "playervars not found");
    }

    @Override // o.kc7
    public void r(List list) {
        super.r(list);
        list.add(new HttpHeader(HttpHeader.KEY_COOKIE, "age_verified=1"));
    }

    public final String z(JSONArray jSONArray, String str) {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (h08.a(str, jSONObject.optString(SnaptubeAdModel.KEY_FORMAT))) {
                return ss3.o(jSONObject, "videoUrl");
            }
        }
        return null;
    }
}
