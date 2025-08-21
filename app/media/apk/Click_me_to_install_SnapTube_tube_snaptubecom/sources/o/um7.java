package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import androidx.appcompat.R$attr;
import java.lang.reflect.Field;
/* loaded from: classes3.dex */
public class um7 extends LayerDrawable {
    public um7(Context context, int i, int i2, boolean z) {
        super(new Drawable[]{c(i2, R$attr.colorControlHighlight, context, z), b(i, 0, context), a(i, R$attr.colorControlActivated, context, z)});
        setId(0, 16908288);
        setId(1, 16908303);
        setId(2, 16908301);
    }

    public static Drawable a(int i, int i2, Context context, boolean z) {
        return new ClipDrawable(c(i, i2, context, z), 3, 1);
    }

    public static Drawable b(int i, int i2, Context context) {
        return new ClipDrawable(d(i, i2, context), 3, 1);
    }

    public static Drawable c(int i, int i2, Context context, boolean z) {
        int i3;
        if (!z) {
            i3 = e(i2, context);
        } else {
            i3 = -1;
        }
        return d(i, i3, context);
    }

    public static Drawable d(int i, int i2, Context context) {
        y28 y28Var = new y28(ln.b(context, i));
        y28Var.mutate();
        if (i2 != -1) {
            y28Var.setTint(i2);
        }
        return y28Var;
    }

    public static int e(int i, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public final y28 f(int i) {
        String str;
        Drawable drawable;
        Drawable findDrawableByLayerId = findDrawableByLayerId(i);
        if (i != 16908288) {
            if (i == 16908301 || i == 16908303) {
                ClipDrawable clipDrawable = (ClipDrawable) findDrawableByLayerId;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 23) {
                    drawable = clipDrawable.getDrawable();
                    return (y28) drawable;
                }
                if (i2 >= 22) {
                    str = "mState";
                } else {
                    str = "mClipState";
                }
                try {
                    Field declaredField = clipDrawable.getClass().getDeclaredField(str);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(clipDrawable);
                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawable");
                    declaredField2.setAccessible(true);
                    return (y28) declaredField2.get(obj);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            throw new RuntimeException();
        }
        return (y28) findDrawableByLayerId;
    }

    public float g() {
        Drawable d = f(16908301).d();
        return d.getIntrinsicWidth() / d.getIntrinsicHeight();
    }

    public void h(int i) {
        f(16908288).e(i);
        f(16908303).e(i);
        f(16908301).e(i);
    }
}
