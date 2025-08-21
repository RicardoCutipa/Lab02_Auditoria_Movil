package com.tencent.shadow.core.manager.installplugin;

import java.io.File;
/* loaded from: classes.dex */
public class AppCacheFolderManager {
    public static File getAppDir(File file, String str) {
        return new File(file, str);
    }

    public static File getLibCopiedFile(File file, String str) {
        return new File(file, miniKey(str) + "_copied");
    }

    public static File getLibDir(File file, String str) {
        File libRootDir = getLibRootDir(file);
        return new File(libRootDir, miniKey(str) + "_lib");
    }

    private static File getLibRootDir(File file) {
        return new File(file, "lib");
    }

    public static File getODexCopiedFile(File file, String str) {
        return new File(file, miniKey(str) + "_oDexed");
    }

    public static File getODexDir(File file, String str) {
        File oDexRootDir = getODexRootDir(file);
        return new File(oDexRootDir, miniKey(str) + "_odex");
    }

    private static File getODexRootDir(File file) {
        return new File(file, "oDex");
    }

    public static File getVersionDir(File file, String str, String str2) {
        return new File(getAppDir(file, str), str2);
    }

    public static String miniKey(String str) {
        if (str.length() < 9) {
            return str;
        }
        return str.substring(0, 8);
    }
}
