package o;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
/* loaded from: classes2.dex */
public abstract class vi4 {
    public static int a(int i, int i2) {
        return iv0.p(i, (Color.alpha(i) * i2) / 255);
    }

    public static int b(Context context, int i, int i2) {
        TypedValue a = ri4.a(context, i);
        if (a != null) {
            return a.data;
        }
        return i2;
    }

    public static int c(Context context, int i, String str) {
        return ri4.c(context, i, str);
    }

    public static int d(View view, int i) {
        return ri4.d(view, i);
    }

    public static int e(View view, int i, int i2) {
        return b(view.getContext(), i, i2);
    }

    public static boolean f(int i) {
        if (i != 0 && iv0.f(i) > 0.5d) {
            return true;
        }
        return false;
    }

    public static int g(int i, int i2) {
        return iv0.k(i2, i);
    }

    public static int h(int i, int i2, float f) {
        return g(i, iv0.p(i2, Math.round(Color.alpha(i2) * f)));
    }

    public static int i(View view, int i, int i2, float f) {
        return h(d(view, i), d(view, i2), f);
    }
}
