package o;

import org.json.JSONObject;
/* loaded from: classes2.dex */
public class u57 {
    public final u81 a;

    public u57(u81 u81Var) {
        this.a = u81Var;
    }

    public static v57 a(int i) {
        if (i != 3) {
            jb4 f = jb4.f();
            f.d("Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.");
            return new di1();
        }
        return new b67();
    }

    public o57 b(JSONObject jSONObject) {
        return a(jSONObject.getInt("settings_version")).a(this.a, jSONObject);
    }
}
