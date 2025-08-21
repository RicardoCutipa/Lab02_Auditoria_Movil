package com.bytedance.sdk.openadsdk.rHn.EW;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class lc extends NP {
    private int Zd;

    public lc(Integer num, View view, UtC utC, oA.EW ew) {
        super(num, view, utC, 1000, ew);
        this.Zd = -1;
        NP(view);
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public void NP(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public void Zd() {
        super.Zd();
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public int bTk() {
        return 100;
    }

    @Override // com.bytedance.sdk.openadsdk.rHn.EW.NP
    public boolean lc() {
        WeakReference<View> weakReference = this.EW;
        boolean z = false;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.EW.get();
        if (this.Zd == -1) {
            NP(view);
        }
        if (this.Zd == 1) {
            z = true;
        }
        return bTk.EW(view, z, this.NP.Jr());
    }

    private void NP(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.Zd = width * height >= 242500 ? 1 : 0;
        }
    }
}
