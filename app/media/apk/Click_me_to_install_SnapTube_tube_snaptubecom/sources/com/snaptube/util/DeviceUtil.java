package com.snaptube.util;

import android.app.ActivityManager;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.wandoujia.base.config.GlobalConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class DeviceUtil {
    public static LEVEL a;
    public static long b;
    public static long c;
    public static int d;
    public static final FileFilter e = new a();

    /* loaded from: classes4.dex */
    public enum LEVEL {
        BEST(5),
        HIGH(4),
        MIDDLE(3),
        LOW(2),
        BAD(1),
        UN_KNOW(-1);
        
        int value;

        LEVEL(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: classes4.dex */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    public static int a(String str) {
        File[] listFiles = new File(str).listFiles(e);
        if (listFiles == null) {
            return 0;
        }
        return listFiles.length;
    }

    public static int b(String str) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            if (readLine != null && readLine.matches("0-[\\d]+$")) {
                int parseInt = Integer.parseInt(readLine.substring(2)) + 1;
                try {
                    fileInputStream.close();
                } catch (IOException e3) {
                    ProductionEnv.logException("DeviceUtilException", e3);
                }
                return parseInt;
            }
            try {
                fileInputStream.close();
            } catch (IOException e4) {
                ProductionEnv.logException("DeviceUtilException", e4);
            }
            return 0;
        } catch (IOException e5) {
            e = e5;
            fileInputStream2 = fileInputStream;
            ProductionEnv.logException("DeviceUtilException", e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e6) {
                    ProductionEnv.logException("DeviceUtilException", e6);
                }
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e7) {
                    ProductionEnv.logException("DeviceUtilException", e7);
                }
            }
            throw th;
        }
    }

    public static LEVEL c(Context context) {
        LEVEL level = a;
        if (level != null) {
            return level;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long e2 = e(context);
        int d2 = d();
        if (e2 >= 6442450944L) {
            a = LEVEL.BEST;
        } else if (e2 >= 4294967296L) {
            a = LEVEL.HIGH;
        } else if (e2 >= 3221225472L) {
            if (d2 >= 4) {
                a = LEVEL.HIGH;
            } else if (d2 >= 2) {
                a = LEVEL.MIDDLE;
            } else if (d2 > 0) {
                a = LEVEL.LOW;
            }
        } else {
            int i = (e2 > 2147483648L ? 1 : (e2 == 2147483648L ? 0 : -1));
            if (i >= 0) {
                if (d2 >= 4) {
                    a = LEVEL.MIDDLE;
                } else if (d2 >= 2) {
                    a = LEVEL.LOW;
                } else if (d2 > 0) {
                    a = LEVEL.LOW;
                }
            } else if (0 <= e2 && i < 0) {
                a = LEVEL.BAD;
            } else {
                a = LEVEL.UN_KNOW;
            }
        }
        ProductionEnv.debugLog("Matrix.DeviceUtil", "getLevel, cost:" + (System.currentTimeMillis() - currentTimeMillis) + ", level:" + a);
        return a;
    }

    public static int d() {
        int i;
        try {
            i = b("/sys/devices/system/cpu/possible");
            if (i == 0) {
                i = b("/sys/devices/system/cpu/present");
            }
            if (i == 0) {
                i = a("/sys/devices/system/cpu/");
            }
        } catch (Exception unused) {
            i = 0;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public static long e(Context context) {
        long j = b;
        if (0 != j) {
            return j;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        activityManager.getMemoryInfo(memoryInfo);
        b = memoryInfo.totalMem;
        c = memoryInfo.threshold;
        long maxMemory = Runtime.getRuntime().maxMemory();
        if (maxMemory == Long.MAX_VALUE) {
            d = activityManager.getMemoryClass();
        } else {
            d = (int) (maxMemory / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        }
        ProductionEnv.debugLog("Matrix.DeviceUtil", "getTotalMemory cost:" + (System.currentTimeMillis() - currentTimeMillis) + ", total_mem:" + b + ", LowMemoryThresold:" + c + ", Memory Class:" + d);
        return b;
    }

    public static boolean f() {
        if (c(GlobalConfig.getAppContext()).getValue() >= LEVEL.HIGH.getValue()) {
            return true;
        }
        return false;
    }
}
