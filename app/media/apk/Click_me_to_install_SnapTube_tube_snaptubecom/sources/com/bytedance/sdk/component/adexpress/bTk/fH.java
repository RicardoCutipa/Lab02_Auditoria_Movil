package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.core.view.ViewCompat;
/* loaded from: classes.dex */
public class fH extends View {
    private static int lc = 50;
    private Paint EW;
    private int NP;
    private ObjectAnimator Zd;

    public fH(Context context) {
        this(context, null);
    }

    private void lc() {
        Paint paint = new Paint();
        this.EW = paint;
        paint.setAntiAlias(true);
        this.EW.setColor(Color.parseColor("#FFFFFFFF"));
        this.EW.setStyle(Paint.Style.STROKE);
        this.EW.setStrokeWidth(18.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.Zd = ofFloat;
        ofFloat.setDuration(200L);
    }

    public void NP() {
        clearAnimation();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.EW.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), -1, (int) ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.NP, this.EW);
    }

    public fH(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public fH(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.NP = 10;
        lc();
    }

    public void EW() {
        int min = ((int) Math.min(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f)) - 18;
        lc = min;
        ValueAnimator ofInt = ValueAnimator.ofInt(10, min);
        ofInt.setInterpolator(new PathInterpolator(0.0f, 0.2f, 0.3f, 1.0f));
        ofInt.setDuration(800L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.fH.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                fH.this.NP = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fH.this.invalidate();
            }
        });
        ofInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.fH.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                fH.this.Zd.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                fH.this.setVisibility(0);
                fH.this.setAlpha(1.0f);
            }
        });
        ofInt.start();
    }
}
