package com.bytedance.sdk.openadsdk.mediation.Zd.ypP;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
/* loaded from: classes.dex */
public class EW extends FrameLayout {
    private boolean EW;
    private boolean NP;
    private final Rect Zd;
    private InterfaceC0185EW bTk;
    private boolean lc;
    private final ViewTreeObserver.OnScrollChangedListener oA;

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0185EW {
        void EW(boolean z);
    }

    public EW(Context context) {
        super(context);
        this.EW = true;
        this.NP = true;
        this.lc = true;
        this.Zd = new Rect();
        this.oA = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                EW ew = EW.this;
                ew.NP = ew.getGlobalVisibleRect(ew.Zd);
                EW ew2 = EW.this;
                ew2.EW(ew2.NP);
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.oA);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.oA);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.EW = z;
        EW(z);
    }

    public void setVisibilityChangeListener(InterfaceC0185EW interfaceC0185EW) {
        this.bTk = interfaceC0185EW;
    }

    @UiThread
    public void EW(View view) {
        view.setTranslationX(getWidth());
        addView(view);
        ObjectAnimator.ofFloat(view, "translationX", 0.0f).setDuration(250L).start();
        if (getChildCount() > 1) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(getChildAt(0), "translationX", -getWidth()).setDuration(250L);
            duration.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (EW.this.getChildCount() > 1) {
                        try {
                            EW.this.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    EW.this.removeViewAt(0);
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- after remove, view count: " + EW.this.getChildCount());
                                }
                            });
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            duration.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z) {
        boolean z2 = this.EW && this.NP;
        if (z) {
            if (!z2 || this.lc) {
                return;
            }
            this.lc = true;
            InterfaceC0185EW interfaceC0185EW = this.bTk;
            if (interfaceC0185EW != null) {
                interfaceC0185EW.EW(true);
            }
        } else if (z2 || !this.lc) {
        } else {
            this.lc = false;
            InterfaceC0185EW interfaceC0185EW2 = this.bTk;
            if (interfaceC0185EW2 != null) {
                interfaceC0185EW2.EW(false);
            }
        }
    }
}
