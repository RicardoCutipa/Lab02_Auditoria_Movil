package o;

import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public abstract class vl6 extends Drawable {
    public static final double a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f, float f2, boolean z) {
        if (z) {
            return (float) (f + ((1.0d - a) * f2));
        }
        return f;
    }

    public static float b(float f, float f2, boolean z) {
        if (z) {
            return (float) ((f * 1.5f) + ((1.0d - a) * f2));
        }
        return f * 1.5f;
    }
}
