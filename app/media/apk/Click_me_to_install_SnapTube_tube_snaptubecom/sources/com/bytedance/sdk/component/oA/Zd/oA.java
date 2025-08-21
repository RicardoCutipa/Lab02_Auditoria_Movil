package com.bytedance.sdk.component.oA.Zd;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public class oA extends EW {
    private byte[] EW;
    private com.bytedance.sdk.component.oA.bTk NP;

    public oA(byte[] bArr, com.bytedance.sdk.component.oA.bTk btk) {
        this.EW = bArr;
        this.NP = btk;
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        com.bytedance.sdk.component.oA.lc.bTk du = lcVar.du();
        com.bytedance.sdk.component.oA.lc.NP.EW EW = du.EW(lcVar);
        try {
            lcVar.Ps();
            Bitmap EW2 = EW.EW(this.EW);
            if (EW2 != null) {
                lcVar.EW(new dms(EW2, this.NP, false));
                du.EW(lcVar.fg()).EW(lcVar.oA(), EW2);
                return;
            }
            EW(1002, "decode failed bitmap null", null, lcVar);
        } catch (Throwable th) {
            EW(1002, "decode failed:" + th.getMessage(), th, lcVar);
        }
    }

    private void EW(int i, String str, Throwable th, com.bytedance.sdk.component.oA.lc.lc lcVar) {
        if (this.NP == null) {
            lcVar.EW(new YB());
        } else {
            lcVar.EW(new dZO(i, str, th));
        }
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "decode";
    }
}
