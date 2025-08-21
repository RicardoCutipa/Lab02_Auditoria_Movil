package o;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class pc0 implements sg, rc0 {
    public qc0 a;

    public static String b(String str, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // o.rc0
    public void a(qc0 qc0Var) {
        this.a = qc0Var;
        jb4.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // o.sg
    public void onEvent(String str, Bundle bundle) {
        qc0 qc0Var = this.a;
        if (qc0Var != null) {
            try {
                qc0Var.a("$A$:" + b(str, bundle));
            } catch (JSONException unused) {
                jb4.f().k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
