package com.bytedance.sdk.openadsdk.EW.NP;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.Mw;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.NP.bTk;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.multipro.NP.EW;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ui9;
/* loaded from: classes.dex */
public class NP extends dZO implements ui9.c, ui9.d, EW.InterfaceC0187EW {
    private boolean AJB;
    private boolean YB;
    private lc dZO;
    private long dms;
    private final com.bytedance.sdk.openadsdk.multipro.NP.EW seu;
    private AdSlot ypP;

    public NP(@NonNull Context context, @NonNull UtC utC, int i, AdSlot adSlot) {
        super(context, utC, i, true);
        this.AJB = false;
        this.YB = true;
        this.oA = i;
        this.ypP = adSlot;
        this.seu = new com.bytedance.sdk.openadsdk.multipro.NP.EW();
        EW(this.bTk);
        EW("embeded_ad");
        this.Zd.EW(this);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.NP.EW.InterfaceC0187EW
    public com.bytedance.sdk.openadsdk.multipro.NP.EW bTk() {
        return this.seu;
    }

    @Override // o.ui9.d
    public void d_() {
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.EW(this);
        }
    }

    @Override // o.ui9.d
    public void g_() {
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.NP(this);
        }
    }

    @Override // o.ui9.d
    public void h_() {
    }

    @Override // o.ui9.d
    public void i_() {
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.lc(this);
        }
    }

    public View oA() {
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk;
        boolean z;
        UtC utC = this.NP;
        if (utC != null && this.lc != null) {
            if (UtC.oA(utC)) {
                try {
                    btk = new com.bytedance.sdk.openadsdk.core.Wd.NP.bTk(this.lc, this.NP, this.EW.EW());
                    UtC utC2 = this.NP;
                    if (utC2 != null && utC2.ZdT()) {
                        com.bytedance.sdk.openadsdk.core.dms.bTk EW = btk.EW((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        EW ew = this.Zd;
                        if (ew != null) {
                            ew.EW(EW);
                        }
                    }
                    this.EW.EW(btk.getNativeVideoController());
                    EW ew2 = this.Zd;
                    if (ew2 != null) {
                        ew2.EW(btk);
                    }
                    btk.setVideoAdClickListenerTTNativeAd(this);
                    btk.setAdCreativeClickListener(new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.EW.NP.NP.1
                        @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.EW
                        public void EW(View view, int i) {
                            Mw mw = NP.this.EW;
                            if (mw != null) {
                                mw.EW(view, i);
                            }
                        }
                    });
                    btk.setControllerStatusCallBack(new bTk.NP() { // from class: com.bytedance.sdk.openadsdk.EW.NP.NP.2
                        @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.NP
                        public void EW(boolean z2, long j, long j2, long j3, boolean z3) {
                            NP.this.seu.EW = z2;
                            NP.this.seu.oA = j;
                            NP.this.seu.bTk = j2;
                            NP.this.seu.oIF = j3;
                            NP.this.seu.Zd = z3;
                        }
                    });
                    btk.setVideoAdLoadListener(this);
                    btk.setVideoAdInteractionListener(this);
                    if (5 == this.oA) {
                        if (this.AJB) {
                            z = this.ypP.isAutoPlay();
                        } else {
                            z = this.YB;
                        }
                        btk.setIsAutoPlay(z);
                    } else {
                        btk.setIsAutoPlay(this.YB);
                    }
                    btk.setIsQuiet(PS.Zd().lc(String.valueOf(this.bTk)));
                } catch (Exception e) {
                    ApmHelper.reportCustomError("", "getAdView null", e);
                }
                if (!UtC.oA(this.NP) && btk != null && btk.EW(0L, true, false)) {
                    return btk;
                }
                ApmHelper.reportCustomError(this.NP.Gx() + RequestTimeModel.DELIMITER + btk, "getAdView null", new RuntimeException());
            }
            btk = null;
            if (!UtC.oA(this.NP)) {
            }
            ApmHelper.reportCustomError(this.NP.Gx() + RequestTimeModel.DELIMITER + btk, "getAdView null", new RuntimeException());
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.EW.NP.dZO, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        EW ew = this.Zd;
        if (ew != null) {
            ew.ypP();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
        if (com.bytedance.sdk.openadsdk.utils.WDI.bTk(r0) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(int r5) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.core.settings.bTk r0 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            int r5 = r0.NP(r5)
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.PS.EW()
            int r0 = com.bytedance.sdk.component.utils.Jjt.lc(r0)
            r1 = 3
            r2 = 0
            if (r1 != r5) goto L19
            r4.AJB = r2
            r4.YB = r2
            goto L54
        L19:
            r1 = 1
            if (r1 != r5) goto L25
            boolean r3 = com.bytedance.sdk.openadsdk.utils.WDI.Zd(r0)
            if (r3 == 0) goto L25
            r4.AJB = r2
            goto L52
        L25:
            r3 = 2
            if (r3 != r5) goto L3d
            boolean r5 = com.bytedance.sdk.openadsdk.utils.WDI.oA(r0)
            if (r5 != 0) goto L3a
            boolean r5 = com.bytedance.sdk.openadsdk.utils.WDI.Zd(r0)
            if (r5 != 0) goto L3a
            boolean r5 = com.bytedance.sdk.openadsdk.utils.WDI.bTk(r0)
            if (r5 == 0) goto L54
        L3a:
            r4.AJB = r2
            goto L52
        L3d:
            r2 = 4
            if (r2 != r5) goto L43
            r4.AJB = r1
            goto L54
        L43:
            r2 = 5
            if (r2 != r5) goto L54
            boolean r5 = com.bytedance.sdk.openadsdk.utils.WDI.Zd(r0)
            if (r5 != 0) goto L52
            boolean r5 = com.bytedance.sdk.openadsdk.utils.WDI.bTk(r0)
            if (r5 == 0) goto L54
        L52:
            r4.YB = r1
        L54:
            com.bytedance.sdk.openadsdk.EW.NP.EW r5 = r4.Zd
            if (r5 == 0) goto L5d
            boolean r0 = r4.AJB
            r5.EW(r0)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.EW.NP.NP.EW(int):void");
    }

    public NP(@NonNull Context context, @NonNull UtC utC, int i, AdSlot adSlot, EW ew, Mw mw) {
        super(context, utC, i, false);
        this.AJB = false;
        this.YB = true;
        this.Zd = ew;
        this.EW = mw;
        this.oA = i;
        this.ypP = adSlot;
        this.seu = new com.bytedance.sdk.openadsdk.multipro.NP.EW();
        EW(this.bTk);
        EW("embeded_ad");
        ew.EW(this);
    }

    public void EW(lc lcVar) {
        this.dZO = lcVar;
    }

    @Override // o.ui9.c
    public void EW(int i, int i2) {
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.EW(i, i2);
        }
    }

    @Override // o.ui9.d
    public void EW(long j, long j2) {
        this.dms = j;
    }

    @Override // com.bytedance.sdk.openadsdk.EW.NP.dZO
    public void EW(String str) {
        super.EW(str);
    }
}
