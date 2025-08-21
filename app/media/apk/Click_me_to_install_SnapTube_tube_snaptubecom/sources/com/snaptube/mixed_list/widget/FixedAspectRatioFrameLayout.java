package com.snaptube.mixed_list.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.snaptube.mixed_list.R$styleable;
/* loaded from: classes3.dex */
public class FixedAspectRatioFrameLayout extends FrameLayout {
    public int a;
    public int b;

    /* loaded from: classes3.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout = FixedAspectRatioFrameLayout.this;
            fixedAspectRatioFrameLayout.c(fixedAspectRatioFrameLayout.b(this.a, this.b, floatValue), FixedAspectRatioFrameLayout.this.b(this.c, this.d, floatValue));
        }
    }

    public FixedAspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public final int b(int i, int i2, float f) {
        return (int) (i + ((i2 - i) * f));
    }

    public boolean c(int i, int i2) {
        if (this.a * i2 == this.b * i) {
            return false;
        }
        this.a = i;
        this.b = i2;
        requestLayout();
        return true;
    }

    public int getAspectRatioHeight() {
        return this.b;
    }

    public int getAspectRatioWidth() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.a > 0 && this.b > 0) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode == 0) {
                size = Integer.MAX_VALUE;
            }
            if (mode2 == 0) {
                size2 = Integer.MAX_VALUE;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                super.onMeasure(i, i2);
                return;
            }
            if (mode == 1073741824) {
                size2 = Math.min(size2, (this.b * size) / this.a);
            } else if (mode2 == 1073741824) {
                size = Math.min(size, (this.a * size2) / this.b);
            } else {
                int i3 = this.b;
                int i4 = size * i3;
                int i5 = this.a;
                if (i4 > size2 * i5) {
                    size = (i5 * size2) / i3;
                } else {
                    size2 = (i3 * size) / i5;
                }
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setAspectRatioWithAnim(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 * i2;
        int i5 = this.b;
        if (i4 == i5 * i) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(new a(i3, i, i5, i2));
        ofFloat.start();
    }

    public FixedAspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FixedAspectRatioFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FixedAspectRatioFrameLayout);
        try {
            this.a = obtainStyledAttributes.getInt(R$styleable.FixedAspectRatioFrameLayout_ratioWidth, 1);
            this.b = obtainStyledAttributes.getInt(R$styleable.FixedAspectRatioFrameLayout_ratioHeight, 1);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
