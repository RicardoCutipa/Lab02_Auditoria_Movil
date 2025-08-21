package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
/* loaded from: classes4.dex */
public class ev8 {
    public static void a(View view) {
        view.setSystemUiVisibility(view.getSystemUiVisibility() & (-4103));
    }

    public static void b(View view) {
        view.setSystemUiVisibility(3846);
    }

    public static Bitmap c(View view) {
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width * height <= 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    public static void d(View view) {
        view.setSystemUiVisibility(view.getSystemUiVisibility() | 4102);
    }

    public static void e(View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.getClipChildren() != z) {
                viewGroup.setClipChildren(z);
            }
        }
    }

    public static void f(View view, boolean z) {
        g(view, z, null);
    }

    public static void g(View view, boolean z, View... viewArr) {
        if (view == null) {
            return;
        }
        if (viewArr != null) {
            for (View view2 : viewArr) {
                if (view == view2) {
                    return;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                g(viewGroup.getChildAt(i), z, viewArr);
            }
        }
        view.setEnabled(z);
    }

    public static void h(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void i(View view) {
        view.setSystemUiVisibility(1792);
    }
}
