package com.tencent.shadow.core.manager.installplugin;

import android.content.Context;
import c.b;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import r5.c;
/* loaded from: classes.dex */
public class UnpackManager {
    private static final String CONFIG_FILENAME = "config.json";
    private static final String DEFAULT_STORE_DIR_NAME = "ShadowPluginManager";
    private static final String UNPACK_DONE_PRE_FIX = "unpacked";
    private final String mAppName;
    private final File mPluginUnpackedDir;

    public UnpackManager(Context context) {
        this(context.getFilesDir(), "shadow");
    }

    public static PluginConfig getDownloadedPluginInfoFromPluginUnpackedDir(File file) {
        return parseConfig(new File(file, CONFIG_FILENAME), file);
    }

    public static InstalledApk getInstalledApk(Context context, PluginConfig pluginConfig, String str) {
        PrintStream printStream = System.out;
        printStream.println("UnpackManager.getInstalledApk part=" + str + " config=" + pluginConfig.storageDir.getPath());
        PluginConfig.FileInfo fileInfo = pluginConfig.plugins.get(str);
        if (fileInfo == null) {
            return null;
        }
        UnpackManager unpackManager = new UnpackManager(context);
        File pluginUnpackDir = unpackManager.getPluginUnpackDir(fileInfo.hash);
        pluginUnpackDir.mkdirs();
        pluginConfig.setNewStorageDir(pluginUnpackDir);
        return pluginConfig.toInstalledApk(unpackManager, str, context);
    }

    public static PluginConfig parseConfig(File file, File file2) {
        if (file != null) {
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                StringBuilder sb = new StringBuilder("");
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                            sb.append("\n");
                        } else {
                            bufferedReader.close();
                            return PluginConfig.parseFromJson(sb.toString(), file2);
                        }
                    } catch (Throwable th) {
                        bufferedReader.close();
                        throw th;
                    }
                }
            } else {
                StringBuilder c6 = b.c("config ");
                c6.append(file.getName());
                c6.append(" not exist");
                throw new IllegalArgumentException(c6.toString());
            }
        } else {
            throw new IllegalArgumentException("config is null");
        }
    }

    public File getAppDir() {
        return AppCacheFolderManager.getAppDir(this.mPluginUnpackedDir, this.mAppName);
    }

    public File getPluginUnpackDir(String str) {
        return getVersionDir(str);
    }

    public File getUnpackedTag(File file) {
        File parentFile = file.getParentFile();
        StringBuilder c6 = b.c(UNPACK_DONE_PRE_FIX);
        c6.append(file.getName());
        return new File(parentFile, c6.toString());
    }

    public File getVersionDir(String str) {
        return AppCacheFolderManager.getVersionDir(this.mPluginUnpackedDir, this.mAppName, str);
    }

    public boolean isDirUnpacked(File file) {
        return getUnpackedTag(file).exists();
    }

    public PluginConfig unpackPlugin(File file, PluginConfig pluginConfig, File file2, String str) {
        if (pluginConfig == null) {
            pluginConfig = parseConfig(file, file.getParentFile());
        }
        PluginConfig.FileInfo fileInfo = pluginConfig.plugins.get(str);
        if (fileInfo != null) {
            File pluginUnpackDir = getPluginUnpackDir(fileInfo.hash);
            pluginUnpackDir.mkdirs();
            File unpackedTag = getUnpackedTag(pluginUnpackDir);
            if (isDirUnpacked(pluginUnpackDir) || file2 == null) {
                try {
                    return getDownloadedPluginInfoFromPluginUnpackedDir(pluginUnpackDir);
                } catch (Exception e) {
                    if (!unpackedTag.delete()) {
                        StringBuilder c6 = b.c("解析版本信息失败，且无法删除标记:");
                        c6.append(unpackedTag.getAbsolutePath());
                        c6.append(" err=");
                        c6.append(e);
                        c6.append(" at=");
                        c6.append(e.getStackTrace()[0]);
                        throw new IOException(c6.toString());
                    }
                }
            }
            try {
                MinFileUtils.cleanDirectory(pluginUnpackDir);
            } catch (Exception unused) {
            }
            File file3 = new File(pluginUnpackDir, fileInfo.file.getName());
            if (!file2.renameTo(file3)) {
                c.b(file2, file3);
                file2.delete();
            }
            c.b(file, new File(pluginUnpackDir, CONFIG_FILENAME));
            unpackedTag.createNewFile();
            pluginConfig.setNewStorageDir(pluginUnpackDir);
            return pluginConfig;
        }
        throw new IllegalArgumentException(b.b("partKey ", str, " not found"));
    }

    private UnpackManager(File file, String str) {
        File file2 = new File(new File(file, DEFAULT_STORE_DIR_NAME), "UnpackedPlugin");
        this.mPluginUnpackedDir = file2;
        file2.mkdirs();
        this.mAppName = str;
    }
}
