package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private int oIF;
    private String EW = "";
    private String NP = "";
    private String lc = "";
    private String Zd = "";
    private double oA = -1.0d;
    private int bTk = -1;

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public double Zd() {
        return this.oA;
    }

    public int bTk() {
        return this.oIF;
    }

    public JSONObject dZO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", NP());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, bTk());
            jSONObject.put("comment_num", oA());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, EW());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, lc());
            jSONObject.put("score", Zd());
            jSONObject.put("app_category", oIF());
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.NP(e.toString());
        }
        return jSONObject;
    }

    public String lc() {
        return this.lc;
    }

    public int oA() {
        return this.bTk;
    }

    public String oIF() {
        return this.Zd;
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(String str) {
        this.NP = str;
    }

    public void Zd(String str) {
        this.Zd = str;
    }

    public void lc(String str) {
        this.lc = str;
    }

    public void EW(double d) {
        if (d >= 1.0d && d <= 5.0d) {
            this.oA = d;
        } else {
            this.oA = -1.0d;
        }
    }

    public void NP(int i) {
        this.oIF = i;
    }

    public void EW(int i) {
        if (i <= 0) {
            this.bTk = -1;
        } else {
            this.bTk = i;
        }
    }
}
