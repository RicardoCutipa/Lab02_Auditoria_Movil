package com.snaptube.premium.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.snaptube.premium.views.ProgressWheel;
import kotlin.Metadata;
import o.bj4;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 i2\u00020\u0001:\u0002-\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J/\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\u0015\u0010&\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\"¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010.R\u0016\u00102\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00101R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00101R\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00101R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0016\u00107\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0016\u00108\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010.R\u0016\u0010:\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010.R\u0016\u0010<\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010.R\u0016\u0010>\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010.R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010GR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00101R\"\u0010X\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010.\u001a\u0004\bV\u0010(\"\u0004\bW\u0010$R\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010h\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lcom/snaptube/premium/views/ProgressWheel;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "d", "()V", c.a, "b", "(Landroid/util/AttributeSet;I)V", "per", "", IntentUtil.DURATION, "g", "(IJ)V", "e", "w", h.a, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "setPercentageByMax", "(F)V", "setPercentage", "setPercentageWithoutAnim", "getProgress", "()F", "Lcom/snaptube/premium/views/ProgressWheel$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnProgressChangeListener", "(Lcom/snaptube/premium/views/ProgressWheel$b;)V", "a", "F", "mBarWidth", "mCountTextSize", "I", "layoutHeight", "layoutWidth", "mProgressColor", f.c, "mRimColor", "mCountTextColor", "paddingTop", "i", "paddingBottom", "j", "paddingLeft", CampaignEx.JSON_KEY_AD_K, "paddingRight", "Landroid/graphics/RectF;", "l", "Landroid/graphics/RectF;", "mRimBounds", "m", "mProgressBounds", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "mCirclePaint", o.a, "mBarPaint", "Landroid/text/TextPaint;", TtmlNode.TAG_P, "Landroid/text/TextPaint;", "mCountTextPaint", "Landroid/graphics/Rect;", "q", "Landroid/graphics/Rect;", "rect", CampaignEx.JSON_KEY_AD_R, "mCurrPercentage", "s", "getMStartAngle", "setMStartAngle", "mStartAngle", "", "t", "Z", "getMShowPercentageText", "()Z", "setMShowPercentageText", "(Z)V", "mShowPercentageText", "Landroid/animation/ValueAnimator;", "u", "Landroid/animation/ValueAnimator;", "getMValueAnimator", "()Landroid/animation/ValueAnimator;", "setMValueAnimator", "(Landroid/animation/ValueAnimator;)V", "mValueAnimator", "v", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ProgressWheel extends View {
    public static final a v = new a(null);
    public float a;
    public float b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public float h;
    public float i;
    public float j;
    public float k;
    public RectF l;
    public RectF m;
    public final Paint n;

    /* renamed from: o  reason: collision with root package name */
    public final Paint f479o;
    public TextPaint p;
    public final Rect q;
    public int r;
    public float s;
    public boolean t;
    public ValueAnimator u;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressWheel(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
        this.a = 24.0f;
        this.b = 48.0f;
        this.e = -1;
        this.f = -286331154;
        this.g = -1;
        this.h = 5.0f;
        this.i = 5.0f;
        this.j = 5.0f;
        this.k = 5.0f;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Paint();
        this.f479o = new Paint();
        this.p = new TextPaint();
        this.q = new Rect();
        this.s = -90.0f;
        this.t = true;
        b(null, 0);
    }

    public static final void f(ProgressWheel progressWheel, ValueAnimator valueAnimator) {
        cr3.f(progressWheel, "this$0");
        cr3.f(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        progressWheel.r = ((Integer) animatedValue).intValue();
        progressWheel.invalidate();
    }

    public static /* synthetic */ void h(ProgressWheel progressWheel, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 600;
        }
        progressWheel.g(i, j);
    }

    public final void b(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ProgressWheel, i, 0);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…ogressWheel, defStyle, 0)");
        this.a = obtainStyledAttributes.getDimension(0, this.a);
        this.e = obtainStyledAttributes.getColor(4, this.e);
        this.f = obtainStyledAttributes.getColor(5, this.f);
        this.g = obtainStyledAttributes.getColor(1, this.g);
        this.b = obtainStyledAttributes.getDimension(2, this.b);
        this.r = obtainStyledAttributes.getInt(3, this.r);
        this.t = obtainStyledAttributes.getBoolean(6, this.t);
        obtainStyledAttributes.recycle();
        TextPaint textPaint = new TextPaint();
        this.p = textPaint;
        textPaint.setFlags(1);
        this.p.setTextAlign(Paint.Align.LEFT);
        invalidate();
    }

    public final void c() {
        int min = Math.min(this.d, this.c);
        int i = this.d - min;
        float f = (this.c - min) / 2;
        this.h = getPaddingTop() + f;
        this.i = getPaddingBottom() + f;
        float f2 = i / 2;
        this.j = getPaddingLeft() + f2;
        this.k = getPaddingRight() + f2;
        int width = getWidth();
        int height = getHeight();
        float f3 = this.j;
        float f4 = this.a;
        float f5 = width;
        float f6 = height;
        this.l = new RectF(f3 + f4, this.h + f4, (f5 - this.k) - f4, (f6 - this.i) - f4);
        float f7 = this.j;
        float f8 = this.a;
        this.m = new RectF(f7 + f8, this.h + f8, (f5 - this.k) - f8, (f6 - this.i) - f8);
        this.p.setTextSize(this.b);
    }

    public final void d() {
        this.f479o.setColor(this.e);
        this.f479o.setAntiAlias(true);
        Paint paint = this.f479o;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f479o.setStrokeWidth(this.a);
        this.f479o.setStrokeCap(Paint.Cap.ROUND);
        this.n.setColor(this.f);
        this.n.setAntiAlias(true);
        this.n.setStyle(style);
        this.n.setStrokeWidth(this.a);
        this.p.setColor(this.g);
        this.p.setFlags(1);
    }

    public final void e(int i, long j) {
        if (i >= 360.0f) {
            j = 100;
        }
        if (j >= 0 && i >= this.r) {
            if (j < 100) {
                j = 300;
            }
            ValueAnimator valueAnimator = this.u;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator duration = ValueAnimator.ofInt(this.r, i).setDuration(j);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.w56
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ProgressWheel.f(ProgressWheel.this, valueAnimator2);
                }
            });
            duration.start();
            this.u = duration;
            return;
        }
        this.r = i;
        invalidate();
    }

    public final void g(int i, long j) {
        if (i - this.r <= 0) {
            return;
        }
        e(i, j);
    }

    public final boolean getMShowPercentageText() {
        return this.t;
    }

    public final float getMStartAngle() {
        return this.s;
    }

    @Nullable
    public final ValueAnimator getMValueAnimator() {
        return this.u;
    }

    public final float getProgress() {
        return this.r / 360.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        cr3.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawArc(this.l, 0.0f, 360.0f, false, this.n);
        canvas.drawArc(this.m, this.s, this.r, false, this.f479o);
        if (this.t) {
            String string = getResources().getString(R.string.percentage, String.valueOf(bj4.b((this.r * 100.0f) / 360.0f)));
            cr3.e(string, "resources.getString(com.….roundToInt().toString())");
            float measureText = this.p.measureText(string) / 2;
            this.p.getTextBounds(string, 0, string.length(), this.q);
            canvas.drawText(string, (getWidth() / 2) - measureText, (getHeight() / 2) + (this.q.height() / 2), this.p);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d = i;
        this.c = i2;
        c();
        d();
        invalidate();
    }

    public final void setMShowPercentageText(boolean z) {
        this.t = z;
    }

    public final void setMStartAngle(float f) {
        this.s = f;
    }

    public final void setMValueAnimator(@Nullable ValueAnimator valueAnimator) {
        this.u = valueAnimator;
    }

    public final void setOnProgressChangeListener(@Nullable b bVar) {
    }

    public final void setPercentage(float f) {
        h(this, bj4.b(f * 360.0f), 0L, 2, null);
    }

    public final void setPercentageByMax(float f) {
        if ((360.0f * f) - this.r <= 0.0f) {
            return;
        }
        setPercentage(f);
    }

    public final void setPercentageWithoutAnim(float f) {
        this.r = (int) (f * 360.0f);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressWheel(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        this.a = 24.0f;
        this.b = 48.0f;
        this.e = -1;
        this.f = -286331154;
        this.g = -1;
        this.h = 5.0f;
        this.i = 5.0f;
        this.j = 5.0f;
        this.k = 5.0f;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Paint();
        this.f479o = new Paint();
        this.p = new TextPaint();
        this.q = new Rect();
        this.s = -90.0f;
        this.t = true;
        b(attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressWheel(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        this.a = 24.0f;
        this.b = 48.0f;
        this.e = -1;
        this.f = -286331154;
        this.g = -1;
        this.h = 5.0f;
        this.i = 5.0f;
        this.j = 5.0f;
        this.k = 5.0f;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Paint();
        this.f479o = new Paint();
        this.p = new TextPaint();
        this.q = new Rect();
        this.s = -90.0f;
        this.t = true;
        b(attributeSet, i);
    }
}
