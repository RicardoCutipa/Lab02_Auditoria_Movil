package com.bytedance.adsdk.ugeno.core.NP;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.ypP;
/* loaded from: classes.dex */
public class NP {
    private float EW;
    private float NP;
    private Context Zd;
    private AJB lc;
    private boolean oA;

    public NP(Context context, AJB ajb) {
        this.Zd = context;
        this.lc = ajb;
    }

    public boolean EW(ypP ypp, com.bytedance.adsdk.ugeno.NP.lc lcVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.oA = false;
                    }
                } else {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x - this.EW) >= 15.0f || Math.abs(y - this.NP) >= 15.0f) {
                        this.oA = true;
                    }
                }
            } else if (this.oA) {
                this.oA = false;
                return false;
            } else {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.EW) < 15.0f && Math.abs(y2 - this.NP) < 15.0f) {
                    if (ypp != null) {
                        ypp.EW(this.lc, lcVar, lcVar);
                        return true;
                    }
                } else {
                    this.oA = false;
                }
            }
        } else {
            this.EW = motionEvent.getX();
            this.NP = motionEvent.getY();
        }
        return true;
    }
}
