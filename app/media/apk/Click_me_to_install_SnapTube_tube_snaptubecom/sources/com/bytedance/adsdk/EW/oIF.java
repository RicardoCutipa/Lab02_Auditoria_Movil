package com.bytedance.adsdk.EW;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class oIF {
    public static Object EW(com.bytedance.adsdk.EW.NP.EW.EW ew) {
        oA EW;
        if (ew == null || (EW = EW(ew.EW())) == null) {
            return null;
        }
        return EW.EW(null, ew.NP());
    }

    public static oA EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 3143097:
                if (str.equals("find")) {
                    c = 0;
                    break;
                }
                break;
            case 96955127:
                if (str.equals("exist")) {
                    c = 1;
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c = 2;
                    break;
                }
                break;
            case 2056988195:
                if (str.equals("isDigit")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new lc();
            case 1:
                return new NP();
            case 2:
                return new bTk();
            case 3:
                return new Zd();
            default:
                return null;
        }
    }
}
