package com.bytedance.sdk.component.oIF.Zd;

import android.content.Context;
import com.bytedance.sdk.component.oIF.lc.dZO;
import java.util.LinkedHashMap;
/* loaded from: classes.dex */
public class Zd {
    public static void EW(Context context, int i, String str, int i2) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 1) {
                linkedHashMap.put(EW(i2), str);
            }
            if (dZO.EW().EW(i2).Zd() != null) {
                dZO.EW().EW(i2).Zd().EW(context, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String EW(android.content.Context r2, int r3, int r4) {
        /*
            java.lang.String r0 = ""
            r1 = 1
            if (r3 == r1) goto L6
            goto L2a
        L6:
            com.bytedance.sdk.component.oIF.lc.dZO r3 = com.bytedance.sdk.component.oIF.lc.dZO.EW()     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.oIF.lc.bTk r3 = r3.EW(r4)     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.oIF.lc.NP r3 = r3.Zd()     // Catch: java.lang.Exception -> L29
            if (r3 == 0) goto L2a
            com.bytedance.sdk.component.oIF.lc.dZO r3 = com.bytedance.sdk.component.oIF.lc.dZO.EW()     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.oIF.lc.bTk r3 = r3.EW(r4)     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.oIF.lc.NP r3 = r3.Zd()     // Catch: java.lang.Exception -> L29
            java.lang.String r4 = EW(r4)     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = r3.EW(r2, r4, r0)     // Catch: java.lang.Exception -> L29
            goto L2b
        L29:
        L2a:
            r2 = r0
        L2b:
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L33
            java.lang.String r0 = java.lang.String.valueOf(r2)
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oIF.Zd.Zd.EW(android.content.Context, int, int):java.lang.String");
    }

    private static String EW(int i) {
        return "tnc_config".concat(String.valueOf(i));
    }
}
