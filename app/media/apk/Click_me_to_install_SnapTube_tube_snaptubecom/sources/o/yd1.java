package o;

import com.snaptube.util.ProductionEnv;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class yd1 implements zg3 {
    @Override // o.zg3
    public void onTrackEvent(String str, JSONObject jSONObject) {
        cr3.f(str, "eventName");
        cr3.f(jSONObject, "properties");
        if (!ProductionEnv.isLoggable()) {
            return;
        }
        String str2 = "pretty-" + str;
        ProductionEnv.v(str2, "event: " + str + ", action: " + jSONObject.optString("action") + " \n" + jSONObject);
    }
}
