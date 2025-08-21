package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.youtube.ClientConfig;
import com.snaptube.plugin.HostConfigType;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class ka9 {
    public static final ka9 a = new ka9();
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(HttpHeader.KEY_ORIGIN, "https://www.youtube.com");
        linkedHashMap.put(HttpHeader.KEY_REFERER, "https://www.youtube.com");
        linkedHashMap.put("X-YouTube-Client-Name", "1");
        String clientVersion = ClientConfig.YOUTUBEWEB_HTML_PC.getClientVersion();
        cr3.e(clientVersion, "YOUTUBEWEB_HTML_PC.clientVersion");
        linkedHashMap.put("X-YouTube-Client-Version", clientVersion);
        linkedHashMap.put(HttpHeader.KEY_COOKIE, "SOCS=CAE=");
        b = linkedHashMap;
    }

    public final String a() {
        try {
            JSONObject b2 = b();
            Map map = b;
            map.put("Content-Type", "application/json");
            map.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36");
            j73 f = p73.f("https://www.youtube.com/youtubei/v1/visitor_id?prettyPrint=false", map, b2.toString(), null);
            if (f != null && !TextUtils.isEmpty(f.j())) {
                return ts3.h(new JSONObject(f.j()), "responseContext", "visitorData");
            }
            throw new ExtractException(6, "parse visitor data fail");
        } catch (IOException e) {
            throw new ExtractException(14, "request visitor data fail", e);
        } catch (JSONException e2) {
            throw new ExtractException(9, "request visitor data fail", e2);
        }
    }

    public final JSONObject b() {
        ClientConfig clientConfig = ClientConfig.YOUTUBEWEB_HTML_PC;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("clientName", clientConfig.getClientName());
        jSONObject3.put("clientVersion", clientConfig.getClientVersion());
        jSONObject3.put("clientScreen", "WATCH");
        jSONObject3.put("platform", "DESKTOP");
        jSONObject3.put("hl", "en");
        jSONObject3.put("gl", "US");
        jSONObject3.put("utcOffsetMinutes", 0);
        jSONObject2.put(HostConfigType.CLIENT, jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("internalExperimentFlags", new JSONArray());
        jSONObject4.put("useSsl", true);
        jSONObject2.put(AdActivity.REQUEST_KEY_EXTRA, jSONObject4);
        jSONObject.put("context", jSONObject2);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("lockedSafetyMode", false);
        jSONObject.put("user", jSONObject5);
        return jSONObject;
    }
}
