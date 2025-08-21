package com.bytedance.boost_multidex;

import android.os.Build;
import java.io.File;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
final class BoostNative {
    private static volatile boolean alreadyInit;
    private static boolean supportFastLoadDex;

    static {
        Monitor.get().loadLibrary(Constants.BOOST_MULTIDEX_DIR_NAME);
    }

    private static void checkSupportFastLoad(Result result) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
            int i6 = Build.VERSION.SDK_INT;
            String str = (String) declaredMethod.invoke(null, "persist.sys.dalvik.vm.lib", null);
            result.vmLibName = str;
            Monitor monitor = Monitor.get();
            monitor.logInfo("VM lib is " + str);
            if ("libart.so".equals(str)) {
                Monitor.get().logWarning("VM lib is art, skip!");
                return;
            }
            String str2 = (String) declaredMethod.invoke(null, "ro.yunos.version", null);
            if ((str2 != null && !str2.isEmpty()) || new File(Constants.LIB_YUNOS_PATH).exists()) {
                result.isYunOS = true;
                Monitor monitor2 = Monitor.get();
                monitor2.logWarning("Yun os is " + str2 + ", skip boost!");
                return;
            }
            boolean initialize = initialize(i6, RuntimeException.class);
            supportFastLoadDex = initialize;
            result.supportFastLoadDex = initialize;
        } catch (Throwable th) {
            result.addUnFatalThrowable(th);
            Monitor.get().logWarning("Fail to init", th);
        }
    }

    private static native boolean initialize(int i6, Class<RuntimeException> cls);

    public static synchronized boolean isSupportFastLoad() {
        boolean z5;
        synchronized (BoostNative.class) {
            if (!alreadyInit) {
                checkSupportFastLoad(Result.get());
                alreadyInit = true;
            }
            z5 = supportFastLoadDex;
        }
        return z5;
    }

    public static native Object loadDirectDex(String str, byte[] bArr);

    public static native boolean makeOptDexFile(String str, String str2);

    public static native long obtainCheckSum(String str);

    public static native void recoverAction();
}
