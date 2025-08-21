package com.bytedance.sdk.openadsdk.rHn.EW;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.MP;
/* loaded from: classes.dex */
public class bTk {
    public static boolean EW(View view, int i) {
        return EW(view, false, i);
    }

    public static boolean EW(View view, boolean z, int i) {
        if (view == null) {
            return false;
        }
        return MP.EW(view, z ? 30 : 50, i);
    }
}
