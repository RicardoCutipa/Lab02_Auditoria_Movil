package o;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class k36 implements Cloneable {
    public List a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public k36() {
    }

    public static k36 a(JSONObject jSONObject) {
        k36 k36Var = new k36();
        JSONArray optJSONArray = jSONObject.optJSONArray("urls");
        k36Var.c = jSONObject.optInt("frameHeight");
        k36Var.b = jSONObject.optInt("frameWidth");
        k36Var.d = jSONObject.optInt("totalCount");
        k36Var.f = jSONObject.optInt("framesPerPageX");
        k36Var.g = jSONObject.optInt("framesPerPageY");
        k36Var.e = jSONObject.optInt("durationPerFrame");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList(50);
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.getString(i));
            }
            k36Var.j(arrayList);
        }
        return k36Var;
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.c;
    }

    public int e() {
        return this.b;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.d;
    }

    public List i() {
        return this.a;
    }

    public void j(List list) {
        this.a = list;
    }

    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("frameHeight", c());
            jSONObject.put("frameWidth", e());
            jSONObject.put("durationPerFrame", b());
            jSONObject.put("totalCount", h());
            jSONObject.put("framesPerPageX", f());
            jSONObject.put("framesPerPageY", g());
            JSONArray jSONArray = new JSONArray();
            for (String str : i()) {
                jSONArray.put(str);
            }
            jSONObject.put("urls", jSONArray);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public k36(List list, int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = list;
        this.d = i3;
        this.e = i4;
        this.b = i;
        this.c = i2;
        this.f = i5;
        this.g = i6;
    }
}
