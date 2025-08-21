package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.vungle.ads.internal.protos.Sdk;
/* loaded from: classes.dex */
public class oIF extends AJB implements Handler.Callback {
    boolean EW;
    long NP;
    int Zd;
    boolean bTk;
    private final Handler du;
    int lc;
    int oA;

    public oIF(EW ew) {
        super(ew);
        this.du = new Handler(this);
        this.EW = false;
        this.NP = 0L;
        this.lc = 0;
        this.Zd = 0;
        this.oA = 0;
        this.bTk = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ypP() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if ((1.0f - (this.lc / this.Zd)) * 100.0f >= com.bytedance.sdk.openadsdk.core.PS.Zd().PVN(String.valueOf(this.YB.bTk)).bTk) {
            z = true;
        } else {
            z = false;
        }
        int EW = com.bytedance.sdk.openadsdk.core.PS.Zd().EW(String.valueOf(this.YB.bTk));
        if (EW == 0) {
            com.bytedance.sdk.openadsdk.du.EW.EW ew = this.PS;
            if (ew != null) {
                z2 = ew.bTk();
            } else {
                z2 = false;
            }
            if (this.Wd) {
                z2 = true;
            }
            if (z && z2) {
                z3 = true;
            }
        } else if (EW == 1) {
            z3 = z;
        }
        if (z3) {
            this.YB.qcH.EW(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public com.bytedance.sdk.openadsdk.ypP.oA NP() {
        return new com.bytedance.sdk.openadsdk.ypP.oA() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.oIF.1
            @Override // com.bytedance.sdk.openadsdk.ypP.oA
            public void EW() {
                oIF.this.ypP();
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void Zd() {
        com.bytedance.sdk.openadsdk.core.widget.NP np;
        if (!this.dms) {
            return;
        }
        super.Zd();
        if (DeviceUtils.oIF() == 0) {
            this.YB.oKp = true;
        }
        EW ew = this.YB;
        if (ew.oKp) {
            ew.WDI.NP(true);
            lc(true);
        }
        com.bytedance.sdk.openadsdk.component.reward.NP.NP np2 = this.YB.gJT;
        if ((np2 == null || (np = np2.dms) == null || !np.isShowing()) && oIF() > 0) {
            EW(0L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void bTk() {
        if (!this.dms || this.Jjt) {
            return;
        }
        super.bTk();
        this.du.removeCallbacksAndMessages(null);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void dZO() {
        if (!this.dms) {
            return;
        }
        this.du.removeMessages(900);
        this.du.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.oIF && rHn.lc(this.YB.NP) && !this.UtC.get()) {
            int i = message.arg1;
            if (i > 0) {
                this.YB.WDI.Zd(true);
                int i2 = this.oA - (this.Zd - i);
                if (i2 == i) {
                    this.YB.WDI.EW(String.valueOf(i), null);
                } else if (i2 > 0) {
                    this.YB.WDI.EW(String.valueOf(i), String.format(com.bytedance.sdk.component.utils.du.EW(this.YB.uZU.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(i2)));
                } else {
                    this.bTk = true;
                    if (rHn.AJB(this.YB.NP)) {
                        this.YB.WDI.lc();
                        this.YB.WDI.oA(true);
                    } else {
                        this.YB.du.set(true);
                        this.YB.gJT.Jjt();
                    }
                }
                Message obtain = Message.obtain();
                obtain.what = 900;
                int i3 = i - 1;
                obtain.arg1 = i3;
                this.du.sendMessageDelayed(obtain, 1000L);
                this.lc = i3;
            } else {
                this.bTk = true;
                if (rHn.AJB(this.seu) && (!rHn.rHn(this.seu) || !this.PS.oA())) {
                    this.YB.WDI.lc();
                    this.YB.WDI.oA(true);
                } else {
                    this.YB.WDI.Zd(false);
                    this.YB.du.set(true);
                    this.YB.gJT.Jjt();
                }
                com.bytedance.sdk.openadsdk.du.EW.EW ew = this.PS;
                if (ew == null || ew.oA()) {
                    this.Wd = true;
                }
            }
            ypP();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void lc() {
        if (!this.dms) {
            return;
        }
        this.oIF = true;
        this.PS.EW();
        if (rHn.AJB(this.seu)) {
            this.YB.MP.bTk();
        }
        this.Zd = this.seu.JWZ();
        this.oA = com.bytedance.sdk.openadsdk.core.PS.Zd().EW(String.valueOf(this.YB.bTk), this.seu.oO());
        this.NP = System.currentTimeMillis();
        Handler handler = this.du;
        handler.sendMessage(handler.obtainMessage(900, this.Zd, 0));
        this.YB.qcH.YB();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void oA() {
        if (!this.dms) {
            return;
        }
        super.oA();
        if (rHn.lc(this.YB.NP)) {
            this.YB.pi.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
        }
        this.du.removeMessages(900);
    }

    public int oIF() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public boolean seu() {
        return this.bTk;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void EW() {
        if (this.dms && !this.ypP) {
            super.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void NP(int i) {
        this.lc = i;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void EW(boolean z) {
        if (this.Mw != null) {
            try {
                com.bytedance.sdk.openadsdk.du.EW.NP EW = com.bytedance.sdk.openadsdk.du.EW.Zd.EW().EW(this.seu, this.Mw, NP());
                this.PS = EW;
                EW.EW(this.YB.qcH);
            } catch (Throwable unused) {
                com.bytedance.sdk.component.utils.ypP.EW("RVIVPlayableNewManager", "PreRender injection exception");
            }
            if (this.PS == null) {
                super.EW(z);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.AJB
    public void EW(long j) {
        if (this.dms && this.oIF) {
            Message obtain = Message.obtain();
            obtain.what = 900;
            obtain.arg1 = oIF();
            this.du.sendMessageDelayed(obtain, j);
        }
    }
}
