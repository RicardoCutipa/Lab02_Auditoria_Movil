package com.bytedance.adsdk.ugeno.bTk;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
/* loaded from: classes.dex */
public class NP extends EW<com.bytedance.adsdk.ugeno.NP.lc> {
    private com.bytedance.adsdk.ugeno.lc lc;

    public NP(Context context) {
        super(context);
    }

    public void EW(com.bytedance.adsdk.ugeno.lc lcVar) {
        this.lc = lcVar;
    }

    @Override // com.bytedance.adsdk.ugeno.bTk.EW
    public View oIF(int i) {
        return ((com.bytedance.adsdk.ugeno.NP.lc) this.EW.get(i)).seu();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.oIF();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.dZO();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.bTk();
        }
        super.onLayout(z, i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.lc lcVar2 = this.lc;
        if (lcVar2 != null) {
            lcVar2.EW(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            int[] EW = lcVar.EW(i, i2);
            super.onMeasure(EW[0], EW[1]);
        } else {
            super.onMeasure(i, i2);
        }
        com.bytedance.adsdk.ugeno.lc lcVar2 = this.lc;
        if (lcVar2 != null) {
            lcVar2.oA();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.NP(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
