package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class du extends LinearLayout {
    private int AJB;
    private TextView EW;
    private TextView NP;
    private int YB;
    private com.bytedance.sdk.component.utils.fg Zd;
    private TextView bTk;
    private LinearLayout dZO;
    private ImageView lc;
    private TextView oA;
    private EW oIF;
    private int seu;
    private JSONObject ypP;

    /* renamed from: com.bytedance.sdk.component.adexpress.bTk.du$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (du.this.lc != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new NP(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.du.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        du.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.du.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                du.this.lc.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                du.this.lc.startAnimation(rotateAnimation);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface EW {
    }

    /* loaded from: classes.dex */
    public static class NP implements Interpolator {
        private NP() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * (-2.0f)) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }

        public /* synthetic */ NP(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public du(@NonNull Context context, View view, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        this.seu = i;
        this.AJB = i2;
        this.YB = i3;
        this.ypP = jSONObject;
        EW(context, view);
    }

    public LinearLayout getShakeLayout() {
        return this.dZO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.Zd == null) {
                this.Zd = new com.bytedance.sdk.component.utils.fg(getContext().getApplicationContext(), 1);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.bTk.du.2
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void setOnShakeViewListener(EW ew) {
        this.oIF = ew;
    }

    public void setShakeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.oA.setVisibility(8);
            this.bTk.setVisibility(8);
            return;
        }
        this.oA.setText(str);
    }

    public void EW(Context context, View view) {
        addView(view);
        this.dZO = (LinearLayout) findViewById(2097610727);
        this.lc = (ImageView) findViewById(2097610725);
        this.EW = (TextView) findViewById(2097610724);
        this.NP = (TextView) findViewById(2097610726);
        this.oA = (TextView) findViewById(2097610723);
        this.bTk = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.dZO.setBackground(gradientDrawable);
    }

    public void EW() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }
}
