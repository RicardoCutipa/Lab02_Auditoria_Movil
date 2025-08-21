package com.bytedance.sdk.openadsdk.mediation.YB;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static Random EW = new SecureRandom();

    public static JSONObject EW(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String EW2 = EW(jSONObject.toString());
                if (!TextUtils.isEmpty(EW2)) {
                    jSONObject2.put("message", EW2);
                    jSONObject2.put("cypher", 3);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(th.getMessage());
            }
        } catch (Throwable unused) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    public static String NP(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String EW2 = EW(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || EW2 == null) ? str : EW.NP(str.substring(49), substring, EW2);
    }

    public static String NP() {
        String EW2 = EW(8);
        if (EW2 == null || EW2.length() != 16) {
            return null;
        }
        return EW2;
    }

    public static JSONObject NP(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            int optInt = jSONObject.optInt("cypher", -1);
            String optString = jSONObject.optString("message");
            if (optInt < 0 || TextUtils.isEmpty(optString)) {
                return null;
            }
            if (optInt == 3) {
                optString = NP(optString);
            }
            if (TextUtils.isEmpty(optString)) {
                return null;
            }
            return new JSONObject(optString);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String EW2 = EW();
        String EW3 = EW(EW2, 32);
        String NP = NP();
        String EW4 = (EW3 == null || NP == null) ? null : EW.EW(str, NP, EW3);
        return 3 + EW2 + NP + EW4;
    }

    public static String EW() {
        String EW2 = EW(16);
        if (EW2 == null || EW2.length() != 32) {
            return null;
        }
        return EW2;
    }

    public static String EW(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String EW(int i) {
        try {
            byte[] bArr = new byte[i];
            EW.nextBytes(bArr);
            return AJB.EW(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
