package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import com.bytedance.JProtect;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class EW {
    private String EW;
    private String NP;
    private String Zd;
    private JSONObject bTk;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.NP.EW.EW lc;
    private int oA;

    public EW(String str, String str2, String str3, String str4, String str5, String str6, int i, JSONObject jSONObject) {
        this.Zd = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        this.oA = 2000;
        this.EW = str2;
        this.NP = str3;
        this.lc = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.NP.EW.EW(str, str2, str3, str4, str5);
        if (MBridgeConstans.ENDCARD_URL_TYPE_PL.equals(str6) || "1".equals(str6)) {
            this.Zd = str6;
        }
        this.oA = i;
        this.bTk = jSONObject;
    }

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public boolean Zd() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.NP.EW.EW ew = this.lc;
        if (ew != null && ew.lc()) {
            return true;
        }
        return false;
    }

    public int bTk() {
        return this.oA;
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.NP.EW.EW lc() {
        return this.lc;
    }

    public boolean oA() {
        return "1".equals(this.Zd);
    }

    public JSONObject oIF() {
        return this.bTk;
    }

    public String toString() {
        return "AdNetworkConfValue{mAppId='" + this.EW + "', mAppKey='" + this.NP + "', mGMCustomConfig=" + this.lc + '}';
    }
}
