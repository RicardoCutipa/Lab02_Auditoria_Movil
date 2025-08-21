package o;

import android.content.Context;
import android.util.DisplayMetrics;
/* loaded from: classes5.dex */
public class xn1 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final int e;

    public xn1(DisplayMetrics displayMetrics) {
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int a = gj9.a(displayMetrics, i);
        int a2 = gj9.a(displayMetrics, i2);
        float f = i / displayMetrics.xdpi;
        float f2 = i2 / displayMetrics.ydpi;
        if (i > i2) {
            this.a = a2;
            this.b = a;
            this.c = f2;
            this.d = f;
        } else {
            this.a = a;
            this.b = a2;
            this.c = f;
            this.d = f2;
        }
        this.e = Math.round(displayMetrics.density);
    }

    public static int a(Context context) {
        return gj9.b(context);
    }
}
