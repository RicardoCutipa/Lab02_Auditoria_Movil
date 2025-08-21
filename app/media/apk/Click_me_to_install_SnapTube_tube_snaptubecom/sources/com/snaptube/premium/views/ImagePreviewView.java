package com.snaptube.premium.views;

import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
/* loaded from: classes4.dex */
public class ImagePreviewView extends AppCompatImageView {
    public ScaleGestureDetector a;
    public GestureDetector b;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;
    public boolean h;
    public ValueAnimator i;
    public ValueAnimator j;
    public ValueAnimator k;
    public ValueAnimator.AnimatorUpdateListener l;
    public ValueAnimator.AnimatorUpdateListener m;
    public ValueAnimator.AnimatorUpdateListener n;

    /* renamed from: o  reason: collision with root package name */
    public FloatEvaluator f477o;
    public AccelerateInterpolator p;
    public DecelerateInterpolator q;

    /* loaded from: classes4.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImagePreviewView.this.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ImagePreviewView.this.invalidate();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImagePreviewView.this.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ImagePreviewView.this.invalidate();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImagePreviewView.this.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ImagePreviewView.this.invalidate();
        }
    }

    /* loaded from: classes4.dex */
    public class d extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ImagePreviewView.this.h = true;
            ValueAnimator resetScaleAnimator = ImagePreviewView.this.getResetScaleAnimator();
            if (ImagePreviewView.this.c == 1.0f) {
                resetScaleAnimator.setFloatValues(1.0f, 2.0f);
                ValueAnimator resetXAnimator = ImagePreviewView.this.getResetXAnimator();
                ValueAnimator resetYAnimator = ImagePreviewView.this.getResetYAnimator();
                resetXAnimator.setFloatValues(ImagePreviewView.this.d, (ImagePreviewView.this.getWidth() - (ImagePreviewView.this.f * 2.0f)) / 2.0f);
                float f = ImagePreviewView.this.e;
                ImagePreviewView imagePreviewView = ImagePreviewView.this;
                resetYAnimator.setFloatValues(f, imagePreviewView.y(imagePreviewView.getHeight(), ImagePreviewView.this.g * 2));
                resetXAnimator.addUpdateListener(ImagePreviewView.this.getOnTranslateXAnimationUpdate());
                resetYAnimator.addUpdateListener(ImagePreviewView.this.getOnTranslateYAnimationUpdate());
                resetXAnimator.start();
                resetYAnimator.start();
            } else {
                resetScaleAnimator.setFloatValues(ImagePreviewView.this.c, 1.0f);
                ImagePreviewView.this.B();
            }
            resetScaleAnimator.addUpdateListener(ImagePreviewView.this.getOnScaleAnimationUpdate());
            resetScaleAnimator.start();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (ImagePreviewView.this.f * ImagePreviewView.this.c > ImagePreviewView.this.getWidth()) {
                float z = ImagePreviewView.this.z(ImagePreviewView.this.d + (f * 0.5f * 0.5f * 0.5f));
                ValueAnimator resetXAnimator = ImagePreviewView.this.getResetXAnimator();
                resetXAnimator.setDuration(300L);
                resetXAnimator.setInterpolator(ImagePreviewView.this.q);
                resetXAnimator.setFloatValues(ImagePreviewView.this.d, z);
                resetXAnimator.addUpdateListener(ImagePreviewView.this.getOnTranslateXAnimationUpdate());
                resetXAnimator.start();
            }
            if (ImagePreviewView.this.g * ImagePreviewView.this.c > ImagePreviewView.this.getHeight()) {
                float A = ImagePreviewView.this.A(ImagePreviewView.this.e + (f2 * 0.5f * 0.5f * 0.5f));
                ValueAnimator resetYAnimator = ImagePreviewView.this.getResetYAnimator();
                resetYAnimator.setDuration(300L);
                resetYAnimator.setInterpolator(ImagePreviewView.this.q);
                resetYAnimator.setFloatValues(ImagePreviewView.this.e, A);
                resetYAnimator.addUpdateListener(ImagePreviewView.this.getOnTranslateYAnimationUpdate());
                resetYAnimator.start();
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            float f3 = ImagePreviewView.this.f * ImagePreviewView.this.c;
            if (ImagePreviewView.this.g * ImagePreviewView.this.c > ImagePreviewView.this.getHeight()) {
                ImagePreviewView imagePreviewView = ImagePreviewView.this;
                imagePreviewView.e = (float) (imagePreviewView.e - (f2 * 1.5d));
                ImagePreviewView imagePreviewView2 = ImagePreviewView.this;
                imagePreviewView2.e = imagePreviewView2.A(imagePreviewView2.e);
            }
            if (f3 > ImagePreviewView.this.getWidth()) {
                ImagePreviewView imagePreviewView3 = ImagePreviewView.this;
                imagePreviewView3.d = (float) (imagePreviewView3.d - (f * 1.5d));
                ImagePreviewView imagePreviewView4 = ImagePreviewView.this;
                float z = imagePreviewView4.z(imagePreviewView4.d);
                float unused = ImagePreviewView.this.d;
                ImagePreviewView.this.d = z;
            }
            ImagePreviewView.f(ImagePreviewView.this);
            ImagePreviewView.this.invalidate();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return ImagePreviewView.this.performClick();
        }

        public d() {
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
    }

    /* loaded from: classes4.dex */
    public class f extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float f = ImagePreviewView.this.f * ImagePreviewView.this.c;
            float f2 = ImagePreviewView.this.g * ImagePreviewView.this.c;
            if ((f > ImagePreviewView.this.getWidth() && ImagePreviewView.this.getDiffX() != 0.0f) || (f2 > ImagePreviewView.this.getHeight() && ImagePreviewView.this.getDiffY() != 0.0f)) {
                return false;
            }
            float scaleFactor = ImagePreviewView.this.c + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 2.0f);
            if (scaleFactor == ImagePreviewView.this.c) {
                return true;
            }
            if (scaleFactor > 0.4f && scaleFactor <= 4.0f) {
                ImagePreviewView.this.c = scaleFactor;
                float f3 = ImagePreviewView.this.f * ImagePreviewView.this.c;
                float f4 = ImagePreviewView.this.g * ImagePreviewView.this.c;
                ImagePreviewView imagePreviewView = ImagePreviewView.this;
                imagePreviewView.d = (imagePreviewView.getWidth() / 2.0f) - ((((ImagePreviewView.this.getWidth() / 2.0f) - ImagePreviewView.this.d) * f3) / f);
                ImagePreviewView imagePreviewView2 = ImagePreviewView.this;
                imagePreviewView2.e = (imagePreviewView2.getHeight() / 2.0f) - ((((ImagePreviewView.this.getHeight() / 2.0f) - ImagePreviewView.this.e) * f4) / f2);
                float diffX = ImagePreviewView.this.getDiffX();
                float diffY = ImagePreviewView.this.getDiffY();
                if (diffX > 0.0f && f3 > ImagePreviewView.this.getWidth()) {
                    ImagePreviewView.this.d = 0.0f;
                }
                if (diffX < 0.0f && f3 > ImagePreviewView.this.getWidth()) {
                    ImagePreviewView imagePreviewView3 = ImagePreviewView.this;
                    imagePreviewView3.d = imagePreviewView3.getWidth() - f3;
                }
                if (diffY > 0.0f && f4 > ImagePreviewView.this.getHeight()) {
                    ImagePreviewView.this.e = 0.0f;
                }
                if (diffY < 0.0f && f4 > ImagePreviewView.this.getHeight()) {
                    ImagePreviewView imagePreviewView4 = ImagePreviewView.this;
                    imagePreviewView4.e = imagePreviewView4.getHeight() - f4;
                }
                ImagePreviewView.this.invalidate();
                return true;
            }
            return false;
        }

        public f() {
        }
    }

    public ImagePreviewView(Context context) {
        this(context, null);
    }

    public static /* bridge */ /* synthetic */ e f(ImagePreviewView imagePreviewView) {
        imagePreviewView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDiffX() {
        float f2 = this.f * this.c;
        float f3 = this.d;
        if (f3 < 0.0f) {
            if ((getWidth() - this.d) - f2 > 0.0f) {
                return -((getWidth() - this.d) - f2);
            }
            return 0.0f;
        }
        return f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDiffY() {
        float f2 = this.g * this.c;
        float f3 = this.e;
        if (f3 < 0.0f) {
            if ((getHeight() - this.e) - f2 > 0.0f) {
                return -((getHeight() - this.e) - f2);
            }
            return 0.0f;
        }
        return f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ValueAnimator getResetScaleAnimator() {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        } else {
            this.i = ValueAnimator.ofFloat(new float[0]);
        }
        this.i.setDuration(150L);
        this.i.setInterpolator(this.p);
        this.i.setEvaluator(this.f477o);
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ValueAnimator getResetXAnimator() {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        } else {
            this.j = ValueAnimator.ofFloat(new float[0]);
        }
        this.j.setDuration(150L);
        this.j.setInterpolator(this.p);
        this.j.setEvaluator(this.f477o);
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ValueAnimator getResetYAnimator() {
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        } else {
            this.k = ValueAnimator.ofFloat(new float[0]);
        }
        this.k.setDuration(150L);
        this.k.setInterpolator(this.p);
        this.k.setEvaluator(this.f477o);
        return this.k;
    }

    private void x() {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.i.cancel();
        }
        ValueAnimator valueAnimator2 = this.j;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.j.cancel();
        }
        ValueAnimator valueAnimator3 = this.k;
        if (valueAnimator3 != null && valueAnimator3.isRunning()) {
            this.k.cancel();
        }
    }

    public final float A(float f2) {
        float f3 = this.g * this.c;
        if (f2 > 0.0f) {
            f2 = 0.0f;
        }
        if ((-f2) + getHeight() > f3) {
            return getHeight() - f3;
        }
        return f2;
    }

    public final void B() {
        if (this.d != 0.0f) {
            ValueAnimator resetXAnimator = getResetXAnimator();
            resetXAnimator.setFloatValues(this.d, 0.0f);
            resetXAnimator.addUpdateListener(getOnTranslateXAnimationUpdate());
            resetXAnimator.start();
        }
        ValueAnimator resetYAnimator = getResetYAnimator();
        resetYAnimator.setFloatValues(this.e, y(getHeight(), this.g));
        resetYAnimator.addUpdateListener(getOnTranslateYAnimationUpdate());
        resetYAnimator.start();
    }

    public ValueAnimator.AnimatorUpdateListener getOnScaleAnimationUpdate() {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.l;
        if (animatorUpdateListener != null) {
            return animatorUpdateListener;
        }
        a aVar = new a();
        this.l = aVar;
        return aVar;
    }

    public ValueAnimator.AnimatorUpdateListener getOnTranslateXAnimationUpdate() {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.m;
        if (animatorUpdateListener != null) {
            return animatorUpdateListener;
        }
        b bVar = new b();
        this.m = bVar;
        return bVar;
    }

    public ValueAnimator.AnimatorUpdateListener getOnTranslateYAnimationUpdate() {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.n;
        if (animatorUpdateListener != null) {
            return animatorUpdateListener;
        }
        c cVar = new c();
        this.n = cVar;
        return cVar;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth != 0 && intrinsicHeight != 0) {
            int saveCount = canvas.getSaveCount();
            canvas.save();
            canvas.translate(this.d, this.e);
            float f2 = this.c;
            canvas.scale(f2, f2);
            drawable.draw(canvas);
            canvas.restoreToCount(saveCount);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        w(i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            x();
        }
        this.b.onTouchEvent(motionEvent);
        this.a.onTouchEvent(motionEvent);
        if (action == 1 || action == 3) {
            if (this.h) {
                this.h = false;
            } else {
                if (this.c < 1.0f) {
                    ValueAnimator resetScaleAnimator = getResetScaleAnimator();
                    resetScaleAnimator.setFloatValues(this.c, 1.0f);
                    resetScaleAnimator.addUpdateListener(getOnScaleAnimationUpdate());
                    resetScaleAnimator.start();
                }
                float f2 = this.c;
                float f3 = this.f * f2;
                float f4 = this.g * f2;
                float diffX = getDiffX();
                float diffY = getDiffY();
                if (f3 >= getWidth() && diffX != 0.0f) {
                    ValueAnimator resetXAnimator = getResetXAnimator();
                    float f5 = this.d;
                    resetXAnimator.setFloatValues(f5, f5 - diffX);
                    resetXAnimator.addUpdateListener(getOnTranslateXAnimationUpdate());
                    resetXAnimator.start();
                }
                if (f4 >= getHeight() && diffY != 0.0f) {
                    ValueAnimator resetYAnimator = getResetYAnimator();
                    float f6 = this.e;
                    resetYAnimator.setFloatValues(f6, f6 - diffY);
                    resetYAnimator.addUpdateListener(getOnTranslateYAnimationUpdate());
                    resetYAnimator.start();
                }
                if (f3 < getWidth() && f4 >= getHeight() && diffX != 0.0f) {
                    ValueAnimator resetXAnimator2 = getResetXAnimator();
                    resetXAnimator2.setFloatValues(this.d, 0.0f);
                    resetXAnimator2.addUpdateListener(getOnTranslateXAnimationUpdate());
                    resetXAnimator2.start();
                }
                if (f4 < getHeight() && f3 >= getWidth() && diffY != 0.0f) {
                    ValueAnimator resetYAnimator2 = getResetYAnimator();
                    resetYAnimator2.setFloatValues(this.e, (getHeight() - f4) / 2.0f);
                    resetYAnimator2.addUpdateListener(getOnTranslateYAnimationUpdate());
                    resetYAnimator2.start();
                }
                if (f3 < getWidth() && f4 < getHeight()) {
                    B();
                }
            }
        }
        return true;
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        super.setFrame(i, i2, i3, i4);
        if (getDrawable() == null) {
            return false;
        }
        if (this.f != 0 && this.g != 0 && this.c != 1.0f) {
            return false;
        }
        w(getWidth(), getHeight());
        return true;
    }

    public void setOnReachBorderListener(e eVar) {
    }

    public final void w(int i, int i2) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        this.f = drawable.getBounds().width();
        int height = (int) (drawable.getBounds().height() / (this.f / i));
        this.g = height;
        this.f = i;
        drawable.setBounds(0, 0, i, height);
        this.d = 0.0f;
        this.e = y(i2, this.g);
    }

    public final float y(int i, int i2) {
        float f2 = (i - i2) / 2.0f;
        if (f2 > 0.0f) {
            return f2;
        }
        return 0.0f;
    }

    public final float z(float f2) {
        float f3 = this.f * this.c;
        if (f2 > 0.0f) {
            f2 = 0.0f;
        }
        if ((-f2) + getWidth() > f3) {
            return getWidth() - f3;
        }
        return f2;
    }

    public ImagePreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImagePreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 1.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.f477o = new FloatEvaluator();
        this.p = new AccelerateInterpolator();
        this.q = new DecelerateInterpolator();
        this.a = new ScaleGestureDetector(getContext(), new f());
        this.b = new GestureDetector(getContext(), new d());
    }
}
