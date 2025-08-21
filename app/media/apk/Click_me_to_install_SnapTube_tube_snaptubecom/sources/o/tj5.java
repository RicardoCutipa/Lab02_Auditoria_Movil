package o;

import android.os.Build;
import android.text.TextUtils;
/* loaded from: classes3.dex */
public class tj5 {
    public static int a() {
        int i = Build.VERSION.SDK_INT;
        if (i <= 34) {
            return i;
        }
        return 30;
    }

    public static String b() {
        return c(a());
    }

    public static String c(int i) {
        switch (i) {
            case 21:
                return "Android 5.0 Lollipop";
            case 22:
                return "Android 5.1 Lollipop";
            case 23:
                return "Android 6.0 Marshmallow";
            case 24:
                return "Android 7.0 Nougat";
            case 25:
                return "Android 7.1 Nougat";
            case 26:
                return "Android 8.0 Oreo";
            case 27:
                return "Android 8.1 Oreo";
            case 28:
                return "Android 9.0 Pie";
            case 29:
                return "Android 10";
            case 30:
            default:
                return "Android 11";
            case 31:
                return "Android 12";
            case 32:
                return "Android 12L";
            case 33:
                return "Android 13";
            case 34:
                return "Android 14";
        }
    }

    public static String d() {
        int indexOf;
        String b = b();
        if (!TextUtils.isEmpty(b) && (indexOf = b.indexOf("Android ")) > 0) {
            return b.substring(indexOf);
        }
        return "11";
    }
}
