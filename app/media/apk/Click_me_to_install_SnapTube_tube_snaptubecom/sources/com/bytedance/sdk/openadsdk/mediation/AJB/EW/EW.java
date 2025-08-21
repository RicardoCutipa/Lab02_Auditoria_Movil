package com.bytedance.sdk.openadsdk.mediation.AJB.EW;

import com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.lc;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements NP {
    private static volatile EW EW;
    private NP lc = new com.bytedance.sdk.openadsdk.mediation.AJB.NP.EW();
    private com.bytedance.sdk.openadsdk.mediation.AJB.lc.EW NP = com.bytedance.sdk.openadsdk.mediation.AJB.lc.EW.EW();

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

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public void AJB() {
        this.lc.AJB();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public boolean Jjt() {
        return this.lc.Jjt();
    }

    public void NP(JSONObject jSONObject) {
        this.NP.lc(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public boolean Wd() {
        return this.lc.Wd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public long YB() {
        return this.lc.YB();
    }

    public List<com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW> Zd() {
        return this.NP.Zd();
    }

    public int bTk() {
        return this.NP.oIF();
    }

    public long dZO() {
        return this.NP.seu();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public long dms() {
        return this.lc.dms();
    }

    public boolean lc() {
        return this.NP.lc();
    }

    public boolean oA() {
        return this.NP.oA();
    }

    public int oIF() {
        return this.NP.dZO();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public void seu() {
        this.lc.seu();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public long ypP() {
        return this.lc.ypP();
    }

    public void NP() {
        this.NP.NP();
    }

    public oA Zd(String str) {
        return this.NP.NP(str);
    }

    public boolean lc(String str) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW NP = NP(str);
        return NP != null && NP.Zd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public void oA(String str) {
        this.lc.oA(str);
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW NP(String str) {
        return this.NP.EW(str);
    }

    public void NP(Map<String, Object> map) {
        if (EW().Wd()) {
            EW().oA(com.bytedance.sdk.openadsdk.mediation.dZO.EW.lc);
            map.put("init_splash_fill_duration", Long.valueOf(EW().dms()));
        } else if (EW().Jjt()) {
            map.put("init_splash_fill_duration", Long.valueOf(EW().dms()));
        }
    }

    public void lc(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.NP.NP(jSONObject);
        }
    }

    public void lc(Map<String, Object> map) {
        if (EW().Wd()) {
            EW().oA(com.bytedance.sdk.openadsdk.mediation.dZO.EW.lc);
            map.put("call_init_method_duration", Long.valueOf(EW().YB()));
        } else if (EW().Jjt()) {
            map.put("call_init_method_duration", Long.valueOf(EW().YB()));
        }
    }

    public void EW(JSONObject jSONObject) {
        this.NP.EW(jSONObject);
    }

    public lc EW(String str) {
        return this.NP.lc(str);
    }

    public void EW(JSONArray jSONArray) {
        this.NP.EW(jSONArray);
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2) {
        this.NP.EW(lcVar, lcVar2);
    }

    public void EW(Map<String, Object> map) {
        if (EW().Wd()) {
            map.put("init_splash_request_duration", Long.valueOf(EW().ypP()));
        } else if (EW().Jjt()) {
            map.put("init_splash_request_duration", Long.valueOf(EW().ypP()));
        }
    }
}
