package com.bytedance.sdk.openadsdk.AJB;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk;
import com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements lc {
    private final UtC EW;
    private final NP NP;
    private final Map<String, bTk> lc = new HashMap();

    private EW(NP np, UtC utC) {
        this.NP = np;
        this.EW = utC;
    }

    public static EW EW(NP np, UtC utC) {
        return new EW(np, utC);
    }

    @Override // com.bytedance.sdk.openadsdk.AJB.lc
    public void EW() {
        this.lc.clear();
    }

    private UtC EW(JSONObject jSONObject, String str) {
        String EW;
        if (jSONObject == null) {
            return null;
        }
        UtC lc = UtC.lc();
        lc.Zd(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            lc.fg(str);
        }
        if (this.EW == null) {
            return lc;
        }
        String EW2 = lc.XN() != null ? lc.XN().EW() : null;
        if (TextUtils.isEmpty(EW2)) {
            return this.EW;
        }
        com.bytedance.sdk.openadsdk.core.model.lc XN = this.EW.XN();
        if (XN != null && EW2.equals(XN.EW())) {
            return this.EW;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (XN != null) {
            try {
                EW = XN.EW();
            } catch (JSONException unused) {
            }
        } else {
            EW = "null";
        }
        jSONObject2.put("lu", EW);
        jSONObject2.put("ju", EW2);
        UtC utC = this.EW;
        com.bytedance.sdk.openadsdk.core.Zd.EW(utC, WDI.EW(utC), -5, jSONObject2);
        if (XN != null && EW2.contains("play.google.com/store") && !EW2.contains("referrer")) {
            lc.XN().EW(XN.EW());
        }
        return lc;
    }

    @Override // com.bytedance.sdk.openadsdk.AJB.lc
    public void EW(Context context, JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject optJSONObject;
        if (context == null || jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        EW(context, EW(optJSONObject, str), optJSONObject, i, z);
    }

    private void EW(Context context, UtC utC, JSONObject jSONObject, int i, boolean z) {
        if (context == null || utC == null || utC.XN() == null || jSONObject == null || this.NP == null || this.lc.get(utC.XN().EW()) != null) {
            return;
        }
        String NP = WDI.NP(i);
        if (TextUtils.isEmpty(NP)) {
            return;
        }
        this.lc.put(utC.XN().EW(), EW(context, utC, jSONObject, NP, z));
    }

    @Override // com.bytedance.sdk.openadsdk.AJB.lc
    public void EW(Context context, JSONObject jSONObject, String str) {
        UtC utC;
        if (context == null || (utC = this.EW) == null) {
            return;
        }
        oIF.EW(context, utC, str).Zd();
    }

    @Override // com.bytedance.sdk.openadsdk.AJB.lc
    public void EW(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        EW(EW(optJSONObject, (String) null), optJSONObject);
    }

    private void EW(UtC utC, JSONObject jSONObject) {
        if (this.NP == null || utC == null || utC.XN() == null) {
            return;
        }
        String EW = utC.XN().EW();
        if (this.lc.containsKey(EW)) {
            this.lc.remove(EW);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.NP.EW("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                ypP.EW("JsAppAdDownloadManager", e.getMessage());
            }
        }
    }

    private bTk EW(@NonNull Context context, @NonNull UtC utC, @NonNull JSONObject jSONObject, @NonNull String str, boolean z) {
        bTk EW = oIF.EW(context, utC, str);
        EW.EW(true);
        return EW;
    }
}
