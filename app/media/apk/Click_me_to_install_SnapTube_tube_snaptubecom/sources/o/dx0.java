package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.OfficialStatus;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class dx0 extends nd7 {
    public static final Pattern a = Pattern.compile("<script.*?>\\s*?window\\.__INIT_PROPS__\\s*?=\\s*?(\\{.*?\\})\\s*?</script>");
    public static final Pattern b = Pattern.compile("<script.*?RENDER_DATA.*?>(%7B.*?videoData%22%3A.*?%7D)</script>");
    public static final Pattern c = Pattern.compile("<script[^>]+\\bid=[\\\"\\']__NEXT_DATA__[^>]+>\\s*(\\{.+?\\})\\s*</script>");
    public static final Pattern d = Pattern.compile("<script.id=\\\"SIGI_STATE\\\".type=\\\"application/json\\\">(.*)</script>");
    public static final Pattern e = Pattern.compile("<script.id=\\\"__UNIVERSAL_DATA_FOR_REHYDRATION__\\\".type=\\\"application/json\\\">(.*)</script>");
    public static final Pattern f = Pattern.compile("<script.id=\\\"api-data\\\".type=\\\"application/json\\\">\\W*?(.*)\\W*?</script>");
    public static final Pattern g = Pattern.compile("/@[^/]*/photo/\\d+.*");
    public static final String[] h = {"parse_universal_data", "parse_sigi_state"};
    public static final String[] i = {"\\/v\\/\\d+\\.html.*", ".*/(?:video|photo)/\\d+/?.*", "(?:/t)?/(?!notfound)\\w+/?"};

    public static VideoInfo j(String str, String str2, String str3) {
        Matcher matcher = c.matcher(str3);
        if (matcher.find()) {
            return r28.f(r28.b(str, matcher.group(1)), str2);
        }
        return null;
    }

    public static VideoInfo k(String str, String str2, String str3) {
        Matcher matcher = b.matcher(str3);
        if (matcher.find()) {
            return r28.f(r28.b(str, matcher.group(1)), str2);
        }
        return null;
    }

    public static VideoInfo m(String str, String str2) {
        String str3;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object obj;
        String str4;
        JSONArray optJSONArray;
        Matcher matcher = a.matcher(str2);
        String str5 = null;
        if (!matcher.find()) {
            return null;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(matcher.group(1));
            Iterator<String> keys = jSONObject3.keys();
            while (true) {
                if (keys.hasNext()) {
                    str3 = keys.next();
                    if (str3.endsWith(":id")) {
                        break;
                    }
                } else {
                    str3 = null;
                    break;
                }
            }
            if (!h08.b(str3)) {
                jSONObject = jSONObject3.getJSONObject(str3).getJSONObject("videoData").getJSONObject("itemInfos");
                jSONObject2 = jSONObject.getJSONObject("video");
            } else {
                jSONObject = null;
                jSONObject2 = null;
            }
            if (jSONObject != null && jSONObject2 != null) {
                JSONArray optJSONArray2 = jSONObject2.optJSONArray("urls");
                if (optJSONArray2 != null && optJSONArray2.length() != 0) {
                    obj = optJSONArray2.opt(optJSONArray2.length() - 1);
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str4 = obj.toString();
                } else {
                    str4 = null;
                }
                if (str4 != null && str4.length() != 0) {
                    String upperCase = DownloadInfo.EXT_MP4.toUpperCase();
                    VideoInfo videoInfo = new VideoInfo();
                    videoInfo.setDownloadInfoList(Collections.singletonList(tq1.c(upperCase, DownloadInfo.EXT_MP4, str4, str, 0L)));
                    JSONArray optJSONArray3 = jSONObject.optJSONArray("covers");
                    if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                        str5 = optJSONArray3.optString(optJSONArray3.length() - 1);
                    }
                    if ((str5 == null || str5.length() == 0) && (optJSONArray = jSONObject.optJSONArray("coversOrigin")) != null && optJSONArray.length() > 0) {
                        str5 = optJSONArray.optString(optJSONArray.length() - 1);
                    }
                    videoInfo.setThumbnail(str5);
                    String optString = jSONObject.optString("text");
                    if (optString == null || optString.length() == 0) {
                        String optString2 = jSONObject.optString("id");
                        if (optString2 == null || optString2.length() == 0) {
                            optString2 = String.valueOf(System.currentTimeMillis());
                        }
                        optString = String.format("TikTok video:%s", optString2);
                    }
                    videoInfo.setTitle(optString);
                    JSONObject optJSONObject = jSONObject2.optJSONObject("videoMeta");
                    if (optJSONObject != null) {
                        videoInfo.setDuration(optJSONObject.optInt(IntentUtil.DURATION));
                    }
                    return videoInfo;
                }
                throw new ExtractException(6, "get tiktok download url error");
            }
            throw new ExtractException(6, "parse 'window.__INIT_PROPS__' with null");
        } catch (JSONException e2) {
            throw new ExtractException(9, "parse 'window.__INIT_PROPS__' with error", e2);
        }
    }

    public static VideoInfo n(String str, String str2) {
        Matcher matcher = d.matcher(str2);
        if (matcher.find()) {
            return r28.f(r28.c(matcher.group(1)), str);
        }
        return null;
    }

    public static void o(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int optInt = jSONObject.optInt("statusCode");
        String optString = jSONObject.optString("statusMsg");
        if (h08.b(optString)) {
            optString = jSONObject.optString("statusMessage");
        }
        ha2 e2 = kn8.j().e();
        if (optInt != 0 && e2.c() == null) {
            e2.g(OfficialStatus.b(String.valueOf(optInt), optString));
        }
    }

    public static void p(String str) {
        if (kn8.j().e().c() != null) {
            return;
        }
        Matcher matcher = f.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            if (!h08.b(group)) {
                o(new JSONObject(group.trim()).optJSONObject("videoDetail"));
            }
        }
    }

    public static JSONObject q(String str) {
        JSONObject jSONObject = null;
        try {
            jSONObject = ss3.b(new JSONObject(str).getJSONObject("__DEFAULT_SCOPE__"), "webapp.reflow.video.detail", "webapp.video-detail");
            jSONObject.getJSONObject("itemInfo").getJSONObject("itemStruct");
            return jSONObject;
        } catch (JSONException e2) {
            o(jSONObject);
            throw new ExtractException(9, "parse itemStruct from webapp.video.detail failed", e2);
        }
    }

    @Override // o.nd7
    public VideoInfo b(PageContext pageContext) {
        String h2 = zb8.h(pageContext.i());
        if (!i() && !h08.b(h2) && g.matcher(h2).matches()) {
            throw new ExtractException(1, "web can not extract photo");
        }
        return super.b(pageContext);
    }

    @Override // o.nd7
    public String d() {
        return "extract_web_common";
    }

    @Override // o.nd7
    public VideoInfo e(PageContext pageContext, String str, String str2) {
        return h(pageContext, str, d());
    }

    @Override // o.nd7
    public j73 g(PageContext pageContext, String str) {
        return gz8.v(pageContext, kn8.j().f());
    }

    public VideoInfo h(PageContext pageContext, String str, String str2) {
        String[] strArr;
        String i2 = pageContext.i();
        LinkedList linkedList = new LinkedList();
        VideoInfo videoInfo = null;
        for (String str3 : h) {
            try {
                videoInfo = r(str3, i2, str);
                if (videoInfo != null && do8.f(videoInfo)) {
                    videoInfo.setExtractType(str2 + ":" + str3);
                    break;
                }
            } catch (Exception e2) {
                linkedList.add(e2);
            }
        }
        if (do8.f(videoInfo)) {
            return videoInfo;
        }
        p(str);
        throw ja2.c(ja2.b(linkedList), 0, i2, str);
    }

    public boolean i() {
        return true;
    }

    public final VideoInfo l(String str, String str2) {
        Matcher matcher = e.matcher(str2);
        if (matcher.find()) {
            return f(new ls3(q(matcher.group(1)), str), str);
        }
        throw new ExtractException(6, "parse_universal_data: data not found");
    }

    public final VideoInfo r(String str, String str2, String str3) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1549321101:
                if (str.equals("parse_window_init")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1156048854:
                if (str.equals("parse_universal_data")) {
                    c2 = 1;
                    break;
                }
                break;
            case -796853977:
                if (str.equals("parse_render_data")) {
                    c2 = 2;
                    break;
                }
                break;
            case 1043304170:
                if (str.equals("parse_next_data")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1933998166:
                if (str.equals("parse_sigi_state")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return m(str2, str3);
            case 1:
                return l(str2, str3);
            case 2:
                return k(str, str2, str3);
            case 3:
                return j(str, str2, str3);
            case 4:
                return n(str2, str3);
            default:
                return null;
        }
    }
}
