package o;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import androidx.core.content.ContextCompat;
/* loaded from: classes3.dex */
public abstract class sl1 {
    public static int a(Activity activity) {
        return b(activity.getWindowManager().getDefaultDisplay().getRotation(), activity.getResources().getConfiguration().orientation);
    }

    public static int b(int i, int i2) {
        if (1 == i2) {
            if (i == 1 || i == 2) {
                return 9;
            }
            return 1;
        } else if (2 != i2) {
            return 9;
        } else {
            if (i != 2 && i != 3) {
                return 0;
            }
            return 8;
        }
    }

    public static boolean c(Context context) {
        if (context == null || !d(context, "android.permission.INTERNET")) {
            return false;
        }
        if (!d(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        try {
            return ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo().isConnected();
        } catch (NullPointerException unused) {
            return false;
        }
    }

    public static boolean d(Context context, String str) {
        c26.a(context);
        c26.a(str);
        try {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
