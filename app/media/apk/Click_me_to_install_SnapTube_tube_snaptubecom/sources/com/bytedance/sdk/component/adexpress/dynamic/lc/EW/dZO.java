package com.bytedance.sdk.component.adexpress.dynamic.lc.EW;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class dZO implements View.OnTouchListener {
    private final com.bytedance.sdk.component.adexpress.dynamic.lc.dZO EW;
    private final boolean NP;
    private float Zd;
    private float bTk;
    private final int lc = 10;
    private float oA;
    private float oIF;

    public dZO(com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo, boolean z) {
        this.EW = dzo;
        this.NP = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo;
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.bTk = motionEvent.getX();
                this.oIF = motionEvent.getY();
                new StringBuilder(", mEndY: ").append(this.oIF);
                if (!this.NP && (dzo2 = this.EW) != null) {
                    dzo2.EW();
                } else {
                    float f = this.bTk - this.Zd;
                    float f2 = this.oIF - this.oA;
                    if (com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), Math.abs((float) Math.sqrt((f * f) + (f2 * f2)))) > 10.0f && (dzo = this.EW) != null) {
                        dzo.EW();
                    }
                }
            }
        } else {
            this.Zd = motionEvent.getX();
            this.oA = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.oA);
        }
        return true;
    }
}
