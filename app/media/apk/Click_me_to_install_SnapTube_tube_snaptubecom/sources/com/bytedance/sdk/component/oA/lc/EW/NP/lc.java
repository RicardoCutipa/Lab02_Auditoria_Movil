package com.bytedance.sdk.component.oA.lc.EW.NP;

import com.bytedance.sdk.component.oA.du;
/* loaded from: classes.dex */
public class lc implements du {
    private int EW;
    private int NP;
    private com.bytedance.sdk.component.oA.lc.EW.lc<String, byte[]> lc;

    public lc(int i, int i2) {
        this.NP = i;
        this.EW = i2;
        this.lc = new com.bytedance.sdk.component.oA.lc.EW.lc<String, byte[]>(i) { // from class: com.bytedance.sdk.component.oA.lc.EW.NP.lc.1
            @Override // com.bytedance.sdk.component.oA.lc.EW.lc
            /* renamed from: EW */
            public int NP(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public boolean NP(String str) {
        return this.lc.EW((com.bytedance.sdk.component.oA.lc.EW.lc<String, byte[]>) str) != null;
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public boolean EW(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.lc.EW(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public byte[] EW(String str) {
        return this.lc.EW((com.bytedance.sdk.component.oA.lc.EW.lc<String, byte[]>) str);
    }
}
