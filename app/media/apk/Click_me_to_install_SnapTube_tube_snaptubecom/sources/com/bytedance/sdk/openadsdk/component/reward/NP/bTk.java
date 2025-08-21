package com.bytedance.sdk.openadsdk.component.reward.NP;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.du;
import com.bytedance.sdk.openadsdk.core.model.rHn;
/* loaded from: classes.dex */
public class bTk {
    @NonNull
    public static NP EW(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        UtC utC = ew.NP;
        if ((utC instanceof du) && ((du) utC).FD()) {
            return new oA(ew);
        }
        if (rHn.UtC(utC)) {
            return new seu(ew);
        }
        if (oIF.EW(utC)) {
            return new oIF(ew);
        }
        if (dZO.EW(utC)) {
            return new dZO(ew);
        }
        if (seu.EW(utC)) {
            return new seu(ew);
        }
        if (lc.EW(utC)) {
            return new lc(ew);
        }
        return new Zd(ew);
    }
}
