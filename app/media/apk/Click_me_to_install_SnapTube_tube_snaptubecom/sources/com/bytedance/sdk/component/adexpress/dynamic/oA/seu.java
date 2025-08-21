package com.bytedance.sdk.component.adexpress.dynamic.oA;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class seu {
    public static void EW(String str, JSONObject jSONObject) {
        JSONObject Gx = com.bytedance.sdk.component.adexpress.NP.Gx(str);
        if (Gx == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject optJSONObject = Gx.optJSONObject("values");
        if (optJSONObject == null) {
            return;
        }
        EW(optJSONObject, jSONObject);
    }

    public static String NP(String str, String str2) {
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            if (str.indexOf(46) < 0) {
                str = str + ".png";
            }
            return str2 + "static/images/" + str;
        }
        return EW.EW(str);
    }

    public static JSONObject EW(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject Gx = com.bytedance.sdk.component.adexpress.NP.Gx(str);
        if (Gx == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return EW(jSONObject2, Gx.optJSONObject("themeValues"), jSONObject);
    }

    private static void EW(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static JSONObject EW(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String EW(String str) {
        JSONObject optJSONObject;
        JSONObject Gx = com.bytedance.sdk.component.adexpress.NP.Gx(str);
        if (Gx == null || (optJSONObject = Gx.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString("data");
    }

    public static String EW(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject Gx = com.bytedance.sdk.component.adexpress.NP.Gx(str);
        if (Gx == null || (optJSONObject = Gx.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString(str2);
    }

    public static JSONObject EW(JSONArray jSONArray) {
        JSONObject optJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (optJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("values");
    }
}
