package com.bytedance.boost_multidex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.File;
import java.util.StringTokenizer;
/* loaded from: classes.dex */
public class BoostMultiDex {
    public static Result install(Context context) {
        return install(context, null);
    }

    public static boolean isOptimizeProcess(String str) {
        return Utility.isOptimizeProcess(str);
    }

    private static boolean isVMCapable(String str) {
        String str2;
        String str3;
        boolean z5 = false;
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            String str4 = null;
            if (stringTokenizer.hasMoreTokens()) {
                str3 = stringTokenizer.nextToken();
            } else {
                str3 = null;
            }
            if (stringTokenizer.hasMoreTokens()) {
                str4 = stringTokenizer.nextToken();
            }
            if (str3 != null && str4 != null) {
                try {
                    int parseInt = Integer.parseInt(str3);
                    int parseInt2 = Integer.parseInt(str4);
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z5 = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        Monitor monitor = Monitor.get();
        StringBuilder sb = new StringBuilder();
        sb.append("VM with version ");
        sb.append(str);
        if (z5) {
            str2 = " has support";
        } else {
            str2 = " does not have support";
        }
        sb.append(str2);
        monitor.logInfo(sb.toString());
        return z5;
    }

    public static Result install(Context context, Monitor monitor) {
        ApplicationInfo applicationInfo;
        Monitor.init(monitor);
        Monitor monitor2 = Monitor.get();
        monitor2.logInfo("BoostMultiDex is installing, version is 1.0.1");
        if (isVMCapable(System.getProperty("java.vm.version"))) {
            monitor2.logInfo("BoostMultiDex support library is disabled for VM capable");
            return null;
        }
        Result result = Result.get();
        try {
            applicationInfo = context.getApplicationInfo();
        } catch (Throwable th) {
            monitor2.logError("BoostMultiDex installation failure", th);
            result.setFatalThrowable(th);
        }
        if (applicationInfo != null) {
            File file = new File(applicationInfo.sourceDir);
            String processName = monitor2.getProcessName();
            if (processName == null) {
                processName = Utility.getCurProcessName(context);
            }
            if (Utility.isOptimizeProcess(processName)) {
                new DexInstallProcessor().doInstallationInOptProcess(context, file);
                return null;
            }
            new DexInstallProcessor().doInstallation(context, file, result);
            monitor2.logInfo("install done");
            return result;
        }
        throw new RuntimeException("ApplicationInfo is NULL.");
    }
}
