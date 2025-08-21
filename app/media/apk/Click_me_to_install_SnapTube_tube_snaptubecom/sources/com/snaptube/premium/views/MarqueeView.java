package com.snaptube.premium.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.snaptube.premium.R$styleable;
/* loaded from: classes4.dex */
public class MarqueeView extends HorizontalScrollView {
    public TextView a;
    public TextView b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public ValueAnimator i;
    public int j;
    public int k;
    public FrameLayout l;
    public ValueAnimator.AnimatorUpdateListener m;

    /* loaded from: classes4.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MarqueeView.this.e -= MarqueeView.this.h;
            MarqueeView.this.f -= MarqueeView.this.h;
            if (MarqueeView.this.e + MarqueeView.this.c < 0) {
                MarqueeView marqueeView = MarqueeView.this;
                marqueeView.e = marqueeView.f + MarqueeView.this.c + MarqueeView.this.g;
            }
            if (MarqueeView.this.f + MarqueeView.this.c < 0) {
                MarqueeView marqueeView2 = MarqueeView.this;
                marqueeView2.f = marqueeView2.e + MarqueeView.this.c + MarqueeView.this.g;
            }
            MarqueeView.this.t();
        }
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public final boolean i() {
        if (this.c > getMeasuredWidth()) {
            return true;
        }
        return false;
    }

    public final TextView j() {
        TextView textView = new TextView(getContext());
        textView.setPadding(0, 0, 0, 0);
        textView.setSingleLine();
        textView.setTextColor(this.d);
        textView.setTextSize(0, this.j);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        textView.setGravity(16);
        return textView;
    }

    public final void k() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.c);
        this.i = ofFloat;
        ofFloat.addUpdateListener(this.m);
        this.i.setRepeatCount(-1);
        this.i.setRepeatMode(1);
    }

    public final void l(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MarqueeView);
        this.d = obtainStyledAttributes.getColor(3, this.d);
        if (obtainStyledAttributes.hasValue(4)) {
            this.j = obtainStyledAttributes.getDimensionPixelSize(4, this.j);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.g = obtainStyledAttributes.getDimensionPixelSize(1, this.g);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            this.h = obtainStyledAttributes.getInteger(2, 2);
        }
        this.k = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        obtainStyledAttributes.recycle();
    }

    public final void m() {
        this.l = new FrameLayout(getContext());
        addView(this.l, new FrameLayout.LayoutParams(-1, -1));
        this.a = j();
        this.b = j();
        this.l.addView(this.a);
        this.l.addView(this.b);
    }

    public void n() {
        if (i() && this.i.isRunning()) {
            this.i.pause();
        }
    }

    public final void o(boolean z) {
        if (z) {
            this.a.setPaddingRelative(0, 0, 0, 0);
            this.b.setVisibility(0);
            return;
        }
        this.a.setPaddingRelative((getMeasuredWidth() - this.c) / 2, 0, 0, 0);
        this.b.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.c > i) {
            z = true;
        } else {
            z = false;
        }
        o(z);
        if (this.c > i) {
            r();
        } else {
            s();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final void p() {
        this.e = 0;
        this.f = this.c + this.g;
        t();
    }

    public void q() {
        if (i() && this.i.isPaused()) {
            this.i.resume();
        }
    }

    public void r() {
        int i = this.k;
        if ((i > 0 && this.c < i) || this.i.isRunning()) {
            return;
        }
        this.i.setDuration(this.c);
        s();
        this.i.start();
    }

    public void s() {
        this.i.cancel();
        p();
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setOnClickListener(onClickListener);
        }
    }

    public void setSpacing(int i) {
        this.g = i;
    }

    public void setSpeed(int i) {
        this.h = i;
    }

    public void setText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        this.a.setText(charSequence);
        this.b.setText(charSequence);
        this.c = (int) this.a.getPaint().measureText(charSequence, 0, charSequence.length());
        p();
        boolean i = i();
        o(i);
        if (i) {
            r();
        } else {
            s();
        }
    }

    public final void t() {
        TextView textView = this.a;
        if (textView != null && this.b != null) {
            textView.setTranslationX(this.e);
            this.b.setTranslationX(this.f);
        }
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 100;
        this.h = 1;
        this.j = 14;
        this.m = new a();
        l(context, attributeSet);
        m();
        k();
    }
}
