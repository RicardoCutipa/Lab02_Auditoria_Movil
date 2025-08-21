package o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ViewGroup;
/* loaded from: classes3.dex */
public class yv7 {
    public static Activity a(Context context) {
        boolean z;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            while (true) {
                z = context instanceof Activity;
                if (z || !(context instanceof ContextWrapper)) {
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (z) {
                return (Activity) context;
            }
            return null;
        }
        return null;
    }

    public static ViewGroup b(Activity activity) {
        if (c(activity) && activity.getWindow() != null) {
            return (ViewGroup) activity.getWindow().getDecorView();
        }
        return null;
    }

    public static boolean c(Context context) {
        Activity a = a(context);
        if (a == null || a.isFinishing() || a.isDestroyed()) {
            return false;
        }
        return true;
    }
}
