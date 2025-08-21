package o;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
/* loaded from: classes4.dex */
public class lk0 {
    public static boolean a() {
        String B0 = Config.B0();
        if (TextUtils.isEmpty(B0)) {
            return false;
        }
        File file = new File(B0);
        if (!file.exists()) {
            return false;
        }
        if (file.delete()) {
            Config.O5(null);
            Config.M5(null);
            return true;
        }
        return true;
    }

    public static synchronized File b(Context context, String str) {
        synchronized (lk0.class) {
            if (context != null) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        File file = (File) com.bumptech.glide.a.v(context).f().Q0(str).V0().get();
                        String c = c();
                        if (TextUtils.isEmpty(c)) {
                            return null;
                        }
                        String[] split = str.split(".");
                        String str2 = "png";
                        if (split.length - 1 > 0) {
                            str2 = split[split.length - 1];
                        }
                        File file2 = new File(c);
                        File file3 = new File(file2, "share." + str2);
                        di2.g(file, file3);
                        return file3;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                } finally {
                }
            }
            return null;
        }
    }

    public static String c() {
        return GlobalConfig.getExternalContentDirectoryV30(GlobalConfig.ContentDir.APP);
    }

    public static synchronized File d(Context context, String str, String str2, String str3) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        synchronized (lk0.class) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                packageInfo = null;
            }
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                String str4 = applicationInfo.sourceDir;
                int i = packageInfo.versionCode;
                File file = new File(str4);
                String c = c();
                if (TextUtils.isEmpty(c)) {
                    return file;
                }
                File file2 = new File(new File(c), "Click_me_to_install_SnapTube.apk");
                if (e(file2, i)) {
                    if ((str2 != null && !str2.equalsIgnoreCase(Config.o0())) || (str3 != null && !str3.equalsIgnoreCase(Config.x0()))) {
                        fm.b(GlobalConfig.getAppContext(), file2.getAbsolutePath(), str2, str3);
                        Config.M5(str2);
                        Config.N5(str3);
                    }
                    return file2;
                }
                File f = f(file, file2, i, str2, str3);
                if (f != null) {
                    file = f;
                }
                return file;
            }
            return null;
        }
    }

    public static boolean e(File file, int i) {
        if (file.isFile() && file.exists()) {
            long z0 = Config.z0();
            long y0 = Config.y0();
            int A0 = Config.A0();
            if (z0 != -1 && y0 != -1 && A0 != -1 && z0 == file.lastModified() && y0 == file.length() && i == A0) {
                return true;
            }
            a();
            return false;
        }
        a();
        return false;
    }

    public static File f(File file, File file2, int i, String str, String str2) {
        if (di2.g(file, file2) && fm.b(GlobalConfig.getAppContext(), file2.getAbsolutePath(), str, str2)) {
            Config.Q5(file2.lastModified());
            Config.P5(file2.length());
            Config.R5(i);
            Config.O5(file2.getAbsolutePath());
            Config.M5(str);
            Config.N5(str2);
            return file2;
        }
        return null;
    }
}
