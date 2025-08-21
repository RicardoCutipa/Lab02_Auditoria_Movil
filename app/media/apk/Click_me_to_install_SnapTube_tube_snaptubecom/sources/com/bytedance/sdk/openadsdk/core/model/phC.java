package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class phC {
    private String EW;
    private String NP;
    private int Zd;
    private int lc;

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(String str) {
        this.NP = str;
    }

    public JSONObject lc() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.EW)) {
                jSONObject.put("market_dpl", this.EW);
            }
            if (!TextUtils.isEmpty(this.NP)) {
                jSONObject.put("market_dpl_auto", this.NP);
            }
            jSONObject.put("exec_type", this.lc);
            jSONObject.put("oem_vendor_type", this.Zd);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("OemModel", th.getMessage());
            return null;
        }
    }

    public void EW(int i) {
        this.lc = i;
    }

    public void NP(int i) {
        this.Zd = i;
    }

    public boolean EW() {
        return this.Zd == 1;
    }

    public String NP() {
        if (this.lc == 2) {
            return this.NP;
        }
        return this.EW;
    }

    public static phC EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        phC phc = new phC();
        try {
            phc.EW(jSONObject.optString("market_dpl", ""));
            phc.NP(jSONObject.optString("market_dpl_auto", ""));
            phc.EW(jSONObject.optInt("exec_type", 0));
            phc.NP(jSONObject.optInt("oem_vendor_type", 0));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("OemModel", th.getMessage());
        }
        return phc;
    }
}
