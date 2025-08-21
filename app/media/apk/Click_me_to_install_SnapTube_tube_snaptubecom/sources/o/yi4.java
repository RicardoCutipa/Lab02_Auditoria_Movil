package o;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.shape.MaterialShapeDrawable;
/* loaded from: classes2.dex */
public abstract class yi4 {
    public static y51 a(int i) {
        if (i != 0) {
            if (i != 1) {
                return b();
            }
            return new aa1();
        }
        return new wl6();
    }

    public static y51 b() {
        return new wl6();
    }

    public static x02 c() {
        return new x02();
    }

    public static void d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) background).Z(f);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            f(view, (MaterialShapeDrawable) background);
        }
    }

    public static void f(View view, MaterialShapeDrawable materialShapeDrawable) {
        if (materialShapeDrawable.R()) {
            materialShapeDrawable.e0(cv8.g(view));
        }
    }
}
