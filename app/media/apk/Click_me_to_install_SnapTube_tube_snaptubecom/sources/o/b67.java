package o;

import o.o57;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b67 implements v57 {
    public static o57.a b(JSONObject jSONObject) {
        return new o57.a(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false));
    }

    public static o57.b c(JSONObject jSONObject) {
        return new o57.b(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    public static long d(u81 u81Var, long j, JSONObject jSONObject) {
        if (jSONObject.has("expires_at")) {
            return jSONObject.optLong("expires_at");
        }
        return u81Var.a() + (j * 1000);
    }

    @Override // o.v57
    public o57 a(u81 u81Var, JSONObject jSONObject) {
        o57.b c;
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt3 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            c = c(jSONObject.getJSONObject("session"));
        } else {
            c = c(new JSONObject());
        }
        return new o57(d(u81Var, optInt2, jSONObject), c, b(jSONObject.getJSONObject("features")), optInt, optInt2, optDouble, optDouble2, optInt3);
    }
}
