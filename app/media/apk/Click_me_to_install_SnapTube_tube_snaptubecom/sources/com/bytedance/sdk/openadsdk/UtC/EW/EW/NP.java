package com.bytedance.sdk.openadsdk.UtC.EW.EW;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public static boolean EW(Context context, String str, UtC utC) {
        String EW = WDI.EW(utC);
        com.bytedance.sdk.openadsdk.core.Zd.EW(utC, EW, 1, null);
        Intent EW2 = EW(context, str);
        if (!TextUtils.isEmpty(str) && EW2 != null) {
            boolean dZO = WDI.dZO(context);
            HashMap hashMap = new HashMap();
            hashMap.put("url", str);
            if (dZO) {
                WDI.NP NP = WDI.NP(context, EW2);
                if (NP.NP > 0) {
                    try {
                        EW(context, utC, hashMap);
                        hashMap.put("matched_count", Integer.valueOf(NP.NP));
                        ComponentName componentName = NP.EW;
                        if (componentName != null) {
                            EW2.setComponent(componentName);
                        }
                    } catch (Throwable th) {
                        ypP.EW("DeepLinkUtils", th.getMessage());
                    }
                } else {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("intent", EW2.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.Zd.EW(utC, EW, -3, jSONObject);
                    return false;
                }
            }
            try {
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, EW, "open_url_app", hashMap);
                context.startActivity(EW2);
                com.bytedance.sdk.openadsdk.Zd.ypP.EW().EW(hashMap).EW(utC, EW);
                com.bytedance.sdk.openadsdk.Zd.lc.EW("dp_start_act_success", utC, EW, hashMap);
                return true;
            } catch (Throwable th2) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("exception", th2.getMessage());
                    jSONObject2.put("intent", EW2.toString());
                    jSONObject2.put("can_query_install", dZO ? 1 : 0);
                } catch (Exception unused2) {
                }
                com.bytedance.sdk.openadsdk.core.Zd.EW(utC, EW, -4, jSONObject2);
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.Zd.EW(utC, EW, -2, utC.XS().Zd());
        return false;
    }

    private static Intent EW(Context context, String str) {
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th) {
            ypP.EW("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void EW(Context context, UtC utC, Map<String, Object> map) {
        if (utC != null && utC.bv() == 0) {
            map.put("auto_click", Boolean.valueOf(!utC.Zd()));
        }
        map.put("can_query_install", Integer.valueOf(WDI.dZO(context) ? 1 : 0));
    }
}
