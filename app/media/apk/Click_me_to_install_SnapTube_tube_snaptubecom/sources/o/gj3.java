package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
/* loaded from: classes.dex */
public class gj3 extends com.airbnb.lottie.model.layer.a {
    public final Paint D;
    public final Rect E;
    public final Rect F;
    public final rd4 G;
    public u40 H;
    public u40 I;

    public gj3(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.D = new cz3(3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = lottieDrawable.P(layer.m());
    }

    public final Bitmap P() {
        Bitmap bitmap;
        u40 u40Var = this.I;
        if (u40Var != null && (bitmap = (Bitmap) u40Var.h()) != null) {
            return bitmap;
        }
        Bitmap H = this.p.H(this.q.m());
        if (H != null) {
            return H;
        }
        rd4 rd4Var = this.G;
        if (rd4Var != null) {
            return rd4Var.a();
        }
        return null;
    }

    @Override // com.airbnb.lottie.model.layer.a, o.hy3
    public void d(Object obj, be4 be4Var) {
        super.d(obj, be4Var);
        if (obj == wd4.K) {
            if (be4Var == null) {
                this.H = null;
            } else {
                this.H = new xj8(be4Var);
            }
        } else if (obj == wd4.N) {
            if (be4Var == null) {
                this.I = null;
            } else {
                this.I = new xj8(be4Var);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        super.f(rectF, matrix, z);
        if (this.G != null) {
            float e = zi8.e();
            rectF.set(0.0f, 0.0f, this.G.e() * e, this.G.c() * e);
            this.f73o.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        Bitmap P = P();
        if (P != null && !P.isRecycled() && this.G != null) {
            float e = zi8.e();
            this.D.setAlpha(i);
            u40 u40Var = this.H;
            if (u40Var != null) {
                this.D.setColorFilter((ColorFilter) u40Var.h());
            }
            canvas.save();
            canvas.concat(matrix);
            this.E.set(0, 0, P.getWidth(), P.getHeight());
            if (this.p.Q()) {
                this.F.set(0, 0, (int) (this.G.e() * e), (int) (this.G.c() * e));
            } else {
                this.F.set(0, 0, (int) (P.getWidth() * e), (int) (P.getHeight() * e));
            }
            canvas.drawBitmap(P, this.E, this.F, this.D);
            canvas.restore();
        }
    }
}
