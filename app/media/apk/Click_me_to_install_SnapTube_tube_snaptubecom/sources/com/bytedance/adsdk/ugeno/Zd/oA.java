package com.bytedance.adsdk.ugeno.Zd;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.Zd.NP;
import com.bytedance.adsdk.ugeno.Zd.NP.EW;
import com.bytedance.adsdk.ugeno.Zd.lc.EW;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA implements oIF {
    private Map<String, com.bytedance.adsdk.ugeno.Zd.lc.EW> EW;
    private com.bytedance.adsdk.ugeno.NP.lc NP;
    private boolean lc;

    public oA(com.bytedance.adsdk.ugeno.NP.lc lcVar, Map<String, com.bytedance.adsdk.ugeno.Zd.lc.EW> map) {
        this.NP = lcVar;
        this.EW = map;
    }

    public void EW() {
        com.bytedance.adsdk.ugeno.Zd.lc.EW EW = EW("shake");
        if (EW != null) {
            EW.EW(this);
            EW.EW(new Object[0]);
        }
    }

    public void NP() {
        com.bytedance.adsdk.ugeno.Zd.lc.EW EW = EW("twist");
        if (EW != null) {
            EW.EW(this);
            EW.EW(new Object[0]);
        }
    }

    public void Zd() {
        com.bytedance.adsdk.ugeno.Zd.lc.EW EW = EW("timer");
        if (EW != null) {
            EW.EW(this);
            EW.EW(new Object[0]);
        }
    }

    public void lc() {
        for (Map.Entry<String, com.bytedance.adsdk.ugeno.Zd.lc.EW> entry : this.EW.entrySet()) {
            if (entry != null) {
                com.bytedance.adsdk.ugeno.Zd.lc.EW value = entry.getValue();
                if (value instanceof com.bytedance.adsdk.ugeno.Zd.lc.NP) {
                    value.EW(this);
                    value.EW(new Object[0]);
                }
            }
        }
    }

    public boolean EW(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.Zd.lc.EW EW = EW("tap");
        if (EW instanceof com.bytedance.adsdk.ugeno.Zd.lc.Zd) {
            EW.EW(this);
            this.lc = EW.EW(motionEvent);
        }
        if (this.lc) {
            return true;
        }
        com.bytedance.adsdk.ugeno.Zd.lc.EW EW2 = EW("slide");
        if (EW2 instanceof com.bytedance.adsdk.ugeno.Zd.lc.lc) {
            EW2.EW(this);
            return EW2.EW(motionEvent);
        }
        return this.lc;
    }

    private void EW(String str, List<NP.EW> list) {
        com.bytedance.adsdk.ugeno.Zd.NP.EW EW;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (NP.EW ew : list) {
            if (ew != null && (EW = EW.C0089EW.EW(this.NP, str, ew)) != null) {
                EW.EW();
            }
        }
    }

    private com.bytedance.adsdk.ugeno.Zd.lc.EW EW(String str) {
        Map<String, com.bytedance.adsdk.ugeno.Zd.lc.EW> map = this.EW;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.EW.get(str);
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.oIF
    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, List<NP.EW> list) {
        EW(str, list);
    }

    public static oA EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str) {
        com.bytedance.adsdk.ugeno.Zd.lc.EW EW;
        if (lcVar != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                HashMap hashMap = new HashMap();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null && (EW = EW.C0090EW.EW(lcVar.seu().getContext(), lcVar, optJSONObject, lcVar.AJB())) != null) {
                        hashMap.put(EW.NP(), EW);
                    }
                }
                return new oA(lcVar, hashMap);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
