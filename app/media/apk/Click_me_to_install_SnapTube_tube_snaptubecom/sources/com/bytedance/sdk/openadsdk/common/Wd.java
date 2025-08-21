package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class Wd extends View {
    private final EW EW;
    private View NP;

    /* loaded from: classes.dex */
    public interface EW {
        View EW(Context context);
    }

    public Wd(Context context, EW ew) {
        super(context);
        this.EW = ew;
        EW();
    }

    private void EW() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    private View NP() {
        EW ew;
        if (this.NP == null && (ew = this.EW) != null) {
            this.NP = ew.EW(getContext());
            EW(this.NP, (ViewGroup) getParent());
        }
        return this.NP;
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        View view = this.NP;
        if (view != null) {
            view.setVisibility(i);
            return;
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            NP();
        }
    }

    private void EW(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }
}
