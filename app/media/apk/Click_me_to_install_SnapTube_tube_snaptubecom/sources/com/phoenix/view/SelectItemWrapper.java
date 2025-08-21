package com.phoenix.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import o.ib8;
/* loaded from: classes3.dex */
public class SelectItemWrapper extends LinearLayout {
    public View a;
    public ImageView b;
    public ObjectAnimator c;
    public boolean d;
    public MultiSelector e;

    /* loaded from: classes3.dex */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SelectItemWrapper.this.c = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SelectItemWrapper.this.c = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SelectItemWrapper.this.c = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SelectItemWrapper.this.c = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public SelectItemWrapper(Context context, View view, MultiSelector multiSelector, boolean z) {
        super(context);
        setOrientation(0);
        this.d = z;
        this.e = multiSelector;
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        int applyDimension = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
        generateDefaultLayoutParams.width = applyDimension;
        generateDefaultLayoutParams.height = applyDimension;
        int applyDimension2 = (int) TypedValue.applyDimension(1, 18.0f, getResources().getDisplayMetrics());
        if (ib8.m()) {
            generateDefaultLayoutParams.setMarginStart(applyDimension2);
        } else {
            generateDefaultLayoutParams.leftMargin = applyDimension2;
        }
        generateDefaultLayoutParams.gravity = 16;
        this.b = imageView;
        addView(imageView, generateDefaultLayoutParams);
        this.a = view;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams = layoutParams == null ? generateDefaultLayoutParams() : layoutParams;
        layoutParams.width = getResources().getDisplayMetrics().widthPixels;
        addView(view, layoutParams);
        if (!z) {
            int animTransDistance = getAnimTransDistance();
            setScrollX(ib8.h(this) ? animTransDistance : -animTransDistance);
        }
    }

    private int getAnimTransDistance() {
        int i;
        int i2;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        if (ib8.m()) {
            i = layoutParams.getMarginStart();
            i2 = layoutParams.width;
        } else {
            i = layoutParams.leftMargin;
            i2 = layoutParams.width;
        }
        return i + i2;
    }

    public final void b() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.c = null;
        }
    }

    public final void c() {
        setScrollX(0);
    }

    public final void d() {
        int i;
        if (ib8.h(this)) {
            i = getAnimTransDistance();
        } else {
            i = -getAnimTransDistance();
        }
        setScrollX(i);
    }

    public void e() {
        if (!this.d) {
            return;
        }
        b();
        c();
        int animTransDistance = getAnimTransDistance();
        int scrollX = getScrollX();
        int i = -animTransDistance;
        if (!ib8.h(this)) {
            animTransDistance = i;
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "ScrollX", scrollX, animTransDistance);
        ofInt.setDuration(200L);
        ofInt.addListener(new a());
        ofInt.start();
        this.c = ofInt;
    }

    public void f() {
        if (!this.d) {
            return;
        }
        b();
        d();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "ScrollX", getScrollX(), 0);
        ofInt.setDuration(200L);
        ofInt.addListener(new b());
        ofInt.start();
        this.c = ofInt;
    }

    public View getOriginView() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MultiSelector multiSelector = this.e;
        if (multiSelector != null) {
            if (multiSelector.isSelectable()) {
                d();
            } else {
                c();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight = ((i4 - i2) - this.b.getMeasuredHeight()) / 2;
        if (ib8.h(this)) {
            this.b.layout(getMeasuredWidth(), measuredHeight, getMeasuredWidth() + this.b.getMeasuredWidth(), this.b.getMeasuredHeight() + measuredHeight);
        } else {
            ImageView imageView = this.b;
            imageView.layout(-imageView.getMeasuredWidth(), measuredHeight, 0, this.b.getMeasuredHeight() + measuredHeight);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
        View view = this.a;
        int i5 = layoutParams.leftMargin;
        view.layout(i5, layoutParams.topMargin, view.getMeasuredWidth() + i5, layoutParams.topMargin + this.a.getMeasuredHeight());
    }

    public void setSelectViewRes(int i) {
        this.b.setImageResource(i);
    }
}
