package com.snaptube.video.videoextractor.impl;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.bg4;
import o.do8;
import o.gz8;
import o.h08;
import o.kc7;
import o.oq7;
import o.ss3;
import o.tq1;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
/* loaded from: classes4.dex */
public class o extends kc7 {
    public static final Pattern h = Pattern.compile("https://www.pinterest.com/pin/(\\d+).*");
    public static final Pattern i = Pattern.compile("^[a-zA-z]+://[a-z]{2}.pinterest.com/pin/(\\d+).*");
    public static final Pattern j = Pattern.compile("https://www.pinterest.com/pin/(.*)--(\\d+).*");
    public static final Pattern k = Pattern.compile("^[a-zA-z]+://[a-z]{2}.pinterest.com/pin/(.*)--(\\d+).*");
    public static final Pattern l = Pattern.compile("https://www.pinterest.com/pin/(\\d+)/(sent|feedback)/?\\?(.*)");
    public static final Pattern m = Pattern.compile("^[a-zA-z]+://[a-z]{2}.pinterest.com/pin/(\\d+)/(sent|feedback)/?\\?(.*)");
    public static final Pattern n = Pattern.compile("<script id=\\\"__PWS_DATA__\\\" type=\\\"application/json\\\">(.*)</script>");

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f494o = Pattern.compile("/pin/(\\d+)");
    public static final String[] p = {"type_resource_api", "type_web"};
    public static final Comparator q = new a();

    /* loaded from: classes4.dex */
    public static class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            return (jSONObject2.getInt("width") * jSONObject2.getInt("height")) - (jSONObject.getInt("width") * jSONObject.getInt("height"));
        }
    }

    /* loaded from: classes4.dex */
    public final class b {
        public String a;
        public int b;
        public String c;

        public b(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }
    }

    public o() {
        this("pinterest.com", "/pin/(\\d+).*", "/pin/(\\d+)/(sent|feedback)/?\\?(.*)", "/pin/(.*)--(\\d+).*");
    }

    private String I(JSONObject jSONObject) {
        String optString = jSONObject.optString("title");
        if (h08.b(optString)) {
            return ss3.o(jSONObject, "closeup_attribution", "full_name");
        }
        return optString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0038 -> B:36:0x0039). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0039 -> B:36:0x0039). Please submit an issue!!! */
    public final VideoInfo A(Document document, Map map) {
        String str;
        Matcher matcher;
        String baseUri = document.baseUri();
        VideoInfo X = X(document, baseUri);
        if (X != null) {
            return X;
        }
        String str2 = null;
        try {
            matcher = j.matcher(baseUri);
            str = matcher.find();
        } catch (Exception unused) {
        }
        if (str != 0) {
            str = matcher.group(1);
            str2 = matcher.group(2);
        } else {
            Matcher matcher2 = k.matcher(baseUri);
            if (matcher2.find()) {
                str = matcher2.group(1);
                str2 = matcher2.group(2);
            }
            str = str2;
        }
        try {
            Matcher matcher3 = h.matcher(baseUri);
            if (matcher3.find()) {
                str2 = matcher3.group(1);
            } else {
                Matcher matcher4 = i.matcher(baseUri);
                if (matcher4.find()) {
                    str2 = matcher4.group(1);
                }
            }
        } catch (Exception unused2) {
        }
        if (str2 != null) {
            try {
                return K(H(document), baseUri, str, str2);
            } catch (JSONException e) {
                throw new ExtractException("json parsed failed:", e);
            }
        }
        throw new ExtractException("cannot get id");
    }

    public final VideoInfo B(URI uri) {
        String str;
        Matcher matcher = f494o.matcher(uri.getPath());
        if (matcher.find()) {
            str = matcher.group(1);
        } else {
            str = null;
        }
        if (!h08.b(str)) {
            List t = gz8.t(v(uri.toString()), x());
            t.add(new HttpHeader("X-Pinterest-PWS-Handler", "www/[username].js"));
            return L(gz8.C(z(str), t), uri, str);
        }
        throw new ExtractException("match pin id fail");
    }

    public final void C(String str, String str2, VideoInfo videoInfo) {
        videoInfo.setDownloadInfoList(Collections.singletonList(F(str2, str)));
    }

    public final JSONObject D(JSONObject jSONObject, String str) {
        return jSONObject.getJSONObject("storyPins").getJSONObject(jSONObject.getJSONObject("pins").getJSONObject(str).getString("story_pin_data_id"));
    }

    public final String E(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String string = jSONArray.getString(i2);
            if (string.contains("originals")) {
                return string;
            }
        }
        return jSONArray.getString(0);
    }

    public final DownloadInfo F(String str, String str2) {
        String k2 = gz8.k(str);
        return tq1.c(k2.toUpperCase(), k2, str2, str, 0L);
    }

    public final VideoInfo G(JSONObject jSONObject, String str) {
        try {
            DownloadInfo F = F(jSONObject.getJSONObject("images").getJSONObject("orig").getString("url"), str);
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.setDownloadInfoList(Collections.singletonList(F));
            return videoInfo;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final JSONObject H(Document document) {
        Element first = document.select("script#initial-state").first();
        if (first != null) {
            try {
                return new JSONObject(first.html());
            } catch (JSONException e) {
                throw new ExtractException("json parsed failed:", e);
            }
        }
        Matcher matcher = n.matcher(document.html());
        if (matcher.find()) {
            try {
                return new JSONObject(matcher.group(1)).getJSONObject("props").getJSONObject("initialReduxState");
            } catch (JSONException e2) {
                throw new ExtractException("json parsed failed:", e2);
            }
        }
        return null;
    }

    public final VideoInfo J(JSONObject jSONObject, String str) {
        try {
            JSONObject N = N(jSONObject);
            if (N == null) {
                N = T(jSONObject);
            }
            if (N == null) {
                return null;
            }
            b R = R(N);
            VideoInfo videoInfo = new VideoInfo();
            if (!bg4.d(R.a)) {
                C(str, R.a, videoInfo);
                videoInfo.setDuration(R.b / 1000);
                videoInfo.setThumbnail(R.c);
                return videoInfo;
            }
            throw new ExtractException(6, "video url is hls from pinData");
        } catch (JSONException unused) {
            return null;
        }
    }

    public final VideoInfo K(JSONObject jSONObject, String str, String str2, String str3) {
        VideoInfo Q = Q(D(jSONObject, str3), str, str3);
        if (oq7.g(str2)) {
            Q.setTitle(str2);
        }
        return Q;
    }

    public final VideoInfo L(String str, URI uri, String str2) {
        return Q(new JSONObject(str).getJSONObject("resource_response").getJSONObject("data"), uri.toString(), str2);
    }

    public final JSONObject M(JSONObject jSONObject) {
        JSONObject P = P(jSONObject);
        if (P == null) {
            return null;
        }
        return S(P, "V_HLSV3_MOBILE");
    }

    public final JSONObject N(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("videos");
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("video_list")) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("V_720P");
    }

    public final JSONObject O(JSONObject jSONObject) {
        JSONObject P = P(jSONObject);
        if (P == null) {
            return null;
        }
        Object opt = P.opt("blocks");
        if (!(opt instanceof JSONArray)) {
            return null;
        }
        Object obj = ((JSONArray) opt).get(0);
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        return S((JSONObject) obj, "V_EXP7");
    }

    public final JSONObject P(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("story_pin_data")) == null) {
            return null;
        }
        Object opt = optJSONObject.opt("pages");
        if (!(opt instanceof JSONArray)) {
            return null;
        }
        Object obj = ((JSONArray) opt).get(0);
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        return (JSONObject) obj;
    }

    public final VideoInfo Q(JSONObject jSONObject, String str, String str2) {
        String I = I(jSONObject);
        if (!oq7.g(I)) {
            str2 = I;
        }
        VideoInfo J = J(jSONObject, str);
        if (J == null) {
            J = G(jSONObject, str);
        }
        if (J != null) {
            J.setTitle(str2);
            return J;
        }
        throw new ExtractException("fail get video info from pinData");
    }

    public final b R(JSONObject jSONObject) {
        return new b(jSONObject.getString("url"), jSONObject.getInt(IntentUtil.DURATION), jSONObject.getString(Format.Fields.THUMBNAIL));
    }

    public final JSONObject S(JSONObject jSONObject, String str) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("video");
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("video_list")) == null) {
            return null;
        }
        return optJSONObject.optJSONObject(str);
    }

    public final JSONObject T(JSONObject jSONObject) {
        JSONObject O = O(jSONObject);
        if (O == null) {
            return M(jSONObject);
        }
        return O;
    }

    public final VideoInfo U(JSONObject jSONObject, String str) {
        String string;
        String string2 = jSONObject.getString("@type");
        VideoInfo videoInfo = new VideoInfo();
        if ("VideoObject".equals(string2)) {
            videoInfo.setDownloadInfoList(Collections.singletonList(F(jSONObject.getString("contentUrl"), str)));
            videoInfo.setTitle(jSONObject.optString("name"));
            videoInfo.setThumbnail(jSONObject.optString("thumbnailUrl"));
        } else {
            Object obj = jSONObject.get(AppearanceType.IMAGE);
            if (obj instanceof JSONArray) {
                string = E((JSONArray) obj);
            } else {
                string = jSONObject.getString(AppearanceType.IMAGE);
            }
            videoInfo.setDownloadInfoList(Collections.singletonList(F(string, str)));
            String optString = jSONObject.optString("headline");
            if (h08.b(optString)) {
                optString = jSONObject.optString("name");
            }
            videoInfo.setTitle(optString);
        }
        return videoInfo;
    }

    public final VideoInfo V(URI uri, Map map, String str) {
        if ("type_web".equals(str)) {
            return super.b(uri, map);
        }
        return B(uri);
    }

    public final String W(String str) {
        try {
            Matcher matcher = l.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
            Matcher matcher2 = m.matcher(str);
            if (matcher2.find()) {
                return matcher2.group(1);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final VideoInfo X(Document document, String str) {
        Element first = document.select("script[data-test-id=video-snippet]").first();
        if (first == null) {
            first = document.select("script[data-test-id=leaf-snippet]").first();
        }
        if (first != null) {
            try {
                return U(new JSONObject(first.data()), str);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        String[] strArr;
        VideoInfo V;
        Exception exc = null;
        for (String str : p) {
            try {
                V = V(uri, map, str);
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
            if (do8.f(V)) {
                V.setExtractType(str);
                return V;
            }
            continue;
        }
        if (!(exc instanceof ExtractException)) {
            if (exc instanceof IOException) {
                throw exc;
            }
            throw new ExtractException("other error", exc);
        }
        throw ((ExtractException) exc);
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        String W = W(document.baseUri());
        if (oq7.h(W)) {
            try {
                return super.b(new URI("https://www.pinterest.com/pin/" + W), map);
            } catch (URISyntaxException e) {
                throw new ExtractException("URISyntaxException ", e);
            }
        }
        return A(document, map);
    }

    @Override // o.kc7
    public String x() {
        return "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
    }

    public final String z(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("field_set_key", "unauth_react_main_pin");
        jSONObject.put("id", str);
        String jSONObject2 = new JSONObject().put("options", jSONObject).toString();
        return "https://www.pinterest.com/resource/PinResource/get/?data=" + zb8.o(jSONObject2);
    }

    public o(String str, String... strArr) {
        super(str, strArr);
    }
}
