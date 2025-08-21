package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.EW.PS;
import com.bytedance.sdk.openadsdk.component.reward.EW.du;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class bTk {
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW EW;
    @Nullable
    private RFEndCardBackUpLayout NP;
    private du Zd;
    private boolean lc;
    private boolean oA;

    public bTk(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.EW = ew;
    }

    public void EW() {
        if (this.lc) {
            return;
        }
        this.lc = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.EW.vWG.findViewById(dms.sZ);
        this.NP = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.EW);
        }
        if (this.EW.NP.ZdT()) {
            this.Zd = new du(this.EW);
        }
    }

    public void NP() {
        this.oA = true;
        jio.EW((View) this.NP, 0);
    }

    public void Zd() {
        du duVar = this.Zd;
        if (duVar != null) {
            duVar.NP();
        }
    }

    public boolean bTk() {
        return this.oA;
    }

    public void lc() {
        du duVar = this.Zd;
        if (duVar != null) {
            duVar.EW();
        }
    }

    public boolean oA() {
        du duVar = this.Zd;
        if (duVar != null) {
            return duVar.lc();
        }
        return false;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.oA oAVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.NP;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        jio.EW(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.bTk.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        du duVar = this.Zd;
        if (duVar != null) {
            duVar.EW(oAVar);
        }
    }

    public boolean EW(PS ps) {
        this.oA = true;
        du duVar = this.Zd;
        if (duVar != null && duVar.EW(ps)) {
            jio.EW((View) this.NP, 0);
            return true;
        }
        return false;
    }

    public void EW(int i) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.NP;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i);
    }
}
