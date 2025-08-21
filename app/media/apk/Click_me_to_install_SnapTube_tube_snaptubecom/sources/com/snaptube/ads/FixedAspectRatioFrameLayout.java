package com.snaptube.ads;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
/* loaded from: classes3.dex */
public class FixedAspectRatioFrameLayout extends FrameLayout {
    public int a;
    public int b;

    public FixedAspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FixedAspectRatioFrameLayout);
        this.a = obtainStyledAttributes.getInt(R$styleable.FixedAspectRatioFrameLayout_aspectRatioWidth, 4);
        this.b = obtainStyledAttributes.getInt(R$styleable.FixedAspectRatioFrameLayout_aspectRatioHeight, 3);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i3 = Integer.MAX_VALUE;
        if (mode == 0) {
            size = Integer.MAX_VALUE;
        } else {
            size = View.MeasureSpec.getSize(i);
        }
        if (mode2 != 0) {
            i3 = View.MeasureSpec.getSize(i2);
        }
        if (mode2 != 1073741824 || mode != 1073741824) {
            if (mode2 == 1073741824) {
                size = Math.min(size, (i3 * this.a) / this.b);
                i3 = (this.b * size) / this.a;
            } else if (mode == 1073741824) {
                i3 = Math.min(i3, (size * this.b) / this.a);
                size = (this.a * i3) / this.b;
            } else {
                int i4 = this.a;
                int i5 = this.b;
                if (size > (i3 * i4) / i5) {
                    size = (i4 * i3) / i5;
                } else {
                    i3 = (i5 * size) / i4;
                }
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
    }

    public void setAspectRatio(int i, int i2) {
        if (this.a * i2 == this.b * i) {
            return;
        }
        this.a = i;
        this.b = i2;
        requestLayout();
    }

    public FixedAspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 1;
        this.b = 1;
        a(context, attributeSet);
    }

    public FixedAspectRatioFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 1;
        this.b = 1;
        a(context, attributeSet);
    }
}
