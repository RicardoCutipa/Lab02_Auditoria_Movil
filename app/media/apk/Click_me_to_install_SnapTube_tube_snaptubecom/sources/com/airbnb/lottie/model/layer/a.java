package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.be4;
import o.cz3;
import o.dc5;
import o.gj3;
import o.gy3;
import o.hy3;
import o.ib0;
import o.ib4;
import o.kx1;
import o.mi4;
import o.n67;
import o.on2;
import o.pc4;
import o.px1;
import o.u40;
import o.u78;
import o.uh7;
import o.yy3;
import o.yz7;
import o.zi8;
/* loaded from: classes.dex */
public abstract class a implements kx1, u40.b, hy3 {
    public Paint A;
    public float B;
    public BlurMaskFilter C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final Paint d = new cz3(1);
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final String n;

    /* renamed from: o  reason: collision with root package name */
    public final Matrix f73o;
    public final LottieDrawable p;
    public final Layer q;
    public mi4 r;
    public on2 s;
    public a t;
    public a u;
    public List v;
    public final List w;
    public final u78 x;
    public boolean y;
    public boolean z;

    /* renamed from: com.airbnb.lottie.model.layer.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0059a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public a(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new cz3(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new cz3(1, mode2);
        cz3 cz3Var = new cz3(1);
        this.g = cz3Var;
        this.h = new cz3(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.f73o = new Matrix();
        this.w = new ArrayList();
        this.y = true;
        this.B = 0.0f;
        this.p = lottieDrawable;
        this.q = layer;
        this.n = layer.i() + "#draw";
        if (layer.h() == Layer.MatteType.INVERT) {
            cz3Var.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            cz3Var.setXfermode(new PorterDuffXfermode(mode));
        }
        u78 b = layer.w().b();
        this.x = b;
        b.b(this);
        if (layer.g() != null && !layer.g().isEmpty()) {
            mi4 mi4Var = new mi4(layer.g());
            this.r = mi4Var;
            for (u40 u40Var : mi4Var.a()) {
                u40Var.a(this);
            }
            for (u40 u40Var2 : this.r.c()) {
                i(u40Var2);
                u40Var2.a(this);
            }
        }
        O();
    }

    public static a u(b bVar, Layer layer, LottieDrawable lottieDrawable, pc4 pc4Var) {
        switch (C0059a.a[layer.f().ordinal()]) {
            case 1:
                return new n67(lottieDrawable, layer, bVar);
            case 2:
                return new b(lottieDrawable, layer, pc4Var.o(layer.m()), pc4Var);
            case 3:
                return new uh7(lottieDrawable, layer);
            case 4:
                return new gj3(lottieDrawable, layer);
            case 5:
                return new dc5(lottieDrawable, layer);
            case 6:
                return new yz7(lottieDrawable, layer);
            default:
                ib4.c("Unknown layer type " + layer.f());
                return null;
        }
    }

    public boolean A() {
        mi4 mi4Var = this.r;
        if (mi4Var != null && !mi4Var.a().isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean B() {
        if (this.t != null) {
            return true;
        }
        return false;
    }

    public final void C(RectF rectF, Matrix matrix) {
        this.k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (!A()) {
            return;
        }
        int size = this.r.b().size();
        for (int i = 0; i < size; i++) {
            Mask mask = (Mask) this.r.b().get(i);
            Path path = (Path) ((u40) this.r.a().get(i)).h();
            if (path != null) {
                this.a.set(path);
                this.a.transform(matrix);
                int i2 = C0059a.b[mask.a().ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if ((i2 == 3 || i2 == 4) && mask.d()) {
                        return;
                    }
                    this.a.computeBounds(this.m, false);
                    if (i == 0) {
                        this.k.set(this.m);
                    } else {
                        RectF rectF2 = this.k;
                        rectF2.set(Math.min(rectF2.left, this.m.left), Math.min(this.k.top, this.m.top), Math.max(this.k.right, this.m.right), Math.max(this.k.bottom, this.m.bottom));
                    }
                } else {
                    return;
                }
            }
        }
        if (!rectF.intersect(this.k)) {
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void D(RectF rectF, Matrix matrix) {
        if (!B() || this.q.h() == Layer.MatteType.INVERT) {
            return;
        }
        this.l.set(0.0f, 0.0f, 0.0f, 0.0f);
        this.t.f(this.l, matrix, true);
        if (!rectF.intersect(this.l)) {
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public final void E() {
        this.p.invalidateSelf();
    }

    public final /* synthetic */ void F() {
        boolean z;
        if (this.s.p() == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        N(z);
    }

    public final void G(float f) {
        this.p.J().n().a(this.q.i(), f);
    }

    public void H(u40 u40Var) {
        this.w.remove(u40Var);
    }

    public void J(a aVar) {
        this.t = aVar;
    }

    public void K(boolean z) {
        if (z && this.A == null) {
            this.A = new cz3();
        }
        this.z = z;
    }

    public void L(a aVar) {
        this.u = aVar;
    }

    public void M(float f) {
        this.x.j(f);
        if (this.r != null) {
            for (int i = 0; i < this.r.a().size(); i++) {
                ((u40) this.r.a().get(i)).m(f);
            }
        }
        on2 on2Var = this.s;
        if (on2Var != null) {
            on2Var.m(f);
        }
        a aVar = this.t;
        if (aVar != null) {
            aVar.M(f);
        }
        for (int i2 = 0; i2 < this.w.size(); i2++) {
            ((u40) this.w.get(i2)).m(f);
        }
    }

    public final void N(boolean z) {
        if (z != this.y) {
            this.y = z;
            E();
        }
    }

    public final void O() {
        boolean z = true;
        if (!this.q.e().isEmpty()) {
            on2 on2Var = new on2(this.q.e());
            this.s = on2Var;
            on2Var.l();
            this.s.a(new u40.b() { // from class: o.v40
                @Override // o.u40.b
                public final void a() {
                    com.airbnb.lottie.model.layer.a.this.F();
                }
            });
            if (((Float) this.s.h()).floatValue() != 1.0f) {
                z = false;
            }
            N(z);
            i(this.s);
            return;
        }
        N(true);
    }

    @Override // o.u40.b
    public void a() {
        E();
    }

    @Override // o.p31
    public void b(List list, List list2) {
    }

    @Override // o.hy3
    public void c(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        a aVar = this.t;
        if (aVar != null) {
            gy3 a = gy3Var2.a(aVar.getName());
            if (gy3Var.c(this.t.getName(), i)) {
                list.add(a.i(this.t));
            }
            if (gy3Var.h(getName(), i)) {
                this.t.I(gy3Var, gy3Var.e(this.t.getName(), i) + i, list, a);
            }
        }
        if (!gy3Var.g(getName(), i)) {
            return;
        }
        if (!"__container".equals(getName())) {
            gy3Var2 = gy3Var2.a(getName());
            if (gy3Var.c(getName(), i)) {
                list.add(gy3Var2.i(this));
            }
        }
        if (gy3Var.h(getName(), i)) {
            I(gy3Var, i + gy3Var.e(getName(), i), list, gy3Var2);
        }
    }

    @Override // o.hy3
    public void d(Object obj, be4 be4Var) {
        this.x.c(obj, be4Var);
    }

    @Override // o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f73o.set(matrix);
        if (z) {
            List list = this.v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f73o.preConcat(((a) this.v.get(size)).x.f());
                }
            } else {
                a aVar = this.u;
                if (aVar != null) {
                    this.f73o.preConcat(aVar.x.f());
                }
            }
        }
        this.f73o.preConcat(this.x.f());
    }

    @Override // o.p31
    public String getName() {
        return this.q.i();
    }

    @Override // o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        int intValue;
        Paint paint;
        yy3.a(this.n);
        if (this.y && !this.q.x()) {
            r();
            yy3.a("Layer#parentMatrix");
            this.b.reset();
            this.b.set(matrix);
            for (int size = this.v.size() - 1; size >= 0; size--) {
                this.b.preConcat(((a) this.v.get(size)).x.f());
            }
            yy3.b("Layer#parentMatrix");
            if (this.x.h() == null) {
                intValue = 100;
            } else {
                intValue = ((Integer) this.x.h().h()).intValue();
            }
            int i2 = (int) ((((i / 255.0f) * intValue) / 100.0f) * 255.0f);
            if (!B() && !A()) {
                this.b.preConcat(this.x.f());
                yy3.a("Layer#drawLayer");
                t(canvas, this.b, i2);
                yy3.b("Layer#drawLayer");
                G(yy3.b(this.n));
                return;
            }
            yy3.a("Layer#computeBounds");
            f(this.i, this.b, false);
            D(this.i, matrix);
            this.b.preConcat(this.x.f());
            C(this.i, this.b);
            this.j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.c);
            if (!this.c.isIdentity()) {
                Matrix matrix2 = this.c;
                matrix2.invert(matrix2);
                this.c.mapRect(this.j);
            }
            if (!this.i.intersect(this.j)) {
                this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            yy3.b("Layer#computeBounds");
            if (this.i.width() >= 1.0f && this.i.height() >= 1.0f) {
                yy3.a("Layer#saveLayer");
                this.d.setAlpha(255);
                zi8.m(canvas, this.i, this.d);
                yy3.b("Layer#saveLayer");
                s(canvas);
                yy3.a("Layer#drawLayer");
                t(canvas, this.b, i2);
                yy3.b("Layer#drawLayer");
                if (A()) {
                    o(canvas, this.b);
                }
                if (B()) {
                    yy3.a("Layer#drawMatte");
                    yy3.a("Layer#saveLayer");
                    zi8.n(canvas, this.i, this.g, 19);
                    yy3.b("Layer#saveLayer");
                    s(canvas);
                    this.t.h(canvas, matrix, i2);
                    yy3.a("Layer#restoreLayer");
                    canvas.restore();
                    yy3.b("Layer#restoreLayer");
                    yy3.b("Layer#drawMatte");
                }
                yy3.a("Layer#restoreLayer");
                canvas.restore();
                yy3.b("Layer#restoreLayer");
            }
            if (this.z && (paint = this.A) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.A.setColor(-251901);
                this.A.setStrokeWidth(4.0f);
                canvas.drawRect(this.i, this.A);
                this.A.setStyle(Paint.Style.FILL);
                this.A.setColor(1357638635);
                canvas.drawRect(this.i, this.A);
            }
            G(yy3.b(this.n));
            return;
        }
        yy3.b(this.n);
    }

    public void i(u40 u40Var) {
        if (u40Var == null) {
            return;
        }
        this.w.add(u40Var);
    }

    public final void j(Canvas canvas, Matrix matrix, u40 u40Var, u40 u40Var2) {
        this.a.set((Path) u40Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (((Integer) u40Var2.h()).intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
    }

    public final void k(Canvas canvas, Matrix matrix, u40 u40Var, u40 u40Var2) {
        zi8.m(canvas, this.i, this.e);
        this.a.set((Path) u40Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (((Integer) u40Var2.h()).intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
        canvas.restore();
    }

    public final void l(Canvas canvas, Matrix matrix, u40 u40Var, u40 u40Var2) {
        zi8.m(canvas, this.i, this.d);
        canvas.drawRect(this.i, this.d);
        this.a.set((Path) u40Var.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (((Integer) u40Var2.h()).intValue() * 2.55f));
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void m(Canvas canvas, Matrix matrix, u40 u40Var, u40 u40Var2) {
        zi8.m(canvas, this.i, this.e);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (((Integer) u40Var2.h()).intValue() * 2.55f));
        this.a.set((Path) u40Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void n(Canvas canvas, Matrix matrix, u40 u40Var, u40 u40Var2) {
        zi8.m(canvas, this.i, this.f);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (((Integer) u40Var2.h()).intValue() * 2.55f));
        this.a.set((Path) u40Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    public final void o(Canvas canvas, Matrix matrix) {
        yy3.a("Layer#saveLayer");
        zi8.n(canvas, this.i, this.e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            s(canvas);
        }
        yy3.b("Layer#saveLayer");
        for (int i = 0; i < this.r.b().size(); i++) {
            Mask mask = (Mask) this.r.b().get(i);
            u40 u40Var = (u40) this.r.a().get(i);
            u40 u40Var2 = (u40) this.r.c().get(i);
            int i2 = C0059a.b[mask.a().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            if (mask.d()) {
                                l(canvas, matrix, u40Var, u40Var2);
                            } else {
                                j(canvas, matrix, u40Var, u40Var2);
                            }
                        }
                    } else if (mask.d()) {
                        m(canvas, matrix, u40Var, u40Var2);
                    } else {
                        k(canvas, matrix, u40Var, u40Var2);
                    }
                } else {
                    if (i == 0) {
                        this.d.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.d.setAlpha(255);
                        canvas.drawRect(this.i, this.d);
                    }
                    if (mask.d()) {
                        n(canvas, matrix, u40Var, u40Var2);
                    } else {
                        p(canvas, matrix, u40Var);
                    }
                }
            } else if (q()) {
                this.d.setAlpha(255);
                canvas.drawRect(this.i, this.d);
            }
        }
        yy3.a("Layer#restoreLayer");
        canvas.restore();
        yy3.b("Layer#restoreLayer");
    }

    public final void p(Canvas canvas, Matrix matrix, u40 u40Var) {
        this.a.set((Path) u40Var.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
    }

    public final boolean q() {
        if (this.r.a().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.r.b().size(); i++) {
            if (((Mask) this.r.b().get(i)).a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public final void r() {
        if (this.v != null) {
            return;
        }
        if (this.u == null) {
            this.v = Collections.emptyList();
            return;
        }
        this.v = new ArrayList();
        for (a aVar = this.u; aVar != null; aVar = aVar.u) {
            this.v.add(aVar);
        }
    }

    public final void s(Canvas canvas) {
        yy3.a("Layer#clearLayer");
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        yy3.b("Layer#clearLayer");
    }

    public abstract void t(Canvas canvas, Matrix matrix, int i);

    public ib0 v() {
        return this.q.a();
    }

    public BlurMaskFilter w(float f) {
        if (this.B == f) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f;
        return blurMaskFilter;
    }

    public px1 x() {
        return this.q.c();
    }

    public Layer y() {
        return this.q;
    }

    public void I(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
    }
}
