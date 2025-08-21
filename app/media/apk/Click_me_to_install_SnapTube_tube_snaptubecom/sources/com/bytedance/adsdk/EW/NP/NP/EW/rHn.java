package com.bytedance.adsdk.EW.NP.NP.EW;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class rHn implements com.bytedance.adsdk.EW.NP.NP.EW {
    private final String EW;

    public rHn(String str) {
        this.EW = str;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        Object EW;
        if (map == null || map.size() <= 0 || (EW = EW(this.EW, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return EW;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public String NP() {
        return this.EW;
    }

    public String toString() {
        return "VariableNode [literals=" + this.EW + "]";
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public com.bytedance.adsdk.EW.NP.Zd.oA EW() {
        return com.bytedance.adsdk.EW.NP.Zd.bTk.VARIABLE;
    }

    public Object EW(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return EW(str.split("\\."), 0, jSONObject);
    }

    private Object EW(String[] strArr, int i, JSONObject jSONObject) {
        Object opt;
        if (strArr != null && strArr.length > 0 && i < strArr.length && jSONObject != null) {
            String str = strArr[i];
            int indexOf = str.indexOf("[");
            int indexOf2 = str.indexOf("]");
            if (indexOf >= 0 && indexOf2 >= 0 && indexOf <= indexOf2) {
                String substring = str.substring(0, indexOf);
                try {
                    int parseInt = Integer.parseInt(str.substring(indexOf + 1, indexOf2));
                    Object opt2 = jSONObject.opt(substring);
                    opt = opt2 instanceof JSONArray ? ((JSONArray) opt2).opt(parseInt) : null;
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                opt = jSONObject.opt(str);
            }
            if (i == strArr.length - 1) {
                return opt;
            }
            if (opt instanceof String) {
                try {
                    return EW(strArr, i + 1, new JSONObject((String) opt));
                } catch (JSONException unused2) {
                    return opt;
                }
            } else if (opt instanceof JSONObject) {
                return EW(strArr, i + 1, (JSONObject) opt);
            }
        }
        return null;
    }
}
