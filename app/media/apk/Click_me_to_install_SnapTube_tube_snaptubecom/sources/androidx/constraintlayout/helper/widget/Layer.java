package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    public boolean A;
    public float j;
    public float k;
    public float l;
    public ConstraintLayout m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public float f24o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public View[] w;
    public float x;
    public float y;
    public boolean z;

    public Layer(Context context) {
        super(context);
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.n = 1.0f;
        this.f24o = 1.0f;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = true;
        this.w = null;
        this.x = 0.0f;
        this.y = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void f(ConstraintLayout constraintLayout) {
        e(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.e = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintLayout_Layout_android_visibility) {
                    this.z = true;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_elevation) {
                    this.A = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void n(ConstraintLayout constraintLayout) {
        u();
        this.p = Float.NaN;
        this.q = Float.NaN;
        ConstraintWidget b = ((ConstraintLayout.b) getLayoutParams()).b();
        b.h1(0);
        b.I0(0);
        t();
        layout(((int) this.t) - getPaddingLeft(), ((int) this.u) - getPaddingTop(), ((int) this.r) + getPaddingRight(), ((int) this.s) + getPaddingBottom());
        v();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m = (ConstraintLayout) getParent();
        if (this.z || this.A) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.b; i++) {
                View X = this.m.X(this.a[i]);
                if (X != null) {
                    if (this.z) {
                        X.setVisibility(visibility);
                    }
                    if (this.A && elevation > 0.0f) {
                        X.setTranslationZ(X.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void p(ConstraintLayout constraintLayout) {
        this.m = constraintLayout;
        float rotation = getRotation();
        if (rotation == 0.0f) {
            if (!Float.isNaN(this.l)) {
                this.l = rotation;
                return;
            }
            return;
        }
        this.l = rotation;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        d();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        this.j = f;
        v();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        this.k = f;
        v();
    }

    @Override // android.view.View
    public void setRotation(float f) {
        this.l = f;
        v();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.n = f;
        v();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.f24o = f;
        v();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        this.x = f;
        v();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.y = f;
        v();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }

    public void t() {
        if (this.m == null) {
            return;
        }
        if (!this.v && !Float.isNaN(this.p) && !Float.isNaN(this.q)) {
            return;
        }
        if (!Float.isNaN(this.j) && !Float.isNaN(this.k)) {
            this.q = this.k;
            this.p = this.j;
            return;
        }
        View[] j = j(this.m);
        int left = j[0].getLeft();
        int top = j[0].getTop();
        int right = j[0].getRight();
        int bottom = j[0].getBottom();
        for (int i = 0; i < this.b; i++) {
            View view = j[i];
            left = Math.min(left, view.getLeft());
            top = Math.min(top, view.getTop());
            right = Math.max(right, view.getRight());
            bottom = Math.max(bottom, view.getBottom());
        }
        this.r = right;
        this.s = bottom;
        this.t = left;
        this.u = top;
        if (Float.isNaN(this.j)) {
            this.p = (left + right) / 2;
        } else {
            this.p = this.j;
        }
        if (Float.isNaN(this.k)) {
            this.q = (top + bottom) / 2;
        } else {
            this.q = this.k;
        }
    }

    public final void u() {
        int i;
        if (this.m == null || (i = this.b) == 0) {
            return;
        }
        View[] viewArr = this.w;
        if (viewArr == null || viewArr.length != i) {
            this.w = new View[i];
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            this.w[i2] = this.m.X(this.a[i2]);
        }
    }

    public final void v() {
        double radians;
        if (this.m == null) {
            return;
        }
        if (this.w == null) {
            u();
        }
        t();
        if (Float.isNaN(this.l)) {
            radians = 0.0d;
        } else {
            radians = Math.toRadians(this.l);
        }
        float sin = (float) Math.sin(radians);
        float cos = (float) Math.cos(radians);
        float f = this.n;
        float f2 = f * cos;
        float f3 = this.f24o;
        float f4 = (-f3) * sin;
        float f5 = f * sin;
        float f6 = f3 * cos;
        for (int i = 0; i < this.b; i++) {
            View view = this.w[i];
            float left = ((view.getLeft() + view.getRight()) / 2) - this.p;
            float top = ((view.getTop() + view.getBottom()) / 2) - this.q;
            view.setTranslationX((((f2 * left) + (f4 * top)) - left) + this.x);
            view.setTranslationY((((left * f5) + (f6 * top)) - top) + this.y);
            view.setScaleY(this.f24o);
            view.setScaleX(this.n);
            if (!Float.isNaN(this.l)) {
                view.setRotation(this.l);
            }
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.n = 1.0f;
        this.f24o = 1.0f;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = true;
        this.w = null;
        this.x = 0.0f;
        this.y = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.n = 1.0f;
        this.f24o = 1.0f;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = true;
        this.w = null;
        this.x = 0.0f;
        this.y = 0.0f;
    }
}
