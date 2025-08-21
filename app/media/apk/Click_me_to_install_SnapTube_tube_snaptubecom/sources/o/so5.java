package o;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class so5 {
    public final b76 a;
    public final Map b = Collections.synchronizedMap(new HashMap());

    public so5(b76 b76Var) {
        this.a = b76Var;
    }

    public void a(String str, com.google.firebase.remoteconfig.internal.a aVar) {
        JSONObject optJSONObject;
        lg lgVar = (lg) this.a.get();
        if (lgVar == null) {
            return;
        }
        JSONObject f = aVar.f();
        if (f.length() < 1) {
            return;
        }
        JSONObject d = aVar.d();
        if (d.length() < 1 || (optJSONObject = f.optJSONObject(str)) == null) {
            return;
        }
        String optString = optJSONObject.optString("choiceId");
        if (optString.isEmpty()) {
            return;
        }
        synchronized (this.b) {
            try {
                if (optString.equals(this.b.get(str))) {
                    return;
                }
                this.b.put(str, optString);
                Bundle bundle = new Bundle();
                bundle.putString("arm_key", str);
                bundle.putString("arm_value", d.optString(str));
                bundle.putString("personalization_id", optJSONObject.optString("personalizationId"));
                bundle.putInt("arm_index", optJSONObject.optInt("armIndex", -1));
                bundle.putString("group", optJSONObject.optString("group"));
                lgVar.a("fp", "personalization_assignment", bundle);
                Bundle bundle2 = new Bundle();
                bundle2.putString("_fpid", optString);
                lgVar.a("fp", "_fpc", bundle2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
