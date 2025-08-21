package com.snaptube.premium.preview.video.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.snaptube.premium.preview.video.view.ColumnWaveView;
import kotlin.Metadata;
import kotlin.random.Random;
import o.cr3;
import o.ib8;
import o.mp3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u0001 B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010)\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010!¨\u00066"}, d2 = {"Lcom/snaptube/premium/preview/video/view/ColumnWaveView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lo/dd8;", "onDetachedFromWindow", "()V", f.c, h.a, "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "d", "g", "", "index", "i", "(I)V", "", "startX", "Landroid/graphics/Paint;", "columnPaint", "columnHeight", "b", "(Landroid/graphics/Canvas;FLandroid/graphics/Paint;F)V", c.a, "()I", "a", "I", "columnSpace", "minColumnHeight", "maxColumnHeight", "columnWidth", "e", "Landroid/graphics/Paint;", "columnHighLightColor", "columnNormalColor", "Landroid/util/SparseIntArray;", "Landroid/util/SparseIntArray;", "columnsInfo", "F", NotificationCompat.CATEGORY_PROGRESS, "Landroid/animation/ValueAnimator;", "j", "Landroid/animation/ValueAnimator;", "animator", CampaignEx.JSON_KEY_AD_K, "lastStartColumnIndex", "l", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ColumnWaveView extends View {
    public static final a l = new a(null);
    public static final PorterDuffXfermode m = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final Paint e;
    public final int f;
    public final int g;
    public final SparseIntArray h;
    public float i;
    public ValueAnimator j;
    public int k;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColumnWaveView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.h = new SparseIntArray();
        this.k = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ColumnWaveView);
        this.a = obtainStyledAttributes.getDimensionPixelSize(0, (int) mp3.a(6));
        this.b = obtainStyledAttributes.getDimensionPixelSize(4, (int) mp3.a(24));
        this.c = obtainStyledAttributes.getDimensionPixelSize(4, (int) mp3.a(90));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, (int) mp3.a(6));
        this.d = dimensionPixelSize;
        this.f = obtainStyledAttributes.getColor(2, ContextCompat.getColor(context, R.color.brand_main));
        int color = obtainStyledAttributes.getColor(5, ContextCompat.getColor(context, R.color.gray_soft));
        this.g = color;
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        paint.setStrokeWidth(dimensionPixelSize);
        paint.setColor(color);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.e = paint;
        g();
        d();
    }

    public static final void e(ColumnWaveView columnWaveView, ValueAnimator valueAnimator) {
        cr3.f(columnWaveView, "this$0");
        cr3.f(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        columnWaveView.i = ((Float) animatedValue).floatValue();
        columnWaveView.invalidate();
    }

    public final void b(Canvas canvas, float f, Paint paint, float f2) {
        float f3 = 2;
        canvas.drawLine(f, (getMeasuredHeight() - f2) / f3, f, ((getMeasuredHeight() - f2) / f3) + f2, paint);
    }

    public final int c() {
        return Random.Default.nextInt(this.c - this.b) + this.b;
    }

    public final void d() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((ib8.d(getContext()) / mp3.a(24)) * 1000);
        duration.setRepeatCount(-1);
        duration.setInterpolator(new LinearInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.jv0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ColumnWaveView.e(ColumnWaveView.this, valueAnimator);
            }
        });
        cr3.e(duration, "ofFloat(0F, 1F).setDurat…nvalidate()\n      }\n    }");
        this.j = duration;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator == null) {
            cr3.w("animator");
            valueAnimator = null;
        }
        valueAnimator.pause();
    }

    public final void g() {
        int d = (ib8.d(getContext()) / (this.d + this.a)) + 1;
        if (d >= 0) {
            int i = 0;
            while (true) {
                this.h.put(i, c());
                if (i != d) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void h() {
        ValueAnimator valueAnimator = this.j;
        ValueAnimator valueAnimator2 = null;
        if (valueAnimator == null) {
            cr3.w("animator");
            valueAnimator = null;
        }
        if (valueAnimator.isStarted()) {
            ValueAnimator valueAnimator3 = this.j;
            if (valueAnimator3 == null) {
                cr3.w("animator");
            } else {
                valueAnimator2 = valueAnimator3;
            }
            valueAnimator2.resume();
            return;
        }
        ValueAnimator valueAnimator4 = this.j;
        if (valueAnimator4 == null) {
            cr3.w("animator");
        } else {
            valueAnimator2 = valueAnimator4;
        }
        valueAnimator2.start();
    }

    public final void i(int i) {
        this.h.put(i, c());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator == null) {
            cr3.w("animator");
            valueAnimator = null;
        }
        valueAnimator.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        cr3.f(canvas, "canvas");
        super.onDraw(canvas);
        int saveLayer = canvas.saveLayer(null, null);
        int measuredWidth = getMeasuredWidth();
        int i2 = this.d;
        int i3 = this.a;
        int i4 = (measuredWidth / (i2 + i3)) + 1;
        float f = (i2 + i3) * i4;
        float f2 = this.i;
        int i5 = (int) ((f * f2) / (i2 + i3));
        float f3 = (f * f2) % (i2 + i3);
        this.e.setColor(this.g);
        if (i4 >= 0) {
            int i6 = 0;
            while (true) {
                b(canvas, (((this.a + i) * i6) + (this.d / 2.0f)) - f3, this.e, this.h.get((i5 + i6) % i4));
                if (i6 == i4) {
                    break;
                }
                i6++;
            }
        }
        this.e.setColor(this.f);
        this.e.setXfermode(m);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), this.e);
        this.e.setXfermode(null);
        canvas.restoreToCount(saveLayer);
        int i7 = this.k;
        if (i7 != i5 && i7 != -1) {
            i(i7 % i4);
            this.k = i5;
        }
    }
}
