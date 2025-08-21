package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public String EW;
    public int NP;
    public ArrayList<Integer> Zd;
    public int lc = 1;
    public AdSlot oA;

    public String EW() {
        return this.EW;
    }

    public int NP() {
        return this.NP;
    }

    public AdSlot Zd() {
        return this.oA;
    }

    public int lc() {
        return this.lc;
    }

    public ArrayList<Integer> oA() {
        return this.Zd;
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(int i) {
        this.lc = i;
    }

    public void EW(int i) {
        this.NP = i;
    }

    public void EW(AdSlot adSlot) {
        this.oA = adSlot;
    }

    public void EW(ArrayList<Integer> arrayList) {
        this.Zd = arrayList;
    }

    public static void EW(NP np) {
        int NP;
        if (np == null || np.Zd() == null || (NP = np.NP()) >= 0 || NP == -8) {
            return;
        }
        com.bytedance.sdk.openadsdk.Wd.lc.EW();
        com.bytedance.sdk.openadsdk.Wd.lc.EW("rd_client_custom_error", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.model.NP.1
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", NP.this.lc());
                jSONObject.put("err_code", NP.this.NP());
                jSONObject.put("server_res_str", NP.this.EW());
                if (NP.this.oA() != null && NP.this.oA().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) NP.this.oA()).toString());
                }
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("rd_client_custom_error").EW(NP.this.Zd().getDurationSlotType()).NP(jSONObject.toString());
            }
        });
    }
}
