package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class oIF extends com.bytedance.sdk.openadsdk.core.oA.lc {
    private final com.bytedance.sdk.openadsdk.component.reward.EW.EW EW;

    public oIF(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew.kso);
        this.EW = ew;
        if (ew.chG == null && Build.VERSION.SDK_INT >= 35) {
            setFitsSystemWindows(true);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.component.reward.NP.NP np) {
        RFEndCardBackUpLayout dZO;
        np.EW(this);
        if (this.EW.EW != 1 && (dZO = np.dZO()) != null) {
            addView(dZO, new FrameLayout.LayoutParams(-1, -1));
        }
        EW(np.seu(), this);
        EW(np.AJB(), this);
    }

    private void EW(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
