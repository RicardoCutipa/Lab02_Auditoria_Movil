package com.dayuwuxian.clean.ui.widget.loading;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.dayuwuxian.clean.R$styleable;
import com.snaptube.premium.base.ui.R$color;
import java.util.ArrayList;
import java.util.List;
import o.gp1;
import o.jk1;
import o.ye5;
/* loaded from: classes2.dex */
public class MovingDotView extends FrameLayout {
    public List a;
    public int b;
    public Drawable c;
    public int d;
    public Paint e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public ye5 f110o;
    public boolean p;
    public boolean q;

    public MovingDotView(Context context) {
        this(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MovingDotView);
        this.b = obtainStyledAttributes.getInteger(R$styleable.MovingDotView_md_dot_count, 10);
        this.c = obtainStyledAttributes.getDrawable(R$styleable.MovingDotView_md_center_dot_back);
        int i = R$styleable.MovingDotView_md_dot_color;
        Resources resources = getResources();
        int i2 = R$color.background_accent_color;
        this.d = obtainStyledAttributes.getColor(i, resources.getColor(i2));
        this.f = (int) obtainStyledAttributes.getDimension(R$styleable.MovingDotView_md_dot_max_radius, jk1.b(getContext(), 10));
        this.g = (int) obtainStyledAttributes.getDimension(R$styleable.MovingDotView_md_dot_min_radius, jk1.b(getContext(), 5));
        this.h = obtainStyledAttributes.getInteger(R$styleable.MovingDotView_md_dot_max_speed, 10);
        this.i = obtainStyledAttributes.getInteger(R$styleable.MovingDotView_md_dot_min_speed, 1);
        this.k = (int) obtainStyledAttributes.getDimension(R$styleable.MovingDotView_md_text_size, jk1.c(getContext(), 70));
        this.m = obtainStyledAttributes.getColor(R$styleable.MovingDotView_md_btn_text_color, getResources().getColor(i2));
        this.n = obtainStyledAttributes.getInteger(R$styleable.MovingDotView_md_animator_duration, 1500);
        this.l = obtainStyledAttributes.getColor(R$styleable.MovingDotView_md_text_color, -1);
        obtainStyledAttributes.recycle();
        this.a = new ArrayList();
        Paint paint = new Paint();
        this.e = paint;
        paint.setDither(true);
        this.e.setAntiAlias(true);
        this.j = 50;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.e.setStyle(Paint.Style.FILL);
        this.e.setColor(this.d);
        canvas.save();
        canvas.translate(getWidth() / 2, getHeight() / 2);
        for (int i = 0; i < this.a.size(); i++) {
            gp1 gp1Var = (gp1) this.a.get(i);
            float f = (float) (gp1Var.f() / (Math.sqrt((getWidth() * getWidth()) + (getHeight() * getHeight())) / 2.0d));
            if (f > 1.0f) {
                f = 1.0f;
            }
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.e.setAlpha(Math.min((int) ((f * 200.0f) + 55.0f), 255));
            canvas.drawCircle(gp1Var.d(), gp1Var.e(), gp1Var.c(), this.e);
            gp1Var.b();
        }
        postInvalidateDelayed(10L);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        for (int i = 0; i < this.b; i++) {
            this.a.add(new gp1());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gp1.e = size;
        gp1.f = size2;
        gp1.h = this.f;
        gp1.i = this.g;
    }

    public void setAnimatorDuration(long j) {
        this.n = j;
    }

    public void setBtnTextColor(int i) {
        this.m = i;
    }

    public void setCenterDotRes(Drawable drawable) {
        this.c = drawable;
    }

    public void setChangeListener(ye5 ye5Var) {
        this.f110o = ye5Var;
    }

    public void setDotColor(int i) {
        this.d = i;
    }

    public void setDotsCount(int i) {
        this.b = i;
    }

    public void setMaxDotRadius(int i) {
        this.f = i;
        gp1.h = i;
    }

    public void setMaxDotSpeed(int i) {
        this.h = i;
    }

    public void setMinDotRadius(int i) {
        this.g = i;
    }

    public void setMinDotSpeed(int i) {
        this.i = i;
    }

    public void setProgress(int i) {
        this.j = i;
    }

    public void setTextColor(int i) {
        this.l = i;
    }

    public void setTextSize(int i) {
        this.k = i;
    }

    public MovingDotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = false;
        this.q = false;
        setWillNotDraw(true);
        a(context, attributeSet);
    }
}
