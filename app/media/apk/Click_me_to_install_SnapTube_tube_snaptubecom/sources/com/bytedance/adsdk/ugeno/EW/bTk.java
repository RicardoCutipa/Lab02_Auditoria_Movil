package com.bytedance.adsdk.ugeno.EW;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
/* loaded from: classes.dex */
public class bTk implements oA {
    private View EW;
    private float NP;
    private float Zd;
    private float bTk;
    private float lc;
    private float oA;

    public bTk(View view) {
        this.EW = view;
    }

    public void EW(float f) {
        View view = this.EW;
        if (view == null) {
            return;
        }
        this.NP = f;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    public void NP(float f) {
        View view = this.EW;
        if (view == null) {
            return;
        }
        this.lc = f;
        view.postInvalidate();
    }

    public void Zd(float f) {
        this.oA = f;
        this.EW.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getRipple() {
        return this.lc;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getRubIn() {
        return this.bTk;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getShine() {
        return this.Zd;
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getStretch() {
        return this.oA;
    }

    public void lc(float f) {
        View view = this.EW;
        if (view == null) {
            return;
        }
        this.Zd = f;
        view.postInvalidate();
    }

    public void oA(float f) {
        this.bTk = f;
        this.EW.postInvalidate();
    }

    public float EW() {
        return this.NP;
    }

    public void EW(int i) {
        View view = this.EW;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i);
        }
    }
}
