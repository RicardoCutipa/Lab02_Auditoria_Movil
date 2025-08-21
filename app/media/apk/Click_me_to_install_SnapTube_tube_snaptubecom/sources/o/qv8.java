package o;

import android.graphics.Matrix;
import android.view.View;
/* loaded from: classes.dex */
public class qv8 extends pv8 {
    @Override // o.iv8, o.rv8
    public float c(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // o.nv8, o.rv8
    public void e(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // o.iv8, o.rv8
    public void f(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // o.pv8, o.rv8
    public void g(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // o.lv8, o.rv8
    public void h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // o.lv8, o.rv8
    public void i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
