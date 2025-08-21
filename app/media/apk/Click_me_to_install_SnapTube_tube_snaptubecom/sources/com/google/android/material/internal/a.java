package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import o.dj4;
import o.e26;
import o.fh0;
import o.hz7;
import o.lz7;
import o.mz7;
import o.nj;
import o.pz2;
/* loaded from: classes2.dex */
public final class a {
    public static final boolean j0 = false;
    public static final Paint k0 = null;
    public fh0 A;
    public CharSequence B;
    public CharSequence C;
    public boolean D;
    public boolean F;
    public Bitmap G;
    public Paint H;
    public float I;
    public float J;
    public int[] K;
    public boolean L;
    public final TextPaint M;
    public final TextPaint N;
    public TimeInterpolator O;
    public TimeInterpolator P;
    public float Q;
    public float R;
    public float S;
    public ColorStateList T;
    public float U;
    public float V;
    public float W;
    public ColorStateList X;
    public float Y;
    public float Z;
    public final View a;
    public StaticLayout a0;
    public boolean b;
    public float b0;
    public float c;
    public float c0;
    public boolean d;
    public float d0;
    public float e;
    public CharSequence e0;
    public float f;
    public int g;
    public final Rect h;
    public final Rect i;
    public final RectF j;

    /* renamed from: o  reason: collision with root package name */
    public ColorStateList f248o;
    public ColorStateList p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public Typeface w;
    public Typeface x;
    public Typeface y;
    public fh0 z;
    public int k = 16;
    public int l = 16;
    public float m = 15.0f;
    public float n = 15.0f;
    public boolean E = true;
    public int f0 = 1;
    public float g0 = 0.0f;
    public float h0 = 1.0f;
    public int i0 = StaticLayoutBuilderCompat.n;

    /* renamed from: com.google.android.material.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0235a implements fh0.a {
        public C0235a() {
        }

        @Override // o.fh0.a
        public void a(Typeface typeface) {
            a.this.d0(typeface);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements fh0.a {
        public b() {
        }

        @Override // o.fh0.a
        public void a(Typeface typeface) {
            a.this.n0(typeface);
        }
    }

    public a(View view) {
        this.a = view;
        TextPaint textPaint = new TextPaint(129);
        this.M = textPaint;
        this.N = new TextPaint(textPaint);
        this.i = new Rect();
        this.h = new Rect();
        this.j = new RectF();
        this.f = f();
    }

    public static boolean O(float f, float f2) {
        if (Math.abs(f - f2) < 0.001f) {
            return true;
        }
        return false;
    }

    public static float S(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return nj.a(f, f2, f3);
    }

    public static boolean W(Rect rect, int i, int i2, int i3, int i4) {
        if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
            return true;
        }
        return false;
    }

    public static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    public int A() {
        return this.k;
    }

    public void A0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.B, charSequence)) {
            this.B = charSequence;
            this.C = null;
            k();
            U();
        }
    }

    public float B() {
        M(this.N);
        return -this.N.ascent();
    }

    public void B0(TimeInterpolator timeInterpolator) {
        this.P = timeInterpolator;
        U();
    }

    public Typeface C() {
        Typeface typeface = this.x;
        if (typeface == null) {
            return Typeface.DEFAULT;
        }
        return typeface;
    }

    public void C0(Typeface typeface) {
        boolean e0 = e0(typeface);
        boolean o0 = o0(typeface);
        if (e0 || o0) {
            U();
        }
    }

    public float D() {
        return this.c;
    }

    public final boolean D0() {
        if (this.f0 > 1 && ((!this.D || this.d) && !this.F)) {
            return true;
        }
        return false;
    }

    public float E() {
        return this.f;
    }

    public int F() {
        return this.i0;
    }

    public int G() {
        StaticLayout staticLayout = this.a0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float H() {
        return this.a0.getSpacingAdd();
    }

    public float I() {
        return this.a0.getSpacingMultiplier();
    }

    public int J() {
        return this.f0;
    }

    public CharSequence K() {
        return this.B;
    }

    public final void L(TextPaint textPaint) {
        textPaint.setTextSize(this.n);
        textPaint.setTypeface(this.w);
        textPaint.setLetterSpacing(this.Y);
    }

    public final void M(TextPaint textPaint) {
        textPaint.setTextSize(this.m);
        textPaint.setTypeface(this.x);
        textPaint.setLetterSpacing(this.Z);
    }

    public final void N(float f) {
        Rect rect;
        if (this.d) {
            RectF rectF = this.j;
            if (f < this.f) {
                rect = this.h;
            } else {
                rect = this.i;
            }
            rectF.set(rect);
            return;
        }
        this.j.left = S(this.h.left, this.i.left, f, this.O);
        this.j.top = S(this.q, this.r, f, this.O);
        this.j.right = S(this.h.right, this.i.right, f, this.O);
        this.j.bottom = S(this.h.bottom, this.i.bottom, f, this.O);
    }

    public final boolean P() {
        if (ViewCompat.getLayoutDirection(this.a) == 1) {
            return true;
        }
        return false;
    }

    public final boolean Q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.p;
        if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f248o) != null && colorStateList.isStateful())) {
            return true;
        }
        return false;
    }

    public final boolean R(CharSequence charSequence, boolean z) {
        lz7 lz7Var;
        if (z) {
            lz7Var = mz7.d;
        } else {
            lz7Var = mz7.c;
        }
        return lz7Var.a(charSequence, 0, charSequence.length());
    }

    public void T() {
        boolean z;
        if (this.i.width() > 0 && this.i.height() > 0 && this.h.width() > 0 && this.h.height() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
    }

    public void U() {
        V(false);
    }

    public void V(boolean z) {
        if ((this.a.getHeight() > 0 && this.a.getWidth() > 0) || z) {
            b(z);
            d();
        }
    }

    public void X(int i, int i2, int i3, int i4) {
        if (!W(this.i, i, i2, i3, i4)) {
            this.i.set(i, i2, i3, i4);
            this.L = true;
            T();
        }
    }

    public void Y(Rect rect) {
        X(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void Z(int i) {
        hz7 hz7Var = new hz7(this.a.getContext(), i);
        ColorStateList colorStateList = hz7Var.a;
        if (colorStateList != null) {
            this.p = colorStateList;
        }
        float f = hz7Var.n;
        if (f != 0.0f) {
            this.n = f;
        }
        ColorStateList colorStateList2 = hz7Var.d;
        if (colorStateList2 != null) {
            this.T = colorStateList2;
        }
        this.R = hz7Var.i;
        this.S = hz7Var.j;
        this.Q = hz7Var.k;
        this.Y = hz7Var.m;
        fh0 fh0Var = this.A;
        if (fh0Var != null) {
            fh0Var.c();
        }
        this.A = new fh0(new C0235a(), hz7Var.e());
        hz7Var.h(this.a.getContext(), this.A);
        U();
    }

    public final void a0(float f) {
        this.b0 = f;
        ViewCompat.postInvalidateOnAnimation(this.a);
    }

    public final void b(boolean z) {
        float f;
        float f2;
        float f3;
        StaticLayout staticLayout;
        float f4 = this.J;
        j(this.n, z);
        CharSequence charSequence = this.C;
        if (charSequence != null && (staticLayout = this.a0) != null) {
            this.e0 = TextUtils.ellipsize(charSequence, this.M, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.e0;
        float f5 = 0.0f;
        if (charSequence2 != null) {
            f = this.M.measureText(charSequence2, 0, charSequence2.length());
        } else {
            f = 0.0f;
        }
        int b2 = pz2.b(this.l, this.D ? 1 : 0);
        int i = b2 & 112;
        if (i != 48) {
            if (i != 80) {
                this.r = this.i.centerY() - ((this.M.descent() - this.M.ascent()) / 2.0f);
            } else {
                this.r = this.i.bottom + this.M.ascent();
            }
        } else {
            this.r = this.i.top;
        }
        int i2 = b2 & 8388615;
        if (i2 != 1) {
            if (i2 != 5) {
                this.t = this.i.left;
            } else {
                this.t = this.i.right - f;
            }
        } else {
            this.t = this.i.centerX() - (f / 2.0f);
        }
        j(this.m, z);
        StaticLayout staticLayout2 = this.a0;
        if (staticLayout2 != null) {
            f2 = staticLayout2.getHeight();
        } else {
            f2 = 0.0f;
        }
        CharSequence charSequence3 = this.C;
        if (charSequence3 != null) {
            f3 = this.M.measureText(charSequence3, 0, charSequence3.length());
        } else {
            f3 = 0.0f;
        }
        StaticLayout staticLayout3 = this.a0;
        if (staticLayout3 != null && this.f0 > 1) {
            f3 = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.a0;
        if (staticLayout4 != null) {
            if (this.f0 > 1) {
                f5 = staticLayout4.getLineStart(0);
            } else {
                f5 = staticLayout4.getLineLeft(0);
            }
        }
        this.d0 = f5;
        int b3 = pz2.b(this.k, this.D ? 1 : 0);
        int i3 = b3 & 112;
        if (i3 != 48) {
            if (i3 != 80) {
                this.q = this.h.centerY() - (f2 / 2.0f);
            } else {
                this.q = (this.h.bottom - f2) + this.M.descent();
            }
        } else {
            this.q = this.h.top;
        }
        int i4 = b3 & 8388615;
        if (i4 != 1) {
            if (i4 != 5) {
                this.s = this.h.left;
            } else {
                this.s = this.h.right - f3;
            }
        } else {
            this.s = this.h.centerX() - (f3 / 2.0f);
        }
        k();
        t0(f4);
    }

    public void b0(ColorStateList colorStateList) {
        if (this.p != colorStateList) {
            this.p = colorStateList;
            U();
        }
    }

    public float c() {
        if (this.B == null) {
            return 0.0f;
        }
        L(this.N);
        TextPaint textPaint = this.N;
        CharSequence charSequence = this.B;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public void c0(int i) {
        if (this.l != i) {
            this.l = i;
            U();
        }
    }

    public final void d() {
        h(this.c);
    }

    public void d0(Typeface typeface) {
        if (e0(typeface)) {
            U();
        }
    }

    public final float e(float f) {
        float f2 = this.f;
        if (f <= f2) {
            return nj.b(1.0f, 0.0f, this.e, f2, f);
        }
        return nj.b(0.0f, 1.0f, f2, 1.0f, f);
    }

    public final boolean e0(Typeface typeface) {
        fh0 fh0Var = this.A;
        if (fh0Var != null) {
            fh0Var.c();
        }
        if (this.w != typeface) {
            this.w = typeface;
            return true;
        }
        return false;
    }

    public final float f() {
        float f = this.e;
        return f + ((1.0f - f) * 0.5f);
    }

    public void f0(int i) {
        this.g = i;
    }

    public final boolean g(CharSequence charSequence) {
        boolean P = P();
        if (this.E) {
            return R(charSequence, P);
        }
        return P;
    }

    public void g0(int i, int i2, int i3, int i4) {
        if (!W(this.h, i, i2, i3, i4)) {
            this.h.set(i, i2, i3, i4);
            this.L = true;
            T();
        }
    }

    public final void h(float f) {
        float f2;
        N(f);
        if (this.d) {
            if (f < this.f) {
                this.u = this.s;
                this.v = this.q;
                t0(this.m);
                f2 = 0.0f;
            } else {
                this.u = this.t;
                this.v = this.r - Math.max(0, this.g);
                t0(this.n);
                f2 = 1.0f;
            }
        } else {
            this.u = S(this.s, this.t, f, this.O);
            this.v = S(this.q, this.r, f, this.O);
            t0(S(this.m, this.n, f, this.P));
            f2 = f;
        }
        TimeInterpolator timeInterpolator = nj.b;
        a0(1.0f - S(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        j0(S(1.0f, 0.0f, f, timeInterpolator));
        if (this.p != this.f248o) {
            this.M.setColor(a(y(), w(), f2));
        } else {
            this.M.setColor(w());
        }
        float f3 = this.Y;
        float f4 = this.Z;
        if (f3 != f4) {
            this.M.setLetterSpacing(S(f4, f3, f, timeInterpolator));
        } else {
            this.M.setLetterSpacing(f3);
        }
        this.M.setShadowLayer(S(this.U, this.Q, f, null), S(this.V, this.R, f, null), S(this.W, this.S, f, null), a(x(this.X), x(this.T), f));
        if (this.d) {
            this.M.setAlpha((int) (e(f) * 255.0f));
        }
        ViewCompat.postInvalidateOnAnimation(this.a);
    }

    public void h0(Rect rect) {
        g0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void i(float f) {
        j(f, false);
    }

    public void i0(int i) {
        hz7 hz7Var = new hz7(this.a.getContext(), i);
        ColorStateList colorStateList = hz7Var.a;
        if (colorStateList != null) {
            this.f248o = colorStateList;
        }
        float f = hz7Var.n;
        if (f != 0.0f) {
            this.m = f;
        }
        ColorStateList colorStateList2 = hz7Var.d;
        if (colorStateList2 != null) {
            this.X = colorStateList2;
        }
        this.V = hz7Var.i;
        this.W = hz7Var.j;
        this.U = hz7Var.k;
        this.Z = hz7Var.m;
        fh0 fh0Var = this.z;
        if (fh0Var != null) {
            fh0Var.c();
        }
        this.z = new fh0(new b(), hz7Var.e());
        hz7Var.h(this.a.getContext(), this.z);
        U();
    }

    public final void j(float f, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        if (this.B == null) {
            return;
        }
        float width = this.i.width();
        float width2 = this.h.width();
        boolean z4 = false;
        int i = 1;
        if (O(f, this.n)) {
            f2 = this.n;
            this.I = 1.0f;
            Typeface typeface = this.y;
            Typeface typeface2 = this.w;
            if (typeface != typeface2) {
                this.y = typeface2;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            float f3 = this.m;
            Typeface typeface3 = this.y;
            Typeface typeface4 = this.x;
            if (typeface3 != typeface4) {
                this.y = typeface4;
                z2 = true;
            } else {
                z2 = false;
            }
            if (O(f, f3)) {
                this.I = 1.0f;
            } else {
                this.I = f / this.m;
            }
            float f4 = this.n / this.m;
            float f5 = width2 * f4;
            if (z || f5 <= width) {
                width = width2;
            } else {
                width = Math.min(width / f4, width2);
            }
            f2 = f3;
            z3 = z2;
        }
        if (width > 0.0f) {
            if (this.J == f2 && !this.L && !z3) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.J = f2;
            this.L = false;
        }
        if (this.C == null || z3) {
            this.M.setTextSize(this.J);
            this.M.setTypeface(this.y);
            TextPaint textPaint = this.M;
            if (this.I != 1.0f) {
                z4 = true;
            }
            textPaint.setLinearText(z4);
            this.D = g(this.B);
            if (D0()) {
                i = this.f0;
            }
            StaticLayout l = l(i, width, this.D);
            this.a0 = l;
            this.C = l.getText();
        }
    }

    public final void j0(float f) {
        this.c0 = f;
        ViewCompat.postInvalidateOnAnimation(this.a);
    }

    public final void k() {
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    public void k0(ColorStateList colorStateList) {
        if (this.f248o != colorStateList) {
            this.f248o = colorStateList;
            U();
        }
    }

    public final StaticLayout l(int i, float f, boolean z) {
        StaticLayout staticLayout;
        try {
            staticLayout = StaticLayoutBuilderCompat.c(this.B, this.M, (int) f).e(TextUtils.TruncateAt.END).h(z).d(Layout.Alignment.ALIGN_NORMAL).g(false).j(i).i(this.g0, this.h0).f(this.i0).a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e) {
            Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
            staticLayout = null;
        }
        return (StaticLayout) e26.g(staticLayout);
    }

    public void l0(int i) {
        if (this.k != i) {
            this.k = i;
            U();
        }
    }

    public void m(Canvas canvas) {
        float lineLeft;
        int save = canvas.save();
        if (this.C != null && this.b) {
            boolean z = true;
            if (this.f0 > 1) {
                lineLeft = this.a0.getLineStart(0);
            } else {
                lineLeft = this.a0.getLineLeft(0);
            }
            float f = (this.u + lineLeft) - (this.d0 * 2.0f);
            this.M.setTextSize(this.J);
            float f2 = this.u;
            float f3 = this.v;
            z = (!this.F || this.G == null) ? false : false;
            float f4 = this.I;
            if (f4 != 1.0f && !this.d) {
                canvas.scale(f4, f4, f2, f3);
            }
            if (z) {
                canvas.drawBitmap(this.G, f2, f3, this.H);
                canvas.restoreToCount(save);
                return;
            }
            if (D0() && (!this.d || this.c > this.f)) {
                n(canvas, f, f3);
            } else {
                canvas.translate(f2, f3);
                this.a0.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    public void m0(float f) {
        if (this.m != f) {
            this.m = f;
            U();
        }
    }

    public final void n(Canvas canvas, float f, float f2) {
        int alpha = this.M.getAlpha();
        canvas.translate(f, f2);
        float f3 = alpha;
        this.M.setAlpha((int) (this.c0 * f3));
        this.a0.draw(canvas);
        this.M.setAlpha((int) (this.b0 * f3));
        int lineBaseline = this.a0.getLineBaseline(0);
        CharSequence charSequence = this.e0;
        float f4 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.M);
        if (!this.d) {
            String trim = this.e0.toString().trim();
            if (trim.endsWith("…")) {
                trim = trim.substring(0, trim.length() - 1);
            }
            String str = trim;
            this.M.setAlpha(alpha);
            canvas.drawText(str, 0, Math.min(this.a0.getLineEnd(0), str.length()), 0.0f, f4, (Paint) this.M);
        }
    }

    public void n0(Typeface typeface) {
        if (o0(typeface)) {
            U();
        }
    }

    public final void o() {
        if (this.G == null && !this.h.isEmpty() && !TextUtils.isEmpty(this.C)) {
            h(0.0f);
            int width = this.a0.getWidth();
            int height = this.a0.getHeight();
            if (width > 0 && height > 0) {
                this.G = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.a0.draw(new Canvas(this.G));
                if (this.H == null) {
                    this.H = new Paint(3);
                }
            }
        }
    }

    public final boolean o0(Typeface typeface) {
        fh0 fh0Var = this.z;
        if (fh0Var != null) {
            fh0Var.c();
        }
        if (this.x != typeface) {
            this.x = typeface;
            return true;
        }
        return false;
    }

    public void p(RectF rectF, int i, int i2) {
        this.D = g(this.B);
        rectF.left = t(i, i2);
        rectF.top = this.i.top;
        rectF.right = u(rectF, i, i2);
        rectF.bottom = this.i.top + s();
    }

    public void p0(float f) {
        float a = dj4.a(f, 0.0f, 1.0f);
        if (a != this.c) {
            this.c = a;
            d();
        }
    }

    public ColorStateList q() {
        return this.p;
    }

    public void q0(boolean z) {
        this.d = z;
    }

    public int r() {
        return this.l;
    }

    public void r0(float f) {
        this.e = f;
        this.f = f();
    }

    public float s() {
        L(this.N);
        return -this.N.ascent();
    }

    public void s0(int i) {
        this.i0 = i;
    }

    public final float t(int i, int i2) {
        if (i2 != 17 && (i2 & 7) != 1) {
            if ((i2 & 8388613) != 8388613 && (i2 & 5) != 5) {
                if (this.D) {
                    return this.i.right - c();
                }
                return this.i.left;
            } else if (this.D) {
                return this.i.left;
            } else {
                return this.i.right - c();
            }
        }
        return (i / 2.0f) - (c() / 2.0f);
    }

    public final void t0(float f) {
        boolean z;
        i(f);
        if (j0 && this.I != 1.0f) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
        if (z) {
            o();
        }
        ViewCompat.postInvalidateOnAnimation(this.a);
    }

    public final float u(RectF rectF, int i, int i2) {
        if (i2 != 17 && (i2 & 7) != 1) {
            if ((i2 & 8388613) != 8388613 && (i2 & 5) != 5) {
                if (this.D) {
                    return this.i.right;
                }
                return rectF.left + c();
            } else if (this.D) {
                return rectF.left + c();
            } else {
                return this.i.right;
            }
        }
        return (i / 2.0f) + (c() / 2.0f);
    }

    public void u0(float f) {
        this.g0 = f;
    }

    public Typeface v() {
        Typeface typeface = this.w;
        if (typeface == null) {
            return Typeface.DEFAULT;
        }
        return typeface;
    }

    public void v0(float f) {
        this.h0 = f;
    }

    public int w() {
        return x(this.p);
    }

    public void w0(int i) {
        if (i != this.f0) {
            this.f0 = i;
            k();
            U();
        }
    }

    public final int x(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.K;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    public void x0(TimeInterpolator timeInterpolator) {
        this.O = timeInterpolator;
        U();
    }

    public final int y() {
        return x(this.f248o);
    }

    public void y0(boolean z) {
        this.E = z;
    }

    public float z() {
        M(this.N);
        return (-this.N.ascent()) + this.N.descent();
    }

    public final boolean z0(int[] iArr) {
        this.K = iArr;
        if (Q()) {
            U();
            return true;
        }
        return false;
    }
}
