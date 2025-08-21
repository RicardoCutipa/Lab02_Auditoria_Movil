package com.bytedance.sdk.openadsdk.core.bTk.EW;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.NP.YB;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class EW extends lc implements com.bytedance.sdk.component.adexpress.dynamic.bTk.EW {
    protected WeakReference<View> EW;
    protected WeakReference<View> NP;
    private YB lc;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bTk.EW
    public void EW(YB yb) {
        this.lc = yb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bTk.EW
    public void NP(View view) {
        this.NP = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bTk.EW
    public void EW(View view) {
        this.EW = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.lc
    public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
        EW(view, ((Integer) view.getTag()).intValue(), f, f2, f3, f4, sparseArray);
    }

    private void EW(View view, int i, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray) {
        if (this.lc != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.NP;
            if (weakReference != null) {
                int[] EW = jio.EW(weakReference.get());
                if (EW != null) {
                    iArr = EW;
                }
                int[] lc = jio.lc(this.NP.get());
                if (lc != null) {
                    iArr2 = lc;
                }
            }
            String str = "";
            try {
                int i2 = com.bytedance.sdk.component.adexpress.dynamic.EW.phC;
                if (view.getTag(i2) != null) {
                    str = String.valueOf(view.getTag(i2));
                }
            } catch (Exception unused) {
            }
            this.lc.EW(view, i, new Wd.EW().Zd(f).lc(f2).NP(f3).EW(f4).NP(this.rkJ).EW(this.XiW).lc(iArr[0]).Zd(iArr[1]).oA(iArr2[0]).bTk(iArr2[1]).EW(sparseArray).EW(this.DF).EW(str).EW());
        }
    }
}
