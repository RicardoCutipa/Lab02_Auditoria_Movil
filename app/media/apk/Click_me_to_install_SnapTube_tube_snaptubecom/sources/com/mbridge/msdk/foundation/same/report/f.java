package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.ad;
import org.json.JSONArray;
/* loaded from: classes3.dex */
public class f {
    private static String a = "DomainReport";

    public static boolean a(com.mbridge.msdk.c.g gVar, String str) {
        if (gVar == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            int O = gVar.O();
            JSONArray M = gVar.M();
            JSONArray L = gVar.L();
            if (L != null) {
                for (int i = 0; i < L.length(); i++) {
                    if (str.contains(L.getString(i))) {
                        return false;
                    }
                }
            }
            if (O != 2) {
                return true;
            }
            if (M != null) {
                for (int i2 = 0; i2 < M.length(); i2++) {
                    if (str.contains(M.getString(i2))) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            ad.b(a, e.getMessage());
            return true;
        }
    }
}
