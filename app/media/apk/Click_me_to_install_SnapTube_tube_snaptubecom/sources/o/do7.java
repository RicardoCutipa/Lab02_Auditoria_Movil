package o;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public class do7 {
    public static void a(Context context, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = b(context);
        }
    }

    public static int b(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier <= 0) {
                return 0;
            }
            return context.getResources().getDimensionPixelSize(identifier);
        } catch (Resources.NotFoundException e) {
            ProductionEnv.throwExceptForDebugging("IllegalArgumentException", new RuntimeException("getStatusBarHeight failed", e));
            return jk1.b(context, 24);
        }
    }

    public static boolean c(Activity activity) {
        int i;
        if (activity == null) {
            return false;
        }
        try {
            i = activity.getResources().getConfiguration().uiMode & 48;
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        if (i != 32) {
            return false;
        }
        return true;
    }

    public static void d(Window window, boolean z) {
        int i;
        if (Build.VERSION.SDK_INT >= 26) {
            View decorView = window.getDecorView();
            window.clearFlags(134217728);
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (z) {
                i = systemUiVisibility & (-17);
            } else {
                i = systemUiVisibility | 16;
            }
            decorView.setSystemUiVisibility(i);
        }
    }

    public static void e(Activity activity) {
        Window window = activity.getWindow();
        window.clearFlags(201326592);
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility() | 1792;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            systemUiVisibility &= -17;
        }
        if (i >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        window.getDecorView().setSystemUiVisibility(systemUiVisibility);
        window.addFlags(Integer.MIN_VALUE);
        window.setNavigationBarColor(0);
    }
}
