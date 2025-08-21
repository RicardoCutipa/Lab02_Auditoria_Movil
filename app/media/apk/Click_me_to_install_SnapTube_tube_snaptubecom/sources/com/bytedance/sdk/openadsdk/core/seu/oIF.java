package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.xW;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class oIF {
    private static final Set<oIF> AJB = Collections.synchronizedSet(new HashSet());
    private AdSlot EW;
    private PAGBannerAdLoadListener Zd;
    private List<com.bytedance.sdk.openadsdk.core.model.UtC> bTk;
    private EW dZO;
    private final Context lc;
    private List<com.bytedance.sdk.openadsdk.core.model.UtC> oIF;
    private final AtomicBoolean oA = new AtomicBoolean(false);
    private int seu = 5;
    private final ScheduledFuture<?> YB = null;
    private ScheduledFuture<?> ypP = null;
    private ScheduledFuture<?> dms = null;
    private final xW Wd = xW.NP();
    private final com.bytedance.sdk.openadsdk.core.du NP = com.bytedance.sdk.openadsdk.core.PS.lc();

    /* loaded from: classes.dex */
    public interface EW {
    }

    private oIF(Context context) {
        if (context != null) {
            this.lc = context.getApplicationContext();
        } else {
            this.lc = com.bytedance.sdk.openadsdk.core.PS.EW();
        }
        AJB.add(this);
    }

    private void lc(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.YB;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.ypP.EW("ExpressAdLoadManager", "TimeOutFutureTask-->cancel......success=".concat(String.valueOf(this.YB.cancel(z))));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(xW xWVar) {
        if (this.Zd != null) {
            Iterator<com.bytedance.sdk.openadsdk.core.model.UtC> it2 = this.oIF.iterator();
            PAGBannerAd pAGBannerAd = null;
            while (it2.hasNext() && (pAGBannerAd = EW(it2.next())) == null) {
            }
            if (pAGBannerAd != null) {
                if (!TextUtils.isEmpty(this.EW.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.Wd.lc.EW(this.oIF.get(0), this.Wd.lc());
                }
                this.Zd.onAdLoaded(pAGBannerAd);
                return;
            }
            this.Zd.onError(103, com.bytedance.sdk.openadsdk.core.dZO.EW(103));
            EW(103);
        }
    }

    public static oIF EW(Context context) {
        return new oIF(context);
    }

    public void EW(AdSlot adSlot, int i, @NonNull com.bytedance.sdk.openadsdk.common.bTk btk, int i2) {
        EW(adSlot, i, btk, null, i2);
    }

    public void EW(AdSlot adSlot, int i, @Nullable com.bytedance.sdk.openadsdk.common.bTk btk, @Nullable EW ew, int i2) {
        this.Wd.Zd();
        if (this.oA.get()) {
            com.bytedance.sdk.component.utils.ypP.EW("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.seu = i;
        this.oA.set(true);
        this.EW = adSlot;
        if (btk instanceof PAGBannerAdLoadListener) {
            this.Zd = (PAGBannerAdLoadListener) btk;
        }
        this.dZO = ew;
        EW(adSlot, btk);
    }

    private void NP(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.dms;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.dms.cancel(z);
        } catch (Throwable unused) {
        }
    }

    private void NP() {
        AJB.remove(this);
    }

    private void EW(final AdSlot adSlot, com.bytedance.sdk.openadsdk.common.bTk btk) {
        if (adSlot == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.fg fgVar = new com.bytedance.sdk.openadsdk.core.model.fg();
        fgVar.dZO = 2;
        this.NP.EW(adSlot, fgVar, this.seu, new du.EW() { // from class: com.bytedance.sdk.openadsdk.core.seu.oIF.1
            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(int i, String str) {
                oIF.this.EW(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew, com.bytedance.sdk.openadsdk.core.model.NP np) {
                if (ew.lc() == null || ew.lc().isEmpty()) {
                    oIF.this.EW(-3, com.bytedance.sdk.openadsdk.core.dZO.EW(-3));
                    np.EW(-3);
                    com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                    return;
                }
                oIF.this.bTk = ew.lc();
                oIF.this.oIF = ew.lc();
                oIF.this.EW(adSlot);
                oIF oif = oIF.this;
                oif.EW(oif.Wd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(AdSlot adSlot) {
        List<com.bytedance.sdk.openadsdk.core.model.UtC> list = this.bTk;
        if (list == null) {
            return;
        }
        for (com.bytedance.sdk.openadsdk.core.model.UtC utC : list) {
            if (com.bytedance.sdk.openadsdk.core.model.UtC.oA(utC) && utC.kso() != null && utC.kso().q() != null) {
                if (com.bytedance.sdk.openadsdk.core.PS.Zd().oA(String.valueOf(utC.KO())) && com.bytedance.sdk.openadsdk.core.PS.Zd().Zw()) {
                    com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW2 = com.bytedance.sdk.openadsdk.core.model.UtC.EW(CacheDirFactory.getICacheDir(utC.eg()).lc(), utC);
                    EW2.EW("material_meta", utC);
                    EW2.EW("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(EW2, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final xW xWVar) {
        if (this.oA.getAndSet(false)) {
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.oIF.2
                @Override // java.lang.Runnable
                public void run() {
                    if (oIF.this.oIF != null && oIF.this.oIF.size() > 0) {
                        oIF.this.NP(xWVar);
                        if (oIF.this.dZO != null) {
                            EW unused = oIF.this.dZO;
                            List unused2 = oIF.this.oIF;
                        }
                    } else if (oIF.this.dZO != null) {
                        EW unused3 = oIF.this.dZO;
                    }
                    oIF.this.EW();
                }
            });
        }
    }

    private void EW(int i) {
        String str;
        List<com.bytedance.sdk.openadsdk.core.model.UtC> list = this.bTk;
        if (list != null && list.size() > 0) {
            str = this.bTk.get(0).xU();
        } else {
            str = "";
        }
        com.bytedance.sdk.openadsdk.Wd.lc.EW().EW(com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW(this.seu).lc(this.EW.getCodeId()).oA(str).NP(i).bTk(com.bytedance.sdk.openadsdk.core.dZO.EW(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i, String str) {
        if (this.oA.getAndSet(false)) {
            PAGBannerAdLoadListener pAGBannerAdLoadListener = this.Zd;
            if (pAGBannerAdLoadListener != null) {
                pAGBannerAdLoadListener.onError(i, str);
            }
            EW();
        }
    }

    private PAGBannerAd EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (this.seu == 1) {
            if (utC.kso() != null) {
                return new com.bytedance.sdk.openadsdk.core.lc.bTk(this.lc, utC, this.EW);
            }
            return new com.bytedance.sdk.openadsdk.core.lc.Zd(this.lc, utC, this.EW);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW() {
        List<com.bytedance.sdk.openadsdk.core.model.UtC> list = this.bTk;
        if (list != null) {
            list.clear();
        }
        List<com.bytedance.sdk.openadsdk.core.model.UtC> list2 = this.oIF;
        if (list2 != null) {
            list2.clear();
        }
        EW(true);
        NP(true);
        lc(true);
        NP();
    }

    private void EW(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.ypP;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.ypP.EW("ExpressAdLoadManager", "CheckValidFutureTask-->cancel......success=".concat(String.valueOf(this.ypP.cancel(z))));
        } catch (Throwable unused) {
        }
    }
}
