package o;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.IOException;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class gq6 implements ba2 {
    public static final Pattern a = Pattern.compile("stories/(\\d+)/");

    public static boolean e(String str) {
        if (!h08.a(str, "jpg") && !h08.a(str, AppearanceType.IMAGE)) {
            return false;
        }
        return true;
    }

    public static void f(DownloadInfo downloadInfo, String str) {
        if (downloadInfo != null && h08.b(downloadInfo.getMime())) {
            if (e(str)) {
                downloadInfo.setMime("image/jpg");
            } else {
                downloadInfo.setMime(MimeTypes.VIDEO_MP4);
            }
        }
    }

    public final String a(String str) {
        if (!h08.b(str) && !str.startsWith("fb_")) {
            return "fb_" + str;
        }
        return str;
    }

    public final String b(String str) {
        Matcher matcher = a.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return str;
    }

    @Override // o.ba2
    public VideoInfo d(PageContext pageContext) {
        if (pageContext != null && pageContext.i() != null) {
            String i = pageContext.i();
            try {
                String a2 = fq6.a(i, eb2.d(pageContext.d(), "custom_arg"), null);
                if (!h08.b(a2)) {
                    JSONObject jSONObject = new JSONObject(a2);
                    int optInt = jSONObject.optInt("code");
                    if (optInt == 200) {
                        JSONArray jSONArray = jSONObject.getJSONArray(DbParams.KEY_CHANNEL_RESULT);
                        LinkedList linkedList = new LinkedList();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                            String optString = jSONObject2.optString("type");
                            String optString2 = jSONObject2.optString("url");
                            String a3 = a(com.snaptube.video.videoextractor.impl.f.a(optString2, i2));
                            String optString3 = jSONObject2.optString("cover");
                            if (!h08.a(optString, "jpg") && !h08.a(optString, AppearanceType.IMAGE)) {
                                DownloadInfo a4 = tq1.a(optString2, optString3, i, a3);
                                f(a4, optString);
                                linkedList.add(a4);
                            }
                            optString3 = optString2;
                            DownloadInfo a42 = tq1.a(optString2, optString3, i, a3);
                            f(a42, optString);
                            linkedList.add(a42);
                        }
                        if (!linkedList.isEmpty()) {
                            VideoInfo videoInfo = new VideoInfo();
                            videoInfo.setDownloadInfoList(linkedList);
                            videoInfo.setThumbnail(null);
                            videoInfo.setTitle(b(i));
                            videoInfo.setExtractType(getType());
                            return videoInfo;
                        }
                        throw new ExtractException("story api success with no meida!");
                    }
                    throw new ExtractException("snaptube api failed, code is " + optInt);
                }
                throw new ExtractException("story api extract failed");
            } catch (IOException e) {
                throw eb2.f(e, 14, "story api request failed");
            } catch (JSONException unused) {
                throw new ExtractException("story api parse failed");
            }
        }
        throw new ExtractException(1, "url is null");
    }

    @Override // o.ba2
    public String getType() {
        return "extract_story_api";
    }
}
