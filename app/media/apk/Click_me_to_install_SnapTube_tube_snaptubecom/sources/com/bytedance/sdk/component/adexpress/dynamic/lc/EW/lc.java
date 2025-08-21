package com.bytedance.sdk.component.adexpress.dynamic.lc.EW;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class lc implements View.OnTouchListener {
    private float EW;
    private float NP;
    private float Zd;
    private com.bytedance.sdk.component.adexpress.dynamic.lc.dZO bTk;
    private boolean dZO;
    private float lc;
    private boolean oA;
    private int oIF;
    private boolean seu;

    public lc(com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo) {
        this(dzo, 5);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo;
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo2;
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo3;
        if (this.seu) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.Zd = motionEvent.getX();
                    this.lc = motionEvent.getY();
                    if (Math.abs(this.Zd - this.EW) > 10.0f) {
                        this.oA = true;
                    }
                    if (Math.abs(this.Zd - this.EW) > 8.0f || Math.abs(this.lc - this.NP) > 8.0f) {
                        this.dZO = false;
                    }
                    int NP = com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), Math.abs(this.Zd - this.EW));
                    if (this.Zd > this.EW && NP > this.oIF && (dzo3 = this.bTk) != null) {
                        dzo3.EW();
                        this.seu = true;
                    }
                }
            } else if (!this.oA && !this.dZO) {
                return false;
            } else {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int NP2 = com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), Math.abs(this.Zd - this.EW));
                if (this.Zd > this.EW && NP2 > this.oIF && (dzo2 = this.bTk) != null) {
                    dzo2.EW();
                    this.seu = true;
                }
                float abs = Math.abs(x - this.EW);
                float abs2 = Math.abs(y - this.NP);
                if ((abs < 8.0f || abs2 < 8.0f) && (dzo = this.bTk) != null) {
                    dzo.NP();
                    this.seu = true;
                }
            }
        } else {
            this.EW = motionEvent.getX();
            this.NP = motionEvent.getY();
        }
        return true;
    }

    public lc(com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo, int i) {
        this.oIF = 5;
        this.dZO = true;
        this.bTk = dzo;
        if (i > 0) {
            this.oIF = i;
        }
    }
}
