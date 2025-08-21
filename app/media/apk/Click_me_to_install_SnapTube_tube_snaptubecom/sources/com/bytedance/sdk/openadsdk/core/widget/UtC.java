package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class UtC {
    private final EW EW;
    private boolean YB;
    private float Zd;
    private int bTk;
    private float oA;
    private int oIF;
    private final boolean NP = false;
    private boolean lc = false;
    private boolean dZO = true;
    private boolean seu = false;
    private final View.OnTouchListener AJB = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.UtC.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (UtC.this.EW.rHn()) {
                if (!UtC.this.lc) {
                    return true;
                }
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 3) {
                        UtC.this.YB = false;
                    }
                } else {
                    if (Math.abs(x - UtC.this.bTk) > 20.0f || Math.abs(y - UtC.this.oIF) > 20.0f) {
                        UtC.this.dZO = false;
                    }
                    UtC.this.dZO = true;
                    UtC.this.seu = false;
                    UtC.this.Zd = 0.0f;
                    UtC.this.oA = 0.0f;
                    UtC.this.bTk = 0;
                    if (UtC.this.EW != null) {
                        UtC.this.EW.EW(view, UtC.this.dZO);
                    }
                    UtC.this.YB = false;
                }
            } else {
                UtC utC = UtC.this;
                utC.YB = utC.EW(motionEvent);
                UtC.this.Zd = x;
                UtC.this.oA = y;
                UtC.this.bTk = (int) x;
                UtC.this.oIF = (int) y;
                UtC.this.dZO = true;
                if (UtC.this.EW != null && UtC.this.lc) {
                    UtC.this.EW.EW(view, true);
                }
            }
            if (!UtC.this.lc) {
                return true;
            }
            return false;
        }
    };

    /* loaded from: classes.dex */
    public interface EW {
        void EW(View view, boolean z);

        boolean rHn();
    }

    public UtC(EW ew) {
        this.EW = ew;
    }

    public void EW(View view) {
        if (view != null) {
            view.setOnTouchListener(this.AJB);
        }
    }

    public void EW(boolean z) {
        this.lc = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            int lc = jio.lc(com.bytedance.sdk.openadsdk.core.PS.EW().getApplicationContext());
            int Zd = jio.Zd(com.bytedance.sdk.openadsdk.core.PS.EW().getApplicationContext());
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float f = lc;
            if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
                return true;
            }
            float f2 = Zd;
            return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
        }
        return false;
    }
}
