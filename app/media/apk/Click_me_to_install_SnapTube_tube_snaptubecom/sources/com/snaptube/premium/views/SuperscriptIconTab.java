package com.snaptube.premium.views;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.views.SuperscriptIconTab;
import o.ev8;
import o.jk1;
import o.lc5;
import o.v45;
/* loaded from: classes4.dex */
public class SuperscriptIconTab extends FrameLayout {

    /* renamed from: o  reason: collision with root package name */
    public static final int f481o = jk1.b(PhoenixApplication.y(), 3);
    public static final int p = jk1.b(PhoenixApplication.y(), 8);
    public String a;
    public Paint b;
    public Paint c;
    public int d;
    public final int e;
    public final int f;
    public boolean g;
    public ImageView h;
    public ImageView i;
    public ObjectAnimator j;
    public final Rect k;
    public float l;
    public float m;
    public ValueAnimator n;

    public SuperscriptIconTab(Context context) {
        this(context, null);
    }

    public final void b(String str) {
        this.c.getTextBounds(str, 0, str.length(), this.k);
        this.m = this.k.height();
        this.l = this.c.measureText(str);
    }

    public FrameLayout.LayoutParams c() {
        int b = jk1.b(getContext(), 24);
        FrameLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = b;
        generateDefaultLayoutParams.height = b;
        generateDefaultLayoutParams.gravity = 81;
        generateDefaultLayoutParams.bottomMargin = jk1.b(getContext(), 4);
        return generateDefaultLayoutParams;
    }

    public void d() {
        this.a = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int right;
        super.draw(canvas);
        if (!f() && !g()) {
            return;
        }
        if (this.g) {
            right = this.h.getLeft();
        } else {
            right = this.h.getRight() - this.h.getPaddingRight();
        }
        float f = right;
        int i = this.d;
        float top = this.h.getTop() + (i / 2.0f);
        canvas.drawCircle(f, top, i, this.b);
        if (!TextUtils.isEmpty(this.a)) {
            canvas.drawText(this.a, f - (this.l / 2.0f), top + (this.m / 2.0f), this.c);
        }
    }

    public final void e() {
        setWillNotDraw(false);
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        this.h = appCompatImageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        appCompatImageView.setScaleType(scaleType);
        addView(this.h, c());
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(getContext());
        this.i = appCompatImageView2;
        appCompatImageView2.setScaleType(scaleType);
        addView(this.i, c());
        Paint paint = new Paint();
        this.b = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.b.setColor(getResources().getColor(R.color.text_accent_red_color));
        this.b.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.c = paint2;
        paint2.setTextSize(this.e);
        this.c.setStyle(style);
        this.c.setColor(getResources().getColor(17170443));
        this.c.setAntiAlias(true);
        this.g = getContext().getResources().getBoolean(R.bool.is_right_to_left);
    }

    public boolean f() {
        String str = this.a;
        if (str != null && !str.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
            return true;
        }
        return false;
    }

    public boolean g() {
        String str = this.a;
        if (str != null && str.equals("")) {
            return true;
        }
        return false;
    }

    public ImageView getIvIcon() {
        return this.h;
    }

    public int getShowingNumber() {
        if (!TextUtils.isEmpty(this.a) && TextUtils.isDigitsOnly(this.a)) {
            return lc5.c(this.a);
        }
        return 0;
    }

    public final /* synthetic */ void h(ValueAnimator valueAnimator) {
        this.d = (int) (p * valueAnimator.getAnimatedFraction());
        invalidate();
    }

    public final void i() {
        if (this.n == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.vs7
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SuperscriptIconTab.this.h(valueAnimator);
                }
            });
            this.n.setDuration(250L);
        }
        this.n.start();
    }

    public void j(int i) {
        String valueOf;
        if (i < 0) {
            i = 0;
        }
        if (i > 99) {
            valueOf = "99+";
        } else {
            valueOf = String.valueOf(i);
        }
        if (TextUtils.equals(this.a, valueOf)) {
            return;
        }
        this.a = valueOf;
        this.d = p;
        b(valueOf);
        i();
    }

    public void k() {
        this.i.setVisibility(0);
        n();
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        if (this.j == null) {
            ImageView imageView = this.i;
            Property property = View.TRANSLATION_Y;
            int i = this.f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, property, -i, i);
            this.j = ofFloat;
            ofFloat.setDuration(600L);
            this.j.setInterpolator(new LinearInterpolator());
            this.j.setRepeatCount(-1);
            this.j.setRepeatMode(2);
        }
        this.j.start();
    }

    public void l() {
        this.i.setVisibility(8);
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null) {
            if (objectAnimator.isRunning()) {
                this.j.cancel();
            }
            this.j = null;
        }
    }

    public void m() {
        if (isSelected()) {
            this.i.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_myfile_arrow_dark));
            if (v45.b(getContext())) {
                this.h.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_myfile_tab_dark));
                return;
            } else {
                this.h.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_myfile_tab_press));
                return;
            }
        }
        this.h.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_myfile_tab_circle));
        this.i.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_myfile_arrow_light));
    }

    public void n() {
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ev8.e(this, false);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.b.setColor(i);
    }

    public void setNumberCircleBgColor(int i) {
        this.b.setColor(getResources().getColor(i));
    }

    public void setTextColor(int i) {
        this.c.setColor(i);
    }

    public SuperscriptIconTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = p;
        this.e = jk1.b(getContext(), 10);
        this.f = f481o;
        this.g = false;
        this.k = new Rect();
        this.n = null;
        e();
    }
}
