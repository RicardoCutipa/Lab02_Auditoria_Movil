package com.bytedance.sdk.openadsdk.mediation.Zd.AJB;

import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.mediation.YB.XiW;
import com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oIF;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class NP {
    private static final int[] EW = {1, 5, 3, 9, 2, 7, 8, 2, 10};
    private static volatile NP Zd;
    private final Map<String, double[]> NP = new ConcurrentHashMap();
    private final Map<String, double[]> lc = new ConcurrentHashMap();
    private final Map<String, String> oA = new HashMap();

    private NP() {
        NP();
    }

    public static NP EW() {
        if (Zd == null) {
            synchronized (NP.class) {
                try {
                    if (Zd == null) {
                        Zd = new NP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Zd;
    }

    public Map<String, JSONObject> NP(int i) {
        if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Yx()) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        for (Map.Entry<String, double[]> entry : (i == 2 ? this.lc : this.NP).entrySet()) {
            String key = entry.getKey();
            double[] value = entry.getValue();
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("LabelValueManager", "buildJsonRootMap-requestType:" + i + ",key：" + key + ",values[0]：" + value[0] + ",values[1]" + value[1]);
            try {
                if (!TextUtils.isEmpty(key)) {
                    Map<String, JSONObject> EW2 = EW(key, value);
                    JSONObject jSONObject3 = EW2.get("config_req_label_value");
                    JSONObject jSONObject4 = EW2.get("event_label_value");
                    if (jSONObject4 != null) {
                        jSONObject.putOpt(key, jSONObject4);
                    }
                    if (jSONObject3 != null) {
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject2.putOpt(key, jSONObject3);
                    }
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("LabelValueManager", "buildJsonRootMap,，adType:" + key + ",values[0]:" + value[0] + ",values[1]:" + value[1]);
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc("LabelValueManager", "buildJsonRootMap,，eventJSONRoot.toString:" + jSONObject.toString());
        hashMap.put("event_label_value_root", jSONObject);
        if (jSONObject2 != null) {
            hashMap.put("config_req_label_value_root", jSONObject2);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc("LabelValueManager", "buildJsonRootMap,，configReqJSONObj.toString:" + jSONObject2.toString());
        }
        EW(i);
        return hashMap;
    }

    public void EW(int i, double d) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Yx()) {
            String valueOf = String.valueOf(i);
            double[] dArr = this.NP.get(valueOf);
            if (dArr == null) {
                dArr = new double[2];
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("LabelValueManager", "updateLabelValue,before update：adType:" + valueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = dArr[1] + d;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("LabelValueManager", "updateLabelValue, update：adType:" + valueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            this.NP.put(valueOf, dArr);
        }
    }

    public void EW(int i) {
        if (i == 2) {
            this.lc.clear();
        } else {
            this.NP.clear();
        }
    }

    private Map<String, JSONObject> EW(String str, double[] dArr) {
        HashMap hashMap = new HashMap();
        String EW2 = EW(dArr);
        JSONObject jSONObject = null;
        try {
            if (!EW2.equals("-1")) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt(MetricTracker.Object.INPUT, EW(EW2));
                    jSONObject2.putOpt(CampaignEx.JSON_KEY_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
                } catch (JSONException unused) {
                }
                jSONObject = jSONObject2;
            }
        } catch (JSONException unused2) {
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.putOpt("ecpm", EW2);
            jSONObject4.putOpt(CampaignEx.JSON_KEY_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
            jSONObject3.putOpt("ecpm_info", jSONObject4);
        } catch (JSONException unused3) {
        }
        hashMap.put("config_req_label_value", jSONObject);
        hashMap.put("event_label_value", jSONObject3);
        return hashMap;
    }

    private void NP(JSONObject jSONObject) {
        Map<String, oIF> kso = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().kso();
        if (kso.size() > 0 && jSONObject == null) {
            jSONObject = new JSONObject();
        }
        for (Map.Entry<String, oIF> entry : kso.entrySet()) {
            String key = entry.getKey();
            oIF value = entry.getValue();
            if (value != null) {
                try {
                    JSONObject optJSONObject = jSONObject.optJSONObject(String.valueOf(key));
                    if (optJSONObject == null) {
                        optJSONObject = new JSONObject();
                        jSONObject.put(String.valueOf(key), optJSONObject);
                        optJSONObject.put("ecpm_info", new JSONObject());
                    }
                    optJSONObject.putOpt("label_info", EW(value));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public void EW(JSONObject jSONObject, JSONObject jSONObject2) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Yx() && jSONObject2 != null) {
            try {
                jSONObject.putOpt("label_inputs", jSONObject2);
            } catch (JSONException unused) {
            }
        }
    }

    public void EW(JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Yx()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, oIF> entry : com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().kso().entrySet()) {
                String key = entry.getKey();
                oIF value = entry.getValue();
                if (value != null) {
                    try {
                        jSONObject2.putOpt(key, EW(value));
                    } catch (JSONException unused) {
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject2.length();
            }
            try {
                jSONObject.putOpt("last_label_outputs", jSONObject2);
            } catch (JSONException unused2) {
            }
        }
    }

    @JProtect
    private void NP() {
        this.oA.put(MBridgeConstans.ENDCARD_URL_TYPE_PL, "a");
        this.oA.put("1", "b");
        this.oA.put(MBridgeConstans.API_REUQEST_CATEGORY_APP, c.a);
        this.oA.put("3", "d");
        this.oA.put("4", "e");
        this.oA.put(CampaignEx.CLICKMODE_ON, f.c);
        this.oA.put("6", "g");
        this.oA.put("7", h.a);
        this.oA.put("8", "i");
        this.oA.put(DbParams.GZIP_DATA_ENCRYPT, "j");
        this.oA.put(".", CampaignEx.JSON_KEY_AD_K);
    }

    public void EW(boolean z, com.bytedance.sdk.openadsdk.mediation.dZO.lc lcVar, JSONObject jSONObject, Map<String, Object> map) {
        if (lcVar == null || !com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Yx()) {
            return;
        }
        lcVar.EW("reason", Integer.valueOf(!z ? 1 : 0));
        if (map != null) {
            NP(jSONObject);
            if (jSONObject != null) {
                map.put("label", jSONObject);
            }
        }
    }

    public void NP(int i, double d) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Yx()) {
            String valueOf = String.valueOf(i);
            double[] dArr = this.lc.get(valueOf);
            if (dArr == null) {
                dArr = new double[2];
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("LabelValueManager", "recordPreloadLabelValue,update the previous value：adType:" + valueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = dArr[1] + d;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("LabelValueManager", "recordPreloadLabelValue,update：adType:" + valueOf + ",values[0]:" + dArr[0] + ",values[1]:" + dArr[1]);
            this.lc.put(valueOf, dArr);
        }
    }

    private JSONObject EW(oIF oif) {
        if (oif != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("label_name", oif.EW());
                jSONObject.putOpt("label_id", Integer.valueOf(oif.lc()));
                jSONObject.putOpt("label_version", oif.Zd());
                jSONObject.putOpt("upper_bound", Double.valueOf(oif.oA()));
                jSONObject.putOpt("lower_bound", Double.valueOf(oif.bTk()));
                jSONObject.putOpt(CampaignEx.JSON_KEY_TIMESTAMP, oif.NP());
                return jSONObject;
            } catch (JSONException unused) {
                return null;
            }
        }
        return null;
    }

    private String EW(double[] dArr) {
        double d = dArr[0];
        if (d != 0.0d) {
            return new BigDecimal(dArr[1] / d).setScale(2, RoundingMode.HALF_UP).toString();
        }
        return "-1.0";
    }

    @JProtect
    private String EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append(this.oA.get(String.valueOf(c)));
        }
        return sb.toString();
    }

    public void EW(Map<String, Map<String, List<oA>>> map) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Yx() && map != null && map.size() > 0) {
            for (Map.Entry<String, Map<String, List<oA>>> entry : map.entrySet()) {
                Map<String, List<oA>> value = entry.getValue();
                if (value != null) {
                    for (Map.Entry<String, List<oA>> entry2 : value.entrySet()) {
                        List<oA> value2 = entry2.getValue();
                        if (value2 != null && value2.size() > 0 && value2.get(0) != null && value2.get(0).EW != null) {
                            XiW.EW(value2);
                            EW(value2);
                            oA oAVar = value2.get(0);
                            int eZ = oAVar.EW.eZ();
                            double MsH = oAVar.EW.MsH();
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("LabelValueManager", "uploadPreloadEm-,adType:" + eZ + ",cpm:" + MsH);
                            NP(eZ, MsH);
                        }
                    }
                }
            }
            lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc()).EW(2);
        }
    }

    private void EW(List<oA> list) {
        if (list == null || !com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("LabelValueManager", "printTTBaseAdCache-,adType:" + list.get(i).EW.eZ() + ",cpm:" + list.get(i).EW.MsH());
        }
    }
}
