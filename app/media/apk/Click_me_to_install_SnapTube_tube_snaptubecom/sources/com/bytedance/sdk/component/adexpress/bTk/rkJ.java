package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
/* loaded from: classes.dex */
public class rkJ extends FrameLayout {
    LinearLayout EW;
    LinearLayout NP;
    private float Zd;
    private Drawable bTk;
    private float dZO;
    private float lc;
    private Drawable oA;
    private double oIF;
    private static final int seu = (com.bytedance.sdk.component.adexpress.dynamic.oA.YB.NP("", 0.0f, true)[1] / 2) + 1;
    private static final int AJB = (com.bytedance.sdk.component.adexpress.dynamic.oA.YB.NP("", 0.0f, true)[1] / 2) + 3;

    public rkJ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.EW = new LinearLayout(getContext());
        this.NP = new LinearLayout(getContext());
        this.EW.setOrientation(0);
        this.EW.setGravity(8388611);
        this.NP.setOrientation(0);
        this.NP.setGravity(8388611);
        this.oA = com.bytedance.sdk.component.utils.du.lc(context, "tt_star_thick");
        this.bTk = com.bytedance.sdk.component.utils.du.lc(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.lc, (int) this.Zd));
        imageView.setPadding(1, seu, 1, AJB);
        return imageView;
    }

    public void EW(double d, int i, int i2, int i3) {
        float f = i2;
        this.lc = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.lc(getContext(), f);
        this.Zd = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.lc(getContext(), f);
        this.oIF = d;
        this.dZO = i3;
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.NP.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.EW.addView(starImageView2);
        }
        addView(this.EW);
        addView(this.NP);
        requestLayout();
    }

    public Drawable getStarEmptyDrawable() {
        return this.oA;
    }

    public Drawable getStarFillDrawable() {
        return this.bTk;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.EW.measure(i, i2);
        double d = this.oIF;
        float f = this.lc;
        this.NP.measure(View.MeasureSpec.makeMeasureSpec((int) ((((int) d) * f) + 1.0f + ((f - 2.0f) * (d - ((int) d)))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.EW.getMeasuredHeight(), 1073741824));
        if (this.dZO > 0.0f) {
            LinearLayout linearLayout = this.EW;
            linearLayout.setPadding(0, ((int) (linearLayout.getMeasuredHeight() - this.dZO)) / 2, 0, 0);
            this.NP.setPadding(0, ((int) (this.EW.getMeasuredHeight() - this.dZO)) / 2, 0, 0);
        }
    }
}
