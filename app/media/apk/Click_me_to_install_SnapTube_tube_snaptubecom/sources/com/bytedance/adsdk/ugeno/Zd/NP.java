package com.bytedance.adsdk.ugeno.Zd;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.config.AdBlockRuleConfigKt;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private EW EW;
    private List<EW> NP;

    /* loaded from: classes.dex */
    public static class EW {
        private String EW = AdBlockRuleConfigKt.DEFAULT_ALL_REGION;
        private String NP;
        private Map<String, String> lc;

        public String EW() {
            return this.EW;
        }

        public String NP() {
            return this.NP;
        }

        public Map<String, String> lc() {
            return this.lc;
        }

        public String toString() {
            return "Action{scheme='" + this.EW + "', name='" + this.NP + "', params=" + this.lc + '}';
        }

        public void EW(String str) {
            this.EW = str;
        }

        public void NP(String str) {
            this.NP = str;
        }

        public void EW(Map<String, String> map) {
            this.lc = map;
        }
    }

    public EW EW() {
        return this.EW;
    }

    public List<EW> NP() {
        return this.NP;
    }

    public static NP EW(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        NP np = new NP();
        String optString = jSONObject.optString("on");
        JSONArray optJSONArray = jSONObject.optJSONArray("handlers");
        np.EW = dZO.EW(optString, jSONObject2);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            EW EW2 = dZO.EW(optJSONArray.optString(i), jSONObject2);
            if (EW2 != null) {
                arrayList.add(EW2);
            }
        }
        np.NP = arrayList;
        return np;
    }
}
