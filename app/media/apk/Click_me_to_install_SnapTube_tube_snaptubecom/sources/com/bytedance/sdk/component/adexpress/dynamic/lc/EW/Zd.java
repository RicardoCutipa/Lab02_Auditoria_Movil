package com.bytedance.sdk.component.adexpress.dynamic.lc.EW;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class Zd implements View.OnTouchListener {
    private int AJB;
    private float EW;
    private float NP;
    private boolean YB;
    private float Zd;
    private float bTk;
    private boolean dZO;
    private float lc;
    private boolean oA = true;
    private float oIF;
    private com.bytedance.sdk.component.adexpress.dynamic.lc.dZO seu;

    public Zd(com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo, int i, boolean z) {
        this.seu = dzo;
        this.AJB = i;
        this.YB = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo;
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo2;
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo3;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float y = motionEvent.getY();
                    this.oIF = y;
                    if (Math.abs(y - this.bTk) > 10.0f) {
                        this.dZO = true;
                    }
                    this.Zd = motionEvent.getX();
                    this.lc = motionEvent.getY();
                    if (Math.abs(this.Zd - this.EW) > 8.0f || Math.abs(this.lc - this.NP) > 8.0f) {
                        this.oA = false;
                    }
                }
            } else if (!this.dZO && !this.oA) {
                return false;
            } else {
                if (!this.YB && (dzo3 = this.seu) != null) {
                    dzo3.EW();
                } else {
                    int NP = com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), Math.abs(this.oIF - this.bTk));
                    if (this.oIF - this.bTk < 0.0f && NP > this.AJB && (dzo2 = this.seu) != null) {
                        dzo2.EW();
                    } else if (this.oA && (dzo = this.seu) != null) {
                        dzo.EW();
                    }
                }
            }
        } else {
            this.EW = motionEvent.getX();
            this.NP = motionEvent.getY();
            this.bTk = motionEvent.getY();
            this.oA = true;
        }
        return true;
    }
}
