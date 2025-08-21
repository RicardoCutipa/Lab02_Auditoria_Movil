package com.snaptube.premium.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ScrollView;
import com.snaptube.premium.views.AutoScrollView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/snaptube/premium/views/AutoScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lo/dd8;", "onDetachedFromWindow", "()V", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "animHandler", "Ljava/lang/Runnable;", "b", "Ljava/lang/Runnable;", "animRunnable", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class AutoScrollView extends ScrollView {
    public final Handler a;
    public final Runnable b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoScrollView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public static final void c(final AutoScrollView autoScrollView) {
        final int measuredHeight;
        cr3.f(autoScrollView, "this$0");
        if (autoScrollView.getChildAt(0) != null && (measuredHeight = autoScrollView.getChildAt(0).getMeasuredHeight() - autoScrollView.getMeasuredHeight()) > 0) {
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 1);
            ofInt.setDuration(20 * measuredHeight);
            ofInt.setInterpolator(new LinearInterpolator());
            ofInt.start();
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.ky
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AutoScrollView.d(AutoScrollView.this, measuredHeight, valueAnimator);
                }
            });
        }
    }

    public static final void d(AutoScrollView autoScrollView, int i, ValueAnimator valueAnimator) {
        cr3.f(autoScrollView, "this$0");
        cr3.f(valueAnimator, "it");
        autoScrollView.scrollTo(0, (int) (valueAnimator.getAnimatedFraction() * i));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.a.removeCallbacks(this.b);
        super.onDetachedFromWindow();
    }

    public /* synthetic */ AutoScrollView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = new Handler(Looper.getMainLooper());
        this.b = new Runnable() { // from class: o.jy
            @Override // java.lang.Runnable
            public final void run() {
                AutoScrollView.c(AutoScrollView.this);
            }
        };
    }
}
