package com.bytedance.boost_multidex;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import c.b;
import com.bytedance.boost_multidex.DexHolder;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* loaded from: classes.dex */
class DexInstallProcessor {
    private boolean mDoCheckSum;
    private SharedPreferences mPreferences;

    public DexInstallProcessor() {
        boolean z5;
        if (new Random().nextInt(3) == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.mDoCheckSum = z5;
        Monitor monitor = Monitor.get();
        StringBuilder c6 = b.c("Do checksum ");
        c6.append(this.mDoCheckSum);
        monitor.logInfo(c6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean checkFileValid(int r10, java.lang.String r11, java.lang.String r12, java.io.File r13, boolean r14) {
        /*
            r9 = this;
            boolean r0 = r13.exists()
            r1 = 0
            if (r0 != 0) goto L20
            com.bytedance.boost_multidex.Monitor r10 = com.bytedance.boost_multidex.Monitor.get()
            java.lang.String r11 = "File does not exist! "
            java.lang.StringBuilder r11 = c.b.c(r11)
            java.lang.String r12 = r13.getPath()
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.logWarning(r11)
            return r1
        L20:
            android.content.SharedPreferences r0 = r9.mPreferences
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r12)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            r3 = -1
            long r5 = r0.getLong(r2, r3)
            long r7 = r13.lastModified()
            java.lang.String r0 = "Invalid file:  (key \""
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 == 0) goto L6e
            com.bytedance.boost_multidex.Monitor r13 = com.bytedance.boost_multidex.Monitor.get()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r0)
            r14.append(r11)
            r14.append(r12)
            r14.append(r10)
            java.lang.String r10 = "\"), expected modification time: "
            r14.append(r10)
            r14.append(r5)
            java.lang.String r10 = ", modification time: "
            r14.append(r10)
            r14.append(r7)
            java.lang.String r10 = r14.toString()
            r13.logWarning(r10)
            return r1
        L6e:
            r5 = 0
            java.lang.String r2 = "dex.checksum."
            boolean r2 = r2.equals(r11)
            r7 = 1
            if (r2 == 0) goto L8c
            if (r14 == 0) goto L80
            long r13 = com.bytedance.boost_multidex.Utility.doZipCheckSum(r13)     // Catch: java.io.IOException -> L8b
            goto L98
        L80:
            boolean r14 = r9.mDoCheckSum     // Catch: java.io.IOException -> L8b
            if (r14 == 0) goto L89
            long r13 = com.bytedance.boost_multidex.Utility.doFileCheckSum(r13)     // Catch: java.io.IOException -> L8b
            goto L98
        L89:
            r13 = 0
            goto L9a
        L8b:
            return r1
        L8c:
            java.lang.String r14 = "odex.checksum."
            boolean r14 = r14.equals(r11)
            if (r14 == 0) goto Le3
            long r13 = r13.length()
        L98:
            r5 = r13
            r13 = 1
        L9a:
            if (r13 == 0) goto Le2
            android.content.SharedPreferences r13 = r9.mPreferences
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r11)
            r14.append(r10)
            java.lang.String r14 = r14.toString()
            long r13 = r13.getLong(r14, r3)
            int r2 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r2 == 0) goto Le2
            com.bytedance.boost_multidex.Monitor r2 = com.bytedance.boost_multidex.Monitor.get()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r11)
            r3.append(r12)
            r3.append(r10)
            java.lang.String r10 = "\"), expected checksum: "
            r3.append(r10)
            r3.append(r13)
            java.lang.String r10 = ", file checksum: "
            r3.append(r10)
            r3.append(r5)
            java.lang.String r10 = r3.toString()
            r2.logWarning(r10)
            return r1
        Le2:
            return r7
        Le3:
            com.bytedance.boost_multidex.Monitor r10 = com.bytedance.boost_multidex.Monitor.get()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "unsupported checksum key: "
            r12.append(r13)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.logWarning(r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.boost_multidex.DexInstallProcessor.checkFileValid(int, java.lang.String, java.lang.String, java.io.File, boolean):boolean");
    }

    private File getValidDexFile(File file, int i6) {
        if (!checkFileValid(i6, Constants.KEY_DEX_CHECKSUM, Constants.KEY_DEX_TIME, file, false)) {
            return null;
        }
        return file;
    }

    private File getValidOptDexFile(File file, int i6) {
        if (!file.exists()) {
            Monitor monitor = Monitor.get();
            StringBuilder c6 = b.c("opt file does not exist: ");
            c6.append(file.getPath());
            monitor.logInfo(c6.toString());
            return null;
        } else if (!checkFileValid(i6, Constants.KEY_ODEX_CHECKSUM, Constants.KEY_ODEX_TIME, file, false)) {
            return null;
        } else {
            return file;
        }
    }

    private void installSecondaryDexes(ClassLoader classLoader, List<DexHolder> list) {
        DexLoader.create(Build.VERSION.SDK_INT).install(classLoader, list, this.mPreferences);
        try {
            BoostNative.recoverAction();
        } catch (UnsatisfiedLinkError unused) {
        }
        Monitor monitor = Monitor.get();
        StringBuilder c6 = b.c("After install all, sp value is ");
        c6.append(this.mPreferences.getAll());
        monitor.logDebug(c6.toString());
    }

    private boolean isZipFileValid(File file, int i6) {
        return checkFileValid(i6, Constants.KEY_DEX_CHECKSUM, Constants.KEY_DEX_TIME, file, true);
    }

    private DexHolder obtainDexHolder(int i6, File file, File file2, File file3, File file4) {
        SharedPreferences sharedPreferences = this.mPreferences;
        int i7 = sharedPreferences.getInt(Constants.KEY_DEX_OBJ_TYPE + i6, 9);
        if (i7 == 9) {
            if (BoostNative.isSupportFastLoad()) {
                i7 = !Utility.isBetterUseApkBuf() ? 1 : 0;
            } else {
                i7 = 3;
            }
        }
        if (i7 == 3) {
            File file5 = new File(file4, i6 + Constants.ZIP_SUFFIX);
            File file6 = new File(file4, i6 + Constants.ODEX_SUFFIX);
            if (isZipFileValid(file5, i6)) {
                return new DexHolder.ZipOpt(i6, file5, file6);
            }
            ZipFile zipFile = new ZipFile(file);
            DexHolder.ZipOpt obtainValidZipDex = DexHolder.obtainValidZipDex(this.mPreferences, i6, file5, file6, zipFile, zipFile.getEntry(Constants.DEX_PREFIX + i6 + ".dex"));
            zipFile.close();
            return obtainValidZipDex;
        }
        File file7 = new File(file2, i6 + ".dex");
        File file8 = new File(file3, i6 + Constants.ODEX_SUFFIX);
        int i8 = 0;
        if (i7 == 2) {
            File validDexFile = getValidDexFile(file7, i6);
            if (validDexFile != null) {
                File validOptDexFile = getValidOptDexFile(file8, i6);
                if (validOptDexFile != null) {
                    return new DexHolder.DexOpt(i6, validDexFile, validOptDexFile, false);
                }
                if (BoostNative.isSupportFastLoad()) {
                    i7 = 1;
                } else {
                    return new DexHolder.DexOpt(i6, validDexFile, file8, true);
                }
            } else if (BoostNative.isSupportFastLoad()) {
                i7 = 0;
            } else {
                ZipFile zipFile2 = new ZipFile(file);
                return DexHolder.obtainValidForceDexOpt(this.mPreferences, i6, file7, file8, zipFile2, zipFile2.getEntry(Constants.DEX_PREFIX + i6 + ".dex"));
            }
        }
        if (i7 == 1) {
            File validDexFile2 = getValidDexFile(file7, i6);
            if (BoostNative.isSupportFastLoad()) {
                if (validDexFile2 != null) {
                    return new DexHolder.DexBuffer(i6, validDexFile2, file8);
                }
            } else if (validDexFile2 != null) {
                return new DexHolder.DexOpt(i6, validDexFile2, file8, true);
            } else {
                ZipFile zipFile3 = new ZipFile(file);
                return DexHolder.obtainValidForceDexOpt(this.mPreferences, i6, file7, file8, zipFile3, zipFile3.getEntry(Constants.DEX_PREFIX + i6 + ".dex"));
            }
        } else {
            i8 = i7;
        }
        if (i8 == 0) {
            if (!BoostNative.isSupportFastLoad()) {
                Monitor.get().logError("Do not support apk buf!");
            }
            ZipFile zipFile4 = new ZipFile(file);
            DexHolder.ApkBuffer apkBuffer = new DexHolder.ApkBuffer(i6, obtainEntryBytesInApk(zipFile4, zipFile4.getEntry(Constants.DEX_PREFIX + i6 + ".dex")), file7, file8);
            zipFile4.close();
            return apkBuffer;
        }
        return null;
    }

    @SuppressLint({"ApplySharedPref"})
    private List<DexHolder> obtainDexObjectList(File file, File file2, File file3, File file4, File file5, Result result) {
        Result result2;
        boolean z5;
        long doZipCheckSum = Utility.doZipCheckSum(file);
        long lastModified = file.lastModified();
        long j6 = this.mPreferences.getLong(Constants.KEY_TIME_STAMP, -1L);
        String str = Constants.KEY_CRC;
        if (j6 == lastModified && this.mPreferences.getLong(Constants.KEY_CRC, -1L) == doZipCheckSum) {
            result2 = result;
            z5 = false;
        } else {
            result2 = result;
            z5 = true;
        }
        result2.modified = z5;
        ArrayList arrayList = new ArrayList();
        int i6 = 2;
        if (z5) {
            Utility.clearDirFiles(file3);
            Utility.clearDirFiles(file4);
            Utility.clearDirFiles(file5);
            SharedPreferences.Editor edit = this.mPreferences.edit();
            edit.clear();
            edit.commit();
            ZipFile zipFile = new ZipFile(file);
            while (true) {
                ZipEntry entry = zipFile.getEntry(Constants.DEX_PREFIX + i6 + ".dex");
                if (entry == null) {
                    break;
                }
                long j7 = doZipCheckSum;
                File file6 = new File(file3, i6 + ".dex");
                String str2 = str;
                File file7 = new File(file4, i6 + Constants.ODEX_SUFFIX);
                if (BoostNative.isSupportFastLoad()) {
                    if (Utility.isBetterUseApkBuf()) {
                        arrayList.add(new DexHolder.ApkBuffer(i6, obtainEntryBytesInApk(zipFile, entry), file6, file7));
                    } else {
                        arrayList.add(DexHolder.obtainValidDexBuffer(this.mPreferences, i6, obtainEntryFileInApk(zipFile, entry, file6), file7));
                    }
                } else if (Environment.getDataDirectory().getFreeSpace() > Constants.SPACE_THRESHOLD) {
                    arrayList.add(DexHolder.obtainValidForceDexOpt(this.mPreferences, i6, file6, file7, zipFile, entry));
                } else {
                    File file8 = new File(file5, i6 + Constants.ZIP_SUFFIX);
                    arrayList.add(DexHolder.obtainValidZipDex(this.mPreferences, i6, file8, new File(file5, i6 + Constants.ODEX_SUFFIX), zipFile, entry));
                }
                i6++;
                doZipCheckSum = j7;
                str = str2;
            }
            zipFile.close();
            edit.putInt(Constants.KEY_DEX_NUMBER, i6 - 1);
            edit.putLong(Constants.KEY_TIME_STAMP, lastModified);
            edit.putLong(str, doZipCheckSum);
            edit.commit();
        } else {
            int i7 = this.mPreferences.getInt(Constants.KEY_DEX_NUMBER, 0);
            while (i6 <= i7) {
                arrayList.add(obtainDexHolder(i6, file, file3, file4, file5));
                i6++;
            }
        }
        return arrayList;
    }

    private byte[] obtainEntryBytesInApk(ZipFile zipFile, ZipEntry zipEntry) {
        return Utility.obtainEntryBytesInZip(zipFile, zipEntry);
    }

    private File obtainEntryFileInApk(ZipFile zipFile, ZipEntry zipEntry, File file) {
        return Utility.obtainEntryFileInZip(zipFile, zipEntry, file);
    }

    public void doInstallation(final Context context, File file, Result result) {
        File filesDir = context.getFilesDir();
        if (!filesDir.exists()) {
            Utility.mkdirChecked(filesDir);
        }
        Utility.clearDirFiles(new File(filesDir.getParent(), Constants.CODE_CACHE_SECONDARY_FOLDER_NAME));
        File ensureDirCreated = Utility.ensureDirCreated(filesDir, Constants.BOOST_MULTIDEX_DIR_NAME);
        File ensureDirCreated2 = Utility.ensureDirCreated(ensureDirCreated, Constants.DEX_DIR_NAME);
        File ensureDirCreated3 = Utility.ensureDirCreated(ensureDirCreated, Constants.ODEX_DIR_NAME);
        File ensureDirCreated4 = Utility.ensureDirCreated(ensureDirCreated, Constants.ZIP_DIR_NAME);
        result.setDirs(filesDir, ensureDirCreated, ensureDirCreated2, ensureDirCreated3, ensureDirCreated4);
        new Locker(new File(ensureDirCreated, Constants.LOCK_PREPARE_FILENAME)).lock();
        Locker locker = new Locker(new File(ensureDirCreated, Constants.LOCK_INSTALL_FILENAME));
        locker.lock();
        try {
            this.mPreferences = context.getSharedPreferences(Constants.PREFS_FILE, 0);
            result.freeSpaceBefore = Environment.getDataDirectory().getFreeSpace();
            List<DexHolder> obtainDexObjectList = obtainDexObjectList(file, ensureDirCreated, ensureDirCreated2, ensureDirCreated3, ensureDirCreated4, result);
            installSecondaryDexes(context.getClassLoader(), obtainDexObjectList);
            locker.close();
            long freeSpace = Environment.getDataDirectory().getFreeSpace();
            result.freeSpaceAfter = freeSpace;
            if (freeSpace < Constants.SPACE_MIN_THRESHOLD) {
                Monitor monitor = Monitor.get();
                monitor.logWarning("Free space is too small: " + freeSpace + ", compare to " + Constants.SPACE_MIN_THRESHOLD);
                return;
            }
            for (DexHolder dexHolder : obtainDexObjectList) {
                if (!(dexHolder instanceof DexHolder.ZipOpt) && !(dexHolder instanceof DexHolder.DexOpt)) {
                    Monitor.get().doAfterInstall(new Runnable() { // from class: com.bytedance.boost_multidex.DexInstallProcessor.1
                        @Override // java.lang.Runnable
                        public void run() {
                            OptimizeService.startOptimizeService(context);
                        }
                    });
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                Monitor.get().logWarning("Failed to install extracted secondary dex files", th);
                throw th;
            } finally {
                locker.close();
            }
        }
    }

    public void doInstallationInOptProcess(Context context, File file) {
        if (!BoostNative.isSupportFastLoad()) {
            Monitor.get().logError("Fast load is not supported!");
            return;
        }
        int i6 = 2;
        ZipFile zipFile = new ZipFile(file);
        ArrayList arrayList = new ArrayList();
        while (true) {
            ZipEntry entry = zipFile.getEntry(Constants.DEX_PREFIX + i6 + ".dex");
            if (entry != null) {
                arrayList.add(new DexHolder.ApkBuffer(i6, obtainEntryBytesInApk(zipFile, entry), null, null));
                i6++;
            } else {
                DexLoader.create(Build.VERSION.SDK_INT).install(context.getClassLoader(), arrayList);
                zipFile.close();
                try {
                    BoostNative.recoverAction();
                    return;
                } catch (UnsatisfiedLinkError unused) {
                    return;
                }
            }
        }
    }
}
