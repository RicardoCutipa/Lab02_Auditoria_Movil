package com.intercom.commons.utilities;

import android.content.Context;
import android.content.pm.PackageManager;
/* loaded from: classes2.dex */
public class DeviceUtils {
    public static String getAppName(Context context) {
        String packageName = context.getPackageName();
        if (packageName == null) {
            return "";
        }
        return packageName;
    }

    public static String getAppVersion(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str == null) {
                return "";
            }
            return str;
        } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            return "";
        }
    }

    public static boolean hasPermission(Context context, String str) {
        if (context.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }
}
