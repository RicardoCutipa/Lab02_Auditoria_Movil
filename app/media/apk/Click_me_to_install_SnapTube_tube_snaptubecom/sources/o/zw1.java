package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.core.content.ContextCompat;
/* loaded from: classes4.dex */
public class zw1 {
    public static Drawable a(Context context, Drawable drawable, int i) {
        if (drawable == null) {
            return null;
        }
        Drawable mutate = drawable.mutate();
        mutate.setTint(ContextCompat.getColor(context, i));
        return mutate;
    }

    public static Drawable b(int i, int i2, float f) {
        return new RippleDrawable(ColorStateList.valueOf(i2), f(i, f), null);
    }

    public static Drawable c(int i, int i2, float[] fArr) {
        return new RippleDrawable(ColorStateList.valueOf(i2), g(i, fArr), null);
    }

    public static Drawable d(int i, int i2, float f) {
        return b(i, i2, f);
    }

    public static Drawable e(int i, int i2, float[] fArr) {
        return c(i, i2, fArr);
    }

    public static Drawable f(int i, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public static Drawable g(int i, float[] fArr) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public static ColorStateList h(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{-16842913}, new int[]{16842913}}, new int[]{i, i2});
    }

    public static Drawable i(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842913}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }
}
