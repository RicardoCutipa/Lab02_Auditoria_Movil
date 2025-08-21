package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jio;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class NP implements jio {
    List<Zd> EW = new ArrayList();

    public NP(View view, List<com.bytedance.sdk.component.adexpress.dynamic.Zd.EW> list) {
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew : list) {
            Zd EW = lc.EW().EW(view, ew);
            if (EW != null) {
                this.EW.add(EW);
            }
        }
    }

    public void EW() {
        for (Zd zd : this.EW) {
            try {
                zd.lc();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jio
    public void NP() {
        for (Zd zd : this.EW) {
            try {
                zd.NP();
            } catch (Exception unused) {
            }
        }
    }
}
