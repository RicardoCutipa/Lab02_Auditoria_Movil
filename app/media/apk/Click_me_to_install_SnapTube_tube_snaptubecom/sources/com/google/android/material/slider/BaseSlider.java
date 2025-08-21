package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.slider.BaseSlider;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.cv8;
import o.dj4;
import o.dz3;
import o.e3;
import o.gx1;
import o.hw1;
import o.j58;
import o.ln;
import o.m92;
import o.nj;
import o.sk1;
import o.t08;
import o.t58;
import o.xi4;
import o.yt8;
import o.zi4;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class BaseSlider<S extends BaseSlider<S, L, T>, L, T> extends View {
    public static final String v0 = "BaseSlider";
    public static final int w0 = R$style.Widget_MaterialComponents_Slider;
    public int A;
    public float B;
    public MotionEvent C;
    public boolean D;
    public float E;
    public float F;
    public ArrayList G;
    public int H;
    public int I;
    public float J;
    public float[] K;
    public boolean L;
    public int M;
    public boolean N;
    public boolean O;
    public boolean P;
    public ColorStateList Q;
    public ColorStateList R;
    public ColorStateList S;
    public ColorStateList T;
    public ColorStateList U;
    public final MaterialShapeDrawable V;
    public float W;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public int f0;
    public final e g;
    public final AccessibilityManager h;
    public d i;
    public final f j;
    public final List k;
    public final List l;
    public final List m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public ValueAnimator f254o;
    public ValueAnimator p;
    public final int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* loaded from: classes2.dex */
    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();
        public float a;
        public float b;
        public ArrayList c;
        public float d;
        public boolean e;

        /* loaded from: classes2.dex */
        public static class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        }

        public /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeList(this.c);
            parcel.writeFloat(this.d);
            parcel.writeBooleanArray(new boolean[]{this.e});
        }

        public SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        public SliderState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.d = parcel.readFloat();
            this.e = parcel.createBooleanArray()[0];
        }
    }

    /* loaded from: classes2.dex */
    public class a implements f {
        public final /* synthetic */ AttributeSet a;
        public final /* synthetic */ int b;

        public a(AttributeSet attributeSet, int i) {
            this.a = attributeSet;
            this.b = i;
        }

        @Override // com.google.android.material.slider.BaseSlider.f
        public t58 a() {
            TypedArray h = t08.h(BaseSlider.this.getContext(), this.a, R$styleable.Slider, this.b, BaseSlider.w0, new int[0]);
            t58 U = BaseSlider.U(BaseSlider.this.getContext(), h);
            h.recycle();
            return U;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (t58 t58Var : BaseSlider.this.k) {
                t58Var.A0(floatValue);
            }
            ViewCompat.postInvalidateOnAnimation(BaseSlider.this);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            for (t58 t58Var : BaseSlider.this.k) {
                cv8.e(BaseSlider.this).b(t58Var);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class e extends m92 {
        public final BaseSlider q;
        public Rect r;

        public e(BaseSlider baseSlider) {
            super(baseSlider);
            this.r = new Rect();
            this.q = baseSlider;
        }

        @Override // o.m92
        public int B(float f, float f2) {
            for (int i = 0; i < this.q.getValues().size(); i++) {
                this.q.g0(i, this.r);
                if (this.r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // o.m92
        public void C(List list) {
            for (int i = 0; i < this.q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // o.m92
        public boolean L(int i, int i2, Bundle bundle) {
            if (!this.q.isEnabled()) {
                return false;
            }
            if (i2 == 4096 || i2 == 8192) {
                float k = this.q.k(20);
                if (i2 == 8192) {
                    k = -k;
                }
                if (this.q.I()) {
                    k = -k;
                }
                if (this.q.e0(i, dj4.a(this.q.getValues().get(i).floatValue() + k, this.q.getValueFrom(), this.q.getValueTo()))) {
                    this.q.h0();
                    this.q.postInvalidate();
                    E(i);
                    return true;
                }
                return false;
            }
            if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                if (this.q.e0(i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                    this.q.h0();
                    this.q.postInvalidate();
                    E(i);
                    return true;
                }
            }
            return false;
        }

        @Override // o.m92
        public void P(int i, e3 e3Var) {
            e3Var.b(e3.a.L);
            List<Float> values = this.q.getValues();
            float floatValue = values.get(i).floatValue();
            float valueFrom = this.q.getValueFrom();
            float valueTo = this.q.getValueTo();
            if (this.q.isEnabled()) {
                if (floatValue > valueFrom) {
                    e3Var.a(FragmentTransaction.TRANSIT_EXIT_MASK);
                }
                if (floatValue < valueTo) {
                    e3Var.a(4096);
                }
            }
            e3Var.x0(e3.d.a(1, valueFrom, valueTo, floatValue));
            e3Var.e0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.q.getContentDescription() != null) {
                sb.append(this.q.getContentDescription());
                sb.append(RequestTimeModel.DELIMITER);
            }
            if (values.size() > 1) {
                sb.append(Y(i));
                sb.append(this.q.y(floatValue));
            }
            e3Var.i0(sb.toString());
            this.q.g0(i, this.r);
            e3Var.Z(this.r);
        }

        public final String Y(int i) {
            if (i == this.q.getValues().size() - 1) {
                return this.q.getContext().getString(R$string.material_slider_range_end);
            }
            if (i == 0) {
                return this.q.getContext().getString(R$string.material_slider_range_start);
            }
            return "";
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        t58 a();
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i) {
        super(zi4.c(context, attributeSet, i, w0), attributeSet, i);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = false;
        this.D = false;
        this.G = new ArrayList();
        this.H = -1;
        this.I = -1;
        this.J = 0.0f;
        this.L = true;
        this.O = false;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.V = materialShapeDrawable;
        this.f0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        J(context2.getResources());
        this.j = new a(attributeSet, i);
        X(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        materialShapeDrawable.h0(2);
        this.q = ViewConfiguration.get(context2).getScaledTouchSlop();
        e eVar = new e(this);
        this.g = eVar;
        ViewCompat.setAccessibilityDelegate(this, eVar);
        this.h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public static float A(ValueAnimator valueAnimator, float f2) {
        if (valueAnimator != null && valueAnimator.isRunning()) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
            return floatValue;
        }
        return f2;
    }

    public static t58 U(Context context, TypedArray typedArray) {
        return t58.t0(context, null, 0, typedArray.getResourceId(R$styleable.Slider_labelStyle, R$style.Widget_MaterialComponents_Tooltip));
    }

    public static int W(float[] fArr, float f2) {
        return Math.round(f2 * ((fArr.length / 2) - 1));
    }

    public final float B(int i, float f2) {
        float floatValue;
        float floatValue2;
        float f3 = 0.0f;
        if (this.J == 0.0f) {
            f3 = getMinSeparation();
        }
        if (this.f0 == 0) {
            f3 = p(f3);
        }
        if (I()) {
            f3 = -f3;
        }
        int i2 = i + 1;
        if (i2 >= this.G.size()) {
            floatValue = this.F;
        } else {
            floatValue = ((Float) this.G.get(i2)).floatValue() - f3;
        }
        int i3 = i - 1;
        if (i3 < 0) {
            floatValue2 = this.E;
        } else {
            floatValue2 = ((Float) this.G.get(i3)).floatValue() + f3;
        }
        return dj4.a(f2, floatValue2, floatValue);
    }

    public final int C(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final float D() {
        double d0 = d0(this.W);
        if (I()) {
            d0 = 1.0d - d0;
        }
        float f2 = this.F;
        float f3 = this.E;
        return (float) ((d0 * (f2 - f3)) + f3);
    }

    public final float E() {
        float f2 = this.W;
        if (I()) {
            f2 = 1.0f - f2;
        }
        float f3 = this.F;
        float f4 = this.E;
        return (f2 * (f3 - f4)) + f4;
    }

    public boolean F() {
        return false;
    }

    public final void G() {
        this.a.setStrokeWidth(this.v);
        this.b.setStrokeWidth(this.v);
        this.e.setStrokeWidth(this.v / 2.0f);
        this.f.setStrokeWidth(this.v / 2.0f);
    }

    public final boolean H() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    public final void J(Resources resources) {
        this.t = resources.getDimensionPixelSize(R$dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_side_padding);
        this.r = dimensionPixelOffset;
        this.w = dimensionPixelOffset;
        this.s = resources.getDimensionPixelSize(R$dimen.mtrl_slider_thumb_radius);
        this.x = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_top);
        this.A = resources.getDimensionPixelSize(R$dimen.mtrl_slider_label_padding);
    }

    public final void K() {
        if (this.J <= 0.0f) {
            return;
        }
        j0();
        int min = Math.min((int) (((this.F - this.E) / this.J) + 1.0f), (this.M / (this.v * 2)) + 1);
        float[] fArr = this.K;
        if (fArr == null || fArr.length != min * 2) {
            this.K = new float[min * 2];
        }
        float f2 = this.M / (min - 1);
        for (int i = 0; i < min * 2; i += 2) {
            float[] fArr2 = this.K;
            fArr2[i] = this.w + ((i / 2) * f2);
            fArr2[i + 1] = l();
        }
    }

    public final void L(Canvas canvas, int i, int i2) {
        if (b0()) {
            int Q = (int) (this.w + (Q(((Float) this.G.get(this.I)).floatValue()) * i));
            if (Build.VERSION.SDK_INT < 28) {
                int i3 = this.z;
                canvas.clipRect(Q - i3, i2 - i3, Q + i3, i3 + i2, Region.Op.UNION);
            }
            canvas.drawCircle(Q, i2, this.z, this.d);
        }
    }

    public final void M(Canvas canvas) {
        if (this.L && this.J > 0.0f) {
            float[] z = z();
            int W = W(this.K, z[0]);
            int W2 = W(this.K, z[1]);
            int i = W * 2;
            canvas.drawPoints(this.K, 0, i, this.e);
            int i2 = W2 * 2;
            canvas.drawPoints(this.K, i, i2 - i, this.f);
            float[] fArr = this.K;
            canvas.drawPoints(fArr, i2, fArr.length - i2, this.e);
        }
    }

    public final void N() {
        this.w = this.r + Math.max(this.y - this.s, 0);
        if (ViewCompat.isLaidOut(this)) {
            i0(getWidth());
        }
    }

    public final boolean O(int i) {
        int i2 = this.I;
        int c2 = (int) dj4.c(i2 + i, 0L, this.G.size() - 1);
        this.I = c2;
        if (c2 == i2) {
            return false;
        }
        if (this.H != -1) {
            this.H = c2;
        }
        h0();
        postInvalidate();
        return true;
    }

    public final boolean P(int i) {
        if (I()) {
            if (i == Integer.MIN_VALUE) {
                i = Integer.MAX_VALUE;
            } else {
                i = -i;
            }
        }
        return O(i);
    }

    public final float Q(float f2) {
        float f3 = this.E;
        float f4 = (f2 - f3) / (this.F - f3);
        if (I()) {
            return 1.0f - f4;
        }
        return f4;
    }

    public final Boolean R(int i, KeyEvent keyEvent) {
        if (i != 61) {
            if (i != 66) {
                if (i != 81) {
                    if (i != 69) {
                        if (i != 70) {
                            switch (i) {
                                case 21:
                                    P(-1);
                                    return Boolean.TRUE;
                                case 22:
                                    P(1);
                                    return Boolean.TRUE;
                                case 23:
                                    break;
                                default:
                                    return null;
                            }
                        }
                    } else {
                        O(-1);
                        return Boolean.TRUE;
                    }
                }
                O(1);
                return Boolean.TRUE;
            }
            this.H = this.I;
            postInvalidate();
            return Boolean.TRUE;
        } else if (keyEvent.hasNoModifiers()) {
            return Boolean.valueOf(O(1));
        } else {
            if (keyEvent.isShiftPressed()) {
                return Boolean.valueOf(O(-1));
            }
            return Boolean.FALSE;
        }
    }

    public final void S() {
        Iterator it2 = this.m.iterator();
        if (!it2.hasNext()) {
            return;
        }
        j58.a(it2.next());
        throw null;
    }

    public final void T() {
        Iterator it2 = this.m.iterator();
        if (!it2.hasNext()) {
            return;
        }
        j58.a(it2.next());
        throw null;
    }

    public boolean V() {
        boolean z;
        if (this.H != -1) {
            return true;
        }
        float E = E();
        float p0 = p0(E);
        this.H = 0;
        float abs = Math.abs(((Float) this.G.get(0)).floatValue() - E);
        for (int i = 1; i < this.G.size(); i++) {
            float abs2 = Math.abs(((Float) this.G.get(i)).floatValue() - E);
            float p02 = p0(((Float) this.G.get(i)).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            if (!I() ? p02 - p0 < 0.0f : p02 - p0 > 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (Float.compare(abs2, abs) < 0) {
                this.H = i;
            } else {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(p02 - p0) < this.q) {
                    this.H = -1;
                    return false;
                } else if (z) {
                    this.H = i;
                }
            }
            abs = abs2;
        }
        if (this.H != -1) {
            return true;
        }
        return false;
    }

    public final void X(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        TypedArray h = t08.h(context, attributeSet, R$styleable.Slider, i, w0, new int[0]);
        this.E = h.getFloat(R$styleable.Slider_android_valueFrom, 0.0f);
        this.F = h.getFloat(R$styleable.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.E));
        this.J = h.getFloat(R$styleable.Slider_android_stepSize, 0.0f);
        int i4 = R$styleable.Slider_trackColor;
        boolean hasValue = h.hasValue(i4);
        if (hasValue) {
            i2 = i4;
        } else {
            i2 = R$styleable.Slider_trackColorInactive;
        }
        if (!hasValue) {
            i4 = R$styleable.Slider_trackColorActive;
        }
        ColorStateList a2 = xi4.a(context, h, i2);
        if (a2 == null) {
            a2 = ln.a(context, R$color.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(a2);
        ColorStateList a3 = xi4.a(context, h, i4);
        if (a3 == null) {
            a3 = ln.a(context, R$color.material_slider_active_track_color);
        }
        setTrackActiveTintList(a3);
        this.V.a0(xi4.a(context, h, R$styleable.Slider_thumbColor));
        int i5 = R$styleable.Slider_thumbStrokeColor;
        if (h.hasValue(i5)) {
            setThumbStrokeColor(xi4.a(context, h, i5));
        }
        setThumbStrokeWidth(h.getDimension(R$styleable.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList a4 = xi4.a(context, h, R$styleable.Slider_haloColor);
        if (a4 == null) {
            a4 = ln.a(context, R$color.material_slider_halo_color);
        }
        setHaloTintList(a4);
        this.L = h.getBoolean(R$styleable.Slider_tickVisible, true);
        int i6 = R$styleable.Slider_tickColor;
        boolean hasValue2 = h.hasValue(i6);
        if (hasValue2) {
            i3 = i6;
        } else {
            i3 = R$styleable.Slider_tickColorInactive;
        }
        if (!hasValue2) {
            i6 = R$styleable.Slider_tickColorActive;
        }
        ColorStateList a5 = xi4.a(context, h, i3);
        if (a5 == null) {
            a5 = ln.a(context, R$color.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(a5);
        ColorStateList a6 = xi4.a(context, h, i6);
        if (a6 == null) {
            a6 = ln.a(context, R$color.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(a6);
        setThumbRadius(h.getDimensionPixelSize(R$styleable.Slider_thumbRadius, 0));
        setHaloRadius(h.getDimensionPixelSize(R$styleable.Slider_haloRadius, 0));
        setThumbElevation(h.getDimension(R$styleable.Slider_thumbElevation, 0.0f));
        setTrackHeight(h.getDimensionPixelSize(R$styleable.Slider_trackHeight, 0));
        this.u = h.getInt(R$styleable.Slider_labelBehavior, 0);
        if (!h.getBoolean(R$styleable.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        h.recycle();
    }

    public final void Y(int i) {
        d dVar = this.i;
        if (dVar == null) {
            this.i = new d(this, null);
        } else {
            removeCallbacks(dVar);
        }
        this.i.a(i);
        postDelayed(this.i, 200L);
    }

    public final void Z(t58 t58Var, float f2) {
        t58Var.B0(y(f2));
        int Q = (this.w + ((int) (Q(f2) * this.M))) - (t58Var.getIntrinsicWidth() / 2);
        int l = l() - (this.A + this.y);
        t58Var.setBounds(Q, l - t58Var.getIntrinsicHeight(), t58Var.getIntrinsicWidth() + Q, l);
        Rect rect = new Rect(t58Var.getBounds());
        sk1.c(cv8.d(this), this, rect);
        t58Var.setBounds(rect);
        cv8.e(this).a(t58Var);
    }

    public final void a0(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.G.size() == arrayList.size() && this.G.equals(arrayList)) {
                return;
            }
            this.G = arrayList;
            this.P = true;
            this.I = 0;
            h0();
            n();
            r();
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    public final boolean b0() {
        if (!this.N && (getBackground() instanceof RippleDrawable)) {
            return false;
        }
        return true;
    }

    public final boolean c0(float f2) {
        return e0(this.H, f2);
    }

    public final double d0(float f2) {
        float f3 = this.J;
        if (f3 > 0.0f) {
            int i = (int) ((this.F - this.E) / f3);
            return Math.round(f2 * i) / i;
        }
        return f2;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.g.v(motionEvent) && !super.dispatchHoverEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(C(this.U));
        this.b.setColor(C(this.T));
        this.e.setColor(C(this.S));
        this.f.setColor(C(this.R));
        for (t58 t58Var : this.k) {
            if (t58Var.isStateful()) {
                t58Var.setState(getDrawableState());
            }
        }
        if (this.V.isStateful()) {
            this.V.setState(getDrawableState());
        }
        this.d.setColor(C(this.Q));
        this.d.setAlpha(63);
    }

    public final boolean e0(int i, float f2) {
        if (Math.abs(f2 - ((Float) this.G.get(i)).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.G.set(i, Float.valueOf(B(i, f2)));
        this.I = i;
        q(i);
        return true;
    }

    public final boolean f0() {
        return c0(D());
    }

    public void g0(int i, Rect rect) {
        int Q = this.w + ((int) (Q(getValues().get(i).floatValue()) * this.M));
        int l = l();
        int i2 = this.y;
        rect.set(Q - i2, l - i2, Q + i2, l + i2);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    public final int getAccessibilityFocusedVirtualViewId() {
        return this.g.x();
    }

    public int getActiveThumbIndex() {
        return this.H;
    }

    public int getFocusedThumbIndex() {
        return this.I;
    }

    public int getHaloRadius() {
        return this.z;
    }

    public ColorStateList getHaloTintList() {
        return this.Q;
    }

    public int getLabelBehavior() {
        return this.u;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.J;
    }

    public float getThumbElevation() {
        return this.V.w();
    }

    public int getThumbRadius() {
        return this.y;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.V.E();
    }

    public float getThumbStrokeWidth() {
        return this.V.G();
    }

    public ColorStateList getThumbTintList() {
        return this.V.x();
    }

    public ColorStateList getTickActiveTintList() {
        return this.R;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.S;
    }

    public ColorStateList getTickTintList() {
        if (this.S.equals(this.R)) {
            return this.R;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.T;
    }

    public int getTrackHeight() {
        return this.v;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.U;
    }

    public int getTrackSidePadding() {
        return this.w;
    }

    public ColorStateList getTrackTintList() {
        if (this.U.equals(this.T)) {
            return this.T;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.M;
    }

    public float getValueFrom() {
        return this.E;
    }

    public float getValueTo() {
        return this.F;
    }

    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.G);
    }

    public final void h(t58 t58Var) {
        t58Var.z0(cv8.d(this));
    }

    public final void h0() {
        if (!b0() && getMeasuredWidth() > 0) {
            Drawable background = getBackground();
            if (background instanceof RippleDrawable) {
                int Q = (int) ((Q(((Float) this.G.get(this.I)).floatValue()) * this.M) + this.w);
                int l = l();
                int i = this.z;
                hw1.l(background, Q - i, l - i, Q + i, l + i);
            }
        }
    }

    public final Float i(int i) {
        float j;
        if (this.O) {
            j = k(20);
        } else {
            j = j();
        }
        if (i != 21) {
            if (i != 22) {
                if (i != 69) {
                    if (i != 70 && i != 81) {
                        return null;
                    }
                    return Float.valueOf(j);
                }
                return Float.valueOf(-j);
            }
            if (I()) {
                j = -j;
            }
            return Float.valueOf(j);
        }
        if (!I()) {
            j = -j;
        }
        return Float.valueOf(j);
    }

    public final void i0(int i) {
        this.M = Math.max(i - (this.w * 2), 0);
        K();
    }

    public final float j() {
        float f2 = this.J;
        if (f2 == 0.0f) {
            return 1.0f;
        }
        return f2;
    }

    public final void j0() {
        if (this.P) {
            l0();
            m0();
            k0();
            n0();
            q0();
            this.P = false;
        }
    }

    public final float k(int i) {
        float f2;
        float f3;
        float j = j();
        if ((this.F - this.E) / j <= i) {
            return j;
        }
        return Math.round(f2 / f3) * j;
    }

    public final void k0() {
        if (this.J > 0.0f && !o0(this.F)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.J), Float.toString(this.E), Float.toString(this.F)));
        }
    }

    public final int l() {
        int i = this.x;
        int i2 = 0;
        if (this.u == 1) {
            i2 = ((t58) this.k.get(0)).getIntrinsicHeight();
        }
        return i + i2;
    }

    public final void l0() {
        if (this.E < this.F) {
            return;
        }
        throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(this.E), Float.toString(this.F)));
    }

    public final ValueAnimator m(boolean z) {
        float f2;
        ValueAnimator valueAnimator;
        long j;
        TimeInterpolator timeInterpolator;
        float f3 = 1.0f;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
        }
        if (z) {
            valueAnimator = this.p;
        } else {
            valueAnimator = this.f254o;
        }
        float A = A(valueAnimator, f2);
        if (!z) {
            f3 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(A, f3);
        if (z) {
            j = 83;
        } else {
            j = 117;
        }
        ofFloat.setDuration(j);
        if (z) {
            timeInterpolator = nj.e;
        } else {
            timeInterpolator = nj.c;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new b());
        return ofFloat;
    }

    public final void m0() {
        if (this.F > this.E) {
            return;
        }
        throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(this.F), Float.toString(this.E)));
    }

    public final void n() {
        if (this.k.size() > this.G.size()) {
            List<t58> subList = this.k.subList(this.G.size(), this.k.size());
            for (t58 t58Var : subList) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    o(t58Var);
                }
            }
            subList.clear();
        }
        while (this.k.size() < this.G.size()) {
            t58 a2 = this.j.a();
            this.k.add(a2);
            if (ViewCompat.isAttachedToWindow(this)) {
                h(a2);
            }
        }
        int i = 1;
        if (this.k.size() == 1) {
            i = 0;
        }
        for (t58 t58Var2 : this.k) {
            t58Var2.l0(i);
        }
    }

    public final void n0() {
        Iterator it2 = this.G.iterator();
        while (it2.hasNext()) {
            Float f2 = (Float) it2.next();
            if (f2.floatValue() >= this.E && f2.floatValue() <= this.F) {
                if (this.J > 0.0f && !o0(f2.floatValue())) {
                    throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(f2.floatValue()), Float.toString(this.E), Float.toString(this.J), Float.toString(this.J)));
                }
            } else {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(f2.floatValue()), Float.toString(this.E), Float.toString(this.F)));
            }
        }
    }

    public final void o(t58 t58Var) {
        yt8 e2 = cv8.e(this);
        if (e2 != null) {
            e2.b(t58Var);
            t58Var.v0(cv8.d(this));
        }
    }

    public final boolean o0(float f2) {
        double doubleValue = new BigDecimal(Float.toString(f2)).subtract(new BigDecimal(Float.toString(this.E))).divide(new BigDecimal(Float.toString(this.J)), MathContext.DECIMAL64).doubleValue();
        if (Math.abs(Math.round(doubleValue) - doubleValue) < 1.0E-4d) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (t58 t58Var : this.k) {
            h(t58Var);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        d dVar = this.i;
        if (dVar != null) {
            removeCallbacks(dVar);
        }
        this.n = false;
        for (t58 t58Var : this.k) {
            o(t58Var);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.P) {
            j0();
            K();
        }
        super.onDraw(canvas);
        int l = l();
        t(canvas, this.M, l);
        if (((Float) Collections.max(getValues())).floatValue() > this.E) {
            s(canvas, this.M, l);
        }
        M(canvas);
        if ((this.D || isFocused()) && isEnabled()) {
            L(canvas, this.M, l);
            if (this.H != -1) {
                v();
            }
        }
        u(canvas, this.M, l);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!z) {
            this.H = -1;
            w();
            this.g.o(this.I);
            return;
        }
        x(i);
        this.g.V(this.I);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.G.size() == 1) {
            this.H = 0;
        }
        if (this.H == -1) {
            Boolean R = R(i, keyEvent);
            if (R != null) {
                return R.booleanValue();
            }
            return super.onKeyDown(i, keyEvent);
        }
        this.O |= keyEvent.isLongPress();
        Float i2 = i(i);
        if (i2 != null) {
            if (c0(((Float) this.G.get(this.H)).floatValue() + i2.floatValue())) {
                h0();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i != 61) {
                if (i != 66) {
                    return super.onKeyDown(i, keyEvent);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return O(1);
            } else {
                if (!keyEvent.isShiftPressed()) {
                    return false;
                }
                return O(-1);
            }
        }
        this.H = -1;
        w();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.O = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.t;
        int i4 = 0;
        if (this.u == 1) {
            i4 = ((t58) this.k.get(0)).getIntrinsicHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + i4, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.E = sliderState.a;
        this.F = sliderState.b;
        a0(sliderState.c);
        this.J = sliderState.d;
        if (sliderState.e) {
            requestFocus();
        }
        r();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.a = this.E;
        sliderState.b = this.F;
        sliderState.c = new ArrayList(this.G);
        sliderState.d = this.J;
        sliderState.e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        i0(i);
        h0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f2 = (x - this.w) / this.M;
        this.W = f2;
        float max = Math.max(0.0f, f2);
        this.W = max;
        this.W = Math.min(1.0f, max);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (!this.D) {
                        if (H() && Math.abs(x - this.B) < this.q) {
                            return false;
                        }
                        getParent().requestDisallowInterceptTouchEvent(true);
                        S();
                    }
                    if (V()) {
                        this.D = true;
                        f0();
                        h0();
                        invalidate();
                    }
                }
            } else {
                this.D = false;
                MotionEvent motionEvent2 = this.C;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.C.getX() - motionEvent.getX()) <= this.q && Math.abs(this.C.getY() - motionEvent.getY()) <= this.q && V()) {
                    S();
                }
                if (this.H != -1) {
                    f0();
                    this.H = -1;
                    T();
                }
                w();
                invalidate();
            }
        } else {
            this.B = x;
            if (!H()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (V()) {
                    requestFocus();
                    this.D = true;
                    f0();
                    h0();
                    invalidate();
                    S();
                }
            }
        }
        setPressed(this.D);
        this.C = MotionEvent.obtain(motionEvent);
        return true;
    }

    public final float p(float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        float f3 = (f2 - this.w) / this.M;
        float f4 = this.E;
        return (f3 * (f4 - this.F)) + f4;
    }

    public final float p0(float f2) {
        return (Q(f2) * this.M) + this.w;
    }

    public final void q(int i) {
        Iterator it2 = this.l.iterator();
        if (!it2.hasNext()) {
            AccessibilityManager accessibilityManager = this.h;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                Y(i);
                return;
            }
            return;
        }
        j58.a(it2.next());
        ((Float) this.G.get(i)).floatValue();
        throw null;
    }

    public final void q0() {
        float f2 = this.J;
        if (f2 == 0.0f) {
            return;
        }
        if (((int) f2) != f2) {
            Log.w(v0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f2)));
        }
        float f3 = this.E;
        if (((int) f3) != f3) {
            Log.w(v0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f3)));
        }
        float f4 = this.F;
        if (((int) f4) != f4) {
            Log.w(v0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f4)));
        }
    }

    public final void r() {
        for (Object obj : this.l) {
            j58.a(obj);
            Iterator it2 = this.G.iterator();
            if (it2.hasNext()) {
                ((Float) it2.next()).floatValue();
                throw null;
            }
        }
    }

    public final void s(Canvas canvas, int i, int i2) {
        float[] z = z();
        int i3 = this.w;
        float f2 = i;
        float f3 = i2;
        canvas.drawLine(i3 + (z[0] * f2), f3, i3 + (z[1] * f2), f3, this.b);
    }

    public void setActiveThumbIndex(int i) {
        this.H = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i;
        super.setEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 2;
        }
        setLayerType(i, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i >= 0 && i < this.G.size()) {
            this.I = i;
            this.g.V(i);
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException("index out of range");
    }

    public void setHaloRadius(int i) {
        if (i == this.z) {
            return;
        }
        this.z = i;
        Drawable background = getBackground();
        if (!b0() && (background instanceof RippleDrawable)) {
            gx1.a((RippleDrawable) background, this.z);
        } else {
            postInvalidate();
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.Q)) {
            return;
        }
        this.Q = colorStateList;
        Drawable background = getBackground();
        if (!b0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.d.setColor(C(colorStateList));
        this.d.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.u != i) {
            this.u = i;
            requestLayout();
        }
    }

    public void setSeparationUnit(int i) {
        this.f0 = i;
    }

    public void setStepSize(float f2) {
        if (f2 >= 0.0f) {
            if (this.J != f2) {
                this.J = f2;
                this.P = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f2), Float.toString(this.E), Float.toString(this.F)));
    }

    public void setThumbElevation(float f2) {
        this.V.Z(f2);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(int i) {
        if (i == this.y) {
            return;
        }
        this.y = i;
        N();
        this.V.setShapeAppearanceModel(com.google.android.material.shape.a.a().q(0, this.y).m());
        MaterialShapeDrawable materialShapeDrawable = this.V;
        int i2 = this.y;
        materialShapeDrawable.setBounds(0, 0, i2 * 2, i2 * 2);
        postInvalidate();
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.V.k0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(ln.a(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f2) {
        this.V.l0(f2);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.V.x())) {
            return;
        }
        this.V.a0(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.R)) {
            return;
        }
        this.R = colorStateList;
        this.f.setColor(C(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.S)) {
            return;
        }
        this.S = colorStateList;
        this.e.setColor(C(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.L != z) {
            this.L = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.T)) {
            return;
        }
        this.T = colorStateList;
        this.b.setColor(C(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i) {
        if (this.v != i) {
            this.v = i;
            G();
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.U)) {
            return;
        }
        this.U = colorStateList;
        this.a.setColor(C(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f2) {
        this.E = f2;
        this.P = true;
        postInvalidate();
    }

    public void setValueTo(float f2) {
        this.F = f2;
        this.P = true;
        postInvalidate();
    }

    public void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        a0(arrayList);
    }

    public final void t(Canvas canvas, int i, int i2) {
        int i3;
        float[] z = z();
        float f2 = i;
        float f3 = this.w + (z[1] * f2);
        if (f3 < i3 + i) {
            float f4 = i2;
            canvas.drawLine(f3, f4, i3 + i, f4, this.a);
        }
        int i4 = this.w;
        float f5 = i4 + (z[0] * f2);
        if (f5 > i4) {
            float f6 = i2;
            canvas.drawLine(i4, f6, f5, f6, this.a);
        }
    }

    public final void u(Canvas canvas, int i, int i2) {
        if (!isEnabled()) {
            Iterator it2 = this.G.iterator();
            while (it2.hasNext()) {
                canvas.drawCircle(this.w + (Q(((Float) it2.next()).floatValue()) * i), i2, this.y, this.c);
            }
        }
        Iterator it3 = this.G.iterator();
        while (it3.hasNext()) {
            canvas.save();
            int Q = this.w + ((int) (Q(((Float) it3.next()).floatValue()) * i));
            int i3 = this.y;
            canvas.translate(Q - i3, i2 - i3);
            this.V.draw(canvas);
            canvas.restore();
        }
    }

    public final void v() {
        if (this.u == 2) {
            return;
        }
        if (!this.n) {
            this.n = true;
            ValueAnimator m = m(true);
            this.f254o = m;
            this.p = null;
            m.start();
        }
        Iterator it2 = this.k.iterator();
        for (int i = 0; i < this.G.size() && it2.hasNext(); i++) {
            if (i != this.I) {
                Z((t58) it2.next(), ((Float) this.G.get(i)).floatValue());
            }
        }
        if (it2.hasNext()) {
            Z((t58) it2.next(), ((Float) this.G.get(this.I)).floatValue());
            return;
        }
        throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.k.size()), Integer.valueOf(this.G.size())));
    }

    public final void w() {
        if (this.n) {
            this.n = false;
            ValueAnimator m = m(false);
            this.p = m;
            this.f254o = null;
            m.addListener(new c());
            this.p.start();
        }
    }

    public final void x(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i == 66) {
                        P(Integer.MIN_VALUE);
                        return;
                    }
                    return;
                }
                P(Integer.MAX_VALUE);
                return;
            }
            O(Integer.MIN_VALUE);
            return;
        }
        O(Integer.MAX_VALUE);
    }

    public final String y(float f2) {
        String str;
        if (!F()) {
            if (((int) f2) == f2) {
                str = "%.0f";
            } else {
                str = "%.2f";
            }
            return String.format(str, Float.valueOf(f2));
        }
        throw null;
    }

    public final float[] z() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.G.size() == 1) {
            floatValue2 = this.E;
        }
        float Q = Q(floatValue2);
        float Q2 = Q(floatValue);
        return I() ? new float[]{Q2, Q} : new float[]{Q, Q2};
    }

    /* loaded from: classes2.dex */
    public class d implements Runnable {
        public int a;

        public d() {
            this.a = -1;
        }

        public void a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.g.W(this.a, 4);
        }

        public /* synthetic */ d(BaseSlider baseSlider, a aVar) {
            this();
        }
    }

    public void setValues(@NonNull List<Float> list) {
        a0(new ArrayList(list));
    }

    public void setLabelFormatter(dz3 dz3Var) {
    }
}
