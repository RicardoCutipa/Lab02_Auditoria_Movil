package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public class yw5 {
    public static String a(Format format) {
        return b(format.getTag(), format.getThumbnail(), format.getDownloadUrl());
    }

    public static String b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && d(str)) {
            str2 = xn3.c(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return str3;
    }

    public static boolean c(String str) {
        ClassLoader classLoader = ax5.a().getClassLoader();
        if (classLoader != null) {
            try {
                return ((Boolean) classLoader.loadClass("com.snaptube.premium.extractor.utils.HostCompatUtils").getMethod("isSupport", String.class).invoke(null, str)).booleanValue();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static boolean d(String str) {
        if (str != null && str.startsWith("ins_")) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        if (ax5.b() > 6056001) {
            return true;
        }
        return false;
    }
}
