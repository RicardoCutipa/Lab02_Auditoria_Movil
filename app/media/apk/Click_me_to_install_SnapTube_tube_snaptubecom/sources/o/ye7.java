package o;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.DownloadPartInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
/* loaded from: classes4.dex */
public class ye7 extends kc7 {
    public ye7(String str, String... strArr) {
        super(str, strArr);
    }

    public final List A(String str, String str2) {
        if (str2.contains(".m3u8")) {
            return z(str2);
        }
        return Collections.singletonList(B(str, str2));
    }

    public final DownloadInfo B(String str, String str2) {
        DownloadInfo c = tq1.c(DownloadInfo.ALIAS_MP4, DownloadInfo.EXT_MP4, str, str2, 0L);
        c.setMime(MimeTypes.VIDEO_MP4);
        return c;
    }

    public final String C(DownloadInfo downloadInfo) {
        List<DownloadPartInfo> partList = downloadInfo.getPartList();
        if (su0.d(partList)) {
            return null;
        }
        List<String> urlList = partList.get(0).getUrlList();
        if (su0.d(urlList)) {
            return null;
        }
        return urlList.get(0);
    }

    public final void D(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONArray optJSONArray;
        boolean z = false;
        JSONArray k = ss3.k(jSONObject, "props", "pageProps", "curatedHighlights");
        if (k != null && k.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < k.length(); i++) {
                JSONObject optJSONObject = k.optJSONObject(i);
                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("snapList")) != null && optJSONArray.length() != 0) {
                    arrayList.addAll(K(str, optJSONArray));
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            videoInfo.setDownloadInfoList(arrayList);
            JSONObject optJSONObject2 = k.optJSONObject(0);
            if (optJSONObject2 != null) {
                videoInfo.setThumbnail(ss3.o(optJSONObject2, "thumbnailUrl", "value"));
            }
            if (do8.f(videoInfo)) {
                if (videoInfo.getDownloadInfoList().size() > 1) {
                    z = true;
                }
                videoInfo.setMultiMedia(z);
            }
        }
    }

    public final void E(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        DownloadInfo downloadInfo;
        JSONObject l = ss3.l(jSONObject, "props", "pageProps", "lensDisplayInfo");
        if (l == null) {
            return;
        }
        String optString = l.optString("lensPreviewImageUrl");
        if (!h08.b(optString)) {
            downloadInfo = m(str, optString);
        } else {
            downloadInfo = null;
        }
        if (downloadInfo == null) {
            String optString2 = l.optString("lensPreviewVideoUrl");
            if (!h08.b(optString2)) {
                downloadInfo = B(str, optString2);
            }
        }
        if (downloadInfo == null) {
            return;
        }
        videoInfo.setDownloadInfoList(Collections.singletonList(downloadInfo));
        videoInfo.setTitle(l.optString("lensName"));
    }

    public final void F(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONObject l = ss3.l(jSONObject, "props", "pageProps", "linkPreview");
        if (l == null) {
            return;
        }
        String o2 = ss3.o(l, "twitterImage", "url");
        if (h08.b(o2)) {
            o2 = ss3.o(l, "facebookImage", "url");
        }
        if (h08.b(o2)) {
            return;
        }
        videoInfo.setDownloadInfoList(Collections.singletonList(m(str, o2)));
    }

    public final void G(List list) {
        for (int i = 0; i < list.size(); i++) {
            DownloadInfo downloadInfo = (DownloadInfo) list.get(i);
            String C = C(downloadInfo);
            if (!h08.b(C) && C.contains(".m3u8")) {
                List f = bg4.f(C);
                if (!f.isEmpty()) {
                    downloadInfo.setPartList(((DownloadInfo) f.get(0)).getPartList());
                }
                if (downloadInfo.getMime() != null && downloadInfo.getMime().contains("video/")) {
                    downloadInfo.setTag("SC_VIDEO_MIX_" + downloadInfo.getAlias());
                    downloadInfo.setFormatExt(DownloadInfo.EXT_MP4);
                } else {
                    downloadInfo.setTag("SC_AUDIO_MIX_m4a " + i);
                    downloadInfo.setFormatExt("m4a");
                    downloadInfo.setAlias("m4a");
                    downloadInfo.setMime("audio/m4a");
                }
            }
        }
    }

    public final void H(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONArray optJSONArray;
        DownloadInfo B;
        boolean z = true;
        JSONObject l = ss3.l(jSONObject, "props", "pageProps", "mediaData", "batchMediaShare");
        if (l != null && (optJSONArray = l.optJSONArray("media")) != null && optJSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList(optJSONArray.length());
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("url");
                    if (h08.b(optString)) {
                        return;
                    }
                    if (h08.a(optJSONObject.optString("__typename"), "Image")) {
                        B = m(str, optString);
                    } else {
                        B = B(str, optString);
                    }
                    arrayList.add(B);
                }
            }
            videoInfo.setDownloadInfoList(arrayList);
            if (arrayList.size() <= 1) {
                z = false;
            }
            videoInfo.setMultiMedia(z);
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(0);
            if (optJSONObject2 != null) {
                videoInfo.setThumbnail(optJSONObject2.optString("thumbnailUrl"));
            }
        }
    }

    public final void I(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONObject l = ss3.l(jSONObject, "props", "pageProps", "pageMetadata");
        if (l != null && l.optInt("pageType") == 17) {
            N(str, jSONObject, videoInfo);
            if (!do8.f(videoInfo)) {
                F(str, jSONObject, videoInfo);
            }
        }
    }

    public final void J(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONObject optJSONObject;
        List<DownloadInfo> list;
        JSONObject l = ss3.l(jSONObject, "props", "pageProps", "preselectedStory", "premiumStory");
        if (l == null || (optJSONObject = l.optJSONObject("playerStory")) == null) {
            return;
        }
        String o2 = ss3.o(optJSONObject, "videoTrackUrl", "value");
        if (!h08.b(o2)) {
            list = A(str, o2);
        } else {
            JSONArray optJSONArray = optJSONObject.optJSONArray("snapList");
            if (optJSONArray != null) {
                list = K(str, optJSONArray);
            } else {
                list = null;
            }
        }
        if (su0.d(list)) {
            return;
        }
        videoInfo.setDownloadInfoList(list);
        int j = ss3.j(l, "timestampInSec", "value");
        videoInfo.setThumbnail(ss3.o(optJSONObject, "thumbnailUrl", "value"));
        videoInfo.setDuration(j);
    }

    public final List K(String str, JSONArray jSONArray) {
        DownloadInfo m;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String o2 = ss3.o(optJSONObject, "snapUrls", "mediaUrl");
                if (!h08.b(o2)) {
                    int optInt = optJSONObject.optInt("snapMediaType", -1);
                    if (optInt != 0) {
                        if (optInt != 1) {
                            m = null;
                        } else {
                            m = B(str, o2);
                        }
                    } else {
                        m = m(str, o2);
                    }
                    if (m != null) {
                        m.setThumbnail(ss3.o(optJSONObject, "snapUrls", "mediaPreviewUrl", "value"));
                        arrayList.add(m);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void L(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONArray optJSONArray;
        boolean z = false;
        JSONObject l = ss3.l(jSONObject, "props", "pageProps", "story");
        if (l != null && (optJSONArray = l.optJSONArray("snapList")) != null && optJSONArray.length() != 0) {
            List<DownloadInfo> K = K(str, optJSONArray);
            if (K.isEmpty()) {
                return;
            }
            videoInfo.setDownloadInfoList(K);
            videoInfo.setThumbnail(ss3.o(l, "thumbnailUrl", "value"));
            if (optJSONArray.length() > 1) {
                z = true;
            }
            videoInfo.setMultiMedia(z);
        }
    }

    public final void M(JSONObject jSONObject, VideoInfo videoInfo) {
        if (!h08.b(videoInfo.getTitle())) {
            return;
        }
        String o2 = ss3.o(jSONObject, "props", "pageProps", "pageMetadata", "pageTitle");
        if (h08.b(o2)) {
            String o3 = ss3.o(jSONObject, "props", "pageProps", "mediaData", "batchMediaShare", "id");
            if (h08.b(o3)) {
                o3 = String.valueOf(System.currentTimeMillis());
            }
            o2 = "snapchat " + o3;
        }
        videoInfo.setTitle(o2);
    }

    public final void N(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        JSONObject l = ss3.l(jSONObject, "props", "pageProps", "userProfile", "userInfo");
        if (l == null) {
            return;
        }
        String o2 = ss3.o(l, "bitmoji3d", "avatarImage", "url");
        if (h08.b(o2)) {
            return;
        }
        videoInfo.setDownloadInfoList(Collections.singletonList(m(str, o2)));
    }

    public final void O(Document document, VideoInfo videoInfo) {
        Element elementById = document.getElementById("__NEXT_DATA__");
        if (elementById != null) {
            String data = elementById.data();
            if (!h08.b(data)) {
                try {
                    JSONObject jSONObject = new JSONObject(data);
                    String baseUri = document.baseUri();
                    P(baseUri, jSONObject, videoInfo);
                    if (!do8.f(videoInfo)) {
                        H(baseUri, jSONObject, videoInfo);
                    }
                    if (!do8.f(videoInfo)) {
                        J(baseUri, jSONObject, videoInfo);
                    }
                    if (!do8.f(videoInfo)) {
                        L(baseUri, jSONObject, videoInfo);
                    }
                    if (!do8.f(videoInfo)) {
                        I(baseUri, jSONObject, videoInfo);
                    }
                    if (!do8.f(videoInfo)) {
                        D(baseUri, jSONObject, videoInfo);
                    }
                    if (!do8.f(videoInfo)) {
                        E(baseUri, jSONObject, videoInfo);
                    }
                    if (do8.f(videoInfo)) {
                        M(jSONObject, videoInfo);
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    throw new ExtractException(6, "dataString parse json error", e);
                }
            }
            throw new ExtractException(5, "dataString content is empty");
        }
        throw new ExtractException(6, "__NEXT_DATA__ not find");
    }

    public final void P(String str, JSONObject jSONObject, VideoInfo videoInfo) {
        String optString;
        JSONObject l = ss3.l(jSONObject, "props", "pageProps");
        if (l == null) {
            return;
        }
        JSONObject m = ss3.m(l, "videoMetadata", "lensMetadata");
        if (m == null) {
            m = ss3.l(l, "spotlightStoryMetadata", 0, "videoMetadata");
        }
        if (m == null || (optString = m.optString("contentUrl")) == null) {
            return;
        }
        if (!optString.isEmpty()) {
            videoInfo.setDownloadInfoList(A(str, optString));
            videoInfo.setThumbnail(m.optString("thumbnailUrl"));
            videoInfo.setDuration(m.optInt("durationMs") / 1000);
            return;
        }
        throw new ExtractException(12, "this snap is no longer available");
    }

    @Override // com.snaptube.video.videoextractor.impl.a
    public String f() {
        return "click.snapchat.com";
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        try {
            VideoInfo videoInfo = new VideoInfo();
            O(document, videoInfo);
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

    @Override // o.kc7
    public void s(DownloadInfo downloadInfo, int i) {
        if (downloadInfo.getTag() == null || h08.a(downloadInfo.getTag(), "default")) {
            super.s(downloadInfo, i);
        }
    }

    public final List z(String str) {
        try {
            List f = bg4.f(str);
            G(f);
            return f;
        } catch (IOException e) {
            throw new ExtractException("M3u8Utils parseDownloadInfo error ", e);
        }
    }

    public ye7() {
        super("snapchat.com", ".*?/(t|m|spotlight|o|lens|add|p)/.*?");
    }
}
