package com.snaptube.mixed_list.behavior;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.mixed_list.R$styleable;
/* loaded from: classes3.dex */
public class ToolbarTitleBehavior extends CoordinatorLayout.c implements AppBarLayout.d {
    public View a;
    public Toolbar b;
    public AppBarLayout c;
    public View d;
    public int e;
    public float f;
    public float g;
    public int h;
    public int i;
    public String j;
    public float k;
    public boolean l;
    public a m;

    /* loaded from: classes3.dex */
    public static class a {
        public TextView a;
        public PointF b = new PointF();
        public PointF c = new PointF();
        public Interpolator d = new DecelerateInterpolator();
        public Interpolator e = new AccelerateInterpolator();
        public float f;
        public float g;
        public int h;
        public int i;
        public boolean j;

        public a(TextView textView) {
            this.a = textView;
            this.j = ViewCompat.getLayoutDirection(textView) == 1;
        }

        public final int a(int i, int i2, float f) {
            float f2 = 1.0f - f;
            return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
        }

        public final void b(View view) {
            int[] iArr;
            float f;
            int[] iArr2 = {0, 0};
            this.a.getLocationInWindow(new int[]{0, 0});
            view.getLocationInWindow(iArr2);
            TextPaint paint = this.a.getPaint();
            float measuredHeight = this.a.getMeasuredHeight() - (paint.descent() - paint.ascent());
            TextPaint textPaint = new TextPaint(paint);
            textPaint.setTextSize(this.f);
            float descent = (textPaint.descent() - textPaint.ascent()) + measuredHeight;
            float measureText = textPaint.measureText(this.a.getText(), 0, this.a.getText().length()) + this.a.getPaddingLeft() + this.a.getPaddingRight();
            float measuredHeight2 = iArr2[1] + ((view.getMeasuredHeight() - descent) / 2.0f);
            if (this.j) {
                f = (iArr2[0] + view.getMeasuredWidth()) - measureText;
            } else {
                f = iArr2[0];
            }
            j(f, measuredHeight2);
            m(iArr[0], iArr[1]);
        }

        public TextView c() {
            return this.a;
        }

        public void d() {
            float f = this.g;
            if (f == 0.0f) {
                this.g = this.a.getTextSize();
            } else {
                this.a.setTextSize(0, f);
            }
            if (this.f == 0.0f) {
                this.f = this.g;
            }
            int i = this.i;
            if (i == 0) {
                this.i = this.a.getCurrentTextColor();
            } else {
                this.a.setTextColor(i);
            }
            if (this.h == 0) {
                this.h = this.i;
            }
        }

        public final boolean e(float f, float f2) {
            if (Math.abs(f - f2) < 0.001f) {
                return true;
            }
            return false;
        }

        public final void f(int i, int i2, int i3, int i4) {
            this.a.layout(i, i2, i3, i4);
        }

        public void g(View view) {
            int i;
            int i2;
            int top;
            int measuredWidth;
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i = marginLayoutParams.topMargin;
                i2 = marginLayoutParams.getMarginStart();
            } else {
                i = 0;
                i2 = 0;
            }
            if (view != null && this.c.equals(0.0f, 0.0f)) {
                top = view.getBottom() + i;
            } else {
                top = this.a.getTop();
            }
            int measuredHeight = this.a.getMeasuredHeight() + top;
            if (this.j) {
                measuredWidth = ((ViewGroup) this.a.getParent()).getMeasuredWidth() - i2;
                i2 = measuredWidth - this.a.getMeasuredWidth();
            } else {
                measuredWidth = this.a.getMeasuredWidth() + i2;
            }
            f(i2, top, measuredWidth, measuredHeight);
        }

        public final float h(float f, float f2, float f3) {
            return f + ((f2 - f) * f3);
        }

        public void i(View view) {
            if (this.b.equals(0.0f, 0.0f) && this.c.equals(0.0f, 0.0f)) {
                b(view);
            }
        }

        public final void j(float f, float f2) {
            this.b.set(f, f2);
        }

        public void k(int i) {
            this.h = i;
        }

        public void l(float f) {
            this.f = f;
        }

        public final void m(float f, float f2) {
            this.c.set(f, f2);
        }

        public void n(int i) {
            this.i = i;
        }

        public void o(float f) {
            this.g = f;
        }

        public void p(float f) {
            float f2;
            this.a.setTextColor(a(this.i, this.h, this.e.getInterpolation(f)));
            float h = h(this.g, this.f, f);
            float f3 = 1.0f;
            if (e(h, this.f)) {
                f2 = this.f;
            } else if (e(h, this.g)) {
                f2 = this.g;
            } else {
                float f4 = this.g;
                f3 = h / f4;
                f2 = f4;
            }
            this.a.setTextSize(0, f2);
            this.a.setScaleX(f3);
            this.a.setScaleY(f3);
            if (this.j) {
                TextView textView = this.a;
                textView.setPivotX(textView.getMeasuredWidth());
            } else {
                this.a.setPivotX(0.0f);
            }
            this.a.setPivotY(0.0f);
            float interpolation = this.d.getInterpolation(f);
            PointF pointF = this.b;
            float f5 = pointF.y;
            PointF pointF2 = this.c;
            float f6 = (f5 - pointF2.y) * interpolation;
            float f7 = (pointF.x - pointF2.x) * interpolation;
            this.a.setTranslationY(f6);
            this.a.setTranslationX(f7);
        }
    }

    public ToolbarTitleBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ToolbarTitleBehavior, 0, 0);
        try {
            this.f = obtainStyledAttributes.getDimension(R$styleable.ToolbarTitleBehavior_collapsedTextSize, 0.0f);
            this.g = obtainStyledAttributes.getDimension(R$styleable.ToolbarTitleBehavior_expandedTextSize, 0.0f);
            this.h = obtainStyledAttributes.getColor(R$styleable.ToolbarTitleBehavior_collapsedTextColor, 0);
            this.i = obtainStyledAttributes.getColor(R$styleable.ToolbarTitleBehavior_expandedTextColor, 0);
            this.e = obtainStyledAttributes.getResourceId(R$styleable.ToolbarTitleBehavior_anchor, -1);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public final Toolbar E(ViewGroup viewGroup) {
        Toolbar E;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof Toolbar) {
                return (Toolbar) childAt;
            }
            if ((childAt instanceof ViewGroup) && (E = E((ViewGroup) childAt)) != null) {
                return E;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: F */
    public boolean e(CoordinatorLayout coordinatorLayout, TextView textView, View view) {
        a aVar = this.m;
        if (aVar == null || aVar.c() != textView) {
            a aVar2 = new a(textView);
            this.m = aVar2;
            aVar2.l(this.f);
            this.m.k(this.h);
            this.m.o(this.g);
            this.m.n(this.i);
            this.m.d();
        }
        if (view instanceof AppBarLayout) {
            return true;
        }
        int id = view.getId();
        if (id != -1 && id == this.e) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: G */
    public boolean h(CoordinatorLayout coordinatorLayout, TextView textView, View view) {
        if ((view instanceof AppBarLayout) && view != this.c) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            this.c = appBarLayout;
            appBarLayout.b(this);
            Toolbar E = E(appBarLayout);
            this.b = E;
            if (E != null) {
                View view2 = this.d;
                if (view2 == null) {
                    this.d = new View(coordinatorLayout.getContext());
                } else if (view2.getParent() != null) {
                    ((ViewGroup) this.d.getParent()).removeView(this.d);
                }
                this.b.addView(this.d, -1, -1);
            }
            return false;
        }
        int id = view.getId();
        if (id != -1 && id == this.e) {
            this.a = view;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: H */
    public void i(CoordinatorLayout coordinatorLayout, TextView textView, View view) {
        if (view instanceof AppBarLayout) {
            this.c = null;
            this.b = null;
            return;
        }
        int id = view.getId();
        if (id != -1 && id == this.e) {
            this.a = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: I */
    public boolean l(CoordinatorLayout coordinatorLayout, TextView textView, int i) {
        super.l(coordinatorLayout, textView, i);
        View view = this.a;
        if (view == null || this.d == null || this.m == null) {
            return false;
        }
        if (this.l) {
            return true;
        }
        if (view.getTop() != this.a.getBottom() && this.a.getLeft() != this.a.getRight()) {
            this.m.g(this.a);
            this.m.i(this.d);
            this.l = true;
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: J */
    public boolean m(CoordinatorLayout coordinatorLayout, TextView textView, int i, int i2, int i3, int i4) {
        int i5;
        String charSequence = textView.getText().toString();
        float textSize = textView.getTextSize();
        String str = this.j;
        if (str != null && charSequence.equals(str) && textSize == this.k) {
            return false;
        }
        this.j = charSequence;
        this.k = textSize;
        View view = this.d;
        if (view != null && view.getMeasuredWidth() != 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(this.d.getMeasuredWidth(), Integer.MIN_VALUE);
        } else {
            i5 = i;
        }
        coordinatorLayout.N(textView, i5, i2, i3, i4);
        this.l = false;
        return true;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        this.m.p(Math.abs(i) / appBarLayout.getTotalScrollRange());
    }
}
