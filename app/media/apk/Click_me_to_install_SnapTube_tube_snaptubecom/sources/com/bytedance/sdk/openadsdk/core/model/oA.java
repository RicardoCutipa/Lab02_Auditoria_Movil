package com.bytedance.sdk.openadsdk.core.model;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA {
    private int EW;
    private int NP;
    private int Zd;
    private int bTk;
    private List<Integer> lc;
    private List<String> oA;
    private int oIF;

    public boolean EW() {
        return this.bTk == 1;
    }

    public int NP() {
        int i = this.oIF;
        if (i >= 2) {
            return i;
        }
        return 0;
    }

    public int Zd() {
        return this.EW;
    }

    public List<Integer> bTk() {
        return this.lc;
    }

    public JSONObject dZO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interceptor_x", this.EW);
            jSONObject.put("interceptor_y", this.NP);
            if (this.lc != null) {
                JSONArray jSONArray = new JSONArray();
                for (Integer num : this.lc) {
                    jSONArray.put(num.intValue());
                }
                jSONObject.put("interceptor_page", jSONArray);
            }
            jSONObject.put("interceptor_interval_time", this.Zd);
            if (this.oA != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String str : this.oA) {
                    jSONArray2.put(str);
                }
                jSONObject.put("url_regular", jSONArray2);
            }
            jSONObject.put("is_act", this.bTk);
            jSONObject.put("boc_index", this.oIF);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
        }
        return jSONObject;
    }

    public List<String> lc() {
        return this.oA;
    }

    public int oA() {
        return this.NP;
    }

    public int oIF() {
        return this.Zd;
    }

    public void EW(int i) {
        this.bTk = i;
    }

    public void NP(int i) {
        this.oIF = i;
    }

    public void Zd(int i) {
        this.NP = i;
    }

    public void lc(int i) {
        this.EW = i;
    }

    public void oA(int i) {
        this.Zd = i;
    }

    public void EW(List<String> list) {
        this.oA = list;
    }

    public void NP(List<Integer> list) {
        this.lc = list;
    }
}
