package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.MsH;
import com.bytedance.sdk.openadsdk.utils.rHn;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
class bTk extends PAGInterstitialAd {
    private boolean AJB;
    private final Context EW;
    private final com.bytedance.sdk.openadsdk.core.model.EW NP;
    private com.bytedance.sdk.openadsdk.EW.lc.NP Zd;
    private final boolean lc;
    private boolean seu;
    private final AtomicBoolean bTk = new AtomicBoolean(false);
    private boolean oIF = false;
    private boolean oA = false;
    private final String dZO = rHn.EW();

    public bTk(Context context, com.bytedance.sdk.openadsdk.core.model.EW ew, boolean z) {
        this.EW = context;
        this.NP = ew;
        this.lc = z;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.EW ew = this.NP;
        if (ew != null && ew.oA() != null && this.NP.oA().Fs() != null) {
            try {
                return this.NP.oA().Fs().get(str);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("TTFullScreenVideoAdImpl", th.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.EW ew = this.NP;
        if (ew != null && ew.oA() != null) {
            Map<String, Object> Fs = this.NP.oA().Fs();
            if (Fs == null) {
                Fs = new HashMap<>();
            }
            Fs.put("is_cache", Boolean.valueOf(this.lc));
            return Fs;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (!this.AJB) {
            MsH.EW(this.NP.oA(), d, str, str2);
            this.AJB = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.Zd = new com.bytedance.sdk.openadsdk.component.lc.EW(pAGInterstitialAdInteractionCallback);
        EW(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.Zd = new com.bytedance.sdk.openadsdk.component.lc.EW(pAGInterstitialAdInteractionListener);
        EW(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void show(android.app.Activity r12) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.bTk.show(android.app.Activity):void");
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (!this.seu) {
            MsH.EW(this.NP.oA(), d);
            this.seu = true;
        }
    }

    public void EW(boolean z) {
        this.oIF = z;
    }

    public void EW() {
        if (this.bTk.get()) {
            return;
        }
        this.oA = true;
    }

    private static boolean EW(UtC utC) {
        if (utC == null) {
            return false;
        }
        int Mw = utC.Mw();
        return (utC.Ps() != 2 || Mw == 5 || Mw == 33 || Mw == 6 || Mw == 19 || Mw == 12) ? false : true;
    }

    private void EW(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            MP.lc(new com.bytedance.sdk.component.dZO.dZO("FullScreen_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.bTk.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.EW EW = com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW();
                    if (i == 1 && bTk.this.Zd != null) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.NP.lc lcVar = new com.bytedance.sdk.openadsdk.multipro.aidl.NP.lc(bTk.this.Zd);
                        IListenerManager asInterface = IListenerManager.Stub.asInterface(EW.EW(1));
                        if (asInterface != null) {
                            try {
                                asInterface.registerFullVideoListener(bTk.this.dZO, lcVar);
                            } catch (RemoteException e) {
                                com.bytedance.sdk.component.utils.ypP.EW("TTFullScreenVideoAdImpl", e.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }
}
