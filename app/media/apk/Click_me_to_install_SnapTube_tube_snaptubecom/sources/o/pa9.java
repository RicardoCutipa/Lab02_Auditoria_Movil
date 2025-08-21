package o;

import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.sites.Youtube;
import com.snaptube.extractor.pluginlib.youtube.Parser;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class pa9 extends w {
    public static final Pattern d = Pattern.compile("/post/([\\w-]+)/?.*");
    public final Youtube c;

    public pa9(Youtube youtube, Parser parser) {
        super(parser);
        this.c = youtube;
    }

    @Override // o.w, o.kd7
    public /* bridge */ /* synthetic */ ExtractResult a(PageContext pageContext) {
        return super.a(pageContext);
    }

    @Override // o.w
    public ExtractResult b(PageContext pageContext, String str) {
        try {
            return k(pageContext, str, l(pageContext.j()));
        } catch (Exception e) {
            throw ka2.d(e);
        }
    }

    @Override // o.w
    public String c(String str) {
        if (str.startsWith(Format.DOWNLOAD_HTTP)) {
            str = str.replace(Format.DOWNLOAD_HTTP, Format.DOWNLOAD_HTTPS);
        }
        return super.c(str);
    }

    public final Format e(String str, String str2, int i) {
        Format fromSingleUrl = Format.fromSingleUrl(str, str2, "JPG", AppearanceType.IMAGE + i);
        String a = yb8.a(str);
        if (TextUtils.isEmpty(a)) {
            a = "jpg";
        }
        fromSingleUrl.setExt(a);
        fromSingleUrl.setMime("image/jpeg");
        return fromSingleUrl;
    }

    public final String f(String str) {
        return "https://www.youtube.com/watch?v=" + str;
    }

    public final void g(String str, String str2) {
        if (TextUtils.equals(str2, str)) {
            return;
        }
        throw new ExtractException(6, "find error postId");
    }

    public final void h(VideoInfo videoInfo, String str, JSONObject jSONObject) {
        videoInfo.setTitle(Parser.getString(jSONObject.optJSONObject("contentText")));
        videoInfo.setArtist(Parser.getString(jSONObject.optJSONObject("authorText")));
        videoInfo.setSource(str);
    }

    public String i() {
        return "post_extractor";
    }

    @Override // o.kd7
    public boolean isUrlSupported(String str) {
        if (hb9.x(str) && n53.l()) {
            return true;
        }
        return false;
    }

    public final String j(JSONObject jSONObject) {
        int optInt;
        JSONArray e = ts3.e(jSONObject, AppearanceType.IMAGE, "thumbnails");
        String str = null;
        if (ts3.d(e)) {
            return null;
        }
        if (e.length() == 1) {
            return ts3.h(e.optJSONObject(0), "url");
        }
        int i = 0;
        for (int i2 = 0; i2 < e.length(); i2++) {
            JSONObject optJSONObject = e.optJSONObject(i2);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("url");
                if (!TextUtils.isEmpty(optString) && (optInt = optJSONObject.optInt("width")) > i) {
                    i = optInt;
                    str = optString;
                }
            }
        }
        return str;
    }

    public final ExtractResult k(PageContext pageContext, String str, String str2) {
        JSONObject optJSONObject;
        JSONObject f = ts3.f(new JSONObject(str), "contents", "twoColumnBrowseResultsRenderer", "tabs", 0, "tabRenderer", "content", "sectionListRenderer", "contents", 0, "itemSectionRenderer", "contents", 0, "backstagePostThreadRenderer", Part.POST_MESSAGE_STYLE, "backstagePostRenderer");
        if (f != null) {
            g(str2, f.getString("postId"));
            JSONObject jSONObject = f.getJSONObject("backstageAttachment");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("videoRenderer");
            if (optJSONObject2 != null) {
                return n(pageContext, optJSONObject2);
            }
            ArrayList arrayList = new ArrayList();
            JSONObject optJSONObject3 = jSONObject.optJSONObject("postMultiImageRenderer");
            if (optJSONObject3 != null) {
                arrayList.addAll(m(optJSONObject3, pageContext.j()));
            }
            if (arrayList.isEmpty() && (optJSONObject = jSONObject.optJSONObject("backstageImageRenderer")) != null) {
                String j = j(optJSONObject);
                if (!TextUtils.isEmpty(j)) {
                    arrayList.add(e(j, pageContext.j(), 0));
                }
            }
            if (!arrayList.isEmpty()) {
                VideoInfo videoInfo = new VideoInfo();
                videoInfo.setFormats(arrayList);
                videoInfo.setMultiMedia(true);
                videoInfo.setExtractorType(i());
                h(videoInfo, pageContext.j(), f);
                ExtractResult extractResult = new ExtractResult();
                extractResult.r(pageContext);
                extractResult.u(videoInfo);
                return extractResult;
            }
            throw new ExtractException(6, "formatList is empty");
        }
        throw new JSONException("backstagePostRenderer is null");
    }

    public final String l(String str) {
        String str2;
        Matcher matcher = d.matcher(zb8.h(str));
        if (matcher.find()) {
            str2 = matcher.group(1);
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        throw new ExtractException(1, "postId is empty");
    }

    public final List m(JSONObject jSONObject, String str) {
        JSONArray jSONArray = jSONObject.getJSONArray("images");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String j = j(jSONArray.getJSONObject(i).optJSONObject("backstageImageRenderer"));
            if (!TextUtils.isEmpty(j)) {
                arrayList.add(e(j, str, i));
            }
        }
        return arrayList;
    }

    public final ExtractResult n(PageContext pageContext, JSONObject jSONObject) {
        String string = jSONObject.getString(IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
        String j = pageContext.j();
        try {
            pageContext.r(f(string));
            ExtractResult extract = this.c.extract(pageContext, null);
            extract.j().setSource(j);
            return extract;
        } finally {
            pageContext.r(j);
        }
    }
}
