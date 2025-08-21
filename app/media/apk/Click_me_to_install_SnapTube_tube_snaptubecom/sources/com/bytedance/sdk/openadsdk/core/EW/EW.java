package com.bytedance.sdk.openadsdk.core.EW;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Mw.Zd;
import com.bytedance.sdk.openadsdk.Mw.lc;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.model.NP;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
/* loaded from: classes.dex */
public class EW implements du.EW {
    private final du.EW EW;
    private final AdSlot NP;

    public EW(du.EW ew, AdSlot adSlot) {
        this.EW = ew;
        this.NP = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.core.du.EW
    public void EW(final int i, final String str) {
        AdSlot adSlot;
        if (this.EW != null) {
            if (!MP.oA() && ((adSlot = this.NP) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.fg.EW.EW("getads_callback_async", 0) != 1)) {
                MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EW.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EW.this.EW.EW(i, str);
                    }
                });
            } else {
                this.EW.EW(i, str);
            }
            AdSlot adSlot2 = this.NP;
            if (adSlot2 == null || adSlot2.isPreload()) {
                return;
            }
            lc.lc(new Zd() { // from class: com.bytedance.sdk.openadsdk.core.EW.EW.2
                @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                    ew.NP("load_ad");
                    ew.lc(EW.this.NP.getCodeId());
                    ew.Zd(WDI.lc(EW.this.NP.getDurationSlotType()));
                    ew.EW(BuildConfig.VERSION_NAME);
                    ew.oIF(WDI.EW(EW.this.NP).toString());
                    return ew;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.du.EW
    public void EW(final com.bytedance.sdk.openadsdk.core.model.EW ew, final NP np) {
        AdSlot adSlot;
        if (this.EW != null) {
            if (!MP.oA() && ((adSlot = this.NP) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.fg.EW.EW("getads_callback_async", 0) != 1)) {
                MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.EW.EW.3
                    @Override // java.lang.Runnable
                    public void run() {
                        EW.this.EW.EW(ew, np);
                    }
                });
            } else {
                this.EW.EW(ew, np);
            }
            AdSlot adSlot2 = this.NP;
            if (adSlot2 == null || adSlot2.isPreload()) {
                return;
            }
            lc.NP(new Zd() { // from class: com.bytedance.sdk.openadsdk.core.EW.EW.4
                @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                    ew2.NP("load_ad");
                    ew2.lc(EW.this.NP.getCodeId());
                    ew2.Zd(WDI.lc(EW.this.NP.getDurationSlotType()));
                    ew2.EW(BuildConfig.VERSION_NAME);
                    ew2.oIF(WDI.EW(EW.this.NP).toString());
                    return ew2;
                }
            });
        }
    }
}
