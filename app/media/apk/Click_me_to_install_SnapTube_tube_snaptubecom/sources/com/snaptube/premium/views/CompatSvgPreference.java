package com.snaptube.premium.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.preference.R$styleable;
import com.dywx.dyframework.view.preference.DyPreference;
import o.r26;
/* loaded from: classes4.dex */
public class CompatSvgPreference extends DyPreference {
    public int M;

    public CompatSvgPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        if (Build.VERSION.SDK_INT < 24) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i, i2);
            this.M = obtainStyledAttributes.getResourceId(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.preference.Preference
    public void P(r26 r26Var) {
        super.P(r26Var);
        if (Build.VERSION.SDK_INT < 24) {
            ImageView imageView = (ImageView) r26Var.O(16908294);
            if (imageView instanceof AppCompatImageView) {
                imageView.setImageResource(this.M);
            }
        }
    }

    public CompatSvgPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public CompatSvgPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
