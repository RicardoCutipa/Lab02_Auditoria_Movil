package com.bytedance.sdk.openadsdk.mediation.YB;

import android.text.TextUtils;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class dms {
    public static int EW(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("network_ad_num_")) {
                return Integer.valueOf(str.substring(15)).intValue();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String EW(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            sb.append(iArr[i]);
            if (i != iArr.length - 1) {
                sb.append(RequestTimeModel.DELIMITER);
            }
        }
        return sb.toString();
    }
}
