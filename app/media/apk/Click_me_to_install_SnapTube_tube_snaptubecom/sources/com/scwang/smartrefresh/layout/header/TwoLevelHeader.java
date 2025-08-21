package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import o.ff6;
import o.gf6;
import o.hf6;
import o.if6;
import o.tj7;
/* loaded from: classes3.dex */
public class TwoLevelHeader extends InternalAbstract implements ff6 {
    public int d;
    public float e;
    public float f;
    public float g;
    public float h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public gf6 n;

    /* renamed from: o  reason: collision with root package name */
    public hf6 f362o;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.TwoLevelReleased.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.TwoLevel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.TwoLevelFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TwoLevelHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract
    public boolean equals(Object obj) {
        gf6 gf6Var = this.n;
        if ((gf6Var != null && gf6Var.equals(obj)) || super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void f(hf6 hf6Var, int i, int i2) {
        gf6 gf6Var = this.n;
        if (gf6Var == null) {
            return;
        }
        if (((i2 + i) * 1.0f) / i != this.f && this.m == 0) {
            this.m = i;
            this.n = null;
            hf6Var.i().e(this.f);
            this.n = gf6Var;
        }
        if (this.f362o == null && gf6Var.getSpinnerStyle() == tj7.d && !isInEditMode()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gf6Var.getView().getLayoutParams();
            marginLayoutParams.topMargin -= i;
            gf6Var.getView().setLayoutParams(marginLayoutParams);
        }
        this.m = i;
        this.f362o = hf6Var;
        hf6Var.e(this.l);
        hf6Var.h(this, !this.j);
        gf6Var.f(hf6Var, i, i2);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.wf5
    public void g(if6 if6Var, RefreshState refreshState, RefreshState refreshState2) {
        gf6 gf6Var = this.n;
        if (gf6Var != null) {
            if (refreshState2 == RefreshState.ReleaseToRefresh && !this.k) {
                refreshState2 = RefreshState.PullDownToRefresh;
            }
            gf6Var.g(if6Var, refreshState, refreshState2);
            int i = a.a[refreshState2.ordinal()];
            if (i != 1) {
                if (i != 3) {
                    if (i == 4 && gf6Var.getView().getAlpha() == 0.0f && gf6Var.getView() != this) {
                        gf6Var.getView().setAlpha(1.0f);
                        return;
                    }
                    return;
                } else if (gf6Var.getView() != this) {
                    gf6Var.getView().animate().alpha(1.0f).setDuration(this.l / 2);
                    return;
                } else {
                    return;
                }
            }
            if (gf6Var.getView() != this) {
                gf6Var.getView().animate().alpha(0.0f).setDuration(this.l / 2);
            }
            hf6 hf6Var = this.f362o;
            if (hf6Var != null) {
                hf6Var.f(true);
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void i(boolean z, float f, int i, int i2, int i3) {
        j(i);
        gf6 gf6Var = this.n;
        hf6 hf6Var = this.f362o;
        if (gf6Var != null) {
            gf6Var.i(z, f, i, i2, i3);
        }
        if (z) {
            float f2 = this.e;
            float f3 = this.g;
            if (f2 < f3 && f >= f3 && this.i) {
                hf6Var.a(RefreshState.ReleaseToTwoLevel);
            } else if (f2 >= f3 && f < this.h) {
                hf6Var.a(RefreshState.PullDownToRefresh);
            } else if (f2 >= f3 && f < f3 && this.k) {
                hf6Var.a(RefreshState.ReleaseToRefresh);
            } else if (!this.k && hf6Var.i().getState() != RefreshState.ReleaseToTwoLevel) {
                hf6Var.a(RefreshState.PullDownToRefresh);
            }
            this.e = f;
        }
    }

    public void j(int i) {
        gf6 gf6Var = this.n;
        if (this.d != i && gf6Var != null) {
            this.d = i;
            tj7 spinnerStyle = gf6Var.getSpinnerStyle();
            if (spinnerStyle == tj7.d) {
                gf6Var.getView().setTranslationY(i);
            } else if (spinnerStyle.c) {
                View view = gf6Var.getView();
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i));
            }
        }
    }

    public TwoLevelHeader k(ff6 ff6Var) {
        return l(ff6Var, -1, -2);
    }

    public TwoLevelHeader l(ff6 ff6Var, int i, int i2) {
        if (ff6Var != null) {
            if (i == 0) {
                i = -1;
            }
            if (i2 == 0) {
                i2 = -2;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            ViewGroup.LayoutParams layoutParams2 = ff6Var.getView().getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            }
            gf6 gf6Var = this.n;
            if (gf6Var != null) {
                removeView(gf6Var.getView());
            }
            if (ff6Var.getSpinnerStyle() == tj7.f) {
                addView(ff6Var.getView(), 0, layoutParams);
            } else {
                addView(ff6Var.getView(), getChildCount(), layoutParams);
            }
            this.n = ff6Var;
            this.c = ff6Var;
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = tj7.h;
        if (this.n == null) {
            k(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = tj7.f;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ff6) {
                this.n = (ff6) childAt;
                this.c = (gf6) childAt;
                bringChildToFront(childAt);
                return;
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        gf6 gf6Var = this.n;
        if (gf6Var != null) {
            if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
                gf6Var.getView().measure(i, i2);
                super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), gf6Var.getView().getMeasuredHeight());
                return;
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    public TwoLevelHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = 0.0f;
        this.f = 2.5f;
        this.g = 1.9f;
        this.h = 1.0f;
        this.i = true;
        this.j = true;
        this.k = true;
        this.l = 1000;
        this.b = tj7.f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TwoLevelHeader);
        this.f = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlMaxRage, this.f);
        this.g = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlFloorRage, this.g);
        this.h = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlRefreshRage, this.h);
        this.f = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlMaxRate, this.f);
        this.g = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlFloorRate, this.g);
        this.h = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlRefreshRate, this.h);
        this.l = obtainStyledAttributes.getInt(R$styleable.TwoLevelHeader_srlFloorDuration, this.l);
        this.i = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnableTwoLevel, this.i);
        this.k = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnableRefresh, this.k);
        this.j = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.j);
        obtainStyledAttributes.recycle();
    }
}
