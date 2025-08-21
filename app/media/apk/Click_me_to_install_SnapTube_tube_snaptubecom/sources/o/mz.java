package o;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class mz implements q28 {
    public JSONObject a;
    public String b;

    public mz(JSONObject jSONObject, String str) {
        this.a = jSONObject;
        this.b = str;
    }

    @Override // o.q28
    public boolean b() {
        if (this.a.optInt("aweme_type") == 150) {
            return true;
        }
        return false;
    }

    @Override // o.q28
    public List d() {
        JSONArray optJSONArray;
        JSONObject optJSONObject = this.a.optJSONObject("image_post_info");
        if (optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("images")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
            if (optJSONObject2 != null) {
                su0.b(arrayList, r28.a(l(optJSONObject2, "display_image"), this.b, i));
            }
        }
        return arrayList;
    }

    @Override // o.q28
    public String k() {
        return r28.d(this.a);
    }

    public String l(JSONObject jSONObject, String... strArr) {
        JSONObject m = ss3.m(jSONObject, strArr);
        if (m == null) {
            return null;
        }
        JSONArray optJSONArray = m.optJSONArray("url_list");
        if (ss3.g(optJSONArray)) {
            return null;
        }
        return optJSONArray.optString(0);
    }
}
