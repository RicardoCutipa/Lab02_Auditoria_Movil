package o;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.phoenix.slog.record.log.ILog;
import com.snaptube.premium.app.PhoenixApplication;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Locale;
/* loaded from: classes3.dex */
public class no6 {
    public static String a(String str) {
        return ILog.i0;
    }

    public static String b(String str) {
        String h = og8.h(str, "unknown");
        return ILog.h0 + h + "/";
    }

    public static String c(String str) {
        return rh2.i(ILog.k0, d(str));
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            str = ng4.e(str);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return str + ".log";
    }

    public static String e(String str) {
        return ILog.j0;
    }

    public static String f(String str, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        return str + "_" + pd1.j(currentTimeMillis, new SimpleDateFormat("yyyyMMdd", Locale.US)) + "_" + currentTimeMillis + "_" + i + ".log";
    }

    public static int g(int i, int i2) {
        return (i + 1) % i2;
    }

    public static String h(Context context) {
        File[] externalFilesDirs;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (di2.y(absolutePath) < 83886080) {
            for (File file : ContextCompat.getExternalFilesDirs(context, null)) {
                if (file != null && di2.d(file.getAbsoluteFile())) {
                    return file.getAbsolutePath();
                }
            }
        }
        return absolutePath;
    }

    public static boolean i(boolean z) {
        Context y = PhoenixApplication.y();
        if (!z35.G(y) && (!z || !z35.B(y))) {
            return false;
        }
        return true;
    }

    public static boolean j(String str) {
        return "log".equals(rh2.c(str));
    }
}
