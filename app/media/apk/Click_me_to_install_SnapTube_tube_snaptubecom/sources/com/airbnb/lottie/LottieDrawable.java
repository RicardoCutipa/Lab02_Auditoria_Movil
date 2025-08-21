package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.airbnb.lottie.LottieDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o.ae4;
import o.ap2;
import o.be4;
import o.bu4;
import o.co5;
import o.cz3;
import o.gy3;
import o.ib4;
import o.ki3;
import o.ki4;
import o.kz7;
import o.li3;
import o.pc4;
import o.rd4;
import o.u04;
import o.wd4;
import o.yy3;
import o.zo2;
/* loaded from: classes.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public Rect A;
    public RectF B;
    public Paint C;
    public Rect D;
    public Rect E;
    public RectF F;
    public RectF G;
    public Matrix H;
    public Matrix I;
    public boolean J;
    public pc4 a;
    public final ae4 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public OnVisibleAction f;
    public final ArrayList g;
    public final ValueAnimator.AnimatorUpdateListener h;
    public li3 i;
    public String j;
    public ap2 k;
    public zo2 l;
    public kz7 m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f71o;
    public boolean p;
    public com.airbnb.lottie.model.layer.b q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public RenderMode v;
    public boolean w;
    public final Matrix x;
    public Bitmap y;
    public Canvas z;

    /* loaded from: classes.dex */
    public enum OnVisibleAction {
        NONE,
        PLAY,
        RESUME
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RepeatMode {
    }

    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (LottieDrawable.this.q != null) {
                LottieDrawable.this.q.M(LottieDrawable.this.b.i());
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(pc4 pc4Var);
    }

    public LottieDrawable() {
        ae4 ae4Var = new ae4();
        this.b = ae4Var;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = OnVisibleAction.NONE;
        this.g = new ArrayList();
        a aVar = new a();
        this.h = aVar;
        this.f71o = false;
        this.p = true;
        this.r = 255;
        this.v = RenderMode.AUTOMATIC;
        this.w = false;
        this.x = new Matrix();
        this.J = false;
        ae4Var.addUpdateListener(aVar);
    }

    public final void A(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void A0(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    public final void B(Canvas canvas) {
        com.airbnb.lottie.model.layer.b bVar = this.q;
        pc4 pc4Var = this.a;
        if (bVar != null && pc4Var != null) {
            this.x.reset();
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                float height = bounds.height() / pc4Var.b().height();
                this.x.preScale(bounds.width() / pc4Var.b().width(), height);
            }
            bVar.h(canvas, this.x, this.r);
        }
    }

    public void B0(boolean z) {
        this.u = z;
    }

    public void C(boolean z) {
        if (this.n == z) {
            return;
        }
        this.n = z;
        if (this.a != null) {
            v();
        }
    }

    public void C0(boolean z) {
        if (z != this.p) {
            this.p = z;
            com.airbnb.lottie.model.layer.b bVar = this.q;
            if (bVar != null) {
                bVar.P(z);
            }
            invalidateSelf();
        }
    }

    public boolean D() {
        return this.n;
    }

    public boolean D0(pc4 pc4Var) {
        if (this.a == pc4Var) {
            return false;
        }
        this.J = true;
        x();
        this.a = pc4Var;
        v();
        this.b.w(pc4Var);
        W0(this.b.getAnimatedFraction());
        Iterator it2 = new ArrayList(this.g).iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            if (bVar != null) {
                bVar.a(pc4Var);
            }
            it2.remove();
        }
        this.g.clear();
        pc4Var.v(this.s);
        y();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void E() {
        this.g.clear();
        this.b.h();
        if (!isVisible()) {
            this.f = OnVisibleAction.NONE;
        }
    }

    public void E0(zo2 zo2Var) {
        this.l = zo2Var;
        ap2 ap2Var = this.k;
        if (ap2Var != null) {
            ap2Var.c(zo2Var);
        }
    }

    public final void F(int i, int i2) {
        Bitmap bitmap = this.y;
        if (bitmap != null && bitmap.getWidth() >= i && this.y.getHeight() >= i2) {
            if (this.y.getWidth() > i || this.y.getHeight() > i2) {
                Bitmap createBitmap = Bitmap.createBitmap(this.y, 0, 0, i, i2);
                this.y = createBitmap;
                this.z.setBitmap(createBitmap);
                this.J = true;
                return;
            }
            return;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.y = createBitmap2;
        this.z.setBitmap(createBitmap2);
        this.J = true;
    }

    public void F0(final int i) {
        if (this.a == null) {
            this.g.add(new b() { // from class: o.nd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.i0(i, pc4Var);
                }
            });
        } else {
            this.b.x(i);
        }
    }

    public final void G() {
        if (this.z != null) {
            return;
        }
        this.z = new Canvas();
        this.G = new RectF();
        this.H = new Matrix();
        this.I = new Matrix();
        this.A = new Rect();
        this.B = new RectF();
        this.C = new cz3();
        this.D = new Rect();
        this.E = new Rect();
        this.F = new RectF();
    }

    public void G0(boolean z) {
        this.d = z;
    }

    public Bitmap H(String str) {
        li3 N = N();
        if (N != null) {
            return N.a(str);
        }
        return null;
    }

    public void H0(ki3 ki3Var) {
        li3 li3Var = this.i;
        if (li3Var != null) {
            li3Var.d(ki3Var);
        }
    }

    public boolean I() {
        return this.p;
    }

    public void I0(String str) {
        this.j = str;
    }

    public pc4 J() {
        return this.a;
    }

    public void J0(boolean z) {
        this.f71o = z;
    }

    public final Context K() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }

    public void K0(final int i) {
        if (this.a == null) {
            this.g.add(new b() { // from class: o.cd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.j0(i, pc4Var);
                }
            });
        } else {
            this.b.y(i + 0.99f);
        }
    }

    public final ap2 L() {
        if (getCallback() == null) {
            return null;
        }
        if (this.k == null) {
            this.k = new ap2(getCallback(), this.l);
        }
        return this.k;
    }

    public void L0(final String str) {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            this.g.add(new b() { // from class: o.id4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var2) {
                    LottieDrawable.this.k0(str, pc4Var2);
                }
            });
            return;
        }
        ki4 l = pc4Var.l(str);
        if (l != null) {
            K0((int) (l.b + l.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public int M() {
        return (int) this.b.j();
    }

    public void M0(final float f) {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            this.g.add(new b() { // from class: o.ed4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var2) {
                    LottieDrawable.this.l0(f, pc4Var2);
                }
            });
        } else {
            this.b.y(bu4.i(pc4Var.p(), this.a.f(), f));
        }
    }

    public final li3 N() {
        if (getCallback() == null) {
            return null;
        }
        li3 li3Var = this.i;
        if (li3Var != null && !li3Var.b(K())) {
            this.i = null;
        }
        if (this.i == null) {
            this.i = new li3(getCallback(), this.j, null, this.a.j());
        }
        return this.i;
    }

    public void N0(final int i, final int i2) {
        if (this.a == null) {
            this.g.add(new b() { // from class: o.bd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.m0(i, i2, pc4Var);
                }
            });
        } else {
            this.b.z(i, i2 + 0.99f);
        }
    }

    public String O() {
        return this.j;
    }

    public void O0(final String str) {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            this.g.add(new b() { // from class: o.ad4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var2) {
                    LottieDrawable.this.n0(str, pc4Var2);
                }
            });
            return;
        }
        ki4 l = pc4Var.l(str);
        if (l != null) {
            int i = (int) l.b;
            N0(i, ((int) l.c) + i);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public rd4 P(String str) {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            return null;
        }
        return (rd4) pc4Var.j().get(str);
    }

    public void P0(final String str, final String str2, final boolean z) {
        float f;
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            this.g.add(new b() { // from class: o.hd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var2) {
                    LottieDrawable.this.o0(str, str2, z, pc4Var2);
                }
            });
            return;
        }
        ki4 l = pc4Var.l(str);
        if (l != null) {
            int i = (int) l.b;
            ki4 l2 = this.a.l(str2);
            if (l2 != null) {
                float f2 = l2.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                N0(i, (int) (f2 + f));
                return;
            }
            throw new IllegalArgumentException("Cannot find marker with name " + str2 + ".");
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public boolean Q() {
        return this.f71o;
    }

    public void Q0(final float f, final float f2) {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            this.g.add(new b() { // from class: o.od4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var2) {
                    LottieDrawable.this.p0(f, f2, pc4Var2);
                }
            });
        } else {
            N0((int) bu4.i(pc4Var.p(), this.a.f(), f), (int) bu4.i(this.a.p(), this.a.f(), f2));
        }
    }

    public float R() {
        return this.b.l();
    }

    public void R0(final int i) {
        if (this.a == null) {
            this.g.add(new b() { // from class: o.dd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.q0(i, pc4Var);
                }
            });
        } else {
            this.b.A(i);
        }
    }

    public float S() {
        return this.b.m();
    }

    public void S0(final String str) {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            this.g.add(new b() { // from class: o.jd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var2) {
                    LottieDrawable.this.r0(str, pc4Var2);
                }
            });
            return;
        }
        ki4 l = pc4Var.l(str);
        if (l != null) {
            R0((int) l.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public co5 T() {
        pc4 pc4Var = this.a;
        if (pc4Var != null) {
            return pc4Var.n();
        }
        return null;
    }

    public void T0(final float f) {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            this.g.add(new b() { // from class: o.ld4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var2) {
                    LottieDrawable.this.s0(f, pc4Var2);
                }
            });
        } else {
            R0((int) bu4.i(pc4Var.p(), this.a.f(), f));
        }
    }

    public float U() {
        return this.b.i();
    }

    public void U0(boolean z) {
        if (this.t == z) {
            return;
        }
        this.t = z;
        com.airbnb.lottie.model.layer.b bVar = this.q;
        if (bVar != null) {
            bVar.K(z);
        }
    }

    public RenderMode V() {
        if (this.w) {
            return RenderMode.SOFTWARE;
        }
        return RenderMode.HARDWARE;
    }

    public void V0(boolean z) {
        this.s = z;
        pc4 pc4Var = this.a;
        if (pc4Var != null) {
            pc4Var.v(z);
        }
    }

    public int W() {
        return this.b.getRepeatCount();
    }

    public void W0(final float f) {
        if (this.a == null) {
            this.g.add(new b() { // from class: o.md4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.t0(f, pc4Var);
                }
            });
            return;
        }
        yy3.a("Drawable#setProgress");
        this.b.x(this.a.h(f));
        yy3.b("Drawable#setProgress");
    }

    public int X() {
        return this.b.getRepeatMode();
    }

    public void X0(RenderMode renderMode) {
        this.v = renderMode;
        y();
    }

    public float Y() {
        return this.b.n();
    }

    public void Y0(int i) {
        this.b.setRepeatCount(i);
    }

    public kz7 Z() {
        return this.m;
    }

    public void Z0(int i) {
        this.b.setRepeatMode(i);
    }

    public Typeface a0(String str, String str2) {
        ap2 L = L();
        if (L != null) {
            return L.b(str, str2);
        }
        return null;
    }

    public void a1(boolean z) {
        this.e = z;
    }

    public final boolean b0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (!(parent instanceof ViewGroup)) {
            return false;
        }
        return !((ViewGroup) parent).getClipChildren();
    }

    public void b1(float f) {
        this.b.B(f);
    }

    public boolean c0() {
        ae4 ae4Var = this.b;
        if (ae4Var == null) {
            return false;
        }
        return ae4Var.isRunning();
    }

    public void c1(Boolean bool) {
        this.c = bool.booleanValue();
    }

    public boolean d0() {
        if (isVisible()) {
            return this.b.isRunning();
        }
        OnVisibleAction onVisibleAction = this.f;
        if (onVisibleAction != OnVisibleAction.PLAY && onVisibleAction != OnVisibleAction.RESUME) {
            return false;
        }
        return true;
    }

    public void d1(kz7 kz7Var) {
        this.m = kz7Var;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        yy3.a("Drawable#draw");
        if (this.e) {
            try {
                if (this.w) {
                    x0(canvas, this.q);
                } else {
                    B(canvas);
                }
            } catch (Throwable th) {
                ib4.b("Lottie crashed in draw!", th);
            }
        } else if (this.w) {
            x0(canvas, this.q);
        } else {
            B(canvas);
        }
        this.J = false;
        yy3.b("Drawable#draw");
    }

    public boolean e0() {
        return this.u;
    }

    public boolean e1() {
        if (this.m == null && this.a.c().q() > 0) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void f0(gy3 gy3Var, Object obj, be4 be4Var, pc4 pc4Var) {
        t(gy3Var, obj, be4Var);
    }

    public final /* synthetic */ void g0(pc4 pc4Var) {
        v0();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            return -1;
        }
        return pc4Var.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            return -1;
        }
        return pc4Var.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final /* synthetic */ void h0(pc4 pc4Var) {
        z0();
    }

    public final /* synthetic */ void i0(int i, pc4 pc4Var) {
        F0(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.J) {
            return;
        }
        this.J = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return c0();
    }

    public final /* synthetic */ void j0(int i, pc4 pc4Var) {
        K0(i);
    }

    public final /* synthetic */ void k0(String str, pc4 pc4Var) {
        L0(str);
    }

    public final /* synthetic */ void l0(float f, pc4 pc4Var) {
        M0(f);
    }

    public final /* synthetic */ void m0(int i, int i2, pc4 pc4Var) {
        N0(i, i2);
    }

    public final /* synthetic */ void n0(String str, pc4 pc4Var) {
        O0(str);
    }

    public final /* synthetic */ void o0(String str, String str2, boolean z, pc4 pc4Var) {
        P0(str, str2, z);
    }

    public final /* synthetic */ void p0(float f, float f2, pc4 pc4Var) {
        Q0(f, f2);
    }

    public final /* synthetic */ void q0(int i, pc4 pc4Var) {
        R0(i);
    }

    public void r(Animator.AnimatorListener animatorListener) {
        this.b.addListener(animatorListener);
    }

    public final /* synthetic */ void r0(String str, pc4 pc4Var) {
        S0(str);
    }

    public void s(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.b.addUpdateListener(animatorUpdateListener);
    }

    public final /* synthetic */ void s0(float f, pc4 pc4Var) {
        T0(f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.r = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        ib4.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            OnVisibleAction onVisibleAction = this.f;
            if (onVisibleAction == OnVisibleAction.PLAY) {
                v0();
            } else if (onVisibleAction == OnVisibleAction.RESUME) {
                z0();
            }
        } else if (this.b.isRunning()) {
            u0();
            this.f = OnVisibleAction.RESUME;
        } else if (!z3) {
            this.f = OnVisibleAction.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        v0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        E();
    }

    public void t(final gy3 gy3Var, final Object obj, final be4 be4Var) {
        com.airbnb.lottie.model.layer.b bVar = this.q;
        if (bVar == null) {
            this.g.add(new b() { // from class: o.fd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.f0(gy3Var, obj, be4Var, pc4Var);
                }
            });
            return;
        }
        boolean z = true;
        if (gy3Var == gy3.c) {
            bVar.d(obj, be4Var);
        } else if (gy3Var.d() != null) {
            gy3Var.d().d(obj, be4Var);
        } else {
            List y0 = y0(gy3Var);
            for (int i = 0; i < y0.size(); i++) {
                ((gy3) y0.get(i)).d().d(obj, be4Var);
            }
            z = true ^ y0.isEmpty();
        }
        if (z) {
            invalidateSelf();
            if (obj == wd4.E) {
                W0(U());
            }
        }
    }

    public final /* synthetic */ void t0(float f, pc4 pc4Var) {
        W0(f);
    }

    public final boolean u() {
        if (!this.c && !this.d) {
            return false;
        }
        return true;
    }

    public void u0() {
        this.g.clear();
        this.b.p();
        if (!isVisible()) {
            this.f = OnVisibleAction.NONE;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v() {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            return;
        }
        com.airbnb.lottie.model.layer.b bVar = new com.airbnb.lottie.model.layer.b(this, u04.b(pc4Var), pc4Var.k(), pc4Var);
        this.q = bVar;
        if (this.t) {
            bVar.K(true);
        }
        this.q.P(this.p);
    }

    public void v0() {
        float R;
        if (this.q == null) {
            this.g.add(new b() { // from class: o.kd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.g0(pc4Var);
                }
            });
            return;
        }
        y();
        if (u() || W() == 0) {
            if (isVisible()) {
                this.b.q();
                this.f = OnVisibleAction.NONE;
            } else {
                this.f = OnVisibleAction.PLAY;
            }
        }
        if (!u()) {
            if (Y() < 0.0f) {
                R = S();
            } else {
                R = R();
            }
            F0((int) R);
            this.b.h();
            if (!isVisible()) {
                this.f = OnVisibleAction.NONE;
            }
        }
    }

    public void w() {
        this.g.clear();
        this.b.cancel();
        if (!isVisible()) {
            this.f = OnVisibleAction.NONE;
        }
    }

    public void w0() {
        this.b.removeAllUpdateListeners();
        this.b.addUpdateListener(this.h);
    }

    public void x() {
        if (this.b.isRunning()) {
            this.b.cancel();
            if (!isVisible()) {
                this.f = OnVisibleAction.NONE;
            }
        }
        this.a = null;
        this.q = null;
        this.i = null;
        this.b.g();
        invalidateSelf();
    }

    public final void x0(Canvas canvas, com.airbnb.lottie.model.layer.b bVar) {
        if (this.a != null && bVar != null) {
            G();
            canvas.getMatrix(this.H);
            canvas.getClipBounds(this.A);
            z(this.A, this.B);
            this.H.mapRect(this.B);
            A(this.B, this.A);
            if (this.p) {
                this.G.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
            } else {
                bVar.f(this.G, null, false);
            }
            this.H.mapRect(this.G);
            Rect bounds = getBounds();
            float width = bounds.width() / getIntrinsicWidth();
            float height = bounds.height() / getIntrinsicHeight();
            A0(this.G, width, height);
            if (!b0()) {
                RectF rectF = this.G;
                Rect rect = this.A;
                rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
            }
            int ceil = (int) Math.ceil(this.G.width());
            int ceil2 = (int) Math.ceil(this.G.height());
            if (ceil != 0 && ceil2 != 0) {
                F(ceil, ceil2);
                if (this.J) {
                    this.x.set(this.H);
                    this.x.preScale(width, height);
                    Matrix matrix = this.x;
                    RectF rectF2 = this.G;
                    matrix.postTranslate(-rectF2.left, -rectF2.top);
                    this.y.eraseColor(0);
                    bVar.h(this.z, this.x, this.r);
                    this.H.invert(this.I);
                    this.I.mapRect(this.F, this.G);
                    A(this.F, this.E);
                }
                this.D.set(0, 0, ceil, ceil2);
                canvas.drawBitmap(this.y, this.D, this.E, this.C);
            }
        }
    }

    public final void y() {
        pc4 pc4Var = this.a;
        if (pc4Var == null) {
            return;
        }
        this.w = this.v.useSoftwareRendering(Build.VERSION.SDK_INT, pc4Var.q(), pc4Var.m());
    }

    public List y0(gy3 gy3Var) {
        if (this.q == null) {
            ib4.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.q.c(gy3Var, 0, arrayList, new gy3(new String[0]));
        return arrayList;
    }

    public final void z(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void z0() {
        float R;
        if (this.q == null) {
            this.g.add(new b() { // from class: o.gd4
                @Override // com.airbnb.lottie.LottieDrawable.b
                public final void a(pc4 pc4Var) {
                    LottieDrawable.this.h0(pc4Var);
                }
            });
            return;
        }
        y();
        if (u() || W() == 0) {
            if (isVisible()) {
                this.b.u();
                this.f = OnVisibleAction.NONE;
            } else {
                this.f = OnVisibleAction.RESUME;
            }
        }
        if (!u()) {
            if (Y() < 0.0f) {
                R = S();
            } else {
                R = R();
            }
            F0((int) R);
            this.b.h();
            if (!isVisible()) {
                this.f = OnVisibleAction.NONE;
            }
        }
    }
}
