package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
/* loaded from: classes.dex */
public class zq7 extends g70 {
    public final com.airbnb.lottie.model.layer.a r;
    public final String s;
    public final boolean t;
    public final u40 u;
    public u40 v;

    public zq7(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, ShapeStroke shapeStroke) {
        super(lottieDrawable, aVar, shapeStroke.b().toPaintCap(), shapeStroke.e().toPaintJoin(), shapeStroke.g(), shapeStroke.i(), shapeStroke.j(), shapeStroke.f(), shapeStroke.d());
        this.r = aVar;
        this.s = shapeStroke.h();
        this.t = shapeStroke.k();
        u40 a = shapeStroke.c().a();
        this.u = a;
        a.a(this);
        aVar.i(a);
    }

    @Override // o.g70, o.hy3
    public void d(Object obj, be4 be4Var) {
        super.d(obj, be4Var);
        if (obj == wd4.b) {
            this.u.n(be4Var);
        } else if (obj == wd4.K) {
            u40 u40Var = this.v;
            if (u40Var != null) {
                this.r.H(u40Var);
            }
            if (be4Var == null) {
                this.v = null;
                return;
            }
            xj8 xj8Var = new xj8(be4Var);
            this.v = xj8Var;
            xj8Var.a(this);
            this.r.i(this.u);
        }
    }

    @Override // o.p31
    public String getName() {
        return this.s;
    }

    @Override // o.g70, o.kx1
    public void h(Canvas canvas, Matrix matrix, int i) {
        if (this.t) {
            return;
        }
        this.i.setColor(((ev0) this.u).p());
        u40 u40Var = this.v;
        if (u40Var != null) {
            this.i.setColorFilter((ColorFilter) u40Var.h());
        }
        super.h(canvas, matrix, i);
    }
}
