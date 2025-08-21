package o;

import android.os.Build;
import java.util.Locale;
/* loaded from: classes2.dex */
public abstract class sh4 {
    public static boolean a() {
        if (!b() && !d()) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("lge");
    }

    public static boolean c() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("meizu");
    }

    public static boolean d() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("samsung");
    }
}
