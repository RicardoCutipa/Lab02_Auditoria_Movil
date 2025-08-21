package com.bytedance.sdk.component.NP.EW.EW.EW;

import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dms;
/* loaded from: classes.dex */
public class Zd extends YB {
    public oA dZO;
    public EW seu;

    public Zd(YB.EW ew) {
        super(ew);
        oA oAVar = new oA();
        this.dZO = oAVar;
        this.seu = new EW(oAVar.NP());
    }

    @Override // com.bytedance.sdk.component.NP.EW.YB
    public com.bytedance.sdk.component.NP.EW.Zd EW() {
        return this.dZO;
    }

    @Override // com.bytedance.sdk.component.NP.EW.YB
    public com.bytedance.sdk.component.NP.EW.NP EW(dms dmsVar) {
        dmsVar.EW(this);
        if (dmsVar.NP() == null || dmsVar.NP().EW() == null || TextUtils.isEmpty(dmsVar.NP().EW().toString())) {
            return null;
        }
        if (EW.EW != null && EW.EW.NP() && this.seu.oA() && !"setting".equals(dmsVar.bTk())) {
            NP np = new NP(dmsVar, this.seu);
            this.seu.lc().add(np);
            return np;
        }
        NP np2 = new NP(dmsVar, this.dZO);
        this.dZO.lc().add(np2);
        return np2;
    }
}
