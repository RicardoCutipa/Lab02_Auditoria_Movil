package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rkJ;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class oIF extends View implements rkJ.EW {
    private final AtomicBoolean AJB;
    private boolean EW;
    private boolean NP;
    private ViewTreeObserver.OnGlobalLayoutListener YB;
    private View Zd;
    @Nullable
    private List<View> bTk;
    private int dZO;
    private final Runnable dms;
    private EW lc;
    private List<View> oA;
    private boolean oIF;
    private final Handler seu;
    private boolean ypP;

    /* loaded from: classes.dex */
    public interface EW {
        void EW();

        void EW(View view);

        void EW(boolean z);

        void NP();
    }

    public oIF(Context context, View view) {
        super(PS.EW());
        this.seu = new com.bytedance.sdk.component.utils.rkJ(Wd.NP().getLooper(), this);
        this.AJB = new AtomicBoolean(true);
        this.ypP = false;
        this.dms = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.oIF.3
            @Override // java.lang.Runnable
            public void run() {
                if (oIF.this.lc != null) {
                    oIF.this.lc.EW(oIF.this.Zd);
                }
            }
        };
        this.Zd = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.YB = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.oIF.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (!oIF.this.ypP) {
                    oIF.this.oA();
                    oIF.this.Zd();
                }
            }
        };
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.oIF = false;
        NP();
        if (this.YB != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.YB);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        oA();
        this.oIF = true;
        lc();
        EW(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        NP();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        lc();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        EW ew = this.lc;
        if (ew != null) {
            ew.EW(z);
        }
    }

    public void setAdType(int i) {
        this.dZO = i;
    }

    public void setCallback(EW ew) {
        this.lc = ew;
    }

    public void setNeedCheckingShow(boolean z) {
        this.NP = z;
        if (!z && this.EW) {
            oA();
        } else if (z && !this.EW) {
            Zd();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.oA = list;
    }

    public void setRefCreativeViews(@Nullable List<View> list) {
        this.bTk = list;
    }

    private void NP() {
        EW ew;
        if (!this.AJB.getAndSet(false) || (ew = this.lc) == null) {
            return;
        }
        ew.EW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd() {
        if (!this.NP || this.EW) {
            return;
        }
        this.EW = true;
        this.seu.sendEmptyMessage(1);
    }

    private boolean bTk() {
        View view = this.Zd;
        if (view instanceof com.bytedance.sdk.openadsdk.core.seu.du) {
            return ((com.bytedance.sdk.openadsdk.core.seu.du) view).Jjt();
        }
        return true;
    }

    private void lc() {
        EW ew;
        if (this.AJB.getAndSet(true) || (ew = this.lc) == null) {
            return;
        }
        ew.NP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oA() {
        if (this.EW) {
            this.seu.removeCallbacksAndMessages(null);
            this.EW = false;
        }
    }

    public void EW() {
        EW(this.oA, (com.bytedance.sdk.openadsdk.core.NP.lc) null);
        EW(this.bTk, (com.bytedance.sdk.openadsdk.core.NP.lc) null);
    }

    public void EW(List<View> list, com.bytedance.sdk.openadsdk.core.NP.lc lcVar) {
        if (com.bytedance.sdk.component.utils.AJB.NP(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(lcVar);
                    view.setOnTouchListener(lcVar);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        if (message.what == 1 && this.EW) {
            if (bTk() && MP.EW(this.Zd, 20, this.dZO)) {
                oA();
                this.ypP = true;
                Wd.lc().post(this.dms);
                EW(true);
                return;
            }
            this.seu.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private void EW(final boolean z) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.oIF.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.oIF.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (oIF.this.YB != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(oIF.this.YB);
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    oIF.this.YB = null;
                }
            }
        });
    }
}
