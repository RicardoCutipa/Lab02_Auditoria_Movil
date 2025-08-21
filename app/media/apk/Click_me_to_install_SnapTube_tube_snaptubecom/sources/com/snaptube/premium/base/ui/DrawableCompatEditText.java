package com.snaptube.premium.base.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.DyAppCompatEditText;
import androidx.core.content.res.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ln;
/* loaded from: classes4.dex */
public class DrawableCompatEditText extends DyAppCompatEditText {
    public Drawable g;
    public Drawable h;
    public Drawable i;
    public Drawable j;
    public Drawable k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface DrawableDef {
    }

    public DrawableCompatEditText(Context context) {
        super(context);
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
    }

    public static Drawable e(Context context, int i) {
        try {
            return ln.b(context, i);
        } catch (Exception unused) {
            try {
                return a.f(context.getResources(), i, null);
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    public final void f(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DrawableCompatEditText);
            this.g = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatEditText_drawableStartEditCompat);
            this.h = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatEditText_drawableEndEditCompat);
            this.i = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatEditText_drawableBottomEditCompat);
            this.j = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatEditText_drawableTopEditCompat);
            this.k = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatEditText_backgroundEditCompat);
            setCompoundDrawablesRelativeWithIntrinsicBounds(this.g, this.j, this.h, this.i);
            Drawable drawable = this.k;
            if (drawable != null) {
                setBackground(drawable);
            }
            obtainStyledAttributes.recycle();
        }
    }

    public Drawable getDrawableEnd() {
        return this.h;
    }

    public void setDrawable(@DrawableRes int i, int i2) {
        setDrawable(i != -1 ? e(getContext(), i) : null, i2);
    }

    public void setDrawable(@Nullable Drawable drawable, int i) {
        if (i == 0) {
            this.g = drawable;
        } else if (i == 1) {
            this.h = drawable;
        } else if (i == 2) {
            this.j = drawable;
        } else if (i == 3) {
            this.i = drawable;
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(this.g, this.j, this.h, this.i);
    }

    public DrawableCompatEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        f(context, attributeSet);
    }

    public DrawableCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        f(context, attributeSet);
    }
}
