package com.bytedance.sdk.component.adexpress.dynamic.lc.EW;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.lc.seu;
/* loaded from: classes.dex */
public class NP implements View.OnTouchListener {
    private float EW;
    private float NP;
    private boolean Zd;
    private com.bytedance.sdk.component.adexpress.dynamic.lc.dZO bTk;
    private long lc;
    private seu oA;

    public NP(seu seuVar, com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo) {
        this.oA = seuVar;
        this.bTk = dzo;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x - this.EW) >= com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), 10.0f) || Math.abs(y - this.NP) >= com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), 10.0f)) {
                        this.Zd = true;
                        this.oA.bTk();
                    }
                }
            } else if (this.Zd) {
                return false;
            } else {
                if (System.currentTimeMillis() - this.lc >= 1500) {
                    com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo = this.bTk;
                    if (dzo != null) {
                        dzo.EW();
                    }
                }
                this.oA.bTk();
            }
        } else {
            this.lc = System.currentTimeMillis();
            this.EW = motionEvent.getX();
            this.NP = motionEvent.getY();
            this.oA.oA();
        }
        return true;
    }
}
