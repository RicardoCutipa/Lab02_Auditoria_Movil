package com.bytedance.sdk.openadsdk.UtC.EW.EW;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
/* loaded from: classes.dex */
public class oIF {
    public static bTk EW(Context context, UtC utC, String str) {
        if (lc.EW()) {
            return new oA(context, utC, str);
        }
        if (WDI.dZO(context)) {
            return new Zd(context, utC, str);
        }
        return new EW(context, utC, str);
    }
}
