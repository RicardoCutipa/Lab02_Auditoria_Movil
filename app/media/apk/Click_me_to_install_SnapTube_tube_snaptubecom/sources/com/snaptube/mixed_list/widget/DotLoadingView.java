package com.snaptube.mixed_list.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snaptube.mixed_list.R$drawable;
import o.jk1;
/* loaded from: classes3.dex */
public class DotLoadingView extends LinearLayout {
    public ImageView[] a;
    public ValueAnimator b;
    public boolean c;

    /* loaded from: classes3.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (floatValue < 1.0f) {
                float d = DotLoadingView.this.d((floatValue * 3.141592653589793d) / 2.0d);
                DotLoadingView.this.a[0].setAlpha(d);
                DotLoadingView.this.a[2].setAlpha(Math.max(1.0f - d, 0.2f));
            } else if (floatValue < 2.0f) {
                float d2 = DotLoadingView.this.d((floatValue * 3.141592653589793d) / 2.0d);
                DotLoadingView.this.a[0].setAlpha(d2);
                DotLoadingView.this.a[1].setAlpha(Math.max(1.0f - d2, 0.2f));
            } else {
                float d3 = DotLoadingView.this.d(((floatValue - 2.0f) * 3.141592653589793d) / 2.0d);
                DotLoadingView.this.a[2].setAlpha(d3);
                DotLoadingView.this.a[1].setAlpha(Math.max(1.0f - d3, 0.2f));
            }
        }
    }

    public DotLoadingView(@NonNull Context context) {
        super(context);
        this.c = false;
    }

    public final void c() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(jk1.b(getContext(), 6), jk1.b(getContext(), 6));
        int b = jk1.b(getContext(), 2);
        layoutParams.setMargins(b, b, b, b);
        imageView.setImageResource(R$drawable.dot_shape);
        addView(imageView, layoutParams);
    }

    public final float d(double d) {
        return Math.max((float) Math.sin(d), 0.2f);
    }

    public final void e() {
        if (getVisibility() == 0 && this.c) {
            if (this.b == null) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 3.0f).setDuration(1500L);
                this.b = duration;
                duration.setInterpolator(new LinearInterpolator());
                this.b.addUpdateListener(new a());
            }
            this.b.setRepeatCount(-1);
            this.b.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = false;
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        c();
        c();
        c();
        this.a = new ImageView[getChildCount()];
        int i = 0;
        while (true) {
            ImageView[] imageViewArr = this.a;
            if (i < imageViewArr.length) {
                imageViewArr[i] = (ImageView) getChildAt(i);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            ValueAnimator valueAnimator = this.b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                return;
            }
            return;
        }
        e();
    }

    public DotLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
    }

    public DotLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = false;
    }
}
