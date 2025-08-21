package com.bytedance.sdk.openadsdk.rHn.EW;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
/* loaded from: classes.dex */
public class dZO extends NP {
    private int Zd;

    public dZO(Integer num, View view, UtC utC, oA.EW ew) {
        super(num, view, utC, 2000, ew);
        this.Zd = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public void EW() {
        if (this.Zd != 1) {
            return;
        }
        super.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public void NP(int i) {
        if (seu()) {
            return;
        }
        if (i == 6 || i == 5) {
            this.Zd = 0;
            dZO();
        }
        if (i == 3 || i == 2) {
            this.Zd = 2;
            dZO();
        }
        if (this.Zd != 1 && i == 0) {
            this.Zd = 1;
            EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public void Zd() {
        super.Zd();
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public int bTk() {
        return 200;
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public boolean lc() {
        if (bTk.EW(this.EW.get(), this.NP.Jr()) && this.Zd == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public boolean ypP() {
        boolean z;
        int i = this.Zd;
        if (i != 2 && i != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.lc.set(false);
        }
        if (!z || super.ypP()) {
            return true;
        }
        return false;
    }
}
