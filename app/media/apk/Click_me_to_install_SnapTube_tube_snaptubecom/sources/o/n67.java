package o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class n67 extends com.airbnb.lottie.model.layer.a {
    public final q31 D;
    public final com.airbnb.lottie.model.layer.b E;

    public n67(LottieDrawable lottieDrawable, Layer layer, com.airbnb.lottie.model.layer.b bVar) {
        super(lottieDrawable, layer);
        this.E = bVar;
        q31 q31Var = new q31(lottieDrawable, this, new k67("__container", layer.n(), false));
        this.D = q31Var;
        q31Var.b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void I(gy3 gy3Var, int i, List list, gy3 gy3Var2) {
        this.D.c(gy3Var, i, list, gy3Var2);
    }

    @Override // com.airbnb.lottie.model.layer.a, o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        super.f(rectF, matrix, z);
        this.D.f(rectF, this.f73o, z);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        this.D.h(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public ib0 v() {
        ib0 v = super.v();
        if (v != null) {
            return v;
        }
        return this.E.v();
    }

    @Override // com.airbnb.lottie.model.layer.a
    public px1 x() {
        px1 x = super.x();
        if (x != null) {
            return x;
        }
        return this.E.x();
    }
}
