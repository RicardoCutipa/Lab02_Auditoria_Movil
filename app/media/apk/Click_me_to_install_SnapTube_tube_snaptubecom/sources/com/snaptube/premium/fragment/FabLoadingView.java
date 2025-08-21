package com.snaptube.premium.fragment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public class FabLoadingView extends RelativeLayout {
    public Animation a;
    public ImageView b;

    public FabLoadingView(Context context) {
        super(context);
    }

    public boolean a() {
        return isShown();
    }

    public final void b() {
        if (a()) {
            this.b.startAnimation(this.a);
        } else {
            this.b.clearAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.cycle_rotate);
        this.a = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        this.b = (ImageView) findViewById(R.id.progress_bar);
        setClickable(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        b();
    }

    public FabLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FabLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
