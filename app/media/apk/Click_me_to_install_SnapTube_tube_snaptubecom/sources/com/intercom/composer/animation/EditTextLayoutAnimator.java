package com.intercom.composer.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.VisibleForTesting;
import o.td2;
/* loaded from: classes2.dex */
public class EditTextLayoutAnimator {
    private static final long EDIT_TEXT_ANIMATION_MS = 350;
    private ObjectAnimator animator;
    private final View editText;
    private EditTextLayoutAnimatorInternalListener editTextLayoutAnimatorListener;
    @VisibleForTesting
    AnimationStatus animationStatus = AnimationStatus.SHOWN;
    @VisibleForTesting
    final Animator.AnimatorListener showEditTextAnimationListener = new AnimatorListenerAdapter() { // from class: com.intercom.composer.animation.EditTextLayoutAnimator.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            EditTextLayoutAnimator editTextLayoutAnimator = EditTextLayoutAnimator.this;
            AnimationStatus animationStatus = AnimationStatus.SHOWN;
            editTextLayoutAnimator.animationStatus = animationStatus;
            if (editTextLayoutAnimator.editTextLayoutAnimatorListener != null) {
                EditTextLayoutAnimator.this.editTextLayoutAnimatorListener.onEditTextLayoutAnimationEnd(animationStatus);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            EditTextLayoutAnimator.this.animationStatus = AnimationStatus.SHOWING;
        }
    };
    @VisibleForTesting
    final Animator.AnimatorListener hideEditTextAnimationListener = new AnimatorListenerAdapter() { // from class: com.intercom.composer.animation.EditTextLayoutAnimator.2
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            EditTextLayoutAnimator editTextLayoutAnimator = EditTextLayoutAnimator.this;
            AnimationStatus animationStatus = AnimationStatus.HIDDEN;
            editTextLayoutAnimator.animationStatus = animationStatus;
            if (editTextLayoutAnimator.editTextLayoutAnimatorListener != null) {
                EditTextLayoutAnimator.this.editTextLayoutAnimatorListener.onEditTextLayoutAnimationEnd(animationStatus);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            EditTextLayoutAnimator.this.animationStatus = AnimationStatus.HIDING;
        }
    };
    @VisibleForTesting
    final ValueAnimator.AnimatorUpdateListener animationUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.intercom.composer.animation.EditTextLayoutAnimator.3
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((LinearLayout.LayoutParams) EditTextLayoutAnimator.this.editText.getLayoutParams()).bottomMargin = ((Float) valueAnimator.getAnimatedValue()).intValue();
            EditTextLayoutAnimator.this.editText.requestLayout();
        }
    };

    public EditTextLayoutAnimator(View view) {
        this.editText = view;
    }

    public void hideEditText() {
        ObjectAnimator objectAnimator;
        if (this.animationStatus == AnimationStatus.SHOWING && (objectAnimator = this.animator) != null) {
            objectAnimator.cancel();
        }
        if (this.animationStatus == AnimationStatus.SHOWN) {
            View view = this.editText;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "layout_marginBottom", 0.0f, -view.getHeight());
            this.animator = ofFloat;
            ofFloat.setDuration(EDIT_TEXT_ANIMATION_MS);
            this.animator.setInterpolator(new td2());
            this.animator.addUpdateListener(this.animationUpdateListener);
            this.animator.addListener(this.hideEditTextAnimationListener);
            this.animator.start();
        }
    }

    public void setEditTextLayoutAnimatorListener(EditTextLayoutAnimatorInternalListener editTextLayoutAnimatorInternalListener) {
        this.editTextLayoutAnimatorListener = editTextLayoutAnimatorInternalListener;
    }

    public void showEditText(boolean z) {
        long j;
        ObjectAnimator objectAnimator;
        if (this.animationStatus == AnimationStatus.HIDING && (objectAnimator = this.animator) != null) {
            objectAnimator.cancel();
        }
        if (this.animationStatus == AnimationStatus.HIDDEN) {
            View view = this.editText;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "layout_marginBottom", -view.getHeight(), 0.0f);
            this.animator = ofFloat;
            if (z) {
                j = EDIT_TEXT_ANIMATION_MS;
            } else {
                j = 0;
            }
            ofFloat.setDuration(j);
            this.animator.setInterpolator(new td2());
            this.animator.addUpdateListener(this.animationUpdateListener);
            this.animator.addListener(this.showEditTextAnimationListener);
            this.animator.start();
        }
    }
}
