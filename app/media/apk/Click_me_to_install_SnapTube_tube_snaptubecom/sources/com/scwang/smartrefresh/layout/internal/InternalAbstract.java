package com.scwang.smartrefresh.layout.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper;
import com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper;
import o.ef6;
import o.ff6;
import o.gf6;
import o.hf6;
import o.if6;
import o.tj7;
/* loaded from: classes3.dex */
public abstract class InternalAbstract extends RelativeLayout implements gf6 {
    public View a;
    public tj7 b;
    public gf6 c;

    public InternalAbstract(View view) {
        this(view, view instanceof gf6 ? (gf6) view : null);
    }

    public boolean a(boolean z) {
        gf6 gf6Var = this.c;
        if ((gf6Var instanceof ef6) && ((ef6) gf6Var).a(z)) {
            return true;
        }
        return false;
    }

    public int b(if6 if6Var, boolean z) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            return gf6Var.b(if6Var, z);
        }
        return 0;
    }

    public void c(if6 if6Var, int i, int i2) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            gf6Var.c(if6Var, i, i2);
        }
    }

    public void d(float f, int i, int i2) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            gf6Var.d(f, i, i2);
        }
    }

    public boolean e() {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this && gf6Var.e()) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if ((obj instanceof gf6) && getView() == ((gf6) obj).getView()) {
            return true;
        }
        return false;
    }

    public void f(hf6 hf6Var, int i, int i2) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            gf6Var.f(hf6Var, i, i2);
            return;
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.k) {
                hf6Var.d(this, ((SmartRefreshLayout.k) layoutParams).a);
            }
        }
    }

    public void g(if6 if6Var, RefreshState refreshState, RefreshState refreshState2) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            if ((this instanceof RefreshFooterWrapper) && (gf6Var instanceof ff6)) {
                if (refreshState.isFooter) {
                    refreshState = refreshState.toHeader();
                }
                if (refreshState2.isFooter) {
                    refreshState2 = refreshState2.toHeader();
                }
            } else if ((this instanceof RefreshHeaderWrapper) && (gf6Var instanceof ef6)) {
                if (refreshState.isHeader) {
                    refreshState = refreshState.toFooter();
                }
                if (refreshState2.isHeader) {
                    refreshState2 = refreshState2.toFooter();
                }
            }
            gf6 gf6Var2 = this.c;
            if (gf6Var2 != null) {
                gf6Var2.g(if6Var, refreshState, refreshState2);
            }
        }
    }

    @Override // o.gf6
    @NonNull
    public tj7 getSpinnerStyle() {
        int i;
        tj7[] tj7VarArr;
        tj7 tj7Var = this.b;
        if (tj7Var != null) {
            return tj7Var;
        }
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            return gf6Var.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.k) {
                tj7 tj7Var2 = ((SmartRefreshLayout.k) layoutParams).b;
                this.b = tj7Var2;
                if (tj7Var2 != null) {
                    return tj7Var2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (tj7 tj7Var3 : tj7.i) {
                    if (tj7Var3.c) {
                        this.b = tj7Var3;
                        return tj7Var3;
                    }
                }
            }
        }
        tj7 tj7Var4 = tj7.d;
        this.b = tj7Var4;
        return tj7Var4;
    }

    @Override // o.gf6
    @NonNull
    public View getView() {
        View view = this.a;
        if (view == null) {
            return this;
        }
        return view;
    }

    public void h(if6 if6Var, int i, int i2) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            gf6Var.h(if6Var, i, i2);
        }
    }

    public void i(boolean z, float f, int i, int i2, int i3) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            gf6Var.i(z, f, i, i2, i3);
        }
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        gf6 gf6Var = this.c;
        if (gf6Var != null && gf6Var != this) {
            gf6Var.setPrimaryColors(iArr);
        }
    }

    public InternalAbstract(View view, gf6 gf6Var) {
        super(view.getContext(), null, 0);
        this.a = view;
        this.c = gf6Var;
        if ((this instanceof RefreshFooterWrapper) && (gf6Var instanceof ff6) && gf6Var.getSpinnerStyle() == tj7.h) {
            gf6Var.getView().setScaleY(-1.0f);
        } else if (this instanceof RefreshHeaderWrapper) {
            gf6 gf6Var2 = this.c;
            if ((gf6Var2 instanceof ef6) && gf6Var2.getSpinnerStyle() == tj7.h) {
                gf6Var.getView().setScaleY(-1.0f);
            }
        }
    }

    public InternalAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
