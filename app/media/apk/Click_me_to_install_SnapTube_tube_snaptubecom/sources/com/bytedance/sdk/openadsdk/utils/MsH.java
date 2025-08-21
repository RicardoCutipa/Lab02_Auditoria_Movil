package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;
/* loaded from: classes2.dex */
public class MsH {
    public static void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, Double d) {
        if (utC == null || utC.Fs() == null) {
            return;
        }
        Map<String, Object> Fs = utC.Fs();
        try {
            Object obj = utC.Fs().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str = (String) Fs.get("nurl");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (d != null) {
                    str = str.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                }
                com.bytedance.sdk.openadsdk.core.PS.lc().EW(str);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.ypP.NP("report Win error");
        }
    }

    public static void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, Double d, String str, String str2) {
        if (utC == null || utC.Fs() == null) {
            return;
        }
        Map<String, Object> Fs = utC.Fs();
        try {
            Object obj = utC.Fs().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str3 = (String) Fs.get("lurl");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                if (d != null) {
                    str3 = str3.replace("${AUCTION_PRICE}", String.valueOf(d));
                }
                if (str != null) {
                    str3 = str3.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    str3 = str3.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.PS.lc().EW(str3);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.ypP.NP("report Loss error");
        }
    }
}
