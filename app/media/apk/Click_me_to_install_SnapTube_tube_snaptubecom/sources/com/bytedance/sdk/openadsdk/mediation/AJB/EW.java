package com.bytedance.sdk.openadsdk.mediation.AJB;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.YB.NP;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.lc;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;
    private Map<String, lc> lc = new ConcurrentHashMap();
    private fg NP = Zd.oA();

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

    private void NP() {
        String NP = NP.NP(this.NP.NP("adn_config"));
        if (NP == null || TextUtils.isEmpty(NP)) {
            return;
        }
        try {
            NP(new JSONObject(NP));
        } catch (JSONException unused) {
        }
    }

    private void NP(JSONObject jSONObject) {
        this.lc.clear();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            lc EW2 = lc.EW(jSONObject.optJSONObject(next));
            if (EW2 != null) {
                this.lc.put(next, EW2);
            }
        }
    }

    public void EW(JSONObject jSONObject) {
        if (jSONObject != null) {
            NP(jSONObject);
            String EW2 = NP.EW(jSONObject.toString());
            if (EW2 == null || TextUtils.isEmpty(EW2)) {
                return;
            }
            this.NP.EW("adn_config", EW2);
        }
    }

    public lc EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.lc.size() == 0) {
            NP();
        }
        return this.lc.get(str);
    }
}
