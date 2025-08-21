package o;

import com.snaptube.extractor.pluginlib.models.Format;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class g28 {
    public String a;
    public int b;
    public int c;
    public int d;

    public g28(String str) {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.a = str;
    }

    public static g28 a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        g28 g28Var = new g28(jSONObject.optString("url"));
        g28Var.b = jSONObject.optInt("width");
        g28Var.c = jSONObject.optInt("height");
        g28Var.d = jSONObject.optInt(Format.Fields.QUALITY);
        return g28Var;
    }

    public int b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.a);
            jSONObject.put("width", this.b);
            jSONObject.put("height", this.c);
            jSONObject.put(Format.Fields.QUALITY, this.d);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public g28(String str, int i) {
        this.b = -1;
        this.c = -1;
        this.a = str;
        this.d = i;
    }
}
