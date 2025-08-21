package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF {
    public static final oIF EW = new oIF(null);
    public static String NP = "";
    public boolean Zd;
    public boolean bTk;
    public String lc;
    public boolean oA;

    public oIF(String str) {
        this.lc = "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js";
        this.Zd = true;
        this.oA = true;
        this.bTk = true;
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("performance_js");
            String optString = optJSONObject.optString("url", "https://sf19-static.i18n-pglstatp.com/obj/ad-pattern-sg/3p_monitor.9db44671.js");
            if (!TextUtils.isEmpty(optString)) {
                this.lc = optString;
            }
            JSONArray optJSONArray = optJSONObject.optJSONArray("execute_time");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.optString(i));
            }
            this.Zd = arrayList.contains("load_finish");
            this.bTk = arrayList.contains("load_fail");
            this.oA = arrayList.contains("load");
        } catch (Exception unused) {
        }
    }
}
