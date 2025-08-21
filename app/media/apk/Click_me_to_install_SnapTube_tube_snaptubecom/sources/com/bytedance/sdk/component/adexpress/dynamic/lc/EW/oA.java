package com.bytedance.sdk.component.adexpress.dynamic.lc.EW;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class oA implements View.OnTouchListener {
    private float EW;
    private float NP;
    private com.bytedance.sdk.component.adexpress.dynamic.lc.dZO Zd;
    private boolean lc;
    private int oA;

    public oA(com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo, int i) {
        this.Zd = dzo;
        this.oA = i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float y = motionEvent.getY();
                    this.NP = y;
                    if (Math.abs(y - this.EW) > 10.0f) {
                        this.lc = true;
                    }
                }
            } else if (!this.lc) {
                return false;
            } else {
                int NP = com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), Math.abs(this.NP - this.EW));
                if (this.NP - this.EW < 0.0f && NP > this.oA && (dzo = this.Zd) != null) {
                    dzo.EW();
                    this.EW = 0.0f;
                    this.NP = 0.0f;
                    this.lc = false;
                }
            }
        } else {
            this.EW = motionEvent.getY();
        }
        return true;
    }
}
