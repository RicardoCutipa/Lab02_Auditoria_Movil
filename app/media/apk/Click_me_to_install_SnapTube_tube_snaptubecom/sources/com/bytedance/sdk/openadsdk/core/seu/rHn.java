package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.AJB;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class rHn extends GestureDetector {
    private final EW EW;
    private final com.bytedance.sdk.openadsdk.core.NP.bTk NP;

    /* loaded from: classes.dex */
    public static class EW extends GestureDetector.SimpleOnGestureListener {
        boolean EW = false;

        public void EW() {
            this.EW = false;
        }

        public boolean NP() {
            return this.EW;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.EW = true;
            return super.onSingleTapUp(motionEvent);
        }
    }

    public rHn(Context context) {
        this(context, new EW());
    }

    public void EW() {
        this.EW.EW();
    }

    public boolean NP() {
        return this.EW.NP();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.NP.EW(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public rHn(Context context, EW ew) {
        super(context, ew);
        this.EW = ew;
        this.NP = new com.bytedance.sdk.openadsdk.core.NP.bTk();
        setIsLongpressEnabled(false);
    }

    public com.bytedance.sdk.openadsdk.core.model.AJB EW(Context context, View view, View view2) {
        if (this.NP == null) {
            return new AJB.EW().EW();
        }
        return new AJB.EW().bTk(this.NP.EW).oA(this.NP.NP).Zd(this.NP.lc).lc(this.NP.Zd).NP(this.NP.oA).EW(this.NP.bTk).NP(jio.EW(view)).EW(jio.EW(view2)).lc(jio.lc(view)).Zd(jio.lc(view2)).Zd(this.NP.oIF).oA(this.NP.dZO).bTk(this.NP.seu).EW(this.NP.ypP).NP(com.bytedance.sdk.openadsdk.core.seu.NP().EW() ? 1 : 2).EW("vessel").EW(jio.oA(context)).lc(jio.oIF(context)).NP(jio.bTk(context)).EW();
    }
}
