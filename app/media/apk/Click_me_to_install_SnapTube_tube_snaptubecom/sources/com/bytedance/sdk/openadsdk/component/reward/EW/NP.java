package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.XiW;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static final SparseArray<WeakReference<com.bytedance.sdk.openadsdk.core.model.UtC>> EW = new SparseArray<>();

    public static void EW(EW ew, Intent intent, Bundle bundle) {
        EW(intent, ew);
        EW(bundle, ew);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.bytedance.sdk.openadsdk.core.model.UtC] */
    public static com.bytedance.sdk.openadsdk.core.model.UtC EW(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np) {
        if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            com.bytedance.sdk.openadsdk.core.model.EW oIF = XiW.EW().oIF();
            r3 = oIF != null ? new com.bytedance.sdk.openadsdk.core.model.du(oIF) : null;
            if (np != null) {
                np.EW(bundle);
            }
            XiW.EW().bTk();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    r3 = new com.bytedance.sdk.openadsdk.core.model.du(com.bytedance.sdk.openadsdk.core.model.EW.NP(new JSONObject(stringExtra)));
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFDM", "", e);
            }
        }
        if (bundle != null) {
            try {
                WeakReference<com.bytedance.sdk.openadsdk.core.model.UtC> weakReference = EW.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    r3 = weakReference.get();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFDM", "", th);
            }
        }
        if (r3 != null) {
            r3.EW(r3.PS(), 7);
        }
        return r3;
    }

    public static void EW(Intent intent, EW ew) {
        if (intent == null) {
            return;
        }
        ew.rHn.lc(intent.getBooleanExtra("video_is_cached", false));
        ew.Yx = intent.getStringExtra("multi_process_listener_key");
        ew.ob = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void EW(Bundle bundle, EW ew) {
        if (bundle == null) {
            return;
        }
        ew.Yx = bundle.getString("multi_process_listener_key");
        ew.rHn.lc(bundle.getBoolean("video_is_cached", false));
        ew.oKp = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            ew.rHn.EW(bundle.getLong("video_current", 0L));
        }
        ew.EW(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void EW(EW ew, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = ew.NP;
            EW.append(utC.hashCode(), new WeakReference<>(utC));
            bundle.putInt("meta_tmp", utC.hashCode());
            bundle.putString("multi_process_listener_key", ew.Yx);
            bundle.putBoolean("video_is_cached", ew.rHn.fH());
            bundle.putLong("video_current", ew.rHn.oIF());
            bundle.putBoolean("is_mute", ew.oKp);
            bundle.putBoolean("has_show_skip_btn", ew.eUA);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void EW(android.content.Intent r2, android.app.Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.EW r5, java.lang.String r6) {
        /*
            if (r3 != 0) goto L8
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r3)
            goto L1d
        L8:
            android.view.WindowManager r3 = r3.getWindowManager()     // Catch: java.lang.Exception -> L15
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch: java.lang.Exception -> L15
            int r3 = r3.getRotation()     // Catch: java.lang.Exception -> L15
            goto L1e
        L15:
            r3 = move-exception
            java.lang.String r0 = "TTAD.RFDM"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.ypP.EW(r0, r1, r3)
        L1d:
            r3 = 0
        L1e:
            java.lang.String r0 = "orientation_angle"
            r2.putExtra(r0, r3)
            java.lang.String r3 = "video_is_cached"
            r2.putExtra(r3, r4)
            boolean r3 = com.bytedance.sdk.openadsdk.multipro.NP.lc()
            if (r3 == 0) goto L49
            org.json.JSONObject r3 = r5.ypP()
            if (r3 != 0) goto L3a
            java.lang.String r2 = "toJsonObj return null"
            com.bytedance.sdk.component.utils.ypP.NP(r2)
            return
        L3a:
            java.lang.String r4 = "multi_process_ad_info"
            java.lang.String r3 = r3.toString()
            r2.putExtra(r4, r3)
            java.lang.String r3 = "multi_process_listener_key"
            r2.putExtra(r3, r6)
            return
        L49:
            com.bytedance.sdk.openadsdk.core.XiW r2 = com.bytedance.sdk.openadsdk.core.XiW.EW()
            r2.bTk()
            com.bytedance.sdk.openadsdk.core.XiW r2 = com.bytedance.sdk.openadsdk.core.XiW.EW()
            r2.EW(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.EW.NP.EW(android.content.Intent, android.app.Activity, boolean, com.bytedance.sdk.openadsdk.core.model.EW, java.lang.String):void");
    }
}
