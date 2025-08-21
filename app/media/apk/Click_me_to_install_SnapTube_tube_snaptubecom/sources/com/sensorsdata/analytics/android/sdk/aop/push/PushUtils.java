package com.sensorsdata.analytics.android.sdk.aop.push;
/* loaded from: classes3.dex */
public class PushUtils {
    public static String getJPushSDKName(byte b) {
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        if (b != 5) {
                            return null;
                        }
                        return "vivo";
                    }
                    return "OPPO";
                }
                return "Meizu";
            }
            return "HUAWEI";
        }
        return "Xiaomi";
    }
}
