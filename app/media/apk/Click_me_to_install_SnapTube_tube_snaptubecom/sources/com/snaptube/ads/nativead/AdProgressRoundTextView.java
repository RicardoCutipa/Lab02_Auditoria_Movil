package com.snaptube.ads.nativead;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.snaptube.ads.R$drawable;
import com.snaptube.ads.R$styleable;
import com.snaptube.ads.nativead.AdProgressRoundTextView;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Objects;
import java.util.concurrent.Callable;
import o.bf3;
import o.go3;
import o.h27;
import o.jk1;
import o.q18;
import o.w3;
import o.xf3;
import o.yh;
/* loaded from: classes3.dex */
public class AdProgressRoundTextView extends AdTextView implements bf3 {
    public boolean A;
    public String B;
    public boolean C;
    public int D;
    public ValueAnimator E;
    public Drawable F;
    public Drawable G;
    public Drawable H;
    public Drawable I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public CharSequence O;
    public Paint f;
    public Paint g;
    public final RectF h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f367o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public CharSequence w;
    public CharSequence x;
    public CharSequence y;
    public float z;

    /* loaded from: classes3.dex */
    public class a implements Animator.AnimatorListener {
        public final /* synthetic */ xf3 a;

        public a(xf3 xf3Var) {
            this.a = xf3Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ProductionEnv.d("AdProgressRoundTextView", "onAnimationCancel..." + AdProgressRoundTextView.this.z);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ProductionEnv.d("AdProgressRoundTextView", "onAnimationEnd...finishSecurityAnimation " + AdProgressRoundTextView.this.z);
            AdProgressRoundTextView.this.n();
            this.a.a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            ProductionEnv.d("AdProgressRoundTextView", "onAnimationRepeat..." + AdProgressRoundTextView.this.z);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ProductionEnv.d("AdProgressRoundTextView", "onAnimationStart..." + AdProgressRoundTextView.this.z);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AdProgressRoundTextView.this.z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ProductionEnv.d("AdProgressRoundTextView", "onAnimationUpdate..." + AdProgressRoundTextView.this.z);
            AdProgressRoundTextView.this.y();
        }
    }

    /* loaded from: classes3.dex */
    public interface c extends d {
        void a();

        boolean b();

        void c();
    }

    /* loaded from: classes3.dex */
    public interface d {
        void d();
    }

    public AdProgressRoundTextView(Context context) {
        this(context, null);
        o(context, null, 16842884);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        boolean z;
        if (!TextUtils.isEmpty(this.B)) {
            if (!TextUtils.equals(this.B, getContext().getApplicationContext().getPackageName()) && h27.k(getContext(), this.B)) {
                z = true;
            } else {
                z = false;
            }
            this.A = z;
        }
        ProductionEnv.d("AdProgressRoundTextView", "进度：" + this.z + " 是否安装：" + this.A + " 是否正在进行中：" + this.C);
        float f = this.z;
        if (f < 1.0f && !this.A) {
            if (f >= 0.0f && this.C) {
                if (this.D == 3) {
                    setText(this.O);
                } else {
                    setText(this.x);
                }
            } else {
                setText(this.w);
            }
            ProductionEnv.d("AdProgressRoundTextView", "进度小于 1 且未安装，设置颜色");
            setTextColor(this.l);
            setPaintFlags(getPaintFlags());
        } else {
            ProductionEnv.d("AdProgressRoundTextView", "进度大于等于 1 或者已安装，设置颜色");
            setTextColor(this.m);
            setPaintFlags(getPaintFlags());
            if (this.A) {
                setText(this.y);
            } else {
                setText(this.w);
            }
        }
        if (this.z < 0.0f && this.v) {
            ProductionEnv.d("AdProgressRoundTextView", "进度小于 0 且 fillBeforeClick 为真，设置颜色");
            setTextColor(this.m);
        }
        postInvalidate();
    }

    public void n() {
        ProductionEnv.debugLog("AdProgressRoundTextView", "finishSecurityAnimation fillColor=" + this.f367o);
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.E = null;
        }
        u();
        setGravity(17);
        setWidth(this.M);
        setHeight(this.N);
        setPadding(this.r, this.s, this.t, this.u);
        this.C = false;
        this.D = 4;
        y();
    }

    public final void o(Context context, AttributeSet attributeSet, int i) {
        this.f = new Paint(1);
        this.g = new Paint(1);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AdProgressRoundTextView, i, 0);
        this.i = obtainStyledAttributes.getDimensionPixelSize(R$styleable.AdProgressRoundTextView_stroke_width, jk1.b(context, 1));
        int i2 = R$styleable.AdProgressRoundTextView_stroke_color;
        int i3 = R$color.lib_blue60;
        this.j = obtainStyledAttributes.getColor(i2, resources.getColor(i3));
        this.k = obtainStyledAttributes.getColor(R$styleable.AdProgressRoundTextView_progress_color, resources.getColor(com.snaptube.premium.base.ui.R$color.v5_accent_5_color_30_percent));
        int i4 = R$styleable.AdProgressRoundTextView_progress_remain_color;
        if (obtainStyledAttributes.hasValue(i4)) {
            this.g.setColor(obtainStyledAttributes.getColor(i4, resources.getColor(R$color.white_opacity100)));
            this.g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        } else {
            this.g.setColor(0);
            this.g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        this.g.setStyle(Paint.Style.FILL);
        this.g.setAntiAlias(true);
        this.l = obtainStyledAttributes.getColor(R$styleable.AdProgressRoundTextView_text_color, resources.getColor(i3));
        this.m = obtainStyledAttributes.getColor(R$styleable.AdProgressRoundTextView_finished_text_color, resources.getColor(i3));
        this.n = obtainStyledAttributes.getColor(R$styleable.AdProgressRoundTextView_finished_stroke_color, resources.getColor(i3));
        int color = obtainStyledAttributes.getColor(R$styleable.AdProgressRoundTextView_fill_color, 0);
        this.f367o = color;
        this.p = obtainStyledAttributes.getColor(R$styleable.AdProgressRoundTextView_not_clickable_color, color);
        this.q = obtainStyledAttributes.getColor(R$styleable.AdProgressRoundTextView_not_clickable_text_color, this.l);
        this.r = obtainStyledAttributes.getDimensionPixelSize(R$styleable.AdProgressRoundTextView_left_padding, 0);
        this.s = obtainStyledAttributes.getDimensionPixelSize(R$styleable.AdProgressRoundTextView_top_padding, 0);
        this.t = obtainStyledAttributes.getDimensionPixelSize(R$styleable.AdProgressRoundTextView_right_padding, 0);
        this.u = obtainStyledAttributes.getDimensionPixelSize(R$styleable.AdProgressRoundTextView_bottom_padding, 0);
        this.v = obtainStyledAttributes.getBoolean(R$styleable.AdProgressRoundTextView_fill_before_click, false);
        obtainStyledAttributes.recycle();
        this.x = resources.getText(R$string.installing_app);
        this.y = resources.getText(R$string.open_app);
        this.O = resources.getText(R$string.security_prepare);
        this.J = this.f367o;
        this.K = this.l;
        setLayerType(1, null);
        y();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        float f = measuredHeight >> 1;
        if (this.C && !this.A) {
            float f2 = this.z;
            if (f2 >= 0.0f || !this.v) {
                if (f2 >= 0.0f) {
                    this.f.setColor(this.k);
                    this.f.setStyle(Paint.Style.FILL);
                    RectF rectF = this.h;
                    int i2 = this.i;
                    rectF.set(this.r + i2, this.s + i2, (measuredWidth - i2) - this.t, (measuredHeight - i2) - this.u);
                    canvas.drawRoundRect(this.h, f, f, this.f);
                    this.h.set(((measuredWidth - this.r) - this.t) * this.z, 0.0f, measuredWidth, measuredHeight);
                    canvas.drawRect(this.h, this.g);
                }
                this.f.setColor(this.j);
                if (this.f367o != 0 && !this.C && (this.z < 0.0f || (i = this.D) == 0 || i == 4 || this.A)) {
                    ProductionEnv.debugLog("AdProgressRoundTextView", "fillColor=" + this.f367o);
                    this.f.setColor(this.f367o);
                    this.f.setStyle(Paint.Style.FILL);
                    RectF rectF2 = this.h;
                    int i3 = this.i;
                    rectF2.set(this.r + i3, this.s + i3, (measuredWidth - i3) - this.t, (measuredHeight - i3) - this.u);
                    canvas.drawRoundRect(this.h, f, f, this.f);
                }
                this.f.setStyle(Paint.Style.STROKE);
                this.f.setStrokeWidth(this.i);
                RectF rectF3 = this.h;
                int i4 = this.i;
                rectF3.set(this.r + i4, this.s + i4, (measuredWidth - i4) - this.t, (measuredHeight - i4) - this.u);
                canvas.drawRoundRect(this.h, f, f, this.f);
                super.onDraw(canvas);
            }
        }
        this.f.setColor(this.n);
        if (this.f367o != 0) {
            ProductionEnv.debugLog("AdProgressRoundTextView", "fillColor=" + this.f367o);
            this.f.setColor(this.f367o);
            this.f.setStyle(Paint.Style.FILL);
            RectF rectF22 = this.h;
            int i32 = this.i;
            rectF22.set(this.r + i32, this.s + i32, (measuredWidth - i32) - this.t, (measuredHeight - i32) - this.u);
            canvas.drawRoundRect(this.h, f, f, this.f);
        }
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.i);
        RectF rectF32 = this.h;
        int i42 = this.i;
        rectF32.set(this.r + i42, this.s + i42, (measuredWidth - i42) - this.t, (measuredHeight - i42) - this.u);
        canvas.drawRoundRect(this.h, f, f, this.f);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        y();
    }

    public void p() {
        if (this.z < 0.0f) {
            this.z = 0.0f;
            this.C = true;
        }
        y();
    }

    public final /* synthetic */ void q(final c cVar, long j, Boolean bool) {
        if (bool.booleanValue()) {
            cVar.c();
            w(j, new xf3() { // from class: o.nb
                @Override // o.xf3
                public final void a() {
                    AdProgressRoundTextView.c.this.a();
                }
            });
            return;
        }
        cVar.d();
    }

    public final /* synthetic */ void s(final long j, final c cVar, View view) {
        if (j <= 0) {
            cVar.d();
            return;
        }
        Objects.requireNonNull(cVar);
        rx.c.K(new Callable() { // from class: o.kb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(AdProgressRoundTextView.c.this.b());
            }
        }).x0(q18.b).W(yh.c()).s0(new w3() { // from class: o.lb
            @Override // o.w3
            public final void call(Object obj) {
                AdProgressRoundTextView.this.q(cVar, j, (Boolean) obj);
            }
        }, new w3() { // from class: o.mb
            @Override // o.w3
            public final void call(Object obj) {
                Throwable th = (Throwable) obj;
                AdProgressRoundTextView.c.this.d();
            }
        });
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        if (!z) {
            this.f367o = this.p;
            this.l = this.q;
        } else {
            this.f367o = this.J;
            this.l = this.K;
        }
        y();
        super.setClickable(z);
    }

    public void setCtitButtonClickListener(final long j, @NonNull final c cVar) {
        setOnClickListener(new View.OnClickListener() { // from class: o.ib
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdProgressRoundTextView.this.s(j, cVar, view);
            }
        });
    }

    @Override // o.bf3
    public void setIsInstalled(boolean z) {
        this.A = z;
        y();
    }

    @Override // o.bf3
    public void setIsRunning(boolean z) {
        this.C = z;
        y();
    }

    public void setNormalButtonClickListener(@NonNull final d dVar) {
        setOnClickListener(new View.OnClickListener() { // from class: o.jb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdProgressRoundTextView.this.t(dVar, view);
            }
        });
    }

    @Override // o.bf3
    public void setPackageName(String str) {
        this.B = str;
        y();
    }

    @Override // o.bf3
    public void setProgress(float f) {
        this.z = f;
        y();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        if (!TextUtils.equals(this.x, charSequence) && !TextUtils.equals(this.y, charSequence) && !TextUtils.equals(this.O, charSequence)) {
            this.w = charSequence;
        }
    }

    public final /* synthetic */ void t(d dVar, View view) {
        if (!go3.d(GlobalConfig.getAppContext(), this.B)) {
            p();
        }
        dVar.d();
    }

    public final void u() {
        setCompoundDrawablesRelativeWithIntrinsicBounds(this.F, this.H, this.G, this.I);
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.l = this.K;
        setGravity(this.L);
    }

    public final void v() {
        this.F = getDrawableStart();
        this.G = getDrawableEnd();
        this.H = getDrawableTop();
        this.I = getDrawableBottom();
        this.K = this.l;
        this.L = getGravity();
        this.M = getMeasuredWidth();
        this.N = getMeasuredHeight();
    }

    public final void w(long j, xf3 xf3Var) {
        ProductionEnv.debugLog("AdProgressRoundTextView", "startSecurityAnimation:" + j);
        int i = this.D;
        if (i == 3) {
            return;
        }
        if (i == 4) {
            xf3Var.a();
            return;
        }
        v();
        int measuredWidth = getMeasuredWidth();
        ProductionEnv.debugLog("AdProgressRoundTextView", "getMeasuredWidth:" + measuredWidth + ",dp2sp" + jk1.b(getContext(), 1));
        if (measuredWidth < jk1.b(getContext(), org.mozilla.javascript.Context.VERSION_1_7)) {
            Drawable drawable = getContext().getDrawable(R$drawable.ic_security_small);
            setDrawable(drawable, 2);
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int height = getHeight();
            this.O = "";
            setPadding(this.r, (height - intrinsicHeight) / 2, this.t, 0);
            ProductionEnv.debugLog("AdProgressRoundTextView", "drawable height:" + intrinsicHeight + ",viewH:" + height);
        } else {
            Drawable drawable2 = getContext().getDrawable(R$drawable.ic_security_normal);
            setDrawable(drawable2, 0);
            float measureText = getPaint().measureText(this.O.toString());
            ProductionEnv.debugLog("AdProgressRoundTextView", "w:" + measureText);
            setGravity(8388627);
            setPadding(((int) (((((float) measuredWidth) - measureText) - ((float) drawable2.getIntrinsicWidth())) - ((float) jk1.b(getContext(), 8)))) / 2, getPaddingTop(), 0, getPaddingBottom());
            this.l = Color.parseColor("#2F2F2F");
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E = ofFloat;
        ofFloat.setDuration(j);
        this.E.addListener(new a(xf3Var));
        this.E.addUpdateListener(new b());
        this.E.setInterpolator(new AccelerateInterpolator());
        this.E.start();
        this.D = 3;
        this.C = true;
    }

    public AdProgressRoundTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new RectF();
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = false;
        this.z = -1.0f;
        this.A = false;
        this.C = false;
        this.D = 0;
        this.O = "";
        o(context, attributeSet, 16842884);
    }
}
