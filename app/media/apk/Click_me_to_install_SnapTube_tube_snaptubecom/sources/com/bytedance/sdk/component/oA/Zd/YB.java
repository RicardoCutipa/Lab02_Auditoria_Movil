package com.bytedance.sdk.component.oA.Zd;

import com.bytedance.sdk.openadsdk.TTAdConstant;
/* loaded from: classes.dex */
public class YB extends EW {
    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(final com.bytedance.sdk.component.oA.lc.lc lcVar) {
        final com.bytedance.sdk.component.oA.lc.bTk du = lcVar.du();
        com.bytedance.sdk.component.oA.Zd Zd = du.Zd();
        lcVar.EW(false);
        try {
            com.bytedance.sdk.component.oA.bTk EW = Zd.EW(new com.bytedance.sdk.component.oA.NP.lc(lcVar.EW(), lcVar.dms(), lcVar.Wd(), lcVar.Ps()));
            int NP = EW.NP();
            lcVar.EW(EW.EW());
            if (EW.NP() == 200) {
                final byte[] bArr = (byte[]) EW.lc();
                lcVar.EW(new NP(bArr, EW));
                final String AJB = lcVar.AJB();
                final com.bytedance.sdk.component.oA.NP fg = lcVar.fg();
                if (fg.lc()) {
                    du.NP(lcVar.fg()).EW(AJB, bArr);
                }
                du.bTk().submit(new Runnable() { // from class: com.bytedance.sdk.component.oA.Zd.YB.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (fg.Zd()) {
                            du.lc(lcVar.fg()).EW(AJB, bArr);
                        }
                    }
                });
                return;
            }
            du.dZO();
            Object lc = EW.lc();
            EW(NP, EW.Zd(), lc instanceof Throwable ? (Throwable) lc : null, lcVar);
        } catch (Throwable th) {
            EW(TTAdConstant.IMAGE_MODE_CAROUSEL_IMG, "net request failed!", th, lcVar);
        }
    }

    private void EW(int i, String str, Throwable th, com.bytedance.sdk.component.oA.lc.lc lcVar) {
        lcVar.EW(new dZO(i, str, th));
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "net_request";
    }
}
