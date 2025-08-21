package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class r28 {
    public static DownloadInfo a(String str, String str2, int i) {
        if (h08.b(str)) {
            return null;
        }
        String k = gz8.k(str);
        TikTokCodec tikTokCodec = TikTokCodec.CLASSIC_JPG;
        String alias = tikTokCodec.getAlias();
        if (!h08.b(k)) {
            alias = k.toUpperCase();
        }
        if (i > 0) {
            alias = alias + "-" + i;
        }
        DownloadInfo h = tq1.h(alias, k, str, str2);
        if (i <= 0) {
            alias = "";
        }
        h.setTag(alias);
        h.setMime(tikTokCodec.getMime());
        h.setThumbnail(str);
        return h;
    }

    public static JSONObject b(String str, String str2) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(URLDecoder.decode(str2, "UTF-8")).getJSONObject("props").getJSONObject("pageProps").getJSONObject("itemInfo").getJSONObject("itemStruct");
                if (jSONObject != null) {
                    return jSONObject;
                }
                throw new ExtractException(6, str + ":parse itemStruct is null from props failed");
            } catch (JSONException e) {
                throw new ExtractException(9, str + ":parse itemStruct from props failed ", e);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new ExtractException(6, str + ":decode json error for ", e2);
        }
    }

    public static JSONObject c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("SharingVideoModule").getJSONObject("videoData").getJSONObject("itemInfo").getJSONObject("itemStruct");
            if (jSONObject != null) {
                return jSONObject;
            }
            throw new ExtractException(6, "parse itemStruct is null from SharingVideoModule failed");
        } catch (JSONException e) {
            throw new ExtractException(9, "parse itemStruct from SharingVideoModule failed ", e);
        }
    }

    public static String d(JSONObject jSONObject) {
        return e(jSONObject, null);
    }

    public static String e(JSONObject jSONObject, JSONObject jSONObject2) {
        String optString = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
        if (h08.b(optString) && jSONObject2 != null) {
            optString = ss3.o(jSONObject2, "shareMeta", CampaignEx.JSON_KEY_DESC);
        }
        if (h08.b(optString)) {
            String optString2 = jSONObject.optString("id");
            if (h08.b(optString2)) {
                optString2 = String.valueOf(System.currentTimeMillis());
            }
            optString = String.format("TikTok video:%s", optString2);
        }
        return oq7.k(optString, 200);
    }

    public static VideoInfo f(JSONObject jSONObject, String str) {
        int i;
        DownloadInfo g;
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setTitle(d(jSONObject));
        ArrayList arrayList = new ArrayList();
        JSONObject optJSONObject = jSONObject.optJSONObject("music");
        if (optJSONObject != null && (g = g(videoInfo, optJSONObject, str)) != null) {
            arrayList.add(g);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("video");
        if (optJSONObject2 != null) {
            DownloadInfo h = h(videoInfo, optJSONObject2, str, true);
            if (h != null) {
                arrayList.add(h);
            }
            if (kn8.j().d().k() || h == null) {
                su0.b(arrayList, h(videoInfo, optJSONObject2, str, false));
            }
        }
        if (arrayList.isEmpty()) {
            if (jSONObject.optBoolean("isContentClassified")) {
                i = 103;
            } else {
                i = 6;
            }
            throw new ExtractException(i, "parse video & music failed from itemStruct");
        }
        videoInfo.setDownloadInfoList(arrayList);
        videoInfo.setArtist(ss3.o(jSONObject, "author", "uniqueId"));
        videoInfo.setAvatar(ss3.o(jSONObject, "author", "avatarThumb"));
        return videoInfo;
    }

    public static DownloadInfo g(VideoInfo videoInfo, JSONObject jSONObject, String str) {
        String optString = jSONObject.optString(Format.Fields.PLAY_URL);
        if (h08.b(optString)) {
            return null;
        }
        videoInfo.setDuration(jSONObject.optInt(IntentUtil.DURATION));
        String q = ss3.q(jSONObject, "coverMedium", "coverLarge", "coverThumb");
        videoInfo.setThumbnail(q);
        videoInfo.setArtist(jSONObject.optString("authorName"));
        DownloadInfo b = tq1.b(optString, str, "mp3", TikTokCodec.CLASSIC_MP3);
        b.setThumbnail(q);
        return b;
    }

    public static DownloadInfo h(VideoInfo videoInfo, JSONObject jSONObject, String str, boolean z) {
        String str2;
        if (z) {
            str2 = "playAddr";
        } else {
            str2 = "downloadAddr";
        }
        String optString = jSONObject.optString(str2);
        if (h08.b(optString)) {
            return null;
        }
        videoInfo.setDuration(jSONObject.optInt(IntentUtil.DURATION));
        videoInfo.setThumbnail(jSONObject.optString("cover"));
        return tq1.b(optString, str, DownloadInfo.EXT_MP4, TikTokCodec.getVideoCodec(z));
    }
}
