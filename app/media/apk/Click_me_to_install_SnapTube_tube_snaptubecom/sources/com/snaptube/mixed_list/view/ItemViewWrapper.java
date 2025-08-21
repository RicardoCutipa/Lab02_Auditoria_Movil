package com.snaptube.mixed_list.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.snaptube.premium.base.ui.R$drawable;
import o.ib8;
/* loaded from: classes3.dex */
public class ItemViewWrapper extends LinearLayout {
    public View a;
    public View b;
    public boolean c;
    public ObjectAnimator d;
    public MultiSelector e;

    /* loaded from: classes3.dex */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ItemViewWrapper.this.d = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ItemViewWrapper.this.d = null;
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
            ItemViewWrapper.this.d = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ItemViewWrapper.this.d = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public ItemViewWrapper(Context context, View view, MultiSelector multiSelector) {
        super(context);
        setOrientation(0);
        this.e = multiSelector;
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R$drawable.selector_check_selector);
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
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.d = null;
        }
    }

    public void c() {
        b();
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
        this.d = ofInt;
    }

    public void d() {
        b();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "ScrollX", getScrollX(), 0);
        ofInt.setDuration(200L);
        ofInt.addListener(new b());
        ofInt.start();
        this.d = ofInt;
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
                int animTransDistance = getAnimTransDistance();
                int i = -animTransDistance;
                if (!ib8.h(this)) {
                    animTransDistance = i;
                }
                setScrollX(animTransDistance);
                return;
            }
            setScrollX(0);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MultiSelector multiSelector = this.e;
        if (multiSelector != null) {
            return multiSelector.isSelectable();
        }
        return this.c;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight = ((i4 - i2) - this.b.getMeasuredHeight()) / 2;
        if (ib8.h(this)) {
            this.b.layout(getMeasuredWidth(), measuredHeight, getMeasuredWidth() + this.b.getMeasuredWidth(), this.b.getMeasuredHeight() + measuredHeight);
        } else {
            View view = this.b;
            view.layout(-view.getMeasuredWidth(), measuredHeight, 0, this.b.getMeasuredHeight() + measuredHeight);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
        View view2 = this.a;
        int i5 = layoutParams.leftMargin;
        view2.layout(i5, layoutParams.topMargin, view2.getMeasuredWidth() + i5, layoutParams.topMargin + this.a.getMeasuredHeight());
    }

    public void setInterceptTouchEvent(boolean z) {
        this.c = z;
    }
}
