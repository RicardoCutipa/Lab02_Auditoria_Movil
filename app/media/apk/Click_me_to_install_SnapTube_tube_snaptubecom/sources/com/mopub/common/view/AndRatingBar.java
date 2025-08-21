package com.mopub.common.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.snaptube.ads.R$drawable;
import com.snaptube.ads.R$styleable;
import o.s30;
import o.um7;
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes3.dex */
public class AndRatingBar extends RatingBar {
    public ColorStateList a;
    public ColorStateList b;
    public ColorStateList c;
    public int d;
    public int e;
    public boolean f;
    public float g;
    public float h;
    public boolean i;
    public um7 j;
    public float k;

    /* loaded from: classes3.dex */
    public interface a {
    }

    public AndRatingBar(Context context) {
        this(context, null);
    }

    public final void a() {
        Drawable f;
        if (this.a != null && (f = f(16908301, true)) != null) {
            e(f, this.a);
        }
    }

    public final void b() {
        Drawable f;
        if (this.c != null && (f = f(16908288, false)) != null) {
            e(f, this.c);
        }
    }

    public final void c() {
        if (getProgressDrawable() == null) {
            return;
        }
        a();
        b();
        d();
    }

    public final void d() {
        Drawable f;
        if (this.b != null && (f = f(16908303, false)) != null) {
            e(f, this.b);
        }
    }

    public final void e(Drawable drawable, ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (drawable instanceof s30) {
                drawable.setTintList(colorStateList);
            } else {
                drawable.setTintList(colorStateList);
            }
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
    }

    public final Drawable f(int i, boolean z) {
        Drawable progressDrawable = getProgressDrawable();
        Drawable drawable = null;
        if (progressDrawable == null) {
            return null;
        }
        progressDrawable.mutate();
        if (progressDrawable instanceof LayerDrawable) {
            drawable = ((LayerDrawable) progressDrawable).findDrawableByLayerId(i);
        }
        if (drawable != null || !z) {
            return drawable;
        }
        return progressDrawable;
    }

    public final void g(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AndRatingBar, i, 0);
        this.i = obtainStyledAttributes.getBoolean(R$styleable.AndRatingBar_right2Left, false);
        int i2 = R$styleable.AndRatingBar_starColor;
        if (obtainStyledAttributes.hasValue(i2)) {
            if (this.i) {
                this.c = obtainStyledAttributes.getColorStateList(i2);
            } else {
                this.a = obtainStyledAttributes.getColorStateList(i2);
            }
        }
        int i3 = R$styleable.AndRatingBar_subStarColor;
        if (obtainStyledAttributes.hasValue(i3) && !this.i) {
            this.b = obtainStyledAttributes.getColorStateList(i3);
        }
        int i4 = R$styleable.AndRatingBar_bgColor;
        if (obtainStyledAttributes.hasValue(i4)) {
            if (this.i) {
                this.a = obtainStyledAttributes.getColorStateList(i4);
            } else {
                this.c = obtainStyledAttributes.getColorStateList(i4);
            }
        }
        this.f = obtainStyledAttributes.getBoolean(R$styleable.AndRatingBar_keepOriginColor, false);
        this.g = obtainStyledAttributes.getFloat(R$styleable.AndRatingBar_scaleFactor, 1.0f);
        this.h = obtainStyledAttributes.getDimension(R$styleable.AndRatingBar_starSpacing, 0.0f);
        int i5 = R$styleable.AndRatingBar_starDrawable;
        int i6 = R$drawable.ic_rating_star_solid;
        this.d = obtainStyledAttributes.getResourceId(i5, i6);
        int i7 = R$styleable.AndRatingBar_bgDrawable;
        if (obtainStyledAttributes.hasValue(i7)) {
            this.e = obtainStyledAttributes.getResourceId(i7, i6);
        } else {
            this.e = this.d;
        }
        obtainStyledAttributes.recycle();
        um7 um7Var = new um7(context, this.d, this.e, this.f);
        this.j = um7Var;
        um7Var.h(getNumStars());
        setProgressDrawable(this.j);
        if (this.i) {
            setRating(getNumStars() - getRating());
        }
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        setMeasuredDimension(View.resolveSizeAndState(Math.round(measuredHeight * this.j.g() * getNumStars() * this.g) + ((int) ((getNumStars() - 1) * this.h)), i, 0), measuredHeight);
    }

    @Override // android.widget.RatingBar
    public void setNumStars(int i) {
        super.setNumStars(i);
        um7 um7Var = this.j;
        if (um7Var != null) {
            um7Var.h(i);
        }
    }

    public void setOnRatingChangeListener(a aVar) {
        if (this.i) {
            getNumStars();
            getRating();
            throw null;
        }
        getRating();
        throw null;
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        super.setProgressDrawable(drawable);
        c();
    }

    public void setScaleFactor(float f) {
        this.g = f;
        requestLayout();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setSecondaryProgress(int i) {
        super.setSecondaryProgress(i);
        this.k = getRating();
    }

    public void setStarSpacing(float f) {
        this.h = f;
        requestLayout();
    }

    public AndRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g(context, attributeSet, 0);
    }

    public AndRatingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        g(context, attributeSet, i);
    }
}
