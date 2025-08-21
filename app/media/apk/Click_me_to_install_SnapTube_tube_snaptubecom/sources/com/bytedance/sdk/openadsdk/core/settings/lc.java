package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.utils.nY;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private static final ConcurrentHashMap<String, NP> EW = new ConcurrentHashMap<>();

    @WorkerThread
    public static void EW(boolean z) {
        String EW2;
        File NP = NP();
        if (!NP.exists()) {
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                EW2 = com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_settings", "ad_slot_conf", null);
            } else {
                EW2 = nY.EW("tt_sdk_settings", PS.EW()).EW("ad_slot_conf", (String) null);
            }
            if (TextUtils.isEmpty(EW2)) {
                return;
            }
            try {
                HashMap<String, NP> NP2 = NP(new JSONArray(EW2));
                if (NP2.isEmpty()) {
                    return;
                }
                ConcurrentHashMap<String, NP> concurrentHashMap = EW;
                concurrentHashMap.clear();
                concurrentHashMap.putAll(NP2);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        try {
            HashMap<String, NP> NP3 = NP(new JSONArray(new String(com.bytedance.sdk.component.utils.bTk.Zd(NP))));
            if (NP3.isEmpty()) {
                return;
            }
            for (Map.Entry<String, NP> entry : NP3.entrySet()) {
                String key = entry.getKey();
                NP value = entry.getValue();
                if (value.WDI && !z) {
                    NP np = EW.get(key);
                    if (np != null) {
                        np.pi = value.kso;
                    }
                } else {
                    EW.put(key, value);
                }
            }
        } catch (Exception unused2) {
        }
    }

    @NonNull
    private static HashMap<String, NP> NP(JSONArray jSONArray) {
        HashMap<String, NP> hashMap = new HashMap<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                NP EW2 = EW(jSONArray.getJSONObject(i));
                if (EW2 != null) {
                    hashMap.put(EW2.EW, EW2);
                }
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }

    @NonNull
    private static File NP() {
        return new File(PS.EW().getFilesDir(), "tt_ads_conf");
    }

    private static NP NP(String str) {
        return new NP(str, 1);
    }

    private static NP EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new NP(jSONObject);
    }

    @NonNull
    public static NP EW(String str) {
        NP np = EW.get(str);
        return np == null ? NP(str) : np;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb A[ORIG_RETURN, RETURN] */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void EW(org.json.JSONArray r5) {
        /*
            if (r5 != 0) goto L3
            return
        L3:
            java.io.File r0 = NP()
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r0.getParent()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r0.getName()
            r3.append(r4)
            java.lang.String r4 = ".tmp"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.<init>(r2, r3)
            r2 = 0
            boolean r3 = r1.exists()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            if (r3 == 0) goto L35
            r1.delete()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            goto L35
        L30:
            r5 = move-exception
            goto Lbc
        L33:
            r0 = move-exception
            goto L65
        L35:
            java.io.FileWriter r3 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r3.write(r2)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r1.renameTo(r0)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.String r0 = "tt_sdk_settings"
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.PS.EW()     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            com.bytedance.sdk.openadsdk.utils.nY r0 = com.bytedance.sdk.openadsdk.utils.nY.EW(r0, r2)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.String r2 = "ad_slot_conf"
            r0.EW(r2)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            boolean r0 = r1.exists()
            if (r0 == 0) goto L5c
            r1.delete()
        L5c:
            com.bytedance.sdk.openadsdk.utils.AJB.EW(r3)
            goto L78
        L60:
            r5 = move-exception
            r2 = r3
            goto Lbc
        L63:
            r0 = move-exception
            r2 = r3
        L65:
            java.lang.String r3 = "SdkSettings.AdSlot"
            java.lang.String r4 = "saveAdSlotToLocal: "
            android.util.Log.e(r3, r4, r0)     // Catch: java.lang.Throwable -> L30
            boolean r0 = r1.exists()
            if (r0 == 0) goto L75
            r1.delete()
        L75:
            com.bytedance.sdk.openadsdk.utils.AJB.EW(r2)
        L78:
            java.util.HashMap r5 = NP(r5)
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Lbb
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L8a:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            com.bytedance.sdk.openadsdk.core.settings.NP r0 = (com.bytedance.sdk.openadsdk.core.settings.NP) r0
            boolean r2 = r0.WDI
            if (r2 == 0) goto Lb5
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.settings.NP> r2 = com.bytedance.sdk.openadsdk.core.settings.lc.EW
            java.lang.Object r1 = r2.get(r1)
            com.bytedance.sdk.openadsdk.core.settings.NP r1 = (com.bytedance.sdk.openadsdk.core.settings.NP) r1
            if (r1 == 0) goto L8a
            java.lang.String r0 = r0.kso
            r1.pi = r0
            goto L8a
        Lb5:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.settings.NP> r2 = com.bytedance.sdk.openadsdk.core.settings.lc.EW
            r2.put(r1, r0)
            goto L8a
        Lbb:
            return
        Lbc:
            boolean r0 = r1.exists()
            if (r0 == 0) goto Lc5
            r1.delete()
        Lc5:
            com.bytedance.sdk.openadsdk.utils.AJB.EW(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.lc.EW(org.json.JSONArray):void");
    }

    public static void EW() {
        File NP = NP();
        if (NP.exists()) {
            NP.delete();
        }
    }
}
