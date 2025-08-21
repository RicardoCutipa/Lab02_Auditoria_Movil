package com.bytedance.sdk.openadsdk.mediation.dZO.EW;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements NP<com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF> {
    private Context EW;

    public lc(Context context) {
        if (context != null) {
            this.EW = context.getApplicationContext();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    /* renamed from: EW  reason: avoid collision after fix types in other method */
    public synchronized void NP(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF oif) {
        if (this.EW != null && oif != null) {
            fg EW = fg.EW("freqctl_" + oif.NP(), this.EW);
            String Zd = oif.Zd();
            JSONObject EW2 = EW(oif, true);
            if (EW2 != null) {
                EW.EW(Zd, EW2.toString());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    public synchronized void NP(String str) {
        if (this.EW != null && !TextUtils.isEmpty(str)) {
            fg.EW("freqctl_".concat(String.valueOf(str)), this.EW).oIF(str);
        }
    }

    private void lc(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF oif) {
        if (this.EW == null || oif == null || !oif.seu()) {
            return;
        }
        fg EW = fg.EW("freqctl_" + oif.NP(), this.EW);
        JSONObject EW2 = EW(oif, false);
        if (EW2 != null) {
            EW.EW(oif.Zd(), EW2.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    public synchronized void NP(String str, String str2) {
        if (this.EW != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            fg EW = fg.EW("freqctl_".concat(String.valueOf(str)), this.EW);
            EW.oIF(str + "_" + str2);
        }
    }

    private JSONObject EW(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF oif, boolean z) {
        if (oif != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("unity_id", oif.Zd());
                if (oif.EW()) {
                    jSONObject.put("adn_rit_show_rules_version", oif.bTk());
                } else {
                    jSONObject.put("waterfall_show_rules_version", oif.oA());
                }
                jSONObject.put("timing_mode", oif.oIF());
                jSONObject.put("show_freqctl_rules", z ? oif.YB() : oif.ypP());
                return jSONObject;
            } catch (JSONException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.NP
    /* renamed from: NP */
    public synchronized void EW(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF oif) {
        if (oif != null) {
            lc(oif);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    /* renamed from: EW */
    public synchronized com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF lc(String str) {
        if (this.EW == null) {
            return null;
        }
        return EW(fg.EW("freqctl_".concat(String.valueOf(str)), this.EW).NP(str, ""), false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.EW.bTk
    /* renamed from: EW */
    public synchronized com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF lc(String str, String str2) {
        if (this.EW == null) {
            return null;
        }
        fg EW = fg.EW("freqctl_".concat(String.valueOf(str)), this.EW);
        return EW(EW.NP(str + "_" + str2, ""), true);
    }

    private com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF EW(String str, boolean z) {
        String string;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] split = jSONObject.getString("unity_id").split("_");
            String str3 = split.length > 0 ? split[0] : "";
            String str4 = split.length > 1 ? split[1] : "";
            if (z) {
                str2 = jSONObject.getString("adn_rit_show_rules_version");
                string = "";
            } else {
                string = jSONObject.getString("waterfall_show_rules_version");
                str2 = "";
            }
            return new com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF(str3, str4, string, str2, jSONObject.getInt("timing_mode"), jSONObject.getString("show_freqctl_rules"));
        } catch (JSONException unused) {
            return null;
        }
    }
}
