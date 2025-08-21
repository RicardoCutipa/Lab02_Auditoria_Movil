package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$animator;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import o.d67;
import o.e26;
import o.fj4;
import o.hn7;
import o.hw1;
import o.nj;
import o.nl6;
import o.qj3;
import o.rv4;
import o.sj;
import o.t67;
import o.yb0;
import o.yi4;
/* loaded from: classes2.dex */
public abstract class a {
    public static final TimeInterpolator F = nj.c;
    public static final int[] G = {16842919, 16842910};
    public static final int[] H = {16843623, 16842908, 16842910};
    public static final int[] I = {16842908, 16842910};
    public static final int[] J = {16843623, 16842910};
    public static final int[] K = {16842910};
    public static final int[] L = new int[0];
    public ViewTreeObserver.OnPreDrawListener E;
    public com.google.android.material.shape.a a;
    public MaterialShapeDrawable b;
    public Drawable c;
    public yb0 d;
    public Drawable e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;
    public final hn7 l;
    public rv4 m;
    public rv4 n;

    /* renamed from: o  reason: collision with root package name */
    public Animator f245o;
    public rv4 p;
    public rv4 q;
    public float r;
    public int t;
    public ArrayList v;
    public ArrayList w;
    public ArrayList x;
    public final FloatingActionButton y;
    public final d67 z;
    public boolean g = true;
    public float s = 1.0f;
    public int u = 0;
    public final Rect A = new Rect();
    public final RectF B = new RectF();
    public final RectF C = new RectF();
    public final Matrix D = new Matrix();

    /* renamed from: com.google.android.material.floatingactionbutton.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0234a extends AnimatorListenerAdapter {
        public boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ j c;

        public C0234a(boolean z, j jVar) {
            this.b = z;
            this.c = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int i;
            a.this.u = 0;
            a.this.f245o = null;
            if (!this.a) {
                FloatingActionButton floatingActionButton = a.this.y;
                boolean z = this.b;
                if (z) {
                    i = 8;
                } else {
                    i = 4;
                }
                floatingActionButton.b(i, z);
                j jVar = this.c;
                if (jVar != null) {
                    jVar.b();
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.y.b(0, this.b);
            a.this.u = 1;
            a.this.f245o = animator;
            this.a = false;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ j b;

        public b(boolean z, j jVar) {
            this.a = z;
            this.b = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.u = 0;
            a.this.f245o = null;
            j jVar = this.b;
            if (jVar != null) {
                jVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.y.b(0, this.a);
            a.this.u = 2;
            a.this.f245o = animator;
        }
    }

    /* loaded from: classes2.dex */
    public class c extends fj4 {
        public c() {
        }

        @Override // o.fj4, android.animation.TypeEvaluator
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            a.this.s = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements TypeEvaluator {
        public FloatEvaluator a = new FloatEvaluator();

        public d() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Float evaluate(float f, Float f2, Float f3) {
            float floatValue = this.a.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* loaded from: classes2.dex */
    public class e implements ViewTreeObserver.OnPreDrawListener {
        public e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a.this.G();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class f extends l {
        public f() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        public float a() {
            return 0.0f;
        }
    }

    /* loaded from: classes2.dex */
    public class g extends l {
        public g() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        public float a() {
            a aVar = a.this;
            return aVar.h + aVar.i;
        }
    }

    /* loaded from: classes2.dex */
    public class h extends l {
        public h() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        public float a() {
            a aVar = a.this;
            return aVar.h + aVar.j;
        }
    }

    /* loaded from: classes2.dex */
    public interface i {
        void a();

        void b();
    }

    /* loaded from: classes2.dex */
    public interface j {
        void a();

        void b();
    }

    /* loaded from: classes2.dex */
    public class k extends l {
        public k() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        public float a() {
            return a.this.h;
        }
    }

    /* loaded from: classes2.dex */
    public abstract class l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean a;
        public float b;
        public float c;

        public l() {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f0((int) this.c);
            this.a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float w;
            if (!this.a) {
                MaterialShapeDrawable materialShapeDrawable = a.this.b;
                if (materialShapeDrawable == null) {
                    w = 0.0f;
                } else {
                    w = materialShapeDrawable.w();
                }
                this.b = w;
                this.c = a();
                this.a = true;
            }
            a aVar = a.this;
            float f = this.b;
            aVar.f0((int) (f + ((this.c - f) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ l(a aVar, C0234a c0234a) {
            this();
        }
    }

    public a(FloatingActionButton floatingActionButton, d67 d67Var) {
        this.y = floatingActionButton;
        this.z = d67Var;
        hn7 hn7Var = new hn7();
        this.l = hn7Var;
        hn7Var.a(G, i(new h()));
        hn7Var.a(H, i(new g()));
        hn7Var.a(I, i(new g()));
        hn7Var.a(J, i(new g()));
        hn7Var.a(K, i(new k()));
        hn7Var.a(L, i(new f()));
        this.r = floatingActionButton.getRotation();
    }

    public void A() {
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (materialShapeDrawable != null) {
            yi4.f(this.y, materialShapeDrawable);
        }
        if (J()) {
            this.y.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    public abstract void B();

    public void C() {
        ViewTreeObserver viewTreeObserver = this.y.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.E;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.E = null;
        }
    }

    public abstract void D(int[] iArr);

    public abstract void E(float f2, float f3, float f4);

    public void F(Rect rect) {
        e26.h(this.e, "Didn't initialize content background");
        if (Y()) {
            this.z.c(new InsetDrawable(this.e, rect.left, rect.top, rect.right, rect.bottom));
            return;
        }
        this.z.c(this.e);
    }

    public void G() {
        float rotation = this.y.getRotation();
        if (this.r != rotation) {
            this.r = rotation;
            c0();
        }
    }

    public void H() {
        ArrayList arrayList = this.x;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((i) it2.next()).b();
            }
        }
    }

    public void I() {
        ArrayList arrayList = this.x;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((i) it2.next()).a();
            }
        }
    }

    public abstract boolean J();

    public void K(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintList(colorStateList);
        }
        yb0 yb0Var = this.d;
        if (yb0Var != null) {
            yb0Var.c(colorStateList);
        }
    }

    public void L(PorterDuff.Mode mode) {
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintMode(mode);
        }
    }

    public final void M(float f2) {
        if (this.h != f2) {
            this.h = f2;
            E(f2, this.i, this.j);
        }
    }

    public void N(boolean z) {
        this.f = z;
    }

    public final void O(rv4 rv4Var) {
        this.q = rv4Var;
    }

    public final void P(float f2) {
        if (this.i != f2) {
            this.i = f2;
            E(this.h, f2, this.j);
        }
    }

    public final void Q(float f2) {
        this.s = f2;
        Matrix matrix = this.D;
        g(f2, matrix);
        this.y.setImageMatrix(matrix);
    }

    public final void R(int i2) {
        if (this.t != i2) {
            this.t = i2;
            d0();
        }
    }

    public void S(int i2) {
        this.k = i2;
    }

    public final void T(float f2) {
        if (this.j != f2) {
            this.j = f2;
            E(this.h, this.i, f2);
        }
    }

    public void U(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            hw1.o(drawable, nl6.d(colorStateList));
        }
    }

    public void V(boolean z) {
        this.g = z;
        e0();
    }

    public final void W(com.google.android.material.shape.a aVar) {
        this.a = aVar;
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(aVar);
        }
        Drawable drawable = this.c;
        if (drawable instanceof t67) {
            ((t67) drawable).setShapeAppearanceModel(aVar);
        }
        yb0 yb0Var = this.d;
        if (yb0Var != null) {
            yb0Var.f(aVar);
        }
    }

    public final void X(rv4 rv4Var) {
        this.p = rv4Var;
    }

    public abstract boolean Y();

    public final boolean Z() {
        if (ViewCompat.isLaidOut(this.y) && !this.y.isInEditMode()) {
            return true;
        }
        return false;
    }

    public final boolean a0() {
        if (this.f && this.y.getSizeDimension() < this.k) {
            return false;
        }
        return true;
    }

    public void b0(j jVar, boolean z) {
        if (y()) {
            return;
        }
        Animator animator = this.f245o;
        if (animator != null) {
            animator.cancel();
        }
        if (Z()) {
            if (this.y.getVisibility() != 0) {
                this.y.setAlpha(0.0f);
                this.y.setScaleY(0.0f);
                this.y.setScaleX(0.0f);
                Q(0.0f);
            }
            rv4 rv4Var = this.p;
            if (rv4Var == null) {
                rv4Var = l();
            }
            AnimatorSet h2 = h(rv4Var, 1.0f, 1.0f, 1.0f);
            h2.addListener(new b(z, jVar));
            ArrayList arrayList = this.v;
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    h2.addListener((Animator.AnimatorListener) it2.next());
                }
            }
            h2.start();
            return;
        }
        this.y.b(0, z);
        this.y.setAlpha(1.0f);
        this.y.setScaleY(1.0f);
        this.y.setScaleX(1.0f);
        Q(1.0f);
        if (jVar != null) {
            jVar.a();
        }
    }

    public abstract void c0();

    public void d(Animator.AnimatorListener animatorListener) {
        if (this.w == null) {
            this.w = new ArrayList();
        }
        this.w.add(animatorListener);
    }

    public final void d0() {
        Q(this.s);
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.v == null) {
            this.v = new ArrayList();
        }
        this.v.add(animatorListener);
    }

    public final void e0() {
        Rect rect = this.A;
        r(rect);
        F(rect);
        this.z.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void f(i iVar) {
        if (this.x == null) {
            this.x = new ArrayList();
        }
        this.x.add(iVar);
    }

    public void f0(float f2) {
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.Z(f2);
        }
    }

    public final void g(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.y.getDrawable();
        if (drawable != null && this.t != 0) {
            RectF rectF = this.B;
            RectF rectF2 = this.C;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i2 = this.t;
            rectF2.set(0.0f, 0.0f, i2, i2);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i3 = this.t;
            matrix.postScale(f2, f2, i3 / 2.0f, i3 / 2.0f);
        }
    }

    public final void g0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new d());
    }

    public final AnimatorSet h(rv4 rv4Var, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.y, View.ALPHA, f2);
        rv4Var.h("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.y, View.SCALE_X, f3);
        rv4Var.h("scale").a(ofFloat2);
        g0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.y, View.SCALE_Y, f3);
        rv4Var.h("scale").a(ofFloat3);
        g0(ofFloat3);
        arrayList.add(ofFloat3);
        g(f4, this.D);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.y, new qj3(), new c(), new Matrix(this.D));
        rv4Var.h("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        sj.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final ValueAnimator i(l lVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(F);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(lVar);
        valueAnimator.addUpdateListener(lVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final Drawable j() {
        return this.e;
    }

    public final rv4 k() {
        if (this.n == null) {
            this.n = rv4.d(this.y.getContext(), R$animator.design_fab_hide_motion_spec);
        }
        return (rv4) e26.g(this.n);
    }

    public final rv4 l() {
        if (this.m == null) {
            this.m = rv4.d(this.y.getContext(), R$animator.design_fab_show_motion_spec);
        }
        return (rv4) e26.g(this.m);
    }

    public abstract float m();

    public boolean n() {
        return this.f;
    }

    public final rv4 o() {
        return this.q;
    }

    public float p() {
        return this.i;
    }

    public final ViewTreeObserver.OnPreDrawListener q() {
        if (this.E == null) {
            this.E = new e();
        }
        return this.E;
    }

    public void r(Rect rect) {
        int i2;
        float f2;
        if (this.f) {
            i2 = (this.k - this.y.getSizeDimension()) / 2;
        } else {
            i2 = 0;
        }
        if (this.g) {
            f2 = m() + this.j;
        } else {
            f2 = 0.0f;
        }
        int max = Math.max(i2, (int) Math.ceil(f2));
        int max2 = Math.max(i2, (int) Math.ceil(f2 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    public float s() {
        return this.j;
    }

    public final com.google.android.material.shape.a t() {
        return this.a;
    }

    public final rv4 u() {
        return this.p;
    }

    public void v(j jVar, boolean z) {
        int i2;
        if (x()) {
            return;
        }
        Animator animator = this.f245o;
        if (animator != null) {
            animator.cancel();
        }
        if (Z()) {
            rv4 rv4Var = this.q;
            if (rv4Var == null) {
                rv4Var = k();
            }
            AnimatorSet h2 = h(rv4Var, 0.0f, 0.0f, 0.0f);
            h2.addListener(new C0234a(z, jVar));
            ArrayList arrayList = this.w;
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    h2.addListener((Animator.AnimatorListener) it2.next());
                }
            }
            h2.start();
            return;
        }
        FloatingActionButton floatingActionButton = this.y;
        if (z) {
            i2 = 8;
        } else {
            i2 = 4;
        }
        floatingActionButton.b(i2, z);
        if (jVar != null) {
            jVar.b();
        }
    }

    public abstract void w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i2);

    public boolean x() {
        if (this.y.getVisibility() == 0) {
            if (this.u != 1) {
                return false;
            }
            return true;
        } else if (this.u == 2) {
            return false;
        } else {
            return true;
        }
    }

    public boolean y() {
        if (this.y.getVisibility() != 0) {
            if (this.u != 2) {
                return false;
            }
            return true;
        } else if (this.u == 1) {
            return false;
        } else {
            return true;
        }
    }

    public abstract void z();
}
