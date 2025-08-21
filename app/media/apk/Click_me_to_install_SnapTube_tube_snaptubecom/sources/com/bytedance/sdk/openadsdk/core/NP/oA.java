package com.bytedance.sdk.openadsdk.core.NP;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
/* loaded from: classes.dex */
public abstract class oA extends EW {
    public oA(@NonNull Context context, @NonNull UtC utC, @NonNull String str, int i) {
        super(context, utC, str, i);
    }

    public abstract void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, int i, int i2, int i3, boolean z);

    @Override // com.bytedance.sdk.openadsdk.core.NP.EW, com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
    public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
        if (EW(view, z)) {
            EW(view, f, f2, f3, f4, sparseArray, this.KW, this.PVN, this.MsH, z);
        }
        super.EW(view, f, f2, f3, f4, sparseArray, z);
    }
}
