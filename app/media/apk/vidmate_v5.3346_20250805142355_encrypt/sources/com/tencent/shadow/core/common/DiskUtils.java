package com.tencent.shadow.core.common;

import android.os.Environment;
import android.os.StatFs;
/* loaded from: classes.dex */
public class DiskUtils {
    public static boolean externalMemoryAvailable() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static String formatSize(long j6) {
        return (j6 / 1048576) + "MB";
    }

    public static String getAvailableExternalMemorySize() {
        if (externalMemoryAvailable()) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return formatSize(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        }
        return "";
    }

    public static String getAvailableInternalMemorySize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return formatSize(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
    }
}
