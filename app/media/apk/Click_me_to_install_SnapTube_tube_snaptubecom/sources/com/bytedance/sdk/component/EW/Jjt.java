package com.bytedance.sdk.component.EW;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class Jjt {
    private final Map<String, Object> EW = new ConcurrentHashMap();

    private Jjt() {
    }

    public static Jjt EW() {
        return new Jjt();
    }

    public String NP() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.EW.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public Jjt EW(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.EW.put(str, obj);
        }
        return this;
    }
}
