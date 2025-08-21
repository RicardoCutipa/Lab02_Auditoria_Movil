package com.bytedance.sdk.component.oA.Zd;
/* loaded from: classes.dex */
public class NP implements seu {
    private byte[] EW;
    private com.bytedance.sdk.component.oA.bTk NP;

    public NP(byte[] bArr, com.bytedance.sdk.component.oA.bTk btk) {
        this.EW = bArr;
        this.NP = btk;
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        seu dzo;
        int ypP = lcVar.ypP();
        lcVar.EW(this.EW.length);
        if (ypP != 2) {
            if (ypP != 3) {
                boolean NP = com.bytedance.sdk.component.oA.lc.lc.EW.NP(this.EW);
                if (NP) {
                    dzo = new dms(this.EW, this.NP, NP);
                } else if (com.bytedance.sdk.component.oA.lc.lc.EW.EW(this.EW)) {
                    dzo = new oA(this.EW, this.NP);
                } else {
                    dzo = new dms(this.EW, this.NP, NP);
                }
            } else {
                byte[] bArr = this.EW;
                dzo = new dms(bArr, this.NP, com.bytedance.sdk.component.oA.lc.lc.EW.NP(bArr));
            }
        } else if (com.bytedance.sdk.component.oA.lc.lc.EW.EW(this.EW)) {
            dzo = new oA(this.EW, this.NP);
        } else if (this.NP == null) {
            dzo = new YB();
        } else {
            dzo = new dZO(1001, "not image format", null);
        }
        lcVar.EW(dzo);
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "image_type";
    }
}
