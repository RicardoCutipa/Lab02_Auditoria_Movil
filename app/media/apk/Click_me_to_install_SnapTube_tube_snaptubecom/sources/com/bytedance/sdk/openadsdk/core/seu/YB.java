package com.bytedance.sdk.openadsdk.core.seu;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB {
    public static void EW(String str, int i, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.dZO.EW(i);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            UtC.EW Uo = utC.Uo();
            if (Uo != null) {
                jSONObject.put("tpl_id", Uo.bTk());
                if ("Web".equals(str)) {
                    if (Uo.Wd()) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (utC.uZU() != null) {
                jSONObject.put("tpl_id", utC.uZU().EW());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", "v3");
                }
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.Wd.lc.EW().EW(com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW(EW(str3)).lc(str4).oA(utC != null ? utC.xU() : "").NP(i).NP(jSONObject.toString()).bTk(str2));
    }

    private static int EW(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c = 3;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 7;
            case 2:
                return 3;
            case 3:
                return 8;
            case 4:
                return 2;
            default:
                return 5;
        }
    }
}
