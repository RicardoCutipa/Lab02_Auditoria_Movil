package com.snaptube.premium.base.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
/* loaded from: classes4.dex */
public class RatioDrawableCompatTextView extends DrawableCompatTextView {
    public float f;

    public RatioDrawableCompatTextView(Context context) {
        super(context);
        this.f = 1.0f;
    }

    private void f(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RatioDrawableCompatTextView);
            this.f = obtainStyledAttributes.getFloat(R$styleable.RatioDrawableCompatTextView_ratio, 1.0f);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * this.f), 1073741824));
    }

    public RatioDrawableCompatTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = 1.0f;
        f(context, attributeSet);
    }

    public RatioDrawableCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = 1.0f;
        f(context, attributeSet);
    }
}
