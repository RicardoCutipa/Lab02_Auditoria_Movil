package com.bytedance.adsdk.ugeno.seu.NP;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.lc;
import java.util.Map;
/* loaded from: classes.dex */
public class EW extends FrameLayout {
    private lc EW;
    private Map<Integer, AJB> NP;

    public EW(Context context) {
        super(context);
    }

    public void EW(lc lcVar) {
        this.EW = lcVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.oIF();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.dZO();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, AJB> map = this.NP;
        if (map != null && map.containsKey(4)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.bTk();
        }
        super.onLayout(z, i, i2, i3, i4);
        lc lcVar2 = this.EW;
        if (lcVar2 != null) {
            lcVar2.EW(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        lc lcVar = this.EW;
        if (lcVar != null) {
            int[] EW = lcVar.EW(i, i2);
            super.onMeasure(EW[0], EW[1]);
        } else {
            super.onMeasure(i, i2);
        }
        lc lcVar2 = this.EW;
        if (lcVar2 != null) {
            lcVar2.oA();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        lc lcVar = this.EW;
        if (lcVar != null) {
            lcVar.NP(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setEventMap(Map<Integer, AJB> map) {
        this.NP = map;
    }
}
