package com.snaptube.premium.base.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.DyAppCompatTextView;
import androidx.core.content.res.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ln;
/* loaded from: classes4.dex */
public class DrawableCompatTextView extends DyAppCompatTextView {
    public Drawable a;
    public Drawable b;
    public Drawable c;
    public Drawable d;
    public Drawable e;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface DrawableDef {
    }

    public DrawableCompatTextView(Context context) {
        super(context);
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    private static Drawable d(Context context, int i) {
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

    private void f(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DrawableCompatTextView);
            this.a = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatTextView_drawableStartCompat);
            this.b = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatTextView_drawableEndCompat);
            this.c = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatTextView_drawableBottomCompat);
            this.d = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatTextView_drawableTopCompat);
            this.e = obtainStyledAttributes.getDrawable(R$styleable.DrawableCompatTextView_backgroundCompat);
            setCompoundDrawablesRelativeWithIntrinsicBounds(this.a, this.d, this.b, this.c);
            Drawable drawable = this.e;
            if (drawable != null) {
                setBackground(drawable);
            }
            obtainStyledAttributes.recycle();
        }
    }

    public Drawable getDrawableBottom() {
        return this.c;
    }

    public Drawable getDrawableEnd() {
        return this.b;
    }

    public Drawable getDrawableStart() {
        return this.a;
    }

    public Drawable getDrawableTop() {
        return this.d;
    }

    public void setDrawable(@DrawableRes int i, int i2) {
        setDrawable(i != -1 ? d(getContext(), i) : null, i2);
    }

    public void setDrawable(@Nullable Drawable drawable, int i) {
        if (i == 0) {
            this.a = drawable;
        } else if (i == 1) {
            this.b = drawable;
        } else if (i == 2) {
            this.d = drawable;
        } else if (i == 3) {
            this.c = drawable;
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(this.a, this.d, this.b, this.c);
    }

    public DrawableCompatTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        f(context, attributeSet);
    }

    public DrawableCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        f(context, attributeSet);
    }
}
