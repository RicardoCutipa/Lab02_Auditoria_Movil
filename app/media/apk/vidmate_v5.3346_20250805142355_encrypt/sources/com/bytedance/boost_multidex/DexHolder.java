package com.bytedance.boost_multidex;

import android.content.SharedPreferences;
import c.b;
import com.bytedance.boost_multidex.DexLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class DexHolder {
    public File mFile;

    /* loaded from: classes.dex */
    public static class ApkBuffer extends DexHolder {
        private byte[] mBytes;
        private int mIndex;
        private File mOptFile;

        public ApkBuffer(int i6, byte[] bArr, File file, File file2) {
            this.mIndex = i6;
            this.mBytes = bArr;
            this.mFile = file;
            this.mOptFile = file2;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return null;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return BoostNative.loadDirectDex(null, this.mBytes);
            } catch (Exception e) {
                Monitor monitor = Monitor.get();
                StringBuilder c6 = b.c("Fail to create DexFile: ");
                c6.append(toString());
                monitor.logError(c6.toString(), e);
                Result.get().unFatalThrowable.add(e);
                return null;
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexListElement(DexLoader.ElementConstructor elementConstructor) {
            Object dexFile = toDexFile();
            if (dexFile == null) {
                return null;
            }
            return elementConstructor.newInstance(null, dexFile);
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            if (Utility.storeBytesToFile(this.mBytes, this.mFile)) {
                try {
                    return DexHolder.obtainValidDexBuffer(sharedPreferences, this.mIndex, this.mFile, this.mOptFile);
                } catch (IOException e) {
                    Monitor.get().logError("fail to get dex buffer", e);
                }
            }
            return null;
        }

        public String toString() {
            Integer valueOf;
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(", index: ");
            sb.append(this.mIndex);
            sb.append(", [file: ");
            sb.append(this.mFile.getPath());
            sb.append(", size: ");
            sb.append(this.mFile.length());
            sb.append("], [opt file: ");
            sb.append(this.mOptFile);
            sb.append(", size: ");
            sb.append(this.mOptFile.length());
            sb.append("], bytes len: ");
            byte[] bArr = this.mBytes;
            if (bArr == null) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(bArr.length);
            }
            sb.append(valueOf);
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class DexBuffer extends DexHolder {
        private int mIndex;
        private File mOptFile;

        public DexBuffer(int i6, File file, File file2) {
            this.mIndex = i6;
            this.mFile = file;
            this.mOptFile = file2;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return new StoreInfo(1, this.mIndex, this.mFile);
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return BoostNative.loadDirectDex(this.mFile.getPath(), null);
            } catch (Exception e) {
                Monitor monitor = Monitor.get();
                StringBuilder c6 = b.c("Fail to create DexFile: ");
                c6.append(toString());
                monitor.logError(c6.toString(), e);
                Result.get().unFatalThrowable.add(e);
                return null;
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            try {
                if (!BoostNative.isSupportFastLoad() || !BoostNative.makeOptDexFile(this.mFile.getPath(), this.mOptFile.getPath())) {
                    Monitor.get().logWarning("Opt dex in origin way");
                    DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0).close();
                }
                return DexHolder.obtainValidDexOpt(sharedPreferences, this.mIndex, this.mFile, this.mOptFile);
            } catch (IOException e) {
                Monitor.get().logError("Fail to opt dex finally", e);
                return null;
            }
        }

        public String toString() {
            return super.toString() + ", index: " + this.mIndex + ", [file: " + this.mFile.getPath() + ", size: " + this.mFile.length() + "], [opt file: " + this.mOptFile + ", size: " + this.mOptFile.length() + "]";
        }
    }

    /* loaded from: classes.dex */
    public static class DexOpt extends DexHolder {
        private boolean mForceOpt;
        private int mIndex;
        private File mOptFile;

        public DexOpt(int i6, File file, File file2, boolean z5) {
            this.mIndex = i6;
            this.mFile = file;
            this.mOptFile = file2;
            this.mForceOpt = z5;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return new StoreInfo(2, this.mIndex, this.mOptFile);
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0);
            } catch (IOException e) {
                Monitor.get().logError("Fail to load dex file first time", e);
                try {
                    if (this.mForceOpt) {
                        return DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0);
                    }
                    return BoostNative.loadDirectDex(this.mFile.getPath(), null);
                } catch (IOException e6) {
                    Monitor.get().logError("Fail to load dex file", e6);
                    throw new RuntimeException(e6);
                }
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            return null;
        }

        public String toString() {
            return super.toString() + ", index: " + this.mIndex + ", [file: " + this.mFile.getPath() + ", size: " + this.mFile.length() + "], [opt file: " + this.mOptFile + ", size: " + this.mOptFile.length() + "], force: " + this.mForceOpt;
        }
    }

    /* loaded from: classes.dex */
    public class StoreInfo {
        public File file;
        public int index;
        public int type;

        public StoreInfo(int i6, int i7, File file) {
            this.type = i6;
            this.index = i7;
            this.file = file;
        }
    }

    /* loaded from: classes.dex */
    public static class ZipOpt extends DexHolder {
        private int mIndex;
        private File mOptFile;

        public ZipOpt(int i6, File file, File file2) {
            this.mIndex = i6;
            this.mFile = file;
            this.mOptFile = file2;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public StoreInfo getInfo() {
            return null;
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public Object toDexFile() {
            try {
                return DexFile.loadDex(this.mFile.getPath(), this.mOptFile.getPath(), 0);
            } catch (IOException e) {
                Monitor.get().logError("Fail to load dex file");
                throw new RuntimeException(e);
            }
        }

        @Override // com.bytedance.boost_multidex.DexHolder
        public DexHolder toFasterHolder(SharedPreferences sharedPreferences) {
            return null;
        }

        public String toString() {
            return super.toString() + ", index: " + this.mIndex + ", [file: " + this.mFile.getPath() + ", size: " + this.mFile.length() + "], [opt file: " + this.mOptFile + ", size: " + this.mOptFile.length() + "]";
        }
    }

    public static DexHolder obtainValidDexBuffer(SharedPreferences sharedPreferences, int i6, File file, File file2) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        putTypeInfo(edit, i6, 1);
        putDexFileInfo(edit, i6, file);
        edit.commit();
        return new DexBuffer(i6, file, file2);
    }

    public static DexHolder obtainValidDexOpt(SharedPreferences sharedPreferences, int i6, File file, File file2) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        putTypeInfo(edit, i6, 2);
        putDexOptInfo(edit, i6, file2);
        edit.commit();
        return new DexOpt(i6, file, file2, false);
    }

    public static DexHolder obtainValidForceDexOpt(SharedPreferences sharedPreferences, int i6, File file, File file2, ZipFile zipFile, ZipEntry zipEntry) {
        File obtainEntryFileInZip = Utility.obtainEntryFileInZip(zipFile, zipEntry, file);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        putTypeInfo(edit, i6, 2);
        putDexFileInfo(edit, i6, obtainEntryFileInZip);
        edit.commit();
        return new DexOpt(i6, obtainEntryFileInZip, file2, true);
    }

    public static ZipOpt obtainValidZipDex(SharedPreferences sharedPreferences, int i6, File file, File file2, ZipFile zipFile, ZipEntry zipEntry) {
        Utility.obtainZipForEntryFileInZip(zipFile, zipEntry, file);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        putTypeInfo(edit, i6, 3);
        putZipOptInfo(edit, i6, file);
        edit.commit();
        return new ZipOpt(i6, file, file2);
    }

    private static void putDexFileInfo(SharedPreferences.Editor editor, int i6, File file) {
        long doFileCheckSum = Utility.doFileCheckSum(file);
        editor.putLong(Constants.KEY_DEX_CHECKSUM + i6, doFileCheckSum);
        long lastModified = file.lastModified();
        editor.putLong(Constants.KEY_DEX_TIME + i6, lastModified);
        Monitor monitor = Monitor.get();
        monitor.logInfo("Put f key " + Constants.KEY_DEX_CHECKSUM + Constants.KEY_DEX_TIME + i6 + " checksum=" + doFileCheckSum + ", time=" + lastModified);
    }

    private static void putDexOptInfo(SharedPreferences.Editor editor, int i6, File file) {
        long length = file.length();
        editor.putLong(Constants.KEY_ODEX_CHECKSUM + i6, length);
        long lastModified = file.lastModified();
        editor.putLong(Constants.KEY_ODEX_TIME + i6, lastModified);
        Monitor monitor = Monitor.get();
        monitor.logInfo("Put o key " + Constants.KEY_ODEX_CHECKSUM + Constants.KEY_ODEX_TIME + i6 + " checksum=" + length + ", time=" + lastModified);
    }

    private static void putTypeInfo(SharedPreferences.Editor editor, int i6, int i7) {
        editor.putInt(Constants.KEY_DEX_OBJ_TYPE + i6, i7);
    }

    private static void putZipOptInfo(SharedPreferences.Editor editor, int i6, File file) {
        long doZipCheckSum = Utility.doZipCheckSum(file);
        editor.putLong(Constants.KEY_DEX_CHECKSUM + i6, doZipCheckSum);
        long lastModified = file.lastModified();
        editor.putLong(Constants.KEY_DEX_TIME + i6, lastModified);
        Monitor monitor = Monitor.get();
        monitor.logInfo("Put z key " + Constants.KEY_DEX_CHECKSUM + Constants.KEY_DEX_TIME + i6 + " checksum=" + doZipCheckSum + ", time=" + lastModified);
    }

    public abstract StoreInfo getInfo();

    public abstract Object toDexFile();

    public Object toDexListElement(DexLoader.ElementConstructor elementConstructor) {
        Object dexFile = toDexFile();
        if (dexFile == null) {
            return null;
        }
        return elementConstructor.newInstance(this.mFile, dexFile);
    }

    public abstract DexHolder toFasterHolder(SharedPreferences sharedPreferences);
}
