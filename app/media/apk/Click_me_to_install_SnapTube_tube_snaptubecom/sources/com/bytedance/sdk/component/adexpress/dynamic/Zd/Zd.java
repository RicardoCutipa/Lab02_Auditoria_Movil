package com.bytedance.sdk.component.adexpress.dynamic.Zd;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    public List<EW> EW;
    public String NP;
    public String Zd;
    public String lc;

    /* loaded from: classes.dex */
    public static class EW {
        public int EW;
        public JSONObject NP;
    }

    public static Zd EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Zd zd = new Zd();
        String optString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(optString);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    EW ew = new EW();
                    ew.EW = optJSONObject.optInt("id");
                    ew.NP = new JSONObject(optJSONObject.optString("componentLayout"));
                    arrayList.add(ew);
                }
            }
        } catch (JSONException unused) {
        }
        zd.EW = arrayList;
        zd.NP = jSONObject.optString("diff_data");
        zd.lc = jSONObject.optString("style_diff");
        zd.Zd = jSONObject.optString("tag_diff");
        return zd;
    }
}
