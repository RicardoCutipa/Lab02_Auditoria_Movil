package o;

import android.graphics.Matrix;
import android.view.View;
/* loaded from: classes.dex */
public class lv8 extends iv8 {
    public static boolean f = true;
    public static boolean g = true;

    @Override // o.rv8
    public void h(View view, Matrix matrix) {
        if (f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
    }

    @Override // o.rv8
    public void i(View view, Matrix matrix) {
        if (g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                g = false;
            }
        }
    }
}
