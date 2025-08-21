package com.bytedance.adsdk.ugeno.seu.oA;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.lc;
import com.bytedance.adsdk.ugeno.oIF.Zd;
import com.bytedance.adsdk.ugeno.oIF.dZO;
/* loaded from: classes.dex */
public class EW extends FrameLayout {
    private float EW;
    private float NP;
    private float Zd;
    private LinearLayout bTk;
    private lc dZO;
    private double lc;
    private LinearLayout oA;
    private Context oIF;

    public EW(Context context) {
        super(context);
        this.oIF = context;
        this.oA = new LinearLayout(context);
        this.bTk = new LinearLayout(context);
        this.oA.setOrientation(0);
        this.oA.setGravity(8388611);
        this.bTk.setOrientation(0);
        this.bTk.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.EW, (int) this.NP);
        float f = this.Zd;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public void EW(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.oA.removeAllViews();
        this.bTk.removeAllViews();
        this.EW = (int) dZO.EW(this.oIF, f);
        this.NP = (int) dZO.EW(this.oIF, f);
        this.lc = d;
        this.Zd = i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(Zd.EW(this.oIF, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.bTk.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(Zd.EW(this.oIF, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i2);
            this.oA.addView(starImageView2);
        }
        addView(this.oA);
        addView(this.bTk);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.oIF();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.dZO();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.EW(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.EW(i, i2);
        }
        super.onMeasure(i, i2);
        this.oA.measure(i, i2);
        double floor = Math.floor(this.lc);
        float f = this.Zd;
        float f2 = this.EW;
        this.bTk.measure(View.MeasureSpec.makeMeasureSpec((int) (((f + f + f2) * floor) + f + ((this.lc - floor) * f2)), 1073741824), View.MeasureSpec.makeMeasureSpec(this.oA.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        lc lcVar = this.dZO;
        if (lcVar != null) {
            lcVar.NP(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void EW(lc lcVar) {
        this.dZO = lcVar;
    }
}
