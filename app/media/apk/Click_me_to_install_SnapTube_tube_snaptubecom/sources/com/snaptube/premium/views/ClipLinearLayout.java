package com.snaptube.premium.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public class ClipLinearLayout extends LinearLayout {
    public Path a;
    public int b;
    public float c;

    public ClipLinearLayout(Context context) {
        super(context);
    }

    public final void a() {
        this.a.reset();
        this.a.addRect(new RectF(0.0f, this.b * this.c, getWidth(), getHeight() - (this.b * this.c)), Path.Direction.CW);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int save = canvas.save();
        a();
        try {
            canvas.clipPath(this.a);
        } catch (UnsupportedOperationException e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.a = new Path();
    }

    public ClipLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClipLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
