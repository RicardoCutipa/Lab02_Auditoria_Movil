package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF {
    private String EW;
    private List<String> NP;

    public oIF(String str) {
        HashMap<String, Object> EW;
        this.EW = "";
        this.NP = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            EW = new HashMap<>();
        } else {
            EW = EW(str);
        }
        try {
            this.EW = (String) EW.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) EW.get("auto_test_hosts"));
            this.NP = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.NP.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("AutoTestModel", e.getMessage());
        }
    }

    public String EW() {
        return this.EW;
    }

    public List<String> NP() {
        return this.NP;
    }

    private static final HashMap<String, Object> EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                hashMap.put(optJSONObject.optString("name"), optJSONObject.optString("value"));
            }
            return hashMap;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }
}
