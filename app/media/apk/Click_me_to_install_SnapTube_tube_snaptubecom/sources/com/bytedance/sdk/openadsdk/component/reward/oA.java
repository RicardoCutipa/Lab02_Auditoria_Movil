package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rHn;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.common.EW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.lc.EW;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.fg;
import com.bytedance.sdk.openadsdk.utils.xW;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import o.f05;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile oA EW;
    private final Context NP;
    private com.bytedance.sdk.component.dZO.dZO oA;
    private final AtomicBoolean lc = new AtomicBoolean(false);
    private final List<lc> Zd = Collections.synchronizedList(new ArrayList());
    private final rHn.EW bTk = new rHn.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.oA.7
        @Override // com.bytedance.sdk.component.utils.rHn.EW
        public void EW(Context context, Intent intent, boolean z, int i) {
            if (!z) {
                return;
            }
            if (oA.this.oA == null) {
                oA oAVar = oA.this;
                oAVar.oA = new com.bytedance.sdk.openadsdk.component.reward.NP("fsv net connect task", oAVar.Zd);
            }
            com.bytedance.sdk.component.utils.oIF.EW().post(oA.this.oA);
        }
    };

    /* loaded from: classes.dex */
    public static class EW implements PAGInterstitialAdLoadListener {
        private final Context EW;
        private final AdSlot NP;
        private final PAGInterstitialAdLoadListener Zd;
        private final com.bytedance.sdk.openadsdk.core.model.EW lc;
        private final boolean oA;

        public EW(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z) {
            this.EW = context;
            this.NP = adSlot;
            this.lc = ew;
            this.Zd = pAGInterstitialAdLoadListener;
            this.oA = z;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: EW */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            oA.EW(this.EW).EW(this.NP, this.lc, this.Zd, pAGInterstitialAd, this.oA);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
        public void onError(int i, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.Zd;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i, str);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements PAGInterstitialAdLoadListener {
        private final PAGInterstitialAdLoadListener EW;
        private final AtomicBoolean NP;
        private final com.bytedance.sdk.openadsdk.core.model.EW Zd;
        private final AtomicInteger lc;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
        public void onError(int i, String str) {
            if (this.lc.decrementAndGet() <= 0 && this.NP.compareAndSet(false, true)) {
                this.EW.onError(i, str);
                com.bytedance.sdk.openadsdk.Wd.lc.EW("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.oA.NP.1
                    @Override // com.bytedance.sdk.openadsdk.Wd.NP
                    @Nullable
                    public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", NP.this.Zd.EW());
                        return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("choose_ad_load_error").NP(jSONObject.toString());
                    }
                });
            }
        }

        private NP(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.EW ew) {
            this.NP = new AtomicBoolean(false);
            this.EW = pAGInterstitialAdLoadListener;
            this.Zd = ew;
            this.lc = new AtomicInteger(EW());
        }

        private int EW() {
            if (this.Zd.Zd()) {
                int i = 0;
                for (int i2 = 0; i2 < this.Zd.lc().size(); i2++) {
                    UtC utC = this.Zd.lc().get(i2);
                    if (utC != null && !com.bytedance.sdk.openadsdk.core.model.rHn.lc(utC) && utC.kso() != null) {
                        i++;
                    }
                }
                return i;
            }
            return 0;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: EW */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.lc.decrementAndGet();
            if (this.EW == null || !this.NP.compareAndSet(false, true)) {
                return;
            }
            this.EW.onAdLoaded(pAGInterstitialAd);
        }
    }

    /* loaded from: classes.dex */
    public static class lc extends com.bytedance.sdk.component.dZO.dZO {
        final UtC EW;
        final AdSlot NP;
        final com.bytedance.sdk.openadsdk.core.model.EW lc;

        public lc(UtC utC, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew) {
            super("Fullscreen Task");
            this.EW = utC;
            this.NP = adSlot;
            this.lc = ew;
        }

        @Override // java.lang.Runnable
        public void run() {
            UtC utC = this.EW;
            if (utC == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (utC.kso() != null) {
                    com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW = UtC.EW(CacheDirFactory.getICacheDir(this.EW.eg()).EW(), this.EW);
                    EW.EW("material_meta", this.EW);
                    EW.EW("ad_slot", this.NP);
                    com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(EW, new f05() { // from class: com.bytedance.sdk.openadsdk.component.reward.oA.lc.1
                        @Override // o.j02.a
                        public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i, String str) {
                        }

                        @Override // o.j02.a
                        public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i) {
                            Zd EW2 = Zd.EW(PS.EW());
                            lc lcVar2 = lc.this;
                            EW2.EW(lcVar2.NP, lcVar2.lc);
                        }
                    });
                    return;
                }
                return;
            }
            Zd.EW(PS.EW()).EW(this.EW, new EW.InterfaceC0142EW<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.oA.lc.2
                @Override // com.bytedance.sdk.openadsdk.common.EW.InterfaceC0142EW
                public void EW(boolean z, Object obj) {
                    if (z) {
                        Zd EW2 = Zd.EW(PS.EW());
                        lc lcVar = lc.this;
                        EW2.EW(lcVar.NP, lcVar.lc);
                    }
                }
            });
        }
    }

    private oA(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = PS.EW();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.NP = applicationContext;
        lc();
    }

    private void Zd() {
        if (!this.lc.get()) {
            return;
        }
        this.lc.set(false);
        try {
            rHn.EW(this.bTk);
        } catch (Exception unused) {
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.oA != null) {
            try {
                com.bytedance.sdk.component.utils.oIF.EW().removeCallbacks(this.oA);
            } catch (Exception unused) {
            }
            this.oA = null;
        }
        Zd();
    }

    private void NP(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.EW EW2;
        xW EW3 = xW.EW();
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (EW2 = Zd.EW(this.NP).EW(adSlot.getCodeId(), true)) != null && EW2.Zd()) {
            UtC oA = EW2.oA();
            for (UtC utC : EW2.lc()) {
                if (utC.DF() == null) {
                    utC.EW(adSlot);
                }
            }
            dms dmsVar = new dms(this.NP, EW2, true);
            if (!EW2.bTk() && !com.bytedance.sdk.openadsdk.core.model.rHn.lc(oA)) {
                dmsVar.NP();
            }
            if (pAGInterstitialAdLoadListener != null) {
                if (!EW2.bTk() && PS.Zd().du() == 0) {
                    EW(adSlot, EW2, pAGInterstitialAdLoadListener, dmsVar.EW(), true);
                }
                NP np = new NP(new EW(this.NP, adSlot, EW2, pAGInterstitialAdLoadListener, true), EW2);
                for (int i = 0; i < EW2.lc().size(); i++) {
                    EW(EW2.lc().get(i), adSlot, np, EW3, dmsVar, EW2.bTk());
                    if (EW2.YB()) {
                        break;
                    }
                }
            }
            for (int i2 = 0; i2 < EW2.lc().size(); i2++) {
                com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(EW2.lc().get(i2), new EW.InterfaceC0151EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.oA.1
                });
            }
            return;
        }
        EW(adSlot, false, EW3, pAGInterstitialAdLoadListener);
    }

    private void lc() {
        if (this.lc.get()) {
            return;
        }
        this.lc.set(true);
        rHn.EW(this.bTk, this.NP);
    }

    public static oA EW(Context context) {
        if (EW == null) {
            synchronized (oA.class) {
                try {
                    if (EW == null) {
                        EW = new oA(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public void EW() {
        try {
            Zd.EW(this.NP).EW();
        } catch (Throwable unused) {
        }
    }

    public void EW(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm()) || Zd.EW(this.NP).EW(adSlot.getCodeId(), false) != null) {
            return;
        }
        EW(adSlot, true, xW.EW(), null);
    }

    public void EW(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        NP(adSlot, pAGInterstitialAdLoadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, boolean z) {
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
        int NP2 = NP();
        if (!z) {
            if (NP2 == 2) {
                Zd.EW(this.NP).EW(adSlot, ew);
                NP(adSlot);
            }
        } else if (NP2 == 2) {
            NP(adSlot);
        } else if (NP2 == 1) {
            Zd.EW(this.NP).EW(adSlot.getCodeId(), (UtC) null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (com.bytedance.sdk.openadsdk.core.PS.Zd().du() != 1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(com.bytedance.sdk.openadsdk.core.model.UtC r4, com.bytedance.sdk.openadsdk.AdSlot r5, final com.bytedance.sdk.openadsdk.component.reward.oA.NP r6, com.bytedance.sdk.openadsdk.utils.xW r7, final com.bytedance.sdk.openadsdk.component.reward.dms r8, final boolean r9) {
        /*
            r3 = this;
            r7 = 0
            if (r6 == 0) goto L11
            r0 = 1
            if (r9 != 0) goto L12
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            int r1 = r1.du()
            if (r1 != r0) goto L11
            goto L12
        L11:
            r0 = 0
        L12:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.rHn.lc(r4)
            if (r1 != 0) goto L4a
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.UtC.oA(r4)
            if (r1 == 0) goto L4a
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r1 < r2) goto L4a
            r4.kso()
            int r0 = r4.eg()
            o.c05 r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            java.lang.String r0 = r0.EW()
            com.bytedance.sdk.openadsdk.core.Wd.EW.NP r0 = com.bytedance.sdk.openadsdk.core.model.UtC.EW(r0, r4)
            java.lang.String r1 = "material_meta"
            r0.EW(r1, r4)
            java.lang.String r4 = "ad_slot"
            r0.EW(r4, r5)
            com.bytedance.sdk.openadsdk.component.reward.oA$2 r4 = new com.bytedance.sdk.openadsdk.component.reward.oA$2
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(r0, r4)
            goto L4b
        L4a:
            r7 = r0
        L4b:
            if (r7 == 0) goto L54
            com.bytedance.sdk.openadsdk.component.reward.bTk r4 = r8.EW()
            r6.onAdLoaded(r4)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.oA.EW(com.bytedance.sdk.openadsdk.core.model.UtC, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.oA$NP, com.bytedance.sdk.openadsdk.utils.xW, com.bytedance.sdk.openadsdk.component.reward.dms, boolean):void");
    }

    private void NP(AdSlot adSlot) {
        if (NP() != 2) {
            return;
        }
        Zd.EW(this.NP).EW(adSlot.getCodeId());
    }

    public static int NP() {
        return com.bytedance.sdk.openadsdk.fg.EW.EW("ivrv_load_ad_cache_strategy", 0);
    }

    private void EW(final AdSlot adSlot, final boolean z, final xW xWVar, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long currentTimeMillis = System.currentTimeMillis();
        fg fgVar = new fg();
        fgVar.lc = z ? 2 : 1;
        if (PS.Zd().ypP(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            fgVar.dZO = 2;
        }
        PS.lc().EW(adSlot, fgVar, 8, new du.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.oA.3
            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
                if (z || (pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener) == null) {
                    return;
                }
                pAGInterstitialAdLoadListener2.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew, com.bytedance.sdk.openadsdk.core.model.NP np) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2;
                if (ew.lc() != null && !ew.lc().isEmpty()) {
                    dms dmsVar = new dms(oA.this.NP, ew, false);
                    if (!z) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.du.EW.Zd.EW().EW(ew.lc().isEmpty() ? null : ew.lc().get(0));
                            com.bytedance.sdk.openadsdk.Wd.lc.EW(ew.oA(), System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!ew.bTk() && pAGInterstitialAdLoadListener != null && PS.Zd().du() == 0) {
                            oA.this.EW(adSlot, ew, pAGInterstitialAdLoadListener, dmsVar.EW(), false);
                        }
                    }
                    NP np2 = new NP(new EW(oA.this.NP, adSlot, ew, pAGInterstitialAdLoadListener, false), ew);
                    for (int i = 0; i < ew.lc().size(); i++) {
                        oA.this.EW(ew, ew.lc().get(i), dmsVar, adSlot, z, xWVar, np2, ew.bTk());
                        if (ew.YB()) {
                            return;
                        }
                    }
                } else if (!z && (pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener) != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.dZO.EW(-3));
                    np.EW(-3);
                    com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(final com.bytedance.sdk.openadsdk.core.model.EW r15, com.bytedance.sdk.openadsdk.core.model.UtC r16, final com.bytedance.sdk.openadsdk.component.reward.dms r17, final com.bytedance.sdk.openadsdk.AdSlot r18, final boolean r19, com.bytedance.sdk.openadsdk.utils.xW r20, final com.bytedance.sdk.openadsdk.component.reward.oA.NP r21, final boolean r22) {
        /*
            r14 = this;
            r8 = r14
            r5 = r15
            r9 = r16
            r4 = r18
            r10 = r21
            com.bytedance.sdk.openadsdk.core.Wd.lc.EW r0 = com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW()
            com.bytedance.sdk.openadsdk.component.reward.oA$4 r1 = new com.bytedance.sdk.openadsdk.component.reward.oA$4
            r1.<init>()
            r0.EW(r9, r1)
            r0 = 1
            if (r19 == 0) goto L44
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.rHn.lc(r16)
            if (r1 != 0) goto L44
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.UtC.oA(r16)
            if (r1 == 0) goto L44
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            java.lang.String r2 = r18.getCodeId()
            com.bytedance.sdk.openadsdk.core.settings.NP r1 = r1.PVN(r2)
            int r1 = r1.Zd
            if (r1 != r0) goto L44
            android.content.Context r1 = r8.NP
            boolean r1 = com.bytedance.sdk.component.utils.Jjt.Zd(r1)
            if (r1 != 0) goto L44
            com.bytedance.sdk.openadsdk.component.reward.oA$lc r0 = new com.bytedance.sdk.openadsdk.component.reward.oA$lc
            r0.<init>(r9, r4, r15)
            r14.EW(r0)
            return
        L44:
            r11 = 0
            if (r10 == 0) goto L54
            if (r22 != 0) goto L55
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            int r1 = r1.du()
            if (r1 != r0) goto L54
            goto L55
        L54:
            r0 = 0
        L55:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.rHn.lc(r16)
            if (r1 != 0) goto Lc5
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.UtC.oA(r16)
            if (r1 == 0) goto Lb9
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r1 < r2) goto L9d
            o.e05 r1 = r16.kso()
            if (r1 == 0) goto Ld0
            int r0 = r16.eg()
            o.c05 r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            java.lang.String r0 = r0.EW()
            com.bytedance.sdk.openadsdk.core.Wd.EW.NP r12 = com.bytedance.sdk.openadsdk.core.model.UtC.EW(r0, r9)
            java.lang.String r0 = "material_meta"
            r12.EW(r0, r9)
            java.lang.String r0 = "ad_slot"
            r12.EW(r0, r4)
            com.bytedance.sdk.openadsdk.component.reward.oA$5 r9 = new com.bytedance.sdk.openadsdk.component.reward.oA$5
            r0 = r9
            r1 = r14
            r2 = r17
            r3 = r19
            r4 = r18
            r5 = r15
            r6 = r21
            r7 = r22
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(r12, r9)
            goto Ld1
        L9d:
            android.content.Context r0 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.Zd r12 = com.bytedance.sdk.openadsdk.component.reward.Zd.EW(r0)
            com.bytedance.sdk.openadsdk.component.reward.oA$6 r13 = new com.bytedance.sdk.openadsdk.component.reward.oA$6
            r0 = r13
            r1 = r14
            r2 = r19
            r3 = r17
            r4 = r18
            r5 = r15
            r6 = r21
            r7 = r22
            r0.<init>()
            r12.EW(r9, r13)
            goto Ld1
        Lb9:
            if (r19 == 0) goto Ld0
            android.content.Context r1 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.Zd r1 = com.bytedance.sdk.openadsdk.component.reward.Zd.EW(r1)
            r1.EW(r4, r15)
            goto Ld0
        Lc5:
            if (r19 == 0) goto Ld0
            android.content.Context r1 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.Zd r1 = com.bytedance.sdk.openadsdk.component.reward.Zd.EW(r1)
            r1.EW(r4, r15)
        Ld0:
            r11 = r0
        Ld1:
            if (r11 == 0) goto Lda
            com.bytedance.sdk.openadsdk.component.reward.bTk r0 = r17.EW()
            r10.onAdLoaded(r0)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.oA.EW(com.bytedance.sdk.openadsdk.core.model.EW, com.bytedance.sdk.openadsdk.core.model.UtC, com.bytedance.sdk.openadsdk.component.reward.dms, com.bytedance.sdk.openadsdk.AdSlot, boolean, com.bytedance.sdk.openadsdk.utils.xW, com.bytedance.sdk.openadsdk.component.reward.oA$NP, boolean):void");
    }

    private void EW(lc lcVar) {
        if (lcVar == null) {
            return;
        }
        if (this.Zd.size() > 0) {
            this.Zd.remove(0);
        }
        this.Zd.add(lcVar);
    }

    public void EW(String str, UtC utC) {
        Zd.EW(this.NP).EW(str, utC);
    }
}
