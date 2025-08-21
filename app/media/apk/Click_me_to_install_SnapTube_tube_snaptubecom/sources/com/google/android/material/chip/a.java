package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import o.cv8;
import o.gx1;
import o.hw1;
import o.hz7;
import o.iv0;
import o.ln;
import o.nl6;
import o.nz7;
import o.r90;
import o.rh0;
import o.rv4;
import o.t08;
import o.t38;
import o.xi4;
/* loaded from: classes2.dex */
public class a extends MaterialShapeDrawable implements t38, Drawable.Callback, nz7.b {
    public static final int[] c1 = {16842910};
    public static final ShapeDrawable d1 = new ShapeDrawable(new OvalShape());
    public float A;
    public final Paint A0;
    public float B;
    public final Paint B0;
    public ColorStateList C;
    public final Paint.FontMetrics C0;
    public float D;
    public final RectF D0;
    public ColorStateList E;
    public final PointF E0;
    public CharSequence F;
    public final Path F0;
    public boolean G;
    public final nz7 G0;
    public Drawable H;
    public int H0;
    public ColorStateList I;
    public int I0;
    public float J;
    public int J0;
    public boolean K;
    public int K0;
    public boolean L;
    public int L0;
    public Drawable M;
    public int M0;
    public Drawable N;
    public boolean N0;
    public ColorStateList O;
    public int O0;
    public float P;
    public int P0;
    public CharSequence Q;
    public ColorFilter Q0;
    public boolean R;
    public PorterDuffColorFilter R0;
    public boolean S;
    public ColorStateList S0;
    public Drawable T;
    public PorterDuff.Mode T0;
    public ColorStateList U;
    public int[] U0;
    public rv4 V;
    public boolean V0;
    public rv4 W;
    public ColorStateList W0;
    public float X;
    public WeakReference X0;
    public float Y;
    public TextUtils.TruncateAt Y0;
    public float Z;
    public boolean Z0;
    public int a1;
    public boolean b1;
    public float f0;
    public float v0;
    public float w0;
    public float x0;
    public ColorStateList y;
    public float y0;
    public ColorStateList z;
    public final Context z0;

    /* renamed from: com.google.android.material.chip.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0230a {
        void a();
    }

    public a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.B = -1.0f;
        this.A0 = new Paint(1);
        this.C0 = new Paint.FontMetrics();
        this.D0 = new RectF();
        this.E0 = new PointF();
        this.F0 = new Path();
        this.P0 = 255;
        this.T0 = PorterDuff.Mode.SRC_IN;
        this.X0 = new WeakReference(null);
        P(context);
        this.z0 = context;
        nz7 nz7Var = new nz7(this);
        this.G0 = nz7Var;
        this.F = "";
        nz7Var.e().density = context.getResources().getDisplayMetrics().density;
        this.B0 = null;
        int[] iArr = c1;
        setState(iArr);
        q2(iArr);
        this.Z0 = true;
        if (nl6.a) {
            d1.setTint(-1);
        }
    }

    public static a A0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.z1(attributeSet, i, i2);
        return aVar;
    }

    public static boolean s1(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean w1(ColorStateList colorStateList) {
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public static boolean x1(Drawable drawable) {
        if (drawable != null && drawable.isStateful()) {
            return true;
        }
        return false;
    }

    public static boolean y1(hz7 hz7Var) {
        ColorStateList colorStateList;
        if (hz7Var != null && (colorStateList = hz7Var.a) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public void A1() {
        InterfaceC0230a interfaceC0230a = (InterfaceC0230a) this.X0.get();
        if (interfaceC0230a != null) {
            interfaceC0230a.a();
        }
    }

    public void A2(float f) {
        if (this.Y != f) {
            float r0 = r0();
            this.Y = f;
            float r02 = r0();
            invalidateSelf();
            if (r0 != r02) {
                A1();
            }
        }
    }

    public final void B0(Canvas canvas, Rect rect) {
        if (R2()) {
            q0(rect, this.D0);
            RectF rectF = this.D0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.T.setBounds(0, 0, (int) this.D0.width(), (int) this.D0.height());
            this.T.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B1(int[] r7, int[] r8) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.B1(int[], int[]):boolean");
    }

    public void B2(int i) {
        A2(this.z0.getResources().getDimension(i));
    }

    public final void C0(Canvas canvas, Rect rect) {
        if (!this.b1) {
            this.A0.setColor(this.I0);
            this.A0.setStyle(Paint.Style.FILL);
            this.A0.setColorFilter(q1());
            this.D0.set(rect);
            canvas.drawRoundRect(this.D0, N0(), N0(), this.A0);
        }
    }

    public void C1(boolean z) {
        if (this.R != z) {
            this.R = z;
            float r0 = r0();
            if (!z && this.N0) {
                this.N0 = false;
            }
            float r02 = r0();
            invalidateSelf();
            if (r0 != r02) {
                A1();
            }
        }
    }

    public void C2(int i) {
        this.a1 = i;
    }

    public final void D0(Canvas canvas, Rect rect) {
        if (S2()) {
            q0(rect, this.D0);
            RectF rectF = this.D0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.H.setBounds(0, 0, (int) this.D0.width(), (int) this.D0.height());
            this.H.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    public void D1(int i) {
        C1(this.z0.getResources().getBoolean(i));
    }

    public void D2(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            V2();
            onStateChange(getState());
        }
    }

    public final void E0(Canvas canvas, Rect rect) {
        if (this.D > 0.0f && !this.b1) {
            this.A0.setColor(this.K0);
            this.A0.setStyle(Paint.Style.STROKE);
            if (!this.b1) {
                this.A0.setColorFilter(q1());
            }
            RectF rectF = this.D0;
            float f = this.D;
            rectF.set(rect.left + (f / 2.0f), rect.top + (f / 2.0f), rect.right - (f / 2.0f), rect.bottom - (f / 2.0f));
            float f2 = this.B - (this.D / 2.0f);
            canvas.drawRoundRect(this.D0, f2, f2, this.A0);
        }
    }

    public void E1(Drawable drawable) {
        if (this.T != drawable) {
            float r0 = r0();
            this.T = drawable;
            float r02 = r0();
            U2(this.T);
            p0(this.T);
            invalidateSelf();
            if (r0 != r02) {
                A1();
            }
        }
    }

    public void E2(int i) {
        D2(ln.a(this.z0, i));
    }

    public final void F0(Canvas canvas, Rect rect) {
        if (!this.b1) {
            this.A0.setColor(this.H0);
            this.A0.setStyle(Paint.Style.FILL);
            this.D0.set(rect);
            canvas.drawRoundRect(this.D0, N0(), N0(), this.A0);
        }
    }

    public void F1(int i) {
        E1(ln.b(this.z0, i));
    }

    public void F2(boolean z) {
        this.Z0 = z;
    }

    public final void G0(Canvas canvas, Rect rect) {
        if (T2()) {
            t0(rect, this.D0);
            RectF rectF = this.D0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.M.setBounds(0, 0, (int) this.D0.width(), (int) this.D0.height());
            if (nl6.a) {
                this.N.setBounds(this.M.getBounds());
                this.N.jumpToCurrentState();
                this.N.draw(canvas);
            } else {
                this.M.draw(canvas);
            }
            canvas.translate(-f, -f2);
        }
    }

    public void G1(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (z0()) {
                hw1.o(this.T, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void G2(rv4 rv4Var) {
        this.V = rv4Var;
    }

    public final void H0(Canvas canvas, Rect rect) {
        this.A0.setColor(this.L0);
        this.A0.setStyle(Paint.Style.FILL);
        this.D0.set(rect);
        if (!this.b1) {
            canvas.drawRoundRect(this.D0, N0(), N0(), this.A0);
            return;
        }
        h(new RectF(rect), this.F0);
        super.p(canvas, this.A0, this.F0, u());
    }

    public void H1(int i) {
        G1(ln.a(this.z0, i));
    }

    public void H2(int i) {
        G2(rv4.d(this.z0, i));
    }

    public final void I0(Canvas canvas, Rect rect) {
        Paint paint = this.B0;
        if (paint != null) {
            paint.setColor(iv0.p(ViewCompat.MEASURED_STATE_MASK, 127));
            canvas.drawRect(rect, this.B0);
            if (S2() || R2()) {
                q0(rect, this.D0);
                canvas.drawRect(this.D0, this.B0);
            }
            if (this.F != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.B0);
            }
            if (T2()) {
                t0(rect, this.D0);
                canvas.drawRect(this.D0, this.B0);
            }
            this.B0.setColor(iv0.p(-65536, 127));
            s0(rect, this.D0);
            canvas.drawRect(this.D0, this.B0);
            this.B0.setColor(iv0.p(-16711936, 127));
            u0(rect, this.D0);
            canvas.drawRect(this.D0, this.B0);
        }
    }

    public void I1(int i) {
        J1(this.z0.getResources().getBoolean(i));
    }

    public void I2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.F, charSequence)) {
            this.F = charSequence;
            this.G0.i(true);
            invalidateSelf();
            A1();
        }
    }

    public final void J0(Canvas canvas, Rect rect) {
        boolean z;
        if (this.F != null) {
            Paint.Align y0 = y0(rect, this.E0);
            w0(rect, this.D0);
            if (this.G0.d() != null) {
                this.G0.e().drawableState = getState();
                this.G0.j(this.z0);
            }
            this.G0.e().setTextAlign(y0);
            int i = 0;
            if (Math.round(this.G0.f(m1().toString())) > Math.round(this.D0.width())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.D0);
            }
            CharSequence charSequence = this.F;
            if (z && this.Y0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.G0.e(), this.D0.width(), this.Y0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.E0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.G0.e());
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    public void J1(boolean z) {
        if (this.S != z) {
            boolean R2 = R2();
            this.S = z;
            boolean R22 = R2();
            if (R2 != R22) {
                if (R22) {
                    p0(this.T);
                } else {
                    U2(this.T);
                }
                invalidateSelf();
                A1();
            }
        }
    }

    public void J2(hz7 hz7Var) {
        this.G0.h(hz7Var, this.z0);
    }

    public Drawable K0() {
        return this.T;
    }

    public void K1(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            onStateChange(getState());
        }
    }

    public void K2(int i) {
        J2(new hz7(this.z0, i));
    }

    public ColorStateList L0() {
        return this.U;
    }

    public void L1(int i) {
        K1(ln.a(this.z0, i));
    }

    public void L2(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidateSelf();
            A1();
        }
    }

    public ColorStateList M0() {
        return this.z;
    }

    public void M1(float f) {
        if (this.B != f) {
            this.B = f;
            setShapeAppearanceModel(D().w(f));
        }
    }

    public void M2(int i) {
        L2(this.z0.getResources().getDimension(i));
    }

    public float N0() {
        if (this.b1) {
            return I();
        }
        return this.B;
    }

    public void N1(int i) {
        M1(this.z0.getResources().getDimension(i));
    }

    public void N2(float f) {
        if (this.f0 != f) {
            this.f0 = f;
            invalidateSelf();
            A1();
        }
    }

    public float O0() {
        return this.y0;
    }

    public void O1(float f) {
        if (this.y0 != f) {
            this.y0 = f;
            invalidateSelf();
            A1();
        }
    }

    public void O2(int i) {
        N2(this.z0.getResources().getDimension(i));
    }

    public Drawable P0() {
        Drawable drawable = this.H;
        if (drawable != null) {
            return hw1.q(drawable);
        }
        return null;
    }

    public void P1(int i) {
        O1(this.z0.getResources().getDimension(i));
    }

    public void P2(boolean z) {
        if (this.V0 != z) {
            this.V0 = z;
            V2();
            onStateChange(getState());
        }
    }

    public float Q0() {
        return this.J;
    }

    public void Q1(Drawable drawable) {
        Drawable drawable2;
        Drawable P0 = P0();
        if (P0 != drawable) {
            float r0 = r0();
            if (drawable != null) {
                drawable2 = hw1.r(drawable).mutate();
            } else {
                drawable2 = null;
            }
            this.H = drawable2;
            float r02 = r0();
            U2(P0);
            if (S2()) {
                p0(this.H);
            }
            invalidateSelf();
            if (r0 != r02) {
                A1();
            }
        }
    }

    public boolean Q2() {
        return this.Z0;
    }

    public ColorStateList R0() {
        return this.I;
    }

    public void R1(int i) {
        Q1(ln.b(this.z0, i));
    }

    public final boolean R2() {
        if (this.S && this.T != null && this.N0) {
            return true;
        }
        return false;
    }

    public float S0() {
        return this.A;
    }

    public void S1(float f) {
        if (this.J != f) {
            float r0 = r0();
            this.J = f;
            float r02 = r0();
            invalidateSelf();
            if (r0 != r02) {
                A1();
            }
        }
    }

    public final boolean S2() {
        if (this.G && this.H != null) {
            return true;
        }
        return false;
    }

    public float T0() {
        return this.X;
    }

    public void T1(int i) {
        S1(this.z0.getResources().getDimension(i));
    }

    public final boolean T2() {
        if (this.L && this.M != null) {
            return true;
        }
        return false;
    }

    public ColorStateList U0() {
        return this.C;
    }

    public void U1(ColorStateList colorStateList) {
        this.K = true;
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (S2()) {
                hw1.o(this.H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void U2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public float V0() {
        return this.D;
    }

    public void V1(int i) {
        U1(ln.a(this.z0, i));
    }

    public final void V2() {
        ColorStateList colorStateList;
        if (this.V0) {
            colorStateList = nl6.d(this.E);
        } else {
            colorStateList = null;
        }
        this.W0 = colorStateList;
    }

    public Drawable W0() {
        Drawable drawable = this.M;
        if (drawable != null) {
            return hw1.q(drawable);
        }
        return null;
    }

    public void W1(int i) {
        X1(this.z0.getResources().getBoolean(i));
    }

    public final void W2() {
        this.N = new RippleDrawable(nl6.d(k1()), this.M, d1);
    }

    public CharSequence X0() {
        return this.Q;
    }

    public void X1(boolean z) {
        if (this.G != z) {
            boolean S2 = S2();
            this.G = z;
            boolean S22 = S2();
            if (S2 != S22) {
                if (S22) {
                    p0(this.H);
                } else {
                    U2(this.H);
                }
                invalidateSelf();
                A1();
            }
        }
    }

    public float Y0() {
        return this.x0;
    }

    public void Y1(float f) {
        if (this.A != f) {
            this.A = f;
            invalidateSelf();
            A1();
        }
    }

    public float Z0() {
        return this.P;
    }

    public void Z1(int i) {
        Y1(this.z0.getResources().getDimension(i));
    }

    @Override // o.nz7.b
    public void a() {
        A1();
        invalidateSelf();
    }

    public float a1() {
        return this.w0;
    }

    public void a2(float f) {
        if (this.X != f) {
            this.X = f;
            invalidateSelf();
            A1();
        }
    }

    public int[] b1() {
        return this.U0;
    }

    public void b2(int i) {
        a2(this.z0.getResources().getDimension(i));
    }

    public ColorStateList c1() {
        return this.O;
    }

    public void c2(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (this.b1) {
                k0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void d1(RectF rectF) {
        u0(getBounds(), rectF);
    }

    public void d2(int i) {
        c2(ln.a(this.z0, i));
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i2 = this.P0;
            if (i2 < 255) {
                i = rh0.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
            } else {
                i = 0;
            }
            F0(canvas, bounds);
            C0(canvas, bounds);
            if (this.b1) {
                super.draw(canvas);
            }
            E0(canvas, bounds);
            H0(canvas, bounds);
            D0(canvas, bounds);
            B0(canvas, bounds);
            if (this.Z0) {
                J0(canvas, bounds);
            }
            G0(canvas, bounds);
            I0(canvas, bounds);
            if (this.P0 < 255) {
                canvas.restoreToCount(i);
            }
        }
    }

    public final float e1() {
        Drawable drawable;
        if (this.N0) {
            drawable = this.T;
        } else {
            drawable = this.H;
        }
        float f = this.J;
        if (f <= 0.0f && drawable != null) {
            f = (float) Math.ceil(cv8.c(this.z0, 24));
            if (drawable.getIntrinsicHeight() <= f) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f;
    }

    public void e2(float f) {
        if (this.D != f) {
            this.D = f;
            this.A0.setStrokeWidth(f);
            if (this.b1) {
                super.l0(f);
            }
            invalidateSelf();
        }
    }

    public final float f1() {
        Drawable drawable;
        if (this.N0) {
            drawable = this.T;
        } else {
            drawable = this.H;
        }
        float f = this.J;
        if (f <= 0.0f && drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return f;
    }

    public void f2(int i) {
        e2(this.z0.getResources().getDimension(i));
    }

    public TextUtils.TruncateAt g1() {
        return this.Y0;
    }

    public final void g2(ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.P0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.Q0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.A;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.X + r0() + this.f0 + this.G0.f(m1().toString()) + this.v0 + v0() + this.y0), this.a1);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.b1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.B);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.B);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public rv4 h1() {
        return this.W;
    }

    public void h2(Drawable drawable) {
        Drawable drawable2;
        Drawable W0 = W0();
        if (W0 != drawable) {
            float v0 = v0();
            if (drawable != null) {
                drawable2 = hw1.r(drawable).mutate();
            } else {
                drawable2 = null;
            }
            this.M = drawable2;
            if (nl6.a) {
                W2();
            }
            float v02 = v0();
            U2(W0);
            if (T2()) {
                p0(this.M);
            }
            invalidateSelf();
            if (v0 != v02) {
                A1();
            }
        }
    }

    public float i1() {
        return this.Z;
    }

    public void i2(CharSequence charSequence) {
        if (this.Q != charSequence) {
            this.Q = r90.c().h(charSequence);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!w1(this.y) && !w1(this.z) && !w1(this.C) && ((!this.V0 || !w1(this.W0)) && !y1(this.G0.d()) && !z0() && !x1(this.H) && !x1(this.T) && !w1(this.S0))) {
            return false;
        }
        return true;
    }

    public float j1() {
        return this.Y;
    }

    public void j2(float f) {
        if (this.x0 != f) {
            this.x0 = f;
            invalidateSelf();
            if (T2()) {
                A1();
            }
        }
    }

    public ColorStateList k1() {
        return this.E;
    }

    public void k2(int i) {
        j2(this.z0.getResources().getDimension(i));
    }

    public rv4 l1() {
        return this.V;
    }

    public void l2(int i) {
        h2(ln.b(this.z0, i));
    }

    public CharSequence m1() {
        return this.F;
    }

    public void m2(float f) {
        if (this.P != f) {
            this.P = f;
            invalidateSelf();
            if (T2()) {
                A1();
            }
        }
    }

    public hz7 n1() {
        return this.G0.d();
    }

    public void n2(int i) {
        m2(this.z0.getResources().getDimension(i));
    }

    public float o1() {
        return this.v0;
    }

    public void o2(float f) {
        if (this.w0 != f) {
            this.w0 = f;
            invalidateSelf();
            if (T2()) {
                A1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (S2()) {
            onLayoutDirectionChanged |= hw1.m(this.H, i);
        }
        if (R2()) {
            onLayoutDirectionChanged |= hw1.m(this.T, i);
        }
        if (T2()) {
            onLayoutDirectionChanged |= hw1.m(this.M, i);
        }
        if (onLayoutDirectionChanged) {
            invalidateSelf();
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (S2()) {
            onLevelChange |= this.H.setLevel(i);
        }
        if (R2()) {
            onLevelChange |= this.T.setLevel(i);
        }
        if (T2()) {
            onLevelChange |= this.M.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, o.nz7.b
    public boolean onStateChange(int[] iArr) {
        if (this.b1) {
            super.onStateChange(iArr);
        }
        return B1(iArr, b1());
    }

    public final void p0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        hw1.m(drawable, hw1.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.M) {
            if (drawable.isStateful()) {
                drawable.setState(b1());
            }
            hw1.o(drawable, this.O);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.H;
        if (drawable == drawable2 && this.K) {
            hw1.o(drawable2, this.I);
        }
    }

    public float p1() {
        return this.f0;
    }

    public void p2(int i) {
        o2(this.z0.getResources().getDimension(i));
    }

    public final void q0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (S2() || R2()) {
            float f = this.X + this.Y;
            float f1 = f1();
            if (hw1.f(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + f1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - f1;
            }
            float e1 = e1();
            float exactCenterY = rect.exactCenterY() - (e1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + e1;
        }
    }

    public final ColorFilter q1() {
        ColorFilter colorFilter = this.Q0;
        if (colorFilter == null) {
            return this.R0;
        }
        return colorFilter;
    }

    public boolean q2(int[] iArr) {
        if (!Arrays.equals(this.U0, iArr)) {
            this.U0 = iArr;
            if (T2()) {
                return B1(getState(), iArr);
            }
            return false;
        }
        return false;
    }

    public float r0() {
        if (!S2() && !R2()) {
            return 0.0f;
        }
        return this.Y + f1() + this.Z;
    }

    public boolean r1() {
        return this.V0;
    }

    public void r2(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (T2()) {
                hw1.o(this.M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void s0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (T2()) {
            float f = this.y0 + this.x0 + this.P + this.w0 + this.v0;
            if (hw1.f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    public void s2(int i) {
        r2(ln.a(this.z0, i));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.P0 != i) {
            this.P0 = i;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.Q0 != colorFilter) {
            this.Q0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.S0 != colorStateList) {
            this.S0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.T0 != mode) {
            this.T0 = mode;
            this.R0 = gx1.b(this, this.S0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (S2()) {
            visible |= this.H.setVisible(z, z2);
        }
        if (R2()) {
            visible |= this.T.setVisible(z, z2);
        }
        if (T2()) {
            visible |= this.M.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void t0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T2()) {
            float f = this.y0 + this.x0;
            if (hw1.f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.P;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.P;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.P;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    public boolean t1() {
        return this.R;
    }

    public void t2(boolean z) {
        if (this.L != z) {
            boolean T2 = T2();
            this.L = z;
            boolean T22 = T2();
            if (T2 != T22) {
                if (T22) {
                    p0(this.M);
                } else {
                    U2(this.M);
                }
                invalidateSelf();
                A1();
            }
        }
    }

    public final void u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T2()) {
            float f = this.y0 + this.x0 + this.P + this.w0 + this.v0;
            if (hw1.f(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public boolean u1() {
        return x1(this.M);
    }

    public void u2(InterfaceC0230a interfaceC0230a) {
        this.X0 = new WeakReference(interfaceC0230a);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public float v0() {
        if (T2()) {
            return this.w0 + this.P + this.x0;
        }
        return 0.0f;
    }

    public boolean v1() {
        return this.L;
    }

    public void v2(TextUtils.TruncateAt truncateAt) {
        this.Y0 = truncateAt;
    }

    public final void w0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.F != null) {
            float r0 = this.X + r0() + this.f0;
            float v0 = this.y0 + v0() + this.v0;
            if (hw1.f(this) == 0) {
                rectF.left = rect.left + r0;
                rectF.right = rect.right - v0;
            } else {
                rectF.left = rect.left + v0;
                rectF.right = rect.right - r0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public void w2(rv4 rv4Var) {
        this.W = rv4Var;
    }

    public final float x0() {
        this.G0.e().getFontMetrics(this.C0);
        Paint.FontMetrics fontMetrics = this.C0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    public void x2(int i) {
        w2(rv4.d(this.z0, i));
    }

    public Paint.Align y0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.F != null) {
            float r0 = this.X + r0() + this.f0;
            if (hw1.f(this) == 0) {
                pointF.x = rect.left + r0;
            } else {
                pointF.x = rect.right - r0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - x0();
        }
        return align;
    }

    public void y2(float f) {
        if (this.Z != f) {
            float r0 = r0();
            this.Z = f;
            float r02 = r0();
            invalidateSelf();
            if (r0 != r02) {
                A1();
            }
        }
    }

    public final boolean z0() {
        if (this.S && this.T != null && this.R) {
            return true;
        }
        return false;
    }

    public final void z1(AttributeSet attributeSet, int i, int i2) {
        TypedArray h = t08.h(this.z0, attributeSet, R$styleable.Chip, i, i2, new int[0]);
        this.b1 = h.hasValue(R$styleable.Chip_shapeAppearance);
        g2(xi4.a(this.z0, h, R$styleable.Chip_chipSurfaceColor));
        K1(xi4.a(this.z0, h, R$styleable.Chip_chipBackgroundColor));
        Y1(h.getDimension(R$styleable.Chip_chipMinHeight, 0.0f));
        int i3 = R$styleable.Chip_chipCornerRadius;
        if (h.hasValue(i3)) {
            M1(h.getDimension(i3, 0.0f));
        }
        c2(xi4.a(this.z0, h, R$styleable.Chip_chipStrokeColor));
        e2(h.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        D2(xi4.a(this.z0, h, R$styleable.Chip_rippleColor));
        I2(h.getText(R$styleable.Chip_android_text));
        hz7 f = xi4.f(this.z0, h, R$styleable.Chip_android_textAppearance);
        f.n = h.getDimension(R$styleable.Chip_android_textSize, f.n);
        J2(f);
        int i4 = h.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    v2(TextUtils.TruncateAt.END);
                }
            } else {
                v2(TextUtils.TruncateAt.MIDDLE);
            }
        } else {
            v2(TextUtils.TruncateAt.START);
        }
        X1(h.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            X1(h.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        Q1(xi4.d(this.z0, h, R$styleable.Chip_chipIcon));
        int i5 = R$styleable.Chip_chipIconTint;
        if (h.hasValue(i5)) {
            U1(xi4.a(this.z0, h, i5));
        }
        S1(h.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        t2(h.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            t2(h.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        h2(xi4.d(this.z0, h, R$styleable.Chip_closeIcon));
        r2(xi4.a(this.z0, h, R$styleable.Chip_closeIconTint));
        m2(h.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        C1(h.getBoolean(R$styleable.Chip_android_checkable, false));
        J1(h.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            J1(h.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        E1(xi4.d(this.z0, h, R$styleable.Chip_checkedIcon));
        int i6 = R$styleable.Chip_checkedIconTint;
        if (h.hasValue(i6)) {
            G1(xi4.a(this.z0, h, i6));
        }
        G2(rv4.c(this.z0, h, R$styleable.Chip_showMotionSpec));
        w2(rv4.c(this.z0, h, R$styleable.Chip_hideMotionSpec));
        a2(h.getDimension(R$styleable.Chip_chipStartPadding, 0.0f));
        A2(h.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        y2(h.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        N2(h.getDimension(R$styleable.Chip_textStartPadding, 0.0f));
        L2(h.getDimension(R$styleable.Chip_textEndPadding, 0.0f));
        o2(h.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        j2(h.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        O1(h.getDimension(R$styleable.Chip_chipEndPadding, 0.0f));
        C2(h.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        h.recycle();
    }

    public void z2(int i) {
        y2(this.z0.getResources().getDimension(i));
    }
}
