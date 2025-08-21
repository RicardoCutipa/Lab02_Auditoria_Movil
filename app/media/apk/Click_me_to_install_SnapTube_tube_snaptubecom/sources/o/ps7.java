package o;

import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class ps7 {
    public static Subtitle a(JSONObject jSONObject) {
        Subtitle subtitle = new Subtitle();
        subtitle.C(jSONObject.optString("url"));
        subtitle.z(jSONObject.optString("label"));
        subtitle.A(jSONObject.optString("language_code"));
        subtitle.q(Boolean.valueOf(jSONObject.optBoolean("is_auto")));
        subtitle.s(jSONObject.optString("kind"));
        subtitle.B(jSONObject.optInt("type"));
        return subtitle;
    }

    public static JSONObject b(Subtitle subtitle) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", subtitle.i());
        jSONObject.put("label", subtitle.d());
        jSONObject.put("language_code", subtitle.e());
        jSONObject.put("is_auto", subtitle.j());
        jSONObject.put("kind", subtitle.c());
        jSONObject.put("type", subtitle.h());
        return jSONObject;
    }
}
