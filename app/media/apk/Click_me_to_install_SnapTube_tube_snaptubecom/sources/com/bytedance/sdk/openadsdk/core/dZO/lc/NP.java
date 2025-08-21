package com.bytedance.sdk.openadsdk.core.dZO.lc;

import com.bytedance.sdk.component.oIF.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.oA.NP.lc;
import com.bytedance.sdk.openadsdk.mediation.oA.NP.oA;
import java.io.IOException;
/* loaded from: classes.dex */
public class NP implements oA {
    private Zd EW;

    public NP(Zd zd) {
        this.EW = zd;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.NP
    public void EW(String str) {
        Zd zd = this.EW;
        if (zd == null) {
            return;
        }
        zd.NP(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.NP
    public void NP(String str) {
        Zd zd = this.EW;
        if (zd == null) {
            return;
        }
        zd.Zd(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.NP
    public void EW(String str, byte[] bArr) {
        Zd zd = this.EW;
        if (zd == null) {
            return;
        }
        zd.EW(str, bArr);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.NP
    public void EW(String str, String str2) {
        Zd zd = this.EW;
        if (zd == null) {
            return;
        }
        zd.NP(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.NP
    public lc EW() {
        com.bytedance.sdk.component.oIF.NP EW;
        Zd zd = this.EW;
        if (zd == null || (EW = zd.EW()) == null) {
            return null;
        }
        return new EW(EW);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.NP
    public void EW(final com.bytedance.sdk.openadsdk.mediation.oA.NP.EW ew) {
        Zd zd = this.EW;
        if (zd == null || ew == null) {
            return;
        }
        zd.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.dZO.lc.NP.1
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                ew.EW(NP.this, new EW(np));
            }

            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                ew.EW(NP.this, iOException);
            }
        });
    }
}
