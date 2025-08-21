package o;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class ja4 {
    public static final a c = new a(null);
    public final JSONObject a;
    public final String b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final ja4 a(String str, JSONObject jSONObject) {
            cr3.f(str, "name");
            cr3.f(jSONObject, "json");
            return new ja4(str, jSONObject, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ ja4(String str, JSONObject jSONObject, nf1 nf1Var) {
        this(str, jSONObject);
    }

    public final String a() {
        return this.b;
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(DbParams.KEY_CHANNEL_EVENT_NAME, this.b);
        jSONObject.put("properties", this.a);
        return jSONObject;
    }

    public String toString() {
        String jSONObject = b().toString();
        cr3.e(jSONObject, "toJson().toString()");
        return jSONObject;
    }

    public ja4(String str, JSONObject jSONObject) {
        this.b = str;
        this.a = jSONObject;
        for (Map.Entry entry : m87.b.a().entrySet()) {
            Object value = entry.getValue();
            this.a.put((String) entry.getKey(), value);
        }
    }
}
