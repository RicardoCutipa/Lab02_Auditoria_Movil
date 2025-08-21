package com.bytedance.adsdk.ugeno.core.NP;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.adsdk.ugeno.oIF.dZO;
/* loaded from: classes.dex */
public class Zd {
    private AJB Zd;
    private String bTk;
    private boolean dZO;
    private AJB oA;
    private Context oIF;
    private float EW = Float.MIN_VALUE;
    private float NP = Float.MIN_VALUE;
    private int lc = 0;

    public Zd(Context context, AJB ajb, boolean z) {
        this.oIF = context;
        this.Zd = ajb;
        this.dZO = z;
        NP();
    }

    private void NP() {
        AJB ajb = this.Zd;
        if (ajb == null) {
            return;
        }
        this.lc = ajb.lc().optInt("slideThreshold");
        this.bTk = this.Zd.lc().optString("slideDirection");
    }

    public void EW() {
        this.EW = Float.MIN_VALUE;
        this.NP = Float.MIN_VALUE;
    }

    public boolean EW(ypP ypp, com.bytedance.adsdk.ugeno.NP.lc lcVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    if (this.EW == Float.MIN_VALUE || this.NP == Float.MIN_VALUE) {
                        return false;
                    }
                }
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.dZO && Math.abs(x - this.EW) <= 10.0f && Math.abs(y - this.NP) <= 10.0f && ypp != null) {
                EW();
                ypp.EW(this.oA, lcVar, lcVar);
                return true;
            } else if (this.lc == 0 && ypp != null) {
                EW();
                ypp.EW(this.Zd, lcVar, lcVar);
                return true;
            } else {
                int NP = dZO.NP(this.oIF, x - this.EW);
                int NP2 = dZO.NP(this.oIF, y - this.NP);
                if (TextUtils.equals(this.bTk, "up")) {
                    NP = -NP2;
                } else if (TextUtils.equals(this.bTk, "down")) {
                    NP = NP2;
                } else if (TextUtils.equals(this.bTk, "left")) {
                    NP = -NP;
                } else if (!TextUtils.equals(this.bTk, "right")) {
                    NP = (int) Math.abs(Math.sqrt(Math.pow(NP, 2.0d) + Math.pow(NP2, 2.0d)));
                }
                if (NP < this.lc) {
                    EW();
                    return false;
                } else if (ypp != null) {
                    EW();
                    ypp.EW(this.Zd, lcVar, lcVar);
                    return true;
                } else {
                    EW();
                }
            }
        } else {
            this.EW = motionEvent.getX();
            this.NP = motionEvent.getY();
        }
        return true;
    }

    public Zd(Context context, AJB ajb, AJB ajb2, boolean z) {
        this.oIF = context;
        this.Zd = ajb;
        this.oA = ajb2;
        this.dZO = z;
        NP();
    }
}
