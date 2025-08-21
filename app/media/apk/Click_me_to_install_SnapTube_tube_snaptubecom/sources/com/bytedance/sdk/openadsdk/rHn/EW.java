package com.bytedance.sdk.openadsdk.rHn;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.ypP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.MBridgeConstans;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class EW {
    private static int EW(int i) {
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i != 5 && i != 15) {
                        return -1;
                    }
                }
            }
        }
        return i2;
    }

    public static List<String> EW(List<String> list, boolean z) {
        String EW = ypP.EW(PS.EW());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(EW)) {
                next = next.replace("{UID}", EW).replace("__UID__", EW);
            }
            if (z) {
                next = EW(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private static String EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TrackAdUrlUtils", e.getMessage());
            return str;
        }
    }

    public static List<String> EW(List<String> list, boolean z, UtC utC) {
        String EW = ypP.EW(PS.EW());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (next.contains("{TS}") || next.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                next = next.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            if ((next.contains("{UID}") || next.contains("__UID__")) && !TextUtils.isEmpty(EW)) {
                next = next.replace("{UID}", EW).replace("__UID__", EW);
            }
            if (next.contains("__CID__") && utC != null && !TextUtils.isEmpty(utC.QK())) {
                next = next.replace("__CID__", utC.QK());
            }
            if (next.contains("__CTYPE__") && utC != null) {
                next = next.replace("__CTYPE__", String.valueOf(EW(utC.Gx())));
            }
            if (next.contains("__GAID__")) {
                next = next.replace("__GAID__", com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP());
            }
            if (next.contains("__OS__")) {
                next = next.replace("__OS__", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            }
            if (next.contains("__UA1__")) {
                next = next.replace("__UA1__", URLEncoder.encode(WDI.lc()));
            }
            if (z) {
                next = EW(next);
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
