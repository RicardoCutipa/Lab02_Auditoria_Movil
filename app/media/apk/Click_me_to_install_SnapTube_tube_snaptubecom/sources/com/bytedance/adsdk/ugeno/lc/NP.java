package com.bytedance.adsdk.ugeno.lc;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Zd;
import com.bytedance.adsdk.ugeno.lc.EW;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public static String EW(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (str.startsWith("${") && str.endsWith("}")) {
                    EW lc = Zd.EW().lc();
                    if (lc == null) {
                        return str;
                    }
                    EW.InterfaceC0095EW EW = lc.EW(str.substring(2, str.length() - 1));
                    if (EW == null) {
                        return str;
                    }
                    return (String) EW.EW(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
