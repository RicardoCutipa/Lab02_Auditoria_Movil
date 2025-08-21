package com.bytedance.sdk.openadsdk.mediation.dZO.EW;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA implements Zd<com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu> {
    private Context EW;

    public oA(Context context) {
        if (context != null) {
            this.EW = context.getApplicationContext();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    /* renamed from: EW */
    public synchronized void NP(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu seuVar) {
        try {
            if (this.EW != null && seuVar != null) {
                fg EW = fg.EW("pacing_" + seuVar.NP(), this.EW);
                String Zd = seuVar.Zd();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("unity_id", seuVar.Zd());
                    if (!seuVar.EW()) {
                        jSONObject.put("waterfall_show_rules_version", seuVar.oA());
                        jSONObject.put("adn_rit_show_rules_version", seuVar.bTk());
                    }
                    jSONObject.put("timing_mode", seuVar.oIF());
                    StringBuilder sb = new StringBuilder();
                    sb.append(seuVar.YB());
                    jSONObject.put("show_pacing", sb.toString());
                    jSONObject.put("show_pacing_rule_id", seuVar.ypP());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(seuVar.dms());
                    jSONObject.put("show_time", sb2.toString());
                    EW.EW(Zd, jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    public synchronized void NP(String str) {
        if (!str.contains("_")) {
            if (this.EW != null && !TextUtils.isEmpty(str)) {
                fg.EW("pacing_".concat(str), this.EW).oIF(str);
            }
        } else {
            throw new RuntimeException(" has slotId");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    public synchronized void NP(String str, String str2) {
        if (!str.contains("_")) {
            if (this.EW != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                fg EW = fg.EW("pacing_".concat(str), this.EW);
                EW.oIF(str + "_" + str2);
            }
        } else {
            throw new RuntimeException(" has slotId");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    /* renamed from: EW */
    public synchronized com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu lc(String str) {
        if (!str.contains("_")) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return EW(fg.EW("pacing_".concat(str), this.EW).NP(str, ""), false);
        }
        throw new RuntimeException(" has slotId");
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    /* renamed from: EW */
    public synchronized com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu lc(String str, String str2) {
        if (!str.contains("_")) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            fg EW = fg.EW("pacing_".concat(str), this.EW);
            return EW(EW.NP(str + "_" + str2, ""), true);
        }
        throw new RuntimeException(" has slotId");
    }

    private com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu EW(String str, boolean z) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] split = jSONObject.getString("unity_id").split("_");
            String str4 = split.length > 0 ? split[0] : "";
            String str5 = split.length > 1 ? split[1] : "";
            if (z) {
                str2 = "";
                str3 = str2;
            } else {
                String string = jSONObject.getString("waterfall_show_rules_version");
                str3 = jSONObject.getString("adn_rit_show_rules_version");
                str2 = string;
            }
            return new com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu(str4, str5, str2, str3, jSONObject.getInt("timing_mode"), jSONObject.getString("show_pacing"), jSONObject.getString("show_pacing_rule_id"), jSONObject.getString("show_time"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.Zd
    public synchronized void EW(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu lc = lc(str);
        lc.EW(j);
        NP(lc);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.Zd
    public synchronized void EW(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu lc = lc(str, str2);
            lc.EW(j);
            NP(lc);
        }
    }
}
