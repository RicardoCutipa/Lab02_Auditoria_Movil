package o;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class hc2 {
    public static final Pattern a = Pattern.compile("data-sjs>(\\{.*?(?:actor_photo|CometFeedStoryDefaultMessageRenderingStrategy).*?\\})</script>");

    public static String a(String str, String str2) {
        String c = c(str2);
        Matcher matcher = a.matcher(str);
        if (matcher.find()) {
            String d = d(matcher.group(1));
            if (!h08.b(d)) {
                return d + " - " + str2;
            }
            return c;
        }
        String f = f(str);
        if (!h08.b(f)) {
            return f + " - " + str2;
        }
        return c;
    }

    public static JSONObject b(JSONObject jSONObject) {
        JSONObject l = ss3.l(jSONObject, AdFbPostKey.ATTACHMENTS, 0, "media", "creation_story", "comet_sections");
        if (l == null) {
            l = ss3.l(jSONObject, "node", "comet_sections", "content", "story", "comet_sections");
        }
        if (l == null) {
            return ss3.l(jSONObject, "video");
        }
        return l;
    }

    public static String c(String str) {
        return "Facebook " + str;
    }

    public static String d(String str) {
        JSONObject b;
        JSONArray jSONArray;
        try {
            try {
                jSONArray = new JSONObject(str).getJSONArray("require").getJSONArray(0).getJSONArray(3).getJSONObject(0).getJSONObject("__bbox").getJSONArray("require");
            } catch (JSONException unused) {
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                if (ss3.f(jSONArray2, "RelayPrefetchedStreamCache") && (b = b(jSONArray2.getJSONArray(3).getJSONObject(1).getJSONObject("__bbox").getJSONObject(DbParams.KEY_CHANNEL_RESULT).getJSONObject("data"))) != null) {
                    return e(b);
                }
            }
            return "";
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String e(JSONObject jSONObject) {
        String o2 = ss3.o(jSONObject, "message", "story", "message", "text");
        if (h08.b(o2)) {
            o2 = ss3.o(jSONObject, "creation_story", "message", "text");
        }
        String o3 = ss3.o(jSONObject, "actor_photo", "story", "actors", 0, "name");
        if (h08.b(o3)) {
            o3 = ss3.o(jSONObject, "context_layout", "story", "comet_sections", "actor_photo", "story", "actors", 0, "name");
        }
        if (h08.b(o3)) {
            o3 = ss3.o(jSONObject, "creation_story", "short_form_video_context", "video_owner", "name");
        }
        return oq7.a(" - ", o3, o2);
    }

    public static String f(String str) {
        String str2;
        String str3;
        Document parse = Jsoup.parse(str);
        Elements select = parse.select("div[role=\"button\"]");
        String str4 = "";
        if (select.isEmpty()) {
            str2 = "";
        } else if (!select.get(0).children().isEmpty()) {
            str2 = select.get(0).child(0).text();
        } else {
            str2 = select.get(0).text();
        }
        if (str2.length() <= 2) {
            str2 = "";
        }
        Elements select2 = parse.select("img[alt]");
        if (select2.size() <= 0) {
            str3 = "";
        } else {
            str3 = select2.get(0).attr("alt");
        }
        if (str3.length() > 2) {
            str4 = str3;
        }
        return oq7.a(" - ", str4, str2);
    }
}
