package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.utils.bTk;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class EW {
    public com.bytedance.sdk.openadsdk.ypP.dZO DF;
    private long Dz;
    public final int EW;
    public float FEW;
    public com.bytedance.sdk.openadsdk.component.reward.top.lc Gx;
    public int Jd;
    public final bTk KW;
    public final UtC MP;
    public final YB MsH;
    public final com.bytedance.sdk.openadsdk.core.model.UtC NP;
    public boolean OfG;
    public final ypP PVN;
    public boolean QK;
    public final com.bytedance.sdk.openadsdk.component.reward.view.AJB Uo;
    @NonNull
    public final Wd WDI;
    public boolean XN;
    public com.bytedance.sdk.openadsdk.utils.YB XS;
    public final com.bytedance.sdk.openadsdk.component.reward.view.dZO XiW;
    public String Yx;
    public final boolean Zd;
    public boolean Zw;
    public final int bTk;
    @Nullable
    public com.bytedance.sdk.openadsdk.activity.bTk chG;
    public boolean eUA;
    public final Zd fH;
    public com.bytedance.sdk.openadsdk.component.reward.NP.NP gJT;
    public final oA jio;
    public final Context kso;
    public final boolean ktR;
    public final boolean lc;
    public int ltG;
    public final lc nY;
    public final String oA;
    public final boolean oIF;
    private long oKG;
    public boolean oKp;
    public boolean ob;
    public final rkJ pi;
    public final com.bytedance.sdk.openadsdk.core.Wd.Zd.NP qcH;
    @NonNull
    public final PS rHn;
    public final dZO rkJ;
    public com.bytedance.sdk.openadsdk.common.dms sq;
    @NonNull
    public final Activity uZU;
    public final com.bytedance.sdk.openadsdk.component.reward.view.oIF vWG;
    public int vx;
    public final Jjt xW;
    public boolean yh;
    public int dZO = 0;
    public int seu = 0;
    public final AtomicBoolean AJB = new AtomicBoolean(false);
    public final AtomicBoolean YB = new AtomicBoolean(false);
    public final AtomicBoolean ypP = new AtomicBoolean(false);
    public final AtomicBoolean dms = new AtomicBoolean(false);
    public final AtomicBoolean Wd = new AtomicBoolean(false);
    public final AtomicBoolean Jjt = new AtomicBoolean(false);
    public final AtomicBoolean Mw = new AtomicBoolean(false);
    public final AtomicBoolean PS = new AtomicBoolean(false);
    public final AtomicBoolean UtC = new AtomicBoolean(false);
    public final AtomicBoolean du = new AtomicBoolean(false);
    public final AtomicBoolean fg = new AtomicBoolean(false);
    public final AtomicBoolean phC = new AtomicBoolean(false);
    public final AtomicBoolean Ps = new AtomicBoolean(false);
    public boolean XDO = false;
    public int eZ = 1;
    public long AVU = 0;

    public EW(@NonNull Activity activity, rkJ rkj, @NonNull com.bytedance.sdk.openadsdk.core.model.UtC utC, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np, int i) {
        boolean z;
        boolean z2;
        String str;
        ypP ypp;
        com.bytedance.sdk.openadsdk.component.reward.view.AJB seuVar;
        this.uZU = activity;
        this.qcH = np;
        Context EW = com.bytedance.sdk.openadsdk.core.PS.EW();
        this.kso = EW;
        this.NP = utC;
        this.EW = i;
        if (i != 0 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        this.ktR = z;
        if (i != 0 && i != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.XN = z2;
        this.pi = rkj;
        boolean z3 = utC.DF().getDurationSlotType() == 7;
        this.Zd = z3;
        if (z3) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        this.oA = str;
        this.QK = utC.EW();
        this.oIF = com.bytedance.sdk.openadsdk.core.model.Mw.seu(utC);
        int KO = utC.KO();
        this.bTk = KO;
        this.oKp = com.bytedance.sdk.openadsdk.core.PS.Zd().PS(String.valueOf(KO));
        this.lc = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Wd(String.valueOf(KO));
        if (i == 2) {
            ypp = new dms(this);
        } else {
            ypp = new ypP(this);
        }
        this.PVN = ypp;
        if (i == 2) {
            seuVar = new com.bytedance.sdk.openadsdk.component.reward.view.YB(this);
        } else if (utC.EW()) {
            seuVar = new com.bytedance.sdk.openadsdk.component.reward.view.AJB(this);
        } else {
            seuVar = new com.bytedance.sdk.openadsdk.component.reward.view.seu(this);
        }
        this.Uo = seuVar;
        this.vWG = new com.bytedance.sdk.openadsdk.component.reward.view.oIF(this);
        this.rHn = new PS(this);
        this.fH = new Zd(this);
        this.rkJ = new dZO(this, utC);
        this.XiW = new com.bytedance.sdk.openadsdk.component.reward.view.dZO(this);
        this.MP = new UtC(this);
        this.xW = new Jjt(this);
        this.WDI = new Wd(this);
        this.jio = new oA(this);
        this.MsH = new YB(this);
        this.KW = new bTk(this);
        this.nY = new lc(this);
        this.DF = new com.bytedance.sdk.openadsdk.ypP.dZO(EW);
        this.XS = com.bytedance.sdk.openadsdk.utils.bTk.EW(activity, new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.EW.1
            @Override // com.bytedance.sdk.openadsdk.utils.bTk.EW
            public View EW() {
                com.bytedance.sdk.openadsdk.component.reward.view.AJB ajb = EW.this.Uo;
                if (ajb != null) {
                    return ajb.AJB();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.bTk.EW
            public void NP() {
                Wd wd = EW.this.WDI;
                if (wd != null) {
                    wd.bTk();
                }
            }
        });
    }

    public void EW(boolean z) {
        this.eUA = z;
        this.WDI.Zd(z);
    }

    public void NP() {
        if (this.Dz <= 0) {
            this.Dz = SystemClock.elapsedRealtime();
        }
        this.oKG += SystemClock.elapsedRealtime() - this.Dz;
    }

    public long lc() {
        return this.oKG + (SystemClock.elapsedRealtime() - this.Dz);
    }

    public void EW() {
        this.Dz = SystemClock.elapsedRealtime();
    }
}
