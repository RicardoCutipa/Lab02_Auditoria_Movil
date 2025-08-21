package o;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;
/* loaded from: classes.dex */
public class uh7 extends com.airbnb.lottie.model.layer.a {
    public final RectF D;
    public final Paint E;
    public final float[] F;
    public final Path G;
    public final Layer H;
    public u40 I;

    public uh7(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.D = new RectF();
        cz3 cz3Var = new cz3();
        this.E = cz3Var;
        this.F = new float[8];
        this.G = new Path();
        this.H = layer;
        cz3Var.setAlpha(0);
        cz3Var.setStyle(Paint.Style.FILL);
        cz3Var.setColor(layer.o());
    }

    @Override // com.airbnb.lottie.model.layer.a, o.hy3
    public void d(Object obj, be4 be4Var) {
        super.d(obj, be4Var);
        if (obj == wd4.K) {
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
        this.D.set(0.0f, 0.0f, this.H.q(), this.H.p());
        this.f73o.mapRect(this.D);
        rectF.set(this.D);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        int intValue;
        int alpha = Color.alpha(this.H.o());
        if (alpha == 0) {
            return;
        }
        if (this.x.h() == null) {
            intValue = 100;
        } else {
            intValue = ((Integer) this.x.h().h()).intValue();
        }
        int i2 = (int) ((i / 255.0f) * (((alpha / 255.0f) * intValue) / 100.0f) * 255.0f);
        this.E.setAlpha(i2);
        u40 u40Var = this.I;
        if (u40Var != null) {
            this.E.setColorFilter((ColorFilter) u40Var.h());
        }
        if (i2 > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.H.q();
            float[] fArr2 = this.F;
            fArr2[3] = 0.0f;
            fArr2[4] = this.H.q();
            this.F[5] = this.H.p();
            float[] fArr3 = this.F;
            fArr3[6] = 0.0f;
            fArr3[7] = this.H.p();
            matrix.mapPoints(this.F);
            this.G.reset();
            Path path = this.G;
            float[] fArr4 = this.F;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.G;
            float[] fArr5 = this.F;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.G;
            float[] fArr6 = this.F;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.G;
            float[] fArr7 = this.F;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.G;
            float[] fArr8 = this.F;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.G.close();
            canvas.drawPath(this.G, this.E);
        }
    }
}
