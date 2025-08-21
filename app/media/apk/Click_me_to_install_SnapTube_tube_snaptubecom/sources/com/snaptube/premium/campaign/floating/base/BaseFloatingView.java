package com.snaptube.premium.campaign.floating.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import o.go2;
/* loaded from: classes4.dex */
public class BaseFloatingView extends FrameLayout {
    public go2 a;

    public BaseFloatingView(Context context) {
        this(context, null);
    }

    public void a(View view) {
        go2 go2Var = this.a;
        if (go2Var != null) {
            go2Var.onClick(view);
        }
    }

    public final void b() {
    }

    public void c() {
        this.a = null;
    }

    public FrameLayout.LayoutParams getParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388629;
        layoutParams.setMargins(0, layoutParams.topMargin, layoutParams.rightMargin, 56);
        return layoutParams;
    }

    public void setImage(String str) {
    }

    public void setMagnetViewListener(go2 go2Var) {
        this.a = go2Var;
    }

    public void setText(String str) {
    }

    public BaseFloatingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseFloatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }
}
