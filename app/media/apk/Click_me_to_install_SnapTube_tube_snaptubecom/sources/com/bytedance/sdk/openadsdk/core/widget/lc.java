package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class lc extends com.bytedance.sdk.openadsdk.core.oA.Zd {
    public lc(Context context) {
        super(context);
        EW();
    }

    private void EW() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.dms.bv);
    }

    public void EW(int i, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC.ZdT() || (utC.TgP() && utC.dZO())) {
            jio.EW((View) this, 0);
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW((int) jio.EW(getContext(), i, true), this, utC);
        }
    }
}
