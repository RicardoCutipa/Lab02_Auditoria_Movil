package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.List;
import o.be4;
import o.gc4;
import o.gi;
import o.gy3;
import o.pc4;
import o.u40;
import o.wd4;
import o.xj8;
import o.yy3;
import o.zi8;
/* loaded from: classes.dex */
public class b extends com.airbnb.lottie.model.layer.a {
    public u40 D;
    public final List E;
    public final RectF F;
    public final RectF G;
    public final Paint H;
    public boolean I;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(LottieDrawable lottieDrawable, Layer layer, List list, pc4 pc4Var) {
        super(lottieDrawable, layer);
        int i;
        com.airbnb.lottie.model.layer.a aVar;
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Paint();
        this.I = true;
        gi u = layer.u();
        if (u != null) {
            u40 a2 = u.a();
            this.D = a2;
            i(a2);
            this.D.a(this);
        } else {
            this.D = null;
        }
        gc4 gc4Var = new gc4(pc4Var.k().size());
        int size = list.size() - 1;
        com.airbnb.lottie.model.layer.a aVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = (Layer) list.get(size);
            com.airbnb.lottie.model.layer.a u2 = com.airbnb.lottie.model.layer.a.u(this, layer2, lottieDrawable, pc4Var);
            if (u2 != null) {
                gc4Var.l(u2.y().d(), u2);
                if (aVar2 != null) {
                    aVar2.J(u2);
                    aVar2 = null;
                } else {
                    this.E.add(0, u2);
                    int i2 = a.a[layer2.h().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        aVar2 = u2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < gc4Var.o(); i++) {
            com.airbnb.lottie.model.layer.a aVar3 = (com.airbnb.lottie.model.layer.a) gc4Var.g(gc4Var.k(i));
            if (aVar3 != null && (aVar = (com.airbnb.lottie.model.layer.a) gc4Var.g(aVar3.y().j())) != null) {
                aVar3.L(aVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void I(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        for (int i2 = 0; i2 < this.E.size(); i2++) {
            ((com.airbnb.lottie.model.layer.a) this.E.get(i2)).c(gy3Var, i, list, gy3Var2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void K(boolean z) {
        super.K(z);
        for (com.airbnb.lottie.model.layer.a aVar : this.E) {
            aVar.K(z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void M(float f) {
        super.M(f);
        if (this.D != null) {
            f = ((((Float) this.D.h()).floatValue() * this.q.b().i()) - this.q.b().p()) / (this.p.J().e() + 0.01f);
        }
        if (this.D == null) {
            f -= this.q.r();
        }
        if (this.q.v() != 0.0f && !"__container".equals(this.q.i())) {
            f /= this.q.v();
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            ((com.airbnb.lottie.model.layer.a) this.E.get(size)).M(f);
        }
    }

    public void P(boolean z) {
        this.I = z;
    }

    @Override // com.airbnb.lottie.model.layer.a, o.hy3
    public void d(Object obj, be4 be4Var) {
        super.d(obj, be4Var);
        if (obj == wd4.E) {
            if (be4Var == null) {
                u40 u40Var = this.D;
                if (u40Var != null) {
                    u40Var.n(null);
                    return;
                }
                return;
            }
            xj8 xj8Var = new xj8(be4Var);
            this.D = xj8Var;
            xj8Var.a(this);
            i(this.D);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        super.f(rectF, matrix, z);
        for (int size = this.E.size() - 1; size >= 0; size--) {
            this.F.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((com.airbnb.lottie.model.layer.a) this.E.get(size)).f(this.F, this.f73o, true);
            rectF.union(this.F);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        boolean clipRect;
        yy3.a("CompositionLayer#draw");
        this.G.set(0.0f, 0.0f, this.q.l(), this.q.k());
        matrix.mapRect(this.G);
        if (this.p.e0() && this.E.size() > 1 && i != 255) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.H.setAlpha(i);
            zi8.m(canvas, this.G, this.H);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            if ((this.I || !"__container".equals(this.q.i())) && !this.G.isEmpty()) {
                clipRect = canvas.clipRect(this.G);
            } else {
                clipRect = true;
            }
            if (clipRect) {
                ((com.airbnb.lottie.model.layer.a) this.E.get(size)).h(canvas, matrix, i);
            }
        }
        canvas.restore();
        yy3.b("CompositionLayer#draw");
    }
}
