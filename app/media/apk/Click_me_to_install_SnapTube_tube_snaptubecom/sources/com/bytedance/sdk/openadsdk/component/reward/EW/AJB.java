package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class AJB implements com.bytedance.sdk.openadsdk.ypP.oIF {
    protected final String AJB;
    protected boolean Jjt;
    protected FrameLayout Mw;
    protected com.bytedance.sdk.openadsdk.du.EW.EW PS;
    protected AtomicBoolean UtC = new AtomicBoolean(false);
    protected boolean Wd;
    protected final EW YB;
    protected final Activity dZO;
    protected boolean dms;
    protected volatile boolean oIF;
    @NonNull
    protected final com.bytedance.sdk.openadsdk.core.model.UtC seu;
    protected boolean ypP;

    public AJB(EW ew) {
        this.YB = ew;
        this.dZO = ew.uZU;
        this.AJB = ew.oA;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = ew.NP;
        this.seu = utC;
        this.dms = rHn.oA(utC);
    }

    private void oIF() {
        int xPu = this.seu.xPu();
        if (xPu == -1) {
            if (rHn.seu(this.seu)) {
                com.bytedance.sdk.openadsdk.du.EW.EW ew = this.PS;
                if (ew != null && ew.oA()) {
                    this.YB.du.set(true);
                    this.YB.gJT.Jjt();
                } else {
                    this.YB.gJT.fH();
                    return;
                }
            } else {
                this.YB.du.set(true);
                this.YB.gJT.Jjt();
            }
        } else if (xPu >= 0) {
            this.YB.WDI.Zd(false);
            if (rHn.seu(this.seu)) {
                com.bytedance.sdk.openadsdk.du.EW.EW ew2 = this.PS;
                if (ew2 != null && ew2.oA()) {
                    this.YB.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, xPu);
                } else {
                    this.YB.pi.sendEmptyMessageDelayed(1, xPu);
                    return;
                }
            } else {
                this.YB.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, xPu);
            }
        } else {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.YB yb = this.YB.XS;
        if (yb != null) {
            yb.EW(xPu);
        }
    }

    public boolean AJB() {
        return this.oIF;
    }

    public void EW(long j) {
    }

    public void NP(int i) {
    }

    public void YB() {
        if (this.UtC.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.du.EW.EW ew = this.PS;
            if (ew != null) {
                ew.EW(true);
            }
            this.YB.MP.bTk(true);
            EW ew2 = this.YB;
            ew2.jio.EW(true, ew2.gJT);
            if (this.YB.jio.oIF()) {
                EW ew3 = this.YB;
                ew3.XS.EW(ew3.dZO);
                return;
            }
            EW ew4 = this.YB;
            ew4.MP.EW(ew4.oKp, true);
            this.YB.MP.lc(true);
            this.YB.MP.NP(true);
            this.YB.pi.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
            return;
        }
        this.YB.MP.seu();
    }

    public void Zd() {
        com.bytedance.sdk.openadsdk.du.EW.EW ew;
        if (this.dms && !this.UtC.get() && (ew = this.PS) != null) {
            ew.NP();
        }
    }

    public void bTk() {
        if (!this.dms || this.Jjt) {
            return;
        }
        this.Jjt = true;
        com.bytedance.sdk.openadsdk.du.EW.EW ew = this.PS;
        if (ew != null) {
            ew.Zd();
        }
        FrameLayout frameLayout = this.Mw;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        DeviceUtils.AudioInfoReceiver.NP(this);
    }

    public void dZO() {
    }

    public void lc() {
        if (this.dms) {
            this.oIF = true;
            lc(this.YB.oKp);
            this.PS.EW();
            oIF();
            if (rHn.AJB(this.seu)) {
                this.YB.MP.bTk();
            }
        }
    }

    public void oA() {
        com.bytedance.sdk.openadsdk.du.EW.EW ew;
        if (this.dms && !this.UtC.get() && (ew = this.PS) != null) {
            ew.lc();
        }
    }

    public boolean seu() {
        return false;
    }

    public void EW() {
        if (this.dms && !this.ypP) {
            this.ypP = true;
            DeviceUtils.AudioInfoReceiver.EW(this);
        }
    }

    public void NP(boolean z) {
        if (this.dms) {
            EW ew = this.YB;
            if (ew.ktR) {
                this.Mw = (FrameLayout) ew.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.irZ);
                EW(z);
            }
        }
    }

    public com.bytedance.sdk.openadsdk.ypP.oA NP() {
        return new com.bytedance.sdk.openadsdk.ypP.oA() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.AJB.1
            @Override // com.bytedance.sdk.openadsdk.ypP.oA
            public void EW() {
                AJB.this.YB.qcH.EW(false);
            }
        };
    }

    public void EW(boolean z) {
        FrameLayout frameLayout = this.Mw;
        if (frameLayout != null) {
            EW ew = this.YB;
            com.bytedance.sdk.openadsdk.du.EW.EW ew2 = new com.bytedance.sdk.openadsdk.du.EW.EW(ew.kso, this.seu, ew.eZ, z, frameLayout);
            this.PS = ew2;
            ew2.EW(this.YB.qcH);
            this.PS.EW(true, NP());
        }
    }

    public void lc(boolean z) {
        if (this.dms && this.PS != null && this.oIF) {
            this.PS.EW(z);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.oA oAVar) {
        com.bytedance.sdk.openadsdk.du.EW.EW ew;
        if (this.dms && (ew = this.PS) != null) {
            ew.EW(oAVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ypP.oIF
    public void EW(int i) {
        if (this.YB.DF.NP()) {
            EW ew = this.YB;
            boolean z = ew.oKp;
            ew.DF.EW();
            if (i == 0) {
                this.YB.WDI.NP(true);
                lc(true);
                return;
            }
            this.YB.WDI.NP(false);
            lc(false);
            return;
        }
        this.YB.DF.EW(-1);
        EW ew2 = this.YB;
        boolean z2 = ew2.oKp;
        ew2.DF.EW();
        EW ew3 = this.YB;
        if (ew3.XDO) {
            if (i == 0) {
                ew3.oKp = true;
                ew3.WDI.NP(true);
                lc(true);
                return;
            }
            ew3.oKp = false;
            ew3.WDI.NP(false);
            lc(false);
        }
    }
}
