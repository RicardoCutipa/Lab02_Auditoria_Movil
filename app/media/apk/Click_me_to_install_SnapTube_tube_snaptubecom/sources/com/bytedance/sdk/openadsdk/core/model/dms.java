package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dms {
    private final int EW;
    private final int NP;
    private final int Zd;
    private final int lc;

    public dms(JSONObject jSONObject) {
        this.EW = jSONObject.optInt("auto_click", 0);
        this.NP = jSONObject.optInt("close_jump_probability", 0);
        this.lc = jSONObject.optInt("skip_jump_probability", 0);
        this.Zd = jSONObject.optInt("hidden_bar", 0);
    }

    public int EW() {
        return this.EW;
    }

    public int NP() {
        int i = this.NP;
        if (i >= 0 && i <= 100) {
            return i;
        }
        return 0;
    }

    public boolean Zd() {
        if (this.Zd == 1) {
            return true;
        }
        return false;
    }

    public int lc() {
        int i = this.lc;
        if (i >= 0 && i <= 100) {
            return i;
        }
        return 0;
    }

    public JSONObject oA() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i = this.EW;
            if (i == 1) {
                jSONObject.put("auto_click", i);
            }
            int i2 = this.NP;
            if (i2 > 0 && i2 <= 100) {
                jSONObject.put("close_jump_probability", i2);
            }
            int i3 = this.lc;
            if (i3 > 0 && i3 <= 100) {
                jSONObject.put("skip_jump_probability", i3);
            }
            if (this.Zd == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static boolean EW(UtC utC) {
        if (utC == null || !utC.ZdT() || utC.xQO() == null) {
            return false;
        }
        return utC.xQO().Zd();
    }
}
