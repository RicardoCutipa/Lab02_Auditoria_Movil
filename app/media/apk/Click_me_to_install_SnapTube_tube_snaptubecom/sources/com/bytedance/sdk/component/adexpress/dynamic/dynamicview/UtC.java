package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
/* loaded from: classes.dex */
public class UtC extends bTk {
    public NP EW;

    public UtC(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public NP EW(Bitmap bitmap) {
        EW ew = new EW(bitmap, this.EW);
        this.EW = ew;
        return ew;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public GradientDrawable getDrawable() {
        NP np = new NP();
        this.EW = np;
        return np;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        return super.seu();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public GradientDrawable EW(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        NP np = new NP(orientation, iArr);
        this.EW = np;
        return np;
    }
}
