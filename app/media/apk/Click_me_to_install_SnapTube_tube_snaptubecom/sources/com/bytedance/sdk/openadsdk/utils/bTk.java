package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes2.dex */
public class bTk implements YB, Runnable {
    private final Activity NP;
    private long Zd;
    private boolean bTk;
    private boolean dZO;
    private long oA;
    private final EW oIF;
    private final AtomicBoolean seu = new AtomicBoolean(false);
    private final Handler lc = new Handler(Looper.getMainLooper());
    private View EW = Zd();

    /* loaded from: classes2.dex */
    public interface EW {
        View EW();

        void NP();
    }

    private bTk(Activity activity, int i, EW ew) {
        this.oIF = ew;
        this.NP = activity;
        this.Zd = i;
    }

    public static YB EW(Activity activity, EW ew) {
        int Ws = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Ws();
        if (Ws < 0) {
            return new YB() { // from class: com.bytedance.sdk.openadsdk.utils.bTk.1
                @Override // com.bytedance.sdk.openadsdk.utils.YB
                public void EW() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.YB
                public void NP() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.YB
                public void lc() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.YB
                public void EW(long j) {
                }
            };
        }
        return new bTk(activity, Math.min(Ws, 50) * 1000, ew);
    }

    private View Zd() {
        EW ew = this.oIF;
        if (ew != null) {
            return ew.EW();
        }
        return null;
    }

    private void bTk() {
        Activity activity;
        View childAt;
        if (this.bTk || (activity = this.NP) == null || activity.isFinishing() || this.NP.isDestroyed()) {
            return;
        }
        if (this.EW == null) {
            this.EW = Zd();
        }
        View view = this.EW;
        if (view != null) {
            if (NP(view)) {
                EW(this.EW);
                View view2 = this.EW;
                if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.EW).getChildAt(0)) != null && NP(childAt)) {
                    EW(childAt);
                }
                EW ew = this.oIF;
                if (ew != null) {
                    ew.NP();
                }
            }
            oIF();
        }
        this.bTk = true;
    }

    private void oA() {
        this.dZO = false;
        this.oA = SystemClock.elapsedRealtime();
        Handler handler = this.lc;
        if (handler != null) {
            handler.postDelayed(this, this.Zd);
        }
    }

    private void oIF() {
        ViewParent parent = this.EW.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.indexOfChild(this.EW) != viewGroup.getChildCount() - 1) {
                this.EW.bringToFront();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.YB
    public void NP() {
        if (this.oA <= 0 || this.bTk) {
            return;
        }
        if (!this.dZO) {
            this.Zd -= SystemClock.elapsedRealtime() - this.oA;
        }
        this.dZO = true;
        if (this.Zd <= 0) {
            bTk();
            return;
        }
        Handler handler = this.lc;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.YB
    public void lc() {
        if (this.bTk) {
            return;
        }
        this.bTk = true;
        Handler handler = this.lc;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        bTk();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.YB
    public void EW(long j) {
        if (this.seu.compareAndSet(false, true)) {
            if (j < 0) {
                j = 0;
            }
            this.Zd += j;
            oA();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.YB
    public void EW() {
        if (this.oA == 0 || !this.dZO) {
            return;
        }
        oA();
    }

    private void EW(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    private boolean NP(View view) {
        if (view == null) {
            return true;
        }
        return !view.isShown() || ((double) view.getAlpha()) <= 0.9d;
    }
}
