package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class NP extends com.bytedance.sdk.component.dZO.dZO {
    private final List<? extends com.bytedance.sdk.component.dZO.dZO> EW;

    public NP(String str, List<? extends com.bytedance.sdk.component.dZO.dZO> list) {
        super(str);
        this.EW = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<? extends com.bytedance.sdk.component.dZO.dZO> list;
        if (Jjt.lc(PS.EW()) != 0 && (list = this.EW) != null) {
            Iterator<? extends com.bytedance.sdk.component.dZO.dZO> it2 = list.iterator();
            while (it2.hasNext()) {
                MP.EW(it2.next(), 1);
                it2.remove();
            }
        }
        try {
            com.bytedance.sdk.component.utils.oIF.EW().removeCallbacks(this);
        } catch (Exception unused) {
        }
    }
}
