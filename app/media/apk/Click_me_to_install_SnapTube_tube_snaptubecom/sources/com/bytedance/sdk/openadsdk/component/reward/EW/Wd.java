package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class Wd {
    com.bytedance.sdk.openadsdk.component.reward.top.lc EW;
    com.bytedance.sdk.component.adexpress.dynamic.Zd NP;
    private final EW Zd;
    private boolean bTk;
    private final Activity lc;
    private boolean oA = false;

    public Wd(EW ew) {
        this.lc = ew.uZU;
        this.Zd = ew;
    }

    public void EW() {
        if (this.oA) {
            return;
        }
        this.oA = true;
        EW ew = this.Zd;
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = ew.Gx;
        if (lcVar != null) {
            this.EW = lcVar;
            this.bTk = true;
        } else {
            this.EW = (com.bytedance.sdk.openadsdk.component.reward.top.lc) ew.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.wtv);
        }
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar2 = this.EW;
        if (lcVar2 != null) {
            lcVar2.EW(this.Zd.NP);
            if (this.Zd.NP.ZdT()) {
                EW(false);
            } else {
                EW(this.Zd.NP.YG());
            }
        }
    }

    public void NP(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.dynamic.Zd zd = this.NP;
        if (zd != null) {
            zd.setSoundMute(z);
        }
    }

    public void Zd(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.setShowSkip(z);
    }

    public void bTk() {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (!this.bTk && (lcVar = this.EW) != null) {
            lcVar.setSkipInvisiable();
        }
    }

    public void lc(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.setShowSound(z);
    }

    public void oA(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.setSkipEnable(z);
    }

    public void Zd() {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.clickSkip();
        }
    }

    public void lc() {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.showSkipButton();
    }

    public void oA() {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.clickSound();
        }
    }

    public void NP() {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.showCountDownText();
    }

    public void EW(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.setShowDislike(z);
    }

    public void EW(String str, CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.setTime(String.valueOf(str), charSequence);
    }

    public void EW(CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar;
        if (this.bTk || (lcVar = this.EW) == null) {
            return;
        }
        lcVar.setSkipText(charSequence);
    }

    public void EW(com.bytedance.sdk.openadsdk.component.reward.top.NP np) {
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.setListener(np);
        }
    }

    public void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd zd) {
        this.NP = zd;
    }

    public void EW(int i) {
        View findViewById;
        com.bytedance.sdk.openadsdk.component.reward.top.lc lcVar = this.EW;
        if (lcVar == null || lcVar.getITopLayout() == null || i == 0 || (findViewById = this.EW.getITopLayout().findViewById(520093713)) == null || !(findViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || findViewById.getWidth() <= 0 || findViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        findViewById.getLocationOnScreen(iArr);
        int width = i - (iArr[0] + findViewById.getWidth());
        if (width < jio.lc(this.lc, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).rightMargin += jio.lc(this.lc, 16.0f) - width;
            findViewById.requestLayout();
        }
    }
}
