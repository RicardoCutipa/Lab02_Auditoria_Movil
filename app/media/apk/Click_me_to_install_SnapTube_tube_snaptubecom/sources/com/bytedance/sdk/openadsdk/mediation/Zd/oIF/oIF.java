package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import android.text.TextUtils;
import com.bytedance.JProtect;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class oIF {
    private String EW;
    private String NP;
    private int Zd;
    private double bTk;
    private String lc;
    private String oA;
    private double oIF;

    public oIF(String str, String str2, String str3, int i, String str4, double d, double d2) {
        this.EW = str;
        this.NP = str2;
        this.lc = str3;
        this.Zd = i;
        this.oA = str4;
        this.bTk = d;
        this.oIF = d2;
    }

    public String EW() {
        return this.NP;
    }

    public String NP() {
        return this.lc;
    }

    public String Zd() {
        return this.oA;
    }

    public double bTk() {
        return this.oIF;
    }

    public int lc() {
        return this.Zd;
    }

    public double oA() {
        return this.bTk;
    }

    public static oIF EW(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return null;
        }
        return new oIF(str, jSONObject.optString("label_name"), jSONObject.optString(CampaignEx.JSON_KEY_TIMESTAMP), jSONObject.optInt("label_id"), jSONObject.optString("label_version"), jSONObject.optDouble("upper_bound"), jSONObject.optDouble("lower_bound"));
    }
}
