package o;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.lang.reflect.InvocationTargetException;
/* loaded from: classes4.dex */
public class no5 {
    public static boolean a() {
        return n("android.permission.ACCESS_COARSE_LOCATION");
    }

    public static boolean b() {
        boolean isExternalStorageManager;
        if (Build.VERSION.SDK_INT >= 30) {
            isExternalStorageManager = Environment.isExternalStorageManager();
            return isExternalStorageManager;
        }
        return false;
    }

    public static boolean c() {
        if (!n("android.permission.WRITE_EXTERNAL_STORAGE") && !b()) {
            return false;
        }
        return true;
    }

    public static boolean d() {
        if (!n("android.permission.READ_EXTERNAL_STORAGE") && !b()) {
            return false;
        }
        return true;
    }

    public static String e() {
        if (Build.VERSION.SDK_INT < 30) {
            return "android.permission.WRITE_EXTERNAL_STORAGE";
        }
        return "android.permission.MANAGE_EXTERNAL_STORAGE";
    }

    public static boolean f() {
        boolean canDrawOverlays;
        if (Build.VERSION.SDK_INT >= 23) {
            canDrawOverlays = Settings.canDrawOverlays(GlobalConfig.getAppContext());
            return canDrawOverlays;
        } else if (vv7.c0()) {
            try {
                return j(GlobalConfig.getAppContext(), "OP_SYSTEM_ALERT_WINDOW");
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } else {
            return true;
        }
    }

    public static boolean g() {
        if (Build.VERSION.SDK_INT < 30) {
            return c();
        }
        return b();
    }

    public static boolean h(Context context) {
        boolean canRequestPackageInstalls;
        if (Build.VERSION.SDK_INT >= 26) {
            canRequestPackageInstalls = context.getPackageManager().canRequestPackageInstalls();
            return canRequestPackageInstalls;
        } else if (Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps", 0) != 1) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean i(Context context) {
        int i;
        try {
            i = ((AppOpsManager) context.getSystemService("appops")).checkOpNoThrow("android:picture_in_picture", Process.myUid(), context.getPackageName());
        } catch (Exception e) {
            e.printStackTrace();
            i = 1;
        }
        if (i == 0) {
            return true;
        }
        return false;
    }

    public static boolean j(Context context, String str) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getPackageName();
        int i = applicationInfo.uid;
        Object systemService = context.getSystemService("appops");
        try {
            Class<?> cls = Class.forName("android.app.AppOpsManager");
            Class<?> cls2 = Integer.TYPE;
            if (lc5.d(cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(systemService, Integer.valueOf(cls.getDeclaredField(str).getInt(Integer.class)), Integer.valueOf(i), packageName).toString(), -1) == 0) {
                return true;
            }
            return false;
        } catch (ClassNotFoundException unused) {
            throw new UnknownError("class not found");
        } catch (IllegalAccessException unused2) {
            throw new UnknownError("illegal access");
        } catch (NoSuchFieldException unused3) {
            throw new UnknownError("no such field");
        } catch (NoSuchMethodException unused4) {
            throw new UnknownError("no such method");
        } catch (InvocationTargetException unused5) {
            throw new UnknownError("invocation target");
        }
    }

    public static boolean k(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1925850455:
                if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                    c = 0;
                    break;
                }
                break;
            case -1813079487:
                if (str.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    c = 1;
                    break;
                }
                break;
            case 1365911975:
                if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (!ai.e()) {
                    return true;
                }
                return n("android.permission.POST_NOTIFICATIONS");
            case 1:
                return b();
            case 2:
                return c();
            default:
                return false;
        }
    }

    public static boolean l() {
        if (Build.VERSION.SDK_INT < 30) {
            return true;
        }
        Context appContext = GlobalConfig.getAppContext();
        try {
            if (appContext.getPackageManager().getPermissionInfo("com.android.permission.GET_INSTALLED_APPS", 0) != null) {
                if (ContextCompat.checkSelfPermission(appContext, "com.android.permission.GET_INSTALLED_APPS") == 0) {
                    return true;
                }
                return false;
            }
        } catch (Exception e) {
            ProductionEnv.w("PermissionUtils", e);
        }
        return true;
    }

    public static boolean m() {
        return n("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean n(String str) {
        if (!ai.i() || ContextCompat.checkSelfPermission(GlobalConfig.getAppContext(), str) == 0) {
            return true;
        }
        return false;
    }
}
