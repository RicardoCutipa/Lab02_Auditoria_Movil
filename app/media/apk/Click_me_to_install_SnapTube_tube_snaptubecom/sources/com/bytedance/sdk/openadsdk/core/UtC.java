package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.Zd.NP;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class UtC {
    public static void EW(Context context, boolean z, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, int i, WebView webView, com.bytedance.sdk.openadsdk.core.widget.bTk btk) {
        int optInt = jSONObject.optInt("landingStyle");
        String optString = jSONObject.optString("url");
        String optString2 = jSONObject.optString("fallback_url");
        try {
            jSONObject.put("is_activity", z);
        } catch (JSONException unused) {
        }
        boolean z2 = true;
        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, 1, jSONObject);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        if (optInt == 0) {
            if (webView != null) {
                webView.loadUrl(optString);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, 2, (JSONObject) null);
            } else {
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, -1, (JSONObject) null);
            }
        } else if (optInt != 1 && optInt != 8) {
            if (optInt == 2) {
                if (!com.bytedance.sdk.openadsdk.utils.du.NP(context, optString, utC, str)) {
                    com.bytedance.sdk.openadsdk.Wd.EW.NP np = new com.bytedance.sdk.openadsdk.Wd.EW.NP();
                    np.EW(NP.EW.NP);
                    np.EW(utC);
                    np.NP(str);
                    np.EW(-1);
                    np.EW(false);
                    np.NP(utC.ktR());
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(np);
                    HashMap hashMap = new HashMap();
                    hashMap.put("deeplink_url", optString);
                    hashMap.put("fallback_url", optString2);
                    hashMap.put("jsb_deeplink", 1);
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, "open_fallback_url", hashMap);
                    com.bytedance.sdk.openadsdk.utils.du.EW(context, optString2, utC, NP.EW.NP);
                }
            } else if (optInt == 3) {
                if (xW.NP(context, optString, utC, i, str, false)) {
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, 3, (JSONObject) null);
                } else {
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, -2, (JSONObject) null);
                }
            } else {
                z2 = false;
            }
        } else {
            com.bytedance.sdk.openadsdk.Wd.EW.NP np2 = new com.bytedance.sdk.openadsdk.Wd.EW.NP();
            np2.EW(NP.EW.NP);
            np2.EW(utC);
            np2.NP(str);
            np2.EW(-1);
            np2.EW(false);
            np2.NP(utC.ktR());
            com.bytedance.sdk.openadsdk.Zd.lc.EW(np2);
            com.bytedance.sdk.openadsdk.utils.du.EW(context, optString, utC, NP.EW.NP);
        }
        if (btk != null && z2) {
            btk.EW();
        }
    }
}
