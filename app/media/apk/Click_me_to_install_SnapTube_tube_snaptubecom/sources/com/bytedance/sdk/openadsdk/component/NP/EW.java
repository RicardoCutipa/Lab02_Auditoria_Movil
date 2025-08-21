package com.bytedance.sdk.openadsdk.component.NP;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Wd.lc;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.bTk;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.dZO;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.model.NP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.fg;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.xW;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;
    private final du NP = PS.lc();

    private EW() {
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public void EW(final Context context, final AdSlot adSlot, final bTk btk) {
        final xW EW2 = xW.EW();
        this.NP.EW(adSlot, new fg(), 5, new du.EW() { // from class: com.bytedance.sdk.openadsdk.component.NP.EW.1
            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(int i, String str) {
                btk.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew, NP np) {
                if (ew.lc() != null && !ew.lc().isEmpty()) {
                    List<UtC> lc = ew.lc();
                    ArrayList arrayList = new ArrayList(lc.size());
                    for (UtC utC : lc) {
                        if (UtC.oA(utC) || (utC != null && utC.VS())) {
                            PAGNativeAd EW3 = EW(context, utC, adSlot);
                            if (btk instanceof PAGNativeAdLoadListener) {
                                arrayList.add(EW3);
                            }
                        }
                        if (UtC.oA(utC) && utC.kso() != null && utC.kso().q() != null) {
                            if (PS.Zd().oA(String.valueOf(utC.KO())) && PS.Zd().Zw()) {
                                if (utC.kso() != null) {
                                    utC.kso().v(1);
                                }
                                if (utC.bfb() != null) {
                                    utC.bfb().v(1);
                                }
                                com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW4 = UtC.EW(CacheDirFactory.getICacheDir(utC.eg()).lc(), utC);
                                EW4.EW("material_meta", utC);
                                EW4.EW("ad_slot", adSlot);
                                com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(EW4, null);
                            }
                            IPMiBroadcastReceiver.EW(context, utC);
                        }
                    }
                    if ((btk instanceof PAGNativeAdLoadListener) && !arrayList.isEmpty()) {
                        AdSlot adSlot2 = adSlot;
                        if (adSlot2 != null && !TextUtils.isEmpty(adSlot2.getBidAdm())) {
                            lc.EW(lc.get(0), EW2.lc());
                        }
                        bTk btk2 = btk;
                        if (btk2 instanceof PAGNativeAdLoadListener) {
                            ((PAGNativeAdLoadListener) btk2).onAdLoaded(arrayList.get(0));
                        }
                        if (np.oA() == null || np.oA().isEmpty()) {
                            return;
                        }
                        NP.EW(np);
                        return;
                    }
                    btk.onError(-4, dZO.EW(-4));
                    np.EW(-4);
                    NP.EW(np);
                    return;
                }
                btk.onError(-3, dZO.EW(-3));
                np.EW(-3);
                NP.EW(np);
            }

            private PAGNativeAd EW(Context context2, UtC utC, AdSlot adSlot2) {
                if (utC.Ps() != 2) {
                    return new com.bytedance.sdk.openadsdk.EW.NP.NP(context2, utC, 5, adSlot2);
                }
                if (utC.kso() != null) {
                    return new com.bytedance.sdk.openadsdk.EW.NP.EW.NP(context2, utC, adSlot2);
                }
                return new com.bytedance.sdk.openadsdk.EW.NP.EW.lc(context2, utC, adSlot2);
            }
        });
    }
}
