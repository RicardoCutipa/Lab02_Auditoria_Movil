package com.bytedance.boost_multidex;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.Process;
import c.b;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
/* loaded from: classes.dex */
public class Utility {
    public static void clearDirFiles(File file) {
        if (!file.exists()) {
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            Monitor monitor = Monitor.get();
            StringBuilder c6 = b.c("Failed to list secondary dex dir content (");
            c6.append(file.getPath());
            c6.append(").");
            monitor.logWarning(c6.toString());
            return;
        }
        for (File file2 : listFiles) {
            Monitor monitor2 = Monitor.get();
            StringBuilder c7 = b.c("Trying to delete old file ");
            c7.append(file2.getPath());
            c7.append(" of size ");
            c7.append(file2.length());
            monitor2.logInfo(c7.toString());
            if (!file2.delete()) {
                Monitor monitor3 = Monitor.get();
                StringBuilder c8 = b.c("Failed to delete old file ");
                c8.append(file2.getPath());
                monitor3.logWarning(c8.toString());
            } else {
                Monitor monitor4 = Monitor.get();
                StringBuilder c9 = b.c("Deleted old file ");
                c9.append(file2.getPath());
                monitor4.logInfo(c9.toString());
            }
        }
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            Monitor.get().logWarning("Failed to close resource", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long doFileCheckSum(java.io.File r6) {
        /*
            boolean r0 = r6.exists()
            r1 = 0
            if (r0 != 0) goto L21
            com.bytedance.boost_multidex.Monitor r0 = com.bytedance.boost_multidex.Monitor.get()
            java.lang.String r3 = "File is not exist: "
            java.lang.StringBuilder r3 = c.b.c(r3)
            java.lang.String r6 = r6.getPath()
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            r0.logInfo(r6)
            return r1
        L21:
            com.bytedance.boost_multidex.Monitor r0 = com.bytedance.boost_multidex.Monitor.get()
            boolean r0 = r0.isEnableNativeCheckSum()
            if (r0 == 0) goto L4d
            java.lang.String r0 = r6.getPath()     // Catch: java.lang.Throwable -> L34
            long r3 = com.bytedance.boost_multidex.BoostNative.obtainCheckSum(r0)     // Catch: java.lang.Throwable -> L34
            goto L4e
        L34:
            r0 = move-exception
            com.bytedance.boost_multidex.Monitor r3 = com.bytedance.boost_multidex.Monitor.get()
            java.lang.String r4 = "Failed to native obtainCheckSum in "
            java.lang.StringBuilder r4 = c.b.c(r4)
            java.lang.String r5 = r6.getPath()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.logWarning(r4, r0)
        L4d:
            r3 = r1
        L4e:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L89
            com.bytedance.boost_multidex.Monitor r0 = com.bytedance.boost_multidex.Monitor.get()
            java.lang.String r1 = "Fall back to java impl"
            r0.logWarning(r1)
            r0 = 0
            r1 = 8192(0x2000, float:1.14794E-41)
            byte[] r1 = new byte[r1]
            java.util.zip.CheckedInputStream r2 = new java.util.zip.CheckedInputStream     // Catch: java.lang.Throwable -> L84
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L84
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L84
            java.util.zip.Adler32 r6 = new java.util.zip.Adler32     // Catch: java.lang.Throwable -> L84
            r6.<init>()     // Catch: java.lang.Throwable -> L84
            r2.<init>(r3, r6)     // Catch: java.lang.Throwable -> L84
        L6f:
            int r6 = r2.read(r1)     // Catch: java.lang.Throwable -> L81
            if (r6 >= 0) goto L6f
            java.util.zip.Checksum r6 = r2.getChecksum()     // Catch: java.lang.Throwable -> L81
            long r3 = r6.getValue()     // Catch: java.lang.Throwable -> L81
            closeQuietly(r2)
            goto L89
        L81:
            r6 = move-exception
            r0 = r2
            goto L85
        L84:
            r6 = move-exception
        L85:
            closeQuietly(r0)
            throw r6
        L89:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.boost_multidex.Utility.doFileCheckSum(java.io.File):long");
    }

    public static long doZipCheckSum(File file) {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile2.length() - 22;
                if (length >= 0) {
                    long j6 = length - 65536;
                    if (j6 < 0) {
                        j6 = 0;
                    }
                    int reverseBytes = Integer.reverseBytes(Constants.ENDSIG);
                    do {
                        randomAccessFile2.seek(length);
                        if (randomAccessFile2.readInt() == reverseBytes) {
                            randomAccessFile2.skipBytes(2);
                            randomAccessFile2.skipBytes(2);
                            randomAccessFile2.skipBytes(2);
                            randomAccessFile2.skipBytes(2);
                            long reverseBytes2 = Integer.reverseBytes(randomAccessFile2.readInt()) & 4294967295L;
                            CRC32 crc32 = new CRC32();
                            randomAccessFile2.seek(4294967295L & Integer.reverseBytes(randomAccessFile2.readInt()));
                            int min = (int) Math.min(8192L, reverseBytes2);
                            byte[] bArr = new byte[Constants.BUFFER_SIZE];
                            int read = randomAccessFile2.read(bArr, 0, min);
                            while (read != -1) {
                                crc32.update(bArr, 0, read);
                                reverseBytes2 -= read;
                                if (reverseBytes2 == 0) {
                                    break;
                                }
                                read = randomAccessFile2.read(bArr, 0, (int) Math.min(8192L, reverseBytes2));
                            }
                            long value = crc32.getValue();
                            closeQuietly(randomAccessFile2);
                            return value;
                        }
                        length--;
                    } while (length >= j6);
                    throw new ZipException("End Of Central Directory signature not found");
                }
                throw new ZipException("File too short to be a zip file: " + randomAccessFile2.length());
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                closeQuietly(randomAccessFile);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static File ensureDirCreated(File file, String str) {
        File file2 = new File(file, str);
        mkdirChecked(file2);
        return file2;
    }

    public static void expandFieldArray(Object obj, String str, Object[] objArr) {
        Field findField = findField(obj.getClass(), str);
        Object[] objArr2 = (Object[]) findField.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        findField.set(obj, objArr3);
    }

    public static Constructor findConstructor(Class<?> cls, Class<?>... clsArr) {
        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(clsArr);
        if (!declaredConstructor.isAccessible()) {
            declaredConstructor.setAccessible(true);
        }
        return declaredConstructor;
    }

    public static Field findField(Class<?> cls, String str) {
        Field declaredField = cls.getDeclaredField(str);
        if (!declaredField.isAccessible()) {
            declaredField.setAccessible(true);
        }
        return declaredField;
    }

    public static Field findFieldRecursively(Class<?> cls, String str) {
        for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            try {
                return findField(cls2, str);
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + cls);
    }

    public static Method findMethod(Class<?> cls, String str, Class<?>... clsArr) {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }

    public static Method findMethodRecursively(Class<?> cls, String str, Class<?>... clsArr) {
        for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            try {
                return findMethod(cls2, str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + cls);
    }

    public static String getCurProcessName(Context context) {
        try {
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isBetterUseApkBuf() {
        Runtime runtime = Runtime.getRuntime();
        long freeSpace = Environment.getDataDirectory().getFreeSpace();
        long maxMemory = runtime.maxMemory() - runtime.totalMemory();
        Monitor monitor = Monitor.get();
        monitor.logInfo("Memory remains " + maxMemory + ", free space " + freeSpace);
        if (maxMemory <= Constants.MEM_THRESHOLD && freeSpace >= Constants.SPACE_MIN_THRESHOLD) {
            return false;
        }
        return true;
    }

    public static boolean isOptimizeProcess(String str) {
        if (str != null && str.endsWith(":boost_multidex")) {
            return true;
        }
        return false;
    }

    public static void mkdirChecked(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.isDirectory()) {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                Monitor monitor = Monitor.get();
                StringBuilder c6 = b.c("Failed to create dir ");
                c6.append(file.getPath());
                c6.append(". Parent file is null.");
                monitor.logError(c6.toString());
            } else {
                Monitor monitor2 = Monitor.get();
                StringBuilder c7 = b.c("Failed to create dir ");
                c7.append(file.getPath());
                c7.append(". parent file is a dir ");
                c7.append(parentFile.isDirectory());
                c7.append(", a file ");
                c7.append(parentFile.isFile());
                c7.append(", exists ");
                c7.append(parentFile.exists());
                c7.append(", readable ");
                c7.append(parentFile.canRead());
                c7.append(", writable ");
                c7.append(parentFile.canWrite());
                monitor2.logError(c7.toString());
            }
            StringBuilder c8 = b.c("Failed to create directory ");
            c8.append(file.getPath());
            throw new IOException(c8.toString());
        }
    }

    public static byte[] obtainBytesFromInputStream(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[Constants.BUFFER_SIZE];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } finally {
            closeQuietly(byteArrayOutputStream);
        }
    }

    public static byte[] obtainBytesInFile(File file) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file.getPath(), "r");
            try {
                try {
                    byte[] bArr = new byte[(int) randomAccessFile.length()];
                    randomAccessFile.readFully(bArr);
                    closeQuietly(randomAccessFile);
                    return bArr;
                } catch (IOException e) {
                    e = e;
                    Monitor.get().logWarning("Fail to get bytes of file", e);
                    closeQuietly(randomAccessFile);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                randomAccessFile2 = randomAccessFile;
                closeQuietly(randomAccessFile2);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            closeQuietly(randomAccessFile2);
            throw th;
        }
    }

    public static byte[] obtainEntryBytesInZip(ZipFile zipFile, ZipEntry zipEntry) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        IOException e = null;
        for (int i6 = 3; i6 > 0; i6--) {
            try {
                InputStream inputStream3 = zipFile.getInputStream(zipEntry);
                try {
                    byte[] obtainBytesFromInputStream = obtainBytesFromInputStream(inputStream3);
                    closeQuietly(inputStream3);
                    return obtainBytesFromInputStream;
                } catch (IOException e6) {
                    inputStream = inputStream3;
                    e = e6;
                    closeQuietly(inputStream);
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream3;
                    closeQuietly(inputStream2);
                    throw th;
                }
            } catch (IOException e7) {
                e = e7;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        throw e;
    }

    public static File obtainEntryFileFromInputStream(InputStream inputStream, File file) {
        File createTempFile = File.createTempFile("tmp-", file.getName(), file.getParentFile());
        Monitor monitor = Monitor.get();
        StringBuilder c6 = b.c("Extracting ");
        c6.append(createTempFile.getPath());
        monitor.logInfo(c6.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
        try {
            byte[] bArr = new byte[Constants.BUFFER_SIZE];
            int read = inputStream.read(bArr);
            while (read != -1) {
                fileOutputStream.write(bArr, 0, read);
                read = inputStream.read(bArr);
            }
            if (createTempFile.setReadOnly()) {
                Monitor monitor2 = Monitor.get();
                monitor2.logInfo("Renaming to " + file.getPath());
                if (createTempFile.renameTo(file)) {
                    return file;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            }
            throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
        } finally {
            closeQuietly(fileOutputStream);
            createTempFile.delete();
        }
    }

    public static File obtainEntryFileInZip(ZipFile zipFile, ZipEntry zipEntry, File file) {
        IOException iOException = null;
        int i6 = 3;
        while (i6 > 0) {
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            try {
                File obtainEntryFileFromInputStream = obtainEntryFileFromInputStream(inputStream, file);
                closeQuietly(inputStream);
                return obtainEntryFileFromInputStream;
            } catch (IOException e) {
                closeQuietly(inputStream);
                i6--;
                iOException = e;
            } catch (Throwable th) {
                closeQuietly(inputStream);
                throw th;
            }
        }
        throw iOException;
    }

    public static void obtainZipForEntryFileInZip(ZipFile zipFile, ZipEntry zipEntry, File file) {
        IOException iOException = null;
        int i6 = 3;
        while (i6 > 0) {
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            File createTempFile = File.createTempFile("tmp-", Constants.ZIP_SUFFIX, file.getParentFile());
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
                try {
                    ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                    zipEntry2.setTime(zipEntry.getTime());
                    zipOutputStream.putNextEntry(zipEntry2);
                    byte[] bArr = new byte[Constants.BUFFER_SIZE];
                    for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                        zipOutputStream.write(bArr, 0, read);
                    }
                    zipOutputStream.closeEntry();
                    zipOutputStream.close();
                    if (createTempFile.setReadOnly()) {
                        Monitor.get().logInfo("Renaming to " + file.getPath());
                        if (createTempFile.renameTo(file)) {
                            closeQuietly(inputStream);
                            createTempFile.delete();
                            return;
                        }
                        throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
                    }
                    throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                } catch (Throwable th) {
                    zipOutputStream.close();
                    throw th;
                }
            } catch (IOException e) {
                closeQuietly(inputStream);
                createTempFile.delete();
                i6--;
                iOException = e;
            } catch (Throwable th2) {
                closeQuietly(inputStream);
                createTempFile.delete();
                throw th2;
            }
        }
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    public static boolean storeBytesToFile(byte[] bArr, File file) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileOutputStream.write(bArr);
            closeQuietly(fileOutputStream);
            return true;
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            Monitor.get().logError("fail to store bytes to file", e);
            closeQuietly(fileOutputStream2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            closeQuietly(fileOutputStream2);
            throw th;
        }
    }
}
