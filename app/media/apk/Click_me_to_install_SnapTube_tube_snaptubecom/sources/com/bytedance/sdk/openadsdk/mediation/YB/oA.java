package com.bytedance.sdk.openadsdk.mediation.YB;

import android.content.Context;
import android.content.pm.Signature;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
/* loaded from: classes.dex */
public class oA {
    private static HashMap<String, ArrayList<String>> EW = new HashMap<>();

    public static ArrayList<String> EW(Context context, String str) {
        Signature[] NP;
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (EW.get(str) != null) {
                return EW.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : NP(context, packageName)) {
                    String str2 = "error!";
                    if (SameMD5.TAG.equals(str)) {
                        str2 = EW(signature, SameMD5.TAG);
                    } else if ("SHA1".equals(str)) {
                        str2 = EW(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        str2 = EW(signature, "SHA256");
                    }
                    arrayList.add(str2);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(e.toString());
            }
            EW.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] NP(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(e.toString());
            return null;
        }
    }

    private static String EW(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] digest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(e.toString());
            return "error!";
        }
    }
}
