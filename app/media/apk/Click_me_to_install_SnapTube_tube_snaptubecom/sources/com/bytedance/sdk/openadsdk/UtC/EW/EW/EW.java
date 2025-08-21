package com.bytedance.sdk.openadsdk.UtC.EW.EW;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.Zd.ypP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW extends Zd {
    public EW(Context context, UtC utC, String str) {
        super(context, utC, str);
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd, com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public boolean EW() {
        HashMap hashMap;
        if (this.EW == null) {
            return false;
        }
        UtC utC = this.NP;
        if (utC == null || utC.bv() != 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            hashMap.put("dpl_probability_jump", Boolean.valueOf(this.bTk >= 11));
        }
        return EW(this.NP, this.EW.lc(), lc(), this.lc, hashMap);
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd
    public boolean NP() {
        boolean z;
        com.bytedance.sdk.openadsdk.core.Zd.EW(this.NP, this.lc, 1, null);
        if (this.NP.XS() != null) {
            HashMap hashMap = new HashMap();
            UtC utC = this.NP;
            if (utC != null && utC.bv() == 0) {
                if (this.bTk >= 11) {
                    z = true;
                } else {
                    z = false;
                }
                hashMap.put("dpl_probability_jump", Boolean.valueOf(z));
            }
            if (EW(this.NP.XS().EW(), lc(), this.lc, this.NP, hashMap)) {
                return true;
            }
            if (!this.Zd || this.oA.get()) {
                this.Zd = true;
                EW(this.NP, hashMap);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(this.NP, this.lc, "open_fallback_url", hashMap);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.Zd.EW(this.NP, this.lc, -1, null);
        }
        return false;
    }

    public static boolean EW(UtC utC, String str, Context context, String str2, Map<String, Object> map) {
        Intent EW;
        if (utC != null && utC.aKF() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (EW = WDI.EW(context, str)) == null) {
                return false;
            }
            EW.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                EW.addFlags(268435456);
            }
            context.startActivity(EW);
            if (map == null) {
                map = new HashMap<>();
            }
            EW(utC, map);
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void EW(UtC utC, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (utC != null && utC.bv() == 0) {
            map.put("auto_click", Boolean.valueOf(!utC.Zd()));
        }
        map.put("can_query_install", 0);
    }

    public static boolean EW(String str, Context context, String str2, UtC utC, Map<String, Object> map) {
        Intent intent = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(parse);
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                if (map == null) {
                    map = new HashMap<>();
                }
                EW(utC, map);
                map.put("url", str);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str2, "open_url_app", map);
                context.startActivity(intent2);
                ypP.EW().EW(map).EW(utC, str2);
                com.bytedance.sdk.openadsdk.Zd.lc.EW("dp_start_act_success", utC, str2, map);
                return true;
            } catch (Throwable th2) {
                th = th2;
                intent = intent2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("exception", th.getMessage());
                    if (intent != null) {
                        jSONObject.put("intent", intent.toString());
                    }
                    jSONObject.put("can_query_install", 0);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.Zd.EW(utC, str2, -4, jSONObject);
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.Zd.EW(utC, str2, -2, null);
        return false;
    }
}
