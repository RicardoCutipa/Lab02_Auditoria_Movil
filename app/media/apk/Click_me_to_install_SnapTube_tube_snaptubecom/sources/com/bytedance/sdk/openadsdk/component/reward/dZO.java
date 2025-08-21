package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.MsH;
import com.bytedance.sdk.openadsdk.utils.rHn;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import o.e05;
import org.json.JSONArray;
/* loaded from: classes.dex */
class dZO extends PAGRewardedAd {
    private boolean AJB;
    private final Context EW;
    private final com.bytedance.sdk.openadsdk.core.model.EW NP;
    private final boolean Zd;
    private boolean bTk;
    private final AdSlot lc;
    private com.bytedance.sdk.openadsdk.EW.oA.EW oA;
    private boolean seu;
    private final AtomicBoolean oIF = new AtomicBoolean(false);
    private final String dZO = rHn.EW();

    public dZO(Context context, com.bytedance.sdk.openadsdk.core.model.EW ew, AdSlot adSlot, boolean z) {
        this.EW = context;
        this.NP = ew;
        this.lc = adSlot;
        this.Zd = z;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.EW ew = this.NP;
        if (ew != null && ew.oA() != null && this.NP.oA().Fs() != null) {
            try {
                return this.NP.oA().Fs().get(str);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("TTRewardVideoAdImpl", th.getMessage());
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
            Fs.put("is_cache", Boolean.valueOf(this.Zd));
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

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.oA = new seu(pAGRewardedAdInteractionCallback);
        EW(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.oA = new seu(pAGRewardedAdInteractionListener);
        EW(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void show(@androidx.annotation.Nullable android.app.Activity r13) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.dZO.show(android.app.Activity):void");
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (!this.seu) {
            MsH.EW(this.NP.oA(), d);
            this.seu = true;
        }
    }

    public void EW() {
        if (this.oIF.get()) {
            return;
        }
        this.bTk = true;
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
            MP.lc(new com.bytedance.sdk.component.dZO.dZO("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.dZO.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.EW EW = com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW();
                    if (i == 0 && dZO.this.oA != null) {
                        com.bytedance.sdk.openadsdk.multipro.aidl.NP.Zd zd = new com.bytedance.sdk.openadsdk.multipro.aidl.NP.Zd(dZO.this.oA);
                        IListenerManager asInterface = IListenerManager.Stub.asInterface(EW.EW(0));
                        if (asInterface != null) {
                            try {
                                asInterface.registerRewardVideoListener(dZO.this.dZO, zd);
                            } catch (RemoteException e) {
                                com.bytedance.sdk.component.utils.ypP.EW("TTRewardVideoAdImpl", e.getMessage());
                            }
                        }
                    }
                }
            }, 5);
        }
    }

    public static boolean EW(com.bytedance.sdk.openadsdk.core.model.EW ew) {
        UtC oA;
        e05 kso;
        String N;
        if (ew == null || (oA = ew.oA()) == null) {
            return false;
        }
        String EW = com.bytedance.sdk.openadsdk.fg.EW.EW("rviv_new_arch_not_support_style", (String) null);
        if (TextUtils.isEmpty(EW)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(EW);
            for (int i = 0; i < jSONArray.length(); i++) {
                int i2 = jSONArray.getInt(i);
                if (i2 != 0) {
                    if (oA.Mw() == i2) {
                        return false;
                    }
                    if (i2 == 8 && (kso = oA.kso()) != null && (N = kso.N()) != null && Uri.parse(N).getQueryParameterNames().contains("show_landingpage")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }
}
