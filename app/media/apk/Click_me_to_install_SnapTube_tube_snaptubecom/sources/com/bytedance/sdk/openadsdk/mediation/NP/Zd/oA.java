package com.bytedance.sdk.openadsdk.mediation.NP.Zd;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.BuildConfig;
import java.util.List;
import org.json.JSONArray;
/* loaded from: classes.dex */
public final class oA {
    private static JSONArray EW;

    public static void EW(final Context context, final List<oIF> list, final int i, final int i2) {
        EW(new dZO() { // from class: com.bytedance.sdk.openadsdk.mediation.NP.Zd.oA.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.dZO
            public void EW() {
                com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.NP.EW().EW(context, list, i, i2);
            }
        });
    }

    public static JSONArray NP() {
        return EW;
    }

    public static void EW(dZO dzo) {
        com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(dzo);
    }

    public static void EW(@NonNull Context context, @NonNull EW ew) {
        if (context == null) {
            Log.d("PAGMediationSDK_SDK_Init", "GMMediationAdSdk initialization failed, context cannot be null");
        } else if (ew == null) {
            Log.d("PAGMediationSDK_SDK_Init", "GMMediationAdSdk initialization failed, GMAdConfig cannot be null");
        } else {
            com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(context);
            com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW(ew.EW());
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().seu();
            if (ew.lc()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW();
                com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().EW().EW();
                com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().NP().EW();
                com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().lc().EW();
            }
            com.bytedance.sdk.openadsdk.mediation.seu.NP.EW(ew, context.getApplicationContext());
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().AJB();
        }
    }

    public static String EW() {
        return BuildConfig.VERSION_NAME;
    }

    public static void EW(Context context) throws Throwable {
        String string = context.getSharedPreferences("tt_mediation_rits", 0).getString("rits", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        EW = new JSONArray(string);
    }

    public static void EW(JSONArray jSONArray) {
        EW = jSONArray;
    }
}
