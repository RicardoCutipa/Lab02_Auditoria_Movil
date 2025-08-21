package com.snaptube.mixed_list.behavior;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.snaptube.mixed_list.R$styleable;
/* loaded from: classes3.dex */
public class LocatingBehavior extends CoordinatorLayout.c {
    public int a;
    public View b;

    public LocatingBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.LocatingBehavior, 0, 0);
        try {
            this.a = obtainStyledAttributes.getResourceId(R$styleable.LocatingBehavior_locate_anchor, -1);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int id = view2.getId();
        if (id != -1 && id == this.a) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        this.b = view2;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        int right;
        int measuredWidth;
        View view2 = this.b;
        int i2 = 0;
        if (view2 == null) {
            return false;
        }
        int top = view2.getTop() + ((this.b.getMeasuredHeight() - view.getMeasuredHeight()) / 2);
        int measuredHeight = view.getMeasuredHeight() + top;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
        }
        if (i == 1) {
            measuredWidth = this.b.getLeft() - i2;
            right = measuredWidth - view.getMeasuredWidth();
        } else {
            right = i2 + this.b.getRight();
            measuredWidth = view.getMeasuredWidth() + right;
        }
        view.layout(right, top, measuredWidth, measuredHeight);
        return true;
    }
}
