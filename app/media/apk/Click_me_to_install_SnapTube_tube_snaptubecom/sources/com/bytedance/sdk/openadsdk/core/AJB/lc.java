package com.bytedance.sdk.openadsdk.core.AJB;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.oA;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private static boolean EW = false;

    public static void EW() {
        if (!EW && PS.Zd().ktR()) {
            NP.NP();
            EW = NP.NP().lc();
        }
    }

    public static void NP(String str) {
        if (TextUtils.isEmpty(str) || !PS.Zd().ktR()) {
            return;
        }
        NP.NP().NP(str);
    }

    public static long Zd() {
        if (PS.Zd().ktR()) {
            return NP.NP().bTk();
        }
        return 0L;
    }

    public static String bTk() {
        if (PS.Zd().ktR()) {
            return NP.NP().Zd();
        }
        return null;
    }

    public static String lc() {
        if (PS.Zd().ktR()) {
            return NP.NP().oA();
        }
        return "";
    }

    public static int oA() {
        if (PS.Zd().ktR()) {
            return NP.NP().oIF();
        }
        return 6;
    }

    public static void NP() {
        if (PS.Zd().ktR()) {
            NP.NP().EW();
        }
    }

    public static void EW(String str) {
        if (TextUtils.isEmpty(str) && PS.Zd().ktR()) {
            NP.NP().EW(str);
        }
    }

    public static void EW(UtC utC, String str) {
        long j;
        long j2;
        long j3;
        Object obj;
        if (PS.Zd().ktR()) {
            HashMap hashMap = new HashMap();
            hashMap.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            hashMap.put("au_show", str);
            if (utC != null) {
                String xU = utC.xU();
                String str2 = "-1";
                if (!TextUtils.isEmpty(xU)) {
                    hashMap.put("request_id", xU);
                } else {
                    hashMap.put("request_id", "-1");
                }
                try {
                    long j4 = -1;
                    if (utC.BNu() != null) {
                        j = utC.BNu().optLong("ad_id", -1L);
                        j2 = utC.BNu().optLong("rit", -1L);
                        j3 = utC.BNu().optLong("ad_slot_type", -1L);
                        str2 = utC.BNu().optString("ad_type", "-1");
                    } else {
                        j = -1;
                        j2 = -1;
                        j3 = -1;
                    }
                    hashMap.put("ad_id", Long.valueOf(j));
                    hashMap.put("rit", Long.valueOf(j2));
                    hashMap.put("ad_slot_type", Long.valueOf(j3));
                    hashMap.put("ad_type", str2);
                    Map<String, Object> Fs = utC.Fs();
                    if (Fs != null && (obj = Fs.get(TTAdConstant.SDK_BIDDING_TYPE)) != null) {
                        j4 = Long.parseLong(obj.toString());
                    }
                    hashMap.put(TTAdConstant.SDK_BIDDING_TYPE, Long.valueOf(j4));
                    NP.NP().EW(PglSSManager.REPORT_SCENE_ADSHOW, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static Map<String, String> EW(String str, String str2) {
        if (PS.Zd().ktR()) {
            return NP.NP().EW(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    public static void EW(MotionEvent motionEvent) {
        if (PS.Zd().ktR()) {
            NP.NP().EW(motionEvent);
        }
    }

    public static void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (PS.Zd().ktR()) {
                EW();
                if (oA() == 0) {
                    jSONObject.put("sec_did", NP.NP().Zd());
                    String EW2 = oA.EW(jSONObject.toString());
                    Map<String, String> EW3 = NP.NP().EW("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", EW2 != null ? EW2.getBytes() : new byte[0]);
                    if (EW3 != null && EW3.size() > 0) {
                        for (String str : EW3.keySet()) {
                            jSONObject.put(str, EW3.get(str));
                        }
                        jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                        jSONObject.put("pangle_m", EW2);
                    } else {
                        jSONObject.put("pglx", "8");
                    }
                    jSONObject.put("ec", NP.NP().bTk());
                    return;
                }
                jSONObject.put("pglx", String.valueOf(oA()));
                return;
            }
            jSONObject.put("pglx", "6");
        } catch (Throwable th) {
            ypP.EW("SecSdkHelperUtil", th.getMessage());
            try {
                jSONObject.put("pglx", "7");
            } catch (JSONException unused) {
            }
        }
    }
}
