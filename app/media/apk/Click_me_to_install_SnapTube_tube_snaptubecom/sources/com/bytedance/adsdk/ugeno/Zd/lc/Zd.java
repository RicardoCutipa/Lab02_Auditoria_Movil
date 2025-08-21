package com.bytedance.adsdk.ugeno.Zd.lc;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.Zd.oIF;
/* loaded from: classes.dex */
public class Zd extends EW {
    private float AJB;
    private boolean YB;
    private float seu;

    public Zd(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.lc.EW
    public boolean EW(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        return EW(this.NP, (MotionEvent) objArr[0]);
    }

    public boolean EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.seu = motionEvent.getRawX();
            this.AJB = motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.seu) >= 15.0f || Math.abs(rawY - this.AJB) >= 15.0f) {
                    this.YB = true;
                }
            } else if (action == 3) {
                this.YB = false;
            }
        } else if (this.YB) {
            this.YB = false;
            this.seu = 0.0f;
            this.AJB = 0.0f;
            return false;
        } else {
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.seu) < 15.0f && Math.abs(rawY2 - this.AJB) < 15.0f) {
                oIF oif = this.EW;
                if (oif != null) {
                    oif.EW(lcVar, this.bTk, this.lc.NP());
                    this.seu = 0.0f;
                    this.AJB = 0.0f;
                    return true;
                }
            } else {
                this.YB = false;
            }
        }
        return true;
    }
}
