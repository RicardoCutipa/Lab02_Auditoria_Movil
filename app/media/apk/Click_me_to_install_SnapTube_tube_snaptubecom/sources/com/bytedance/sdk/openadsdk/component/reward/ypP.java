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
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.common.EW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.lc.EW;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.fg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import o.f05;
import o.g05;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ypP {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile ypP EW;
    private final Context NP;
    private com.bytedance.sdk.component.dZO.dZO oA;
    private final AtomicBoolean lc = new AtomicBoolean(false);
    private final List<NP> Zd = Collections.synchronizedList(new ArrayList());
    private final rHn.EW bTk = new rHn.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.ypP.7
        @Override // com.bytedance.sdk.component.utils.rHn.EW
        public void EW(Context context, Intent intent, boolean z, int i) {
            if (!z) {
                return;
            }
            if (ypP.this.oA == null) {
                ypP ypp = ypP.this;
                ypp.oA = new com.bytedance.sdk.openadsdk.component.reward.NP("net connect task", ypp.Zd);
            }
            com.bytedance.sdk.component.utils.oIF.EW().post(ypP.this.oA);
        }
    };

    /* loaded from: classes.dex */
    public static class EW implements PAGRewardedAdLoadListener {
        private final Context EW;
        private final AdSlot NP;
        private final PAGRewardedAdLoadListener Zd;
        private final com.bytedance.sdk.openadsdk.core.model.EW lc;
        private final boolean oA;

        public EW(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z) {
            this.EW = context;
            this.NP = adSlot;
            this.lc = ew;
            this.Zd = pAGRewardedAdLoadListener;
            this.oA = z;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* renamed from: EW */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            ypP.EW(this.EW).EW(this.NP, this.lc, this.Zd, pAGRewardedAd, this.oA);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
        public void onError(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.Zd;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i, str);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class NP extends com.bytedance.sdk.component.dZO.dZO {
        final UtC EW;
        final AdSlot NP;
        final com.bytedance.sdk.openadsdk.core.model.EW lc;

        public NP(UtC utC, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew) {
            super("Reward Task");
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
                    com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(EW, new f05() { // from class: com.bytedance.sdk.openadsdk.component.reward.ypP.NP.1
                        @Override // o.j02.a
                        public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i, String str) {
                        }

                        @Override // o.j02.a
                        public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i) {
                            YB EW2 = YB.EW(PS.EW());
                            NP np = NP.this;
                            EW2.EW(np.NP, np.lc);
                        }
                    });
                    return;
                }
                return;
            }
            YB.EW(PS.EW()).EW(this.EW, new EW.InterfaceC0142EW<Object>() { // from class: com.bytedance.sdk.openadsdk.component.reward.ypP.NP.2
                @Override // com.bytedance.sdk.openadsdk.common.EW.InterfaceC0142EW
                public void EW(boolean z, Object obj) {
                    if (z) {
                        YB EW2 = YB.EW(PS.EW());
                        NP np = NP.this;
                        EW2.EW(np.NP, np.lc);
                    }
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public static class lc implements PAGRewardedAdLoadListener {
        private final PAGRewardedAdLoadListener EW;
        private final AtomicBoolean NP;
        private final com.bytedance.sdk.openadsdk.core.model.EW Zd;
        private final AtomicInteger lc;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
        public void onError(int i, String str) {
            if (this.lc.decrementAndGet() <= 0 && this.EW != null && this.NP.compareAndSet(false, true)) {
                this.EW.onError(i, str);
                com.bytedance.sdk.openadsdk.Wd.lc.EW("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.ypP.lc.1
                    @Override // com.bytedance.sdk.openadsdk.Wd.NP
                    @Nullable
                    public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", lc.this.Zd.EW());
                        return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("choose_ad_load_error").NP(jSONObject.toString());
                    }
                });
            }
        }

        private lc(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.EW ew) {
            this.NP = new AtomicBoolean(false);
            this.EW = pAGRewardedAdLoadListener;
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
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.lc.decrementAndGet();
            if (this.EW == null || !this.NP.compareAndSet(false, true)) {
                return;
            }
            this.EW.onAdLoaded(pAGRewardedAd);
        }
    }

    private ypP(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = PS.EW();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.NP = applicationContext;
        NP();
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
        lc();
    }

    private void NP(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.EW EW2;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (EW2 = YB.EW(this.NP).EW(adSlot.getCodeId(), true)) != null && EW2.Zd()) {
            UtC oA = EW2.oA();
            for (UtC utC : EW2.lc()) {
                if (utC.DF() == null) {
                    utC.EW(adSlot);
                }
            }
            Wd wd = new Wd(this.NP, EW2, adSlot, true);
            if (!EW2.bTk() && !com.bytedance.sdk.openadsdk.core.model.rHn.lc(oA)) {
                wd.NP();
            }
            if (pAGRewardedAdLoadListener != null) {
                if (!EW2.bTk() && PS.Zd().du() == 0) {
                    EW(adSlot, EW2, pAGRewardedAdLoadListener, (PAGRewardedAd) wd.EW(), true);
                }
                lc lcVar = new lc(new EW(this.NP, adSlot, EW2, pAGRewardedAdLoadListener, true), EW2);
                for (int i = 0; i < EW2.lc().size(); i++) {
                    EW(EW2.lc().get(i), adSlot, lcVar, wd, EW2.bTk());
                    if (EW2.YB()) {
                        break;
                    }
                }
            }
            for (int i2 = 0; i2 < EW2.lc().size(); i2++) {
                com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(EW2.lc().get(i2), new EW.InterfaceC0151EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.ypP.1
                });
            }
            return;
        }
        EW(adSlot, false, pAGRewardedAdLoadListener);
    }

    private void lc() {
        if (this.lc.get()) {
            this.lc.set(false);
            try {
                rHn.EW(this.bTk);
            } catch (Exception unused) {
            }
        }
    }

    public static ypP EW(Context context) {
        if (EW == null) {
            synchronized (ypP.class) {
                try {
                    if (EW == null) {
                        EW = new ypP(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public void EW(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm()) || YB.EW(this.NP).EW(adSlot.getCodeId(), false) != null) {
            return;
        }
        EW(adSlot, true, null);
    }

    public void EW(String str, UtC utC) {
        YB.EW(this.NP).EW(str, utC);
    }

    public void EW() {
        try {
            YB.EW(this.NP).EW();
        } catch (Throwable unused) {
        }
    }

    public void EW(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        NP(adSlot, pAGRewardedAdLoadListener);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (com.bytedance.sdk.openadsdk.core.PS.Zd().du() != 1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(com.bytedance.sdk.openadsdk.core.model.UtC r5, com.bytedance.sdk.openadsdk.AdSlot r6, final com.bytedance.sdk.openadsdk.component.reward.ypP.lc r7, final com.bytedance.sdk.openadsdk.component.reward.Wd r8, final boolean r9) {
        /*
            r4 = this;
            r0 = 0
            if (r7 == 0) goto L11
            r1 = 1
            if (r9 != 0) goto L12
            com.bytedance.sdk.openadsdk.core.settings.bTk r2 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            int r2 = r2.du()
            if (r2 != r1) goto L11
            goto L12
        L11:
            r1 = 0
        L12:
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.rHn.lc(r5)
            if (r2 != 0) goto L41
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            if (r2 < r3) goto L41
            int r1 = r5.eg()
            o.c05 r1 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r1)
            java.lang.String r1 = r1.EW()
            com.bytedance.sdk.openadsdk.core.Wd.EW.NP r1 = com.bytedance.sdk.openadsdk.core.model.UtC.EW(r1, r5)
            java.lang.String r2 = "material_meta"
            r1.EW(r2, r5)
            java.lang.String r5 = "ad_slot"
            r1.EW(r5, r6)
            com.bytedance.sdk.openadsdk.component.reward.ypP$2 r5 = new com.bytedance.sdk.openadsdk.component.reward.ypP$2
            r5.<init>()
            com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(r1, r5)
            goto L42
        L41:
            r0 = r1
        L42:
            if (r0 == 0) goto L4b
            com.bytedance.sdk.openadsdk.component.reward.dZO r5 = r8.EW()
            r7.onAdLoaded(r5)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ypP.EW(com.bytedance.sdk.openadsdk.core.model.UtC, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.component.reward.ypP$lc, com.bytedance.sdk.openadsdk.component.reward.Wd, boolean):void");
    }

    private void EW(final AdSlot adSlot, final boolean z, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.ypP.Zd()) {
            g05.a(adSlot.getBidAdm());
        }
        final long currentTimeMillis = System.currentTimeMillis();
        fg fgVar = new fg();
        fgVar.NP = z ? 2 : 1;
        if (PS.Zd().ypP(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            fgVar.dZO = 2;
        }
        PS.lc().EW(adSlot, fgVar, 7, new du.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.ypP.3
            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (z || (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) == null) {
                    return;
                }
                pAGRewardedAdLoadListener2.onError(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew, com.bytedance.sdk.openadsdk.core.model.NP np) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2;
                if (ew.lc() != null && !ew.lc().isEmpty()) {
                    Wd wd = new Wd(ypP.this.NP, ew, adSlot, false);
                    if (!z) {
                        if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                            com.bytedance.sdk.openadsdk.du.EW.Zd.EW().EW(ew.lc().isEmpty() ? null : ew.lc().get(0));
                            com.bytedance.sdk.openadsdk.Wd.lc.EW(ew.oA(), System.currentTimeMillis() - currentTimeMillis);
                        }
                        if (!ew.bTk() && pAGRewardedAdLoadListener != null && PS.Zd().du() == 0) {
                            ypP.this.EW(adSlot, ew, pAGRewardedAdLoadListener, (PAGRewardedAd) wd.EW(), false);
                        }
                    }
                    lc lcVar = new lc(new EW(ypP.this.NP, adSlot, ew, pAGRewardedAdLoadListener, false), ew);
                    for (int i = 0; i < ew.lc().size(); i++) {
                        ypP.this.EW(ew, ew.lc().get(i), wd, adSlot, z, lcVar, ew.bTk());
                        if (ew.YB()) {
                            return;
                        }
                    }
                } else if (!z && (pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener) != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.dZO.EW(-3));
                    np.EW(-3);
                    com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                }
            }
        });
    }

    private void NP(AdSlot adSlot) {
        if (oA.NP() != 2) {
            return;
        }
        YB.EW(this.NP).EW(adSlot.getCodeId());
    }

    private void NP() {
        if (this.lc.get()) {
            return;
        }
        this.lc.set(true);
        rHn.EW(this.bTk, this.NP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(final com.bytedance.sdk.openadsdk.core.model.EW r15, com.bytedance.sdk.openadsdk.core.model.UtC r16, final com.bytedance.sdk.openadsdk.component.reward.Wd r17, final com.bytedance.sdk.openadsdk.AdSlot r18, final boolean r19, final com.bytedance.sdk.openadsdk.component.reward.ypP.lc r20, final boolean r21) {
        /*
            r14 = this;
            r8 = r14
            r5 = r15
            r9 = r16
            r4 = r18
            r10 = r20
            com.bytedance.sdk.openadsdk.core.Wd.lc.EW r0 = com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW()
            com.bytedance.sdk.openadsdk.component.reward.ypP$4 r1 = new com.bytedance.sdk.openadsdk.component.reward.ypP$4
            r1.<init>()
            r0.EW(r9, r1)
            r0 = 1
            if (r19 == 0) goto L3e
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.rHn.lc(r16)
            if (r1 != 0) goto L3e
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            java.lang.String r2 = r18.getCodeId()
            com.bytedance.sdk.openadsdk.core.settings.NP r1 = r1.PVN(r2)
            int r1 = r1.Zd
            if (r1 != r0) goto L3e
            android.content.Context r1 = r8.NP
            boolean r1 = com.bytedance.sdk.component.utils.Jjt.Zd(r1)
            if (r1 != 0) goto L3e
            com.bytedance.sdk.openadsdk.component.reward.ypP$NP r0 = new com.bytedance.sdk.openadsdk.component.reward.ypP$NP
            r0.<init>(r9, r4, r15)
            r14.EW(r0)
            return
        L3e:
            r11 = 0
            if (r10 == 0) goto L4e
            if (r21 != 0) goto L4f
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            int r1 = r1.du()
            if (r1 != r0) goto L4e
            goto L4f
        L4e:
            r0 = 0
        L4f:
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.rHn.lc(r16)
            if (r1 != 0) goto Lad
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r1 < r2) goto L91
            o.e05 r1 = r16.kso()
            if (r1 == 0) goto Lb8
            int r0 = r16.eg()
            o.c05 r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            java.lang.String r0 = r0.EW()
            com.bytedance.sdk.openadsdk.core.Wd.EW.NP r12 = com.bytedance.sdk.openadsdk.core.model.UtC.EW(r0, r9)
            java.lang.String r0 = "material_meta"
            r12.EW(r0, r9)
            java.lang.String r0 = "ad_slot"
            r12.EW(r0, r4)
            com.bytedance.sdk.openadsdk.component.reward.ypP$5 r9 = new com.bytedance.sdk.openadsdk.component.reward.ypP$5
            r0 = r9
            r1 = r14
            r2 = r17
            r3 = r19
            r4 = r18
            r5 = r15
            r6 = r20
            r7 = r21
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(r12, r9)
            goto Lb9
        L91:
            android.content.Context r0 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.YB r12 = com.bytedance.sdk.openadsdk.component.reward.YB.EW(r0)
            com.bytedance.sdk.openadsdk.component.reward.ypP$6 r13 = new com.bytedance.sdk.openadsdk.component.reward.ypP$6
            r0 = r13
            r1 = r14
            r2 = r19
            r3 = r17
            r4 = r18
            r5 = r15
            r6 = r20
            r7 = r21
            r0.<init>()
            r12.EW(r9, r13)
            goto Lb9
        Lad:
            if (r19 == 0) goto Lb8
            android.content.Context r1 = r8.NP
            com.bytedance.sdk.openadsdk.component.reward.YB r1 = com.bytedance.sdk.openadsdk.component.reward.YB.EW(r1)
            r1.EW(r4, r15)
        Lb8:
            r11 = r0
        Lb9:
            if (r11 == 0) goto Lc2
            com.bytedance.sdk.openadsdk.component.reward.dZO r0 = r17.EW()
            r10.onAdLoaded(r0)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ypP.EW(com.bytedance.sdk.openadsdk.core.model.EW, com.bytedance.sdk.openadsdk.core.model.UtC, com.bytedance.sdk.openadsdk.component.reward.Wd, com.bytedance.sdk.openadsdk.AdSlot, boolean, com.bytedance.sdk.openadsdk.component.reward.ypP$lc, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, boolean z) {
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
        int NP2 = oA.NP();
        if (!z) {
            if (NP2 == 2) {
                YB.EW(this.NP).EW(adSlot, ew);
                NP(adSlot);
            }
        } else if (NP2 == 2) {
            NP(adSlot);
        } else if (NP2 == 1) {
            YB.EW(this.NP).EW(adSlot.getCodeId(), (UtC) null);
        }
    }

    private void EW(NP np) {
        if (np == null) {
            return;
        }
        if (this.Zd.size() > 0) {
            this.Zd.remove(0);
        }
        this.Zd.add(np);
    }
}
