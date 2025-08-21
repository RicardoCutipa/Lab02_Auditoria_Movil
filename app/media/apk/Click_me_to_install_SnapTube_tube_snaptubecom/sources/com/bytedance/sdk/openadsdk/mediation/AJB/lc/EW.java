package com.bytedance.sdk.openadsdk.mediation.AJB.lc;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.YB.NP;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.ypP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.dms;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.lc;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;
    private Map<String, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> lc = new ConcurrentHashMap();
    private Map<String, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> Zd = new ConcurrentHashMap();
    private Map<String, dms> oA = new HashMap();
    private int bTk = 100;
    private int oIF = 1;
    private int dZO = 0;
    private long seu = 120000;
    private fg NP = Zd.lc();

    private EW() {
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    private void Wd() throws JSONException {
        String NP = this.NP.NP("rit_conf");
        if (!TextUtils.isEmpty(NP)) {
            if (!NP.startsWith("[") && !NP.startsWith("{")) {
                NP = NP.NP(NP);
            }
            NP(new JSONArray(NP));
        }
    }

    private void YB() {
        this.lc.clear();
        this.Zd.clear();
    }

    private void dms() throws JSONException {
        String NP = this.NP.NP("adn_init_conf");
        if (!TextUtils.isEmpty(NP)) {
            if (!NP.startsWith("[") && !NP.startsWith("{")) {
                NP = NP.NP(NP);
            }
            Zd(new JSONObject(NP));
        }
    }

    private void ypP() throws JSONException {
        String NP = this.NP.NP("tt_app_common_config");
        if (!TextUtils.isEmpty(NP)) {
            JSONObject jSONObject = new JSONObject(NP);
            int optInt = jSONObject.optInt("event_batch_size", 100);
            this.bTk = optInt;
            if (optInt <= 0 || optInt > 1000) {
                this.bTk = 100;
            }
            this.dZO = jSONObject.optInt("event_send_type", 0);
            long optLong = jSONObject.optLong("event_routine_interval", 120000L);
            this.seu = optLong;
            if (optLong < 10000 || optLong > 300000) {
                this.seu = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(jSONObject.optInt("pre_fetch_count", 20));
            com.bytedance.sdk.openadsdk.mediation.dZO.NP.EW(jSONObject.optInt("if_use_new_loglib", 1));
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("TTSETTING", "load--mEventBatchSize=" + this.bTk + ",mEventSendType=" + this.dZO + ", routineInterval=" + this.seu);
    }

    public Map<String, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> AJB() {
        return this.lc;
    }

    public void NP() {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW() == null || this.lc == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_SDK_Init", "The currently connected PAGMediation SDK version is: 6.4.6.9");
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("PAGMediationSDK_SDK_Init", "------------------ PAGMediation Version Information start ---------------------");
        Map<String, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> map = this.lc;
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        PAGMAdapter EW2 = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().EW(str);
                        if (EW2 == null) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationSDK_InitChecker", "Not introduced [" + str + "] Adapter, please check the related introduction");
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationSDK_InitChecker", "The adater of [" + str + "] sdk is detected, the version number of adater is " + EW2.getAdapterVersion() + ", and the version number of sdk is " + EW2.getSDKVersionInfo());
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("PAGMediationSDK_SDK_Init", "------------------ PAGMediation version information end --------------------- ");
    }

    public List<com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> Zd() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> entry : this.Zd.entrySet()) {
            com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW value = entry.getValue();
            if (value != null && value.Zd()) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    public void bTk() throws JSONException {
        dms();
        Wd();
        ypP();
    }

    public int dZO() {
        return this.oIF;
    }

    public boolean lc() {
        return this.lc.isEmpty() && this.Zd.isEmpty();
    }

    public boolean oA() {
        return this.oA.isEmpty();
    }

    public int oIF() {
        return this.bTk;
    }

    public long seu() {
        return this.seu;
    }

    public void lc(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW().EW(jSONObject);
    }

    public lc lc(String str) {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW().EW(str);
    }

    private String Zd(JSONObject jSONObject) {
        if (jSONObject != null) {
            YB();
            Iterator<String> keys = jSONObject.keys();
            if (keys != null) {
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("app_id");
                        String optString2 = optJSONObject.optString("app_key");
                        String optString3 = optJSONObject.optString("custom_type");
                        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW ew = new com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW(next, optString, optString2, optJSONObject.optString("adapter_class_name"), optString3, optJSONObject.optString("no_initialize", MBridgeConstans.ENDCARD_URL_TYPE_PL), optJSONObject.optInt("token_time_out", 2000), optJSONObject.optJSONObject("server_params"));
                        if (!TextUtils.equals(optString3, "1")) {
                            this.lc.put(next, ew);
                        } else {
                            this.Zd.put(next, ew);
                        }
                    }
                }
            }
            return jSONObject.toString();
        }
        return null;
    }

    public void EW(JSONObject jSONObject) {
        String EW2;
        String Zd = Zd(jSONObject);
        if (Zd == null || (EW2 = NP.EW(Zd)) == null) {
            return;
        }
        this.NP.EW("adn_init_conf", EW2);
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW EW(String str) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW ew = this.lc.get(str);
        return ew != null ? ew : this.Zd.get(str);
    }

    public void EW(JSONArray jSONArray) {
        String EW2;
        String NP = NP(jSONArray);
        if (NP == null || (EW2 = NP.EW(NP)) == null) {
            return;
        }
        this.NP.EW("rit_conf", EW2);
    }

    private void EW(final oA oAVar) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.lc(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.AJB.lc.EW.1
            @Override // java.lang.Runnable
            public void run() {
                oA oAVar2 = oAVar;
                if (oAVar2 != null && oAVar2.rkJ() != null) {
                    if (oAVar.lc()) {
                        if (com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.EW().EW(oAVar.NP())) {
                            com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.EW().NP(oAVar.NP());
                        }
                        if (com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.EW().EW(oAVar.EW())) {
                            com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.EW().NP(oAVar.EW());
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.EW();
                        EW2.Zd(oAVar.rkJ());
                        com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms EW3 = com.bytedance.sdk.openadsdk.mediation.Zd.bTk.dms.EW();
                        EW3.seu(oAVar.rkJ());
                    }
                    for (Jjt jjt : oAVar.WDI()) {
                        if (jjt.lc()) {
                            if (ypP.EW().EW(jjt.NP())) {
                                ypP.EW().NP(jjt.NP());
                            }
                            if (YB.EW().EW(jjt.EW())) {
                                YB.EW().NP(jjt.EW());
                            }
                        } else {
                            ypP EW4 = ypP.EW();
                            EW4.Zd(oAVar.rkJ(), jjt.Mw());
                            YB EW5 = YB.EW();
                            EW5.Zd(oAVar.rkJ(), jjt.Mw());
                        }
                    }
                }
            }
        });
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2) {
        dms dmsVar;
        if (lcVar == null || lcVar2 == null || (dmsVar = this.oA.get(lcVar2.Jjt())) == null) {
            return;
        }
        dmsVar.EW(lcVar, lcVar2.Jjt());
    }

    public oA NP(String str) {
        dms dmsVar = this.oA.get(str);
        if (dmsVar != null) {
            return dmsVar.NP();
        }
        return null;
    }

    private String NP(JSONArray jSONArray) {
        if (jSONArray != null) {
            HashMap hashMap = new HashMap();
            int length = jSONArray.length();
            try {
                HashSet hashSet = new HashSet();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    hashSet.add(jSONObject.optString("rit_id"));
                    oA NP = oA.NP(jSONObject);
                    if (NP != null) {
                        dms dmsVar = (dms) hashMap.get(NP.rkJ());
                        if (dmsVar == null) {
                            dmsVar = new dms(NP.rkJ(), NP.pi());
                        }
                        if (NP.oKp() != 0) {
                            dmsVar.EW(NP);
                        } else {
                            dmsVar.NP(NP);
                        }
                        hashMap.put(NP.rkJ(), dmsVar);
                    }
                }
                for (dms dmsVar2 : hashMap.values()) {
                    dmsVar2.EW();
                    oA NP2 = dmsVar2.NP();
                    if (NP2 != null) {
                        EW(NP2);
                    }
                }
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((String) it2.next());
                }
                try {
                    SharedPreferences.Editor edit = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW().getSharedPreferences("tt_mediation_rits", 0).edit();
                    edit.putString("rits", jSONArray2.toString());
                    edit.apply();
                    com.bytedance.sdk.openadsdk.mediation.NP.Zd.oA.EW(jSONArray2);
                } catch (Throwable unused) {
                }
                this.oA = hashMap;
            } catch (JSONException unused2) {
            }
            return jSONArray.toString();
        }
        return null;
    }

    public void NP(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.oIF = jSONObject.optInt("event_cache_size", 1);
            int optInt = jSONObject.optInt("event_batch_size", 100);
            this.bTk = optInt;
            if (optInt <= 0 || optInt > 1000) {
                this.bTk = 100;
            }
            this.dZO = jSONObject.optInt("event_send_type", 0);
            long optLong = jSONObject.optLong("event_routine_interval", 120000L);
            this.seu = optLong;
            if (optLong < 10000 || optLong > 300000) {
                this.seu = 120000L;
            }
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(jSONObject.optInt("pre_fetch_count", 20));
            com.bytedance.sdk.openadsdk.mediation.dZO.NP.EW(jSONObject.optInt("if_use_new_loglib", 1));
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("TTSETTING", "save--mEventBatchSize=" + this.bTk + ",mEventSendType=" + this.dZO + ", routineInterval=" + this.seu);
            this.NP.EW("tt_app_common_config", jSONObject.toString());
        }
    }
}
