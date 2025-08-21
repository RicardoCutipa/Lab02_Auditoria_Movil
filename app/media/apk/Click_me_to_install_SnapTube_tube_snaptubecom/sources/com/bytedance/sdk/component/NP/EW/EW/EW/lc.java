package com.bytedance.sdk.component.NP.EW.EW.EW;

import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.dZO;
import com.bytedance.sdk.component.NP.EW.dms;
import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
public class lc implements dZO.EW {
    List<com.bytedance.sdk.component.NP.EW.dZO> EW;
    dms NP;
    int lc = 0;

    public lc(List<com.bytedance.sdk.component.NP.EW.dZO> list, dms dmsVar) {
        this.EW = list;
        this.NP = dmsVar;
    }

    @Override // com.bytedance.sdk.component.NP.EW.dZO.EW
    public dms EW() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.NP.EW.dZO.EW
    public Jjt EW(dms dmsVar) throws IOException {
        this.NP = dmsVar;
        int i = this.lc + 1;
        this.lc = i;
        if (i >= this.EW.size()) {
            return null;
        }
        return this.EW.get(this.lc).EW(this);
    }
}
