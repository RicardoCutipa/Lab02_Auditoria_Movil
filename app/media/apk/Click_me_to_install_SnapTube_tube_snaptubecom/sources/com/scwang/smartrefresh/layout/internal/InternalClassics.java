package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.scwang.smartrefresh.layout.R$id;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import o.gf6;
import o.hf6;
import o.if6;
import o.me7;
import o.ol5;
import o.tj7;
/* loaded from: classes3.dex */
public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements gf6 {
    public static final int q = R$id.srl_classics_title;
    public static final int r = R$id.srl_classics_arrow;
    public static final int s = R$id.srl_classics_progress;
    public TextView d;
    public ImageView e;
    public ImageView f;
    public hf6 g;
    public ol5 h;
    public ol5 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f363o;
    public int p;

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = 500;
        this.n = 20;
        this.f363o = 20;
        this.p = 0;
        this.b = tj7.d;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public int b(if6 if6Var, boolean z) {
        ImageView imageView = this.f;
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.m;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void c(if6 if6Var, int i, int i2) {
        h(if6Var, i, i2);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void f(hf6 hf6Var, int i, int i2) {
        this.g = hf6Var;
        hf6Var.d(this, this.l);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void h(if6 if6Var, int i, int i2) {
        ImageView imageView = this.f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    public InternalClassics j() {
        return this;
    }

    public InternalClassics k(int i) {
        this.j = true;
        this.d.setTextColor(i);
        ol5 ol5Var = this.h;
        if (ol5Var != null) {
            ol5Var.a(i);
            this.e.invalidateDrawable(this.h);
        }
        ol5 ol5Var2 = this.i;
        if (ol5Var2 != null) {
            ol5Var2.a(i);
            this.f.invalidateDrawable(this.i);
        }
        return j();
    }

    public InternalClassics l(int i) {
        this.k = true;
        this.l = i;
        hf6 hf6Var = this.g;
        if (hf6Var != null) {
            hf6Var.d(this, i);
        }
        return j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.e;
        ImageView imageView2 = this.f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.p == 0) {
            this.n = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f363o = paddingBottom;
            if (this.n == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.n;
                if (i3 == 0) {
                    i3 = me7.d(20.0f);
                }
                this.n = i3;
                int i4 = this.f363o;
                if (i4 == 0) {
                    i4 = me7.d(20.0f);
                }
                this.f363o = i4;
                setPadding(paddingLeft, this.n, paddingRight, i4);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.p;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.n, getPaddingRight(), this.f363o);
        }
        super.onMeasure(i, i2);
        if (this.p == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.p < measuredHeight) {
                    this.p = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.k) {
                l(iArr[0]);
                this.k = false;
            }
            if (!this.j) {
                if (iArr.length > 1) {
                    k(iArr[1]);
                } else {
                    int i = -1;
                    if (iArr[0] == -1) {
                        i = -10066330;
                    }
                    k(i);
                }
                this.j = false;
            }
        }
    }
}
