package o;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public final class qh {
    public static final qh a = new qh();

    public final void a(Activity activity) {
        cr3.f(activity, "activity");
        if (Build.VERSION.SDK_INT == 26 && c(activity)) {
            b(activity);
        }
    }

    public final boolean b(Activity activity) {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(activity);
            cr3.d(obj, "null cannot be cast to non-null type android.content.pm.ActivityInfo");
            ((ActivityInfo) obj).screenOrientation = -1;
            declaredField.setAccessible(false);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean c(Activity activity) {
        Method method;
        boolean booleanValue;
        boolean z = false;
        try {
            Object obj = Class.forName("com.android.internal.R$styleable").getField("Window").get(null);
            cr3.d(obj, "null cannot be cast to non-null type kotlin.IntArray");
            TypedArray obtainStyledAttributes = activity.obtainStyledAttributes((int[]) obj);
            cr3.e(obtainStyledAttributes, "activity.obtainStyledAttributes(styleableRes)");
            try {
                method = ActivityInfo.class.getMethod("isTranslucentOrFloating", TypedArray.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, obtainStyledAttributes);
                cr3.d(invoke, "null cannot be cast to non-null type kotlin.Boolean");
                booleanValue = ((Boolean) invoke).booleanValue();
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            method.setAccessible(false);
            ProductionEnv.d("AndroidOFixUtils", "isTranslucentOrFloating=" + booleanValue);
            return booleanValue;
        } catch (Exception e3) {
            e = e3;
            z = booleanValue;
            e.printStackTrace();
            return z;
        }
    }
}
