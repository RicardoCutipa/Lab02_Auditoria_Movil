package com.bytedance.sdk.openadsdk.component.dZO;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
/* loaded from: classes.dex */
public class NP extends com.bytedance.sdk.openadsdk.core.Wd.Zd.EW {
    public NP(Context context, ViewGroup viewGroup, UtC utC) {
        super(context, viewGroup, utC, null);
    }

    public void EW(Jjt.EW ew) {
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(this.oIF, ew, (oIF) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.EW
    public void UtC() {
        Jjt.EW ew = new Jjt.EW();
        ew.EW(oA());
        ew.lc(dZO());
        ew.NP(bTk());
        ew.Zd(oIF());
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.oA(this.oIF, ew);
    }
}
