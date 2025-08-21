package o;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class aa7 {
    public final f77 a;
    public final String b;
    public final List c;

    public aa7(f77 f77Var, String str, List list) {
        this.a = f77Var;
        this.b = str;
        this.c = list;
    }

    public static aa7 a(JSONObject jSONObject) {
        String optString = jSONObject.optString("callbackId", null);
        f77 h = f77.h(jSONObject);
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("platforms");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getString(i));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return new aa7(h, optString, arrayList);
    }
}
