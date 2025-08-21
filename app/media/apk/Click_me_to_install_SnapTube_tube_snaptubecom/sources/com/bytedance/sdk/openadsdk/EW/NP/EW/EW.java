package com.bytedance.sdk.openadsdk.EW.NP.EW;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.core.seu.du;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.core.seu.EW {
    private du EW;
    private com.bytedance.sdk.openadsdk.EW.NP.EW dms;

    public EW(@NonNull Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.EW
    public void EW(View view, int i, Wd wd) {
        du duVar = this.EW;
        if (duVar != null) {
            duVar.EW(view, i, wd);
        }
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.EW.NP.EW ew) {
        this.dms = ew;
    }

    public void EW(du duVar) {
        this.EW = duVar;
        duVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
