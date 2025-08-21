package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class seu extends AJB {
    public seu(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.AJB
    public boolean EW() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.AJB
    public void EW(int i, int i2) {
        super.EW(i, i2);
        if (UtC.oA(this.Zd) && this.Zd.MsH() == 3 && this.Zd.KW() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.lc.vWG.findViewById(dms.AJB);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.Zd.Prr() == 1) {
                    int lc = jio.lc(PS.EW(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = lc;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
