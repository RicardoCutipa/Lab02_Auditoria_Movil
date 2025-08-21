package com.bytedance.sdk.component.adexpress.dynamic.lc.EW;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class bTk implements View.OnTouchListener {
    private static int lc = 10;
    private float EW;
    private float NP;
    private boolean Zd;
    private com.bytedance.sdk.component.adexpress.dynamic.lc.dZO oA;

    public bTk(com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo) {
        this.oA = dzo;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.Zd = false;
                    }
                } else {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x - this.EW) >= lc || Math.abs(y - this.NP) >= lc) {
                        this.Zd = true;
                    }
                }
            } else if (this.Zd) {
                this.Zd = false;
                return false;
            } else {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.EW) < lc && Math.abs(y2 - this.NP) < lc) {
                    com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo = this.oA;
                    if (dzo != null) {
                        dzo.EW();
                    }
                } else {
                    this.Zd = false;
                }
            }
        } else {
            this.EW = motionEvent.getX();
            this.NP = motionEvent.getY();
        }
        return true;
    }
}
