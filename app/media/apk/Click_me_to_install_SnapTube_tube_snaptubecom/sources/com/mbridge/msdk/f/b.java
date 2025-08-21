package com.mbridge.msdk.f;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.out.MBConfiguration;
/* loaded from: classes3.dex */
public final class b {
    private static volatile Boolean a;
    private static volatile Boolean b;

    public static boolean a() {
        boolean z;
        if (a == null) {
            try {
                if (Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                a = Boolean.valueOf(z);
                return z;
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    ad.a("CommonUtils", "isChina", e);
                }
            }
        }
        if (a == null || !a.booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        boolean z;
        if (b == null) {
            try {
                if (Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                b = Boolean.valueOf(z);
                return z;
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    ad.a("CommonUtils", "isOversea", e);
                }
            }
        }
        if (b == null || !b.booleanValue()) {
            return false;
        }
        return true;
    }
}
