package com.bytedance.sdk.component.adexpress.dynamic.lc.EW;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;
/* loaded from: classes.dex */
public class oIF implements View.OnTouchListener {
    private static int lc = 10;
    private float EW;
    private float NP;
    private com.bytedance.sdk.component.adexpress.dynamic.lc.dZO Zd;
    private int oA;
    private RectF bTk = new RectF();
    private long oIF = 0;
    private final int dZO = 200;
    private final int seu = 3;
    private SoftReference<View> AJB = new SoftReference<>(null);

    public oIF(com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo, int i, final ViewGroup viewGroup) {
        this.oA = lc;
        this.Zd = dzo;
        if (i > 0) {
            this.oA = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.lc.EW.oIF.1
                @Override // java.lang.Runnable
                public void run() {
                    View findViewById = viewGroup.findViewById(2097610746);
                    oIF.this.AJB = new SoftReference(findViewById);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo;
        com.bytedance.sdk.component.adexpress.dynamic.lc.dZO dzo2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                RectF rectF = this.bTk;
                if (rectF != null && !rectF.contains(this.EW, this.NP)) {
                    return false;
                }
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                float abs = Math.abs(rawX - this.EW);
                float abs2 = Math.abs(rawY - this.NP);
                int NP = com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), Math.abs(rawX - this.EW));
                int i = lc;
                if (abs >= i && abs2 >= i) {
                    if (rawX > this.EW && NP > this.oA && (dzo2 = this.Zd) != null) {
                        dzo2.EW();
                    }
                } else if ((System.currentTimeMillis() - this.oIF < 200 || (abs < 3.0f && abs2 < 3.0f)) && (dzo = this.Zd) != null) {
                    dzo.EW();
                }
            }
        } else {
            this.bTk = EW(this.AJB.get());
            this.EW = motionEvent.getRawX();
            this.NP = motionEvent.getRawY();
            this.oIF = System.currentTimeMillis();
        }
        return true;
    }

    private RectF EW(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], i + view.getWidth(), iArr[1] + view.getHeight());
    }
}
