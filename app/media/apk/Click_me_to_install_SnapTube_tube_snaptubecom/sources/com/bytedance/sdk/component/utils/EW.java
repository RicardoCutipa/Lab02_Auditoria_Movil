package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {

    /* renamed from: com.bytedance.sdk.component.utils.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0126EW {
        static final Random EW = EW.lc();
    }

    public static JSONObject EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return EW(jSONObject.toString());
    }

    public static String NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String EW = EW();
        String EW2 = EW(EW, 32);
        String NP = NP();
        String EW3 = (EW2 == null || NP == null) ? null : com.bytedance.sdk.component.Zd.EW.EW(str, NP, EW2);
        return 3 + EW + NP + EW3;
    }

    public static String lc(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String EW = EW(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || EW == null) ? str : com.bytedance.sdk.component.Zd.EW.NP(str.substring(49), substring, EW);
    }

    public static JSONObject EW(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String NP = NP(str);
                if (!TextUtils.isEmpty(NP)) {
                    jSONObject.put("message", NP);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static Random lc() {
        SecureRandom instanceStrong;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                instanceStrong = SecureRandom.getInstanceStrong();
                return instanceStrong;
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String NP() {
        String EW = EW(8);
        if (EW == null || EW.length() != 16) {
            return null;
        }
        return EW;
    }

    public static String EW() {
        String EW = EW(16);
        if (EW == null || EW.length() != 32) {
            return null;
        }
        return EW;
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
            C0126EW.EW.nextBytes(bArr);
            return oA.EW(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
