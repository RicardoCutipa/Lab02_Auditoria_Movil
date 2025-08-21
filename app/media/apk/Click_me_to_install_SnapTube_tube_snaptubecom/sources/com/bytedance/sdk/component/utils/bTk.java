package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes.dex */
public class bTk {

    /* renamed from: com.bytedance.sdk.component.utils.bTk$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class AnonymousClass1 implements Comparator<File> {
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(File file, File file2) {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static final class EW implements Comparator<File> {
        private EW() {
        }

        private int EW(long j, long j2) {
            int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i < 0) {
                return -1;
            }
            return i == 0 ? 0 : 1;
        }

        public /* synthetic */ EW(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.util.Comparator
        /* renamed from: EW */
        public int compare(File file, File file2) {
            return EW(file.lastModified(), file2.lastModified());
        }
    }

    public static File EW(Context context, boolean z, String str, String str2) {
        String NP = NP(context);
        if (z) {
            str = EW(context) + "-" + str;
        }
        if (NP != null) {
            String str3 = File.separator;
            if (!NP.endsWith(str3)) {
                NP = NP + str3;
            }
        }
        String str4 = NP + str;
        File file = new File(str4);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str4, str2);
    }

    private static String NP(Context context) {
        File cacheDir;
        if (context == null || (cacheDir = context.getCacheDir()) == null) {
            return null;
        }
        return cacheDir.getPath();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
        if (r4 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] Zd(java.io.File r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L4a
            boolean r1 = r7.isFile()
            if (r1 == 0) goto L4a
            boolean r1 = r7.exists()
            if (r1 == 0) goto L4a
            boolean r1 = r7.canRead()
            if (r1 == 0) goto L4a
            long r1 = r7.length()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L4a
            long r1 = r7.length()     // Catch: java.lang.Throwable -> L45
            java.lang.Long r3 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L45
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L45
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L45
            int r7 = r3.intValue()     // Catch: java.lang.Throwable -> L43
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L43
            int r3 = r4.read(r7)     // Catch: java.lang.Throwable -> L43
            long r5 = (long) r3
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 != 0) goto L3f
            r4.close()     // Catch: java.lang.Throwable -> L3e
        L3e:
            return r7
        L3f:
            r4.close()     // Catch: java.lang.Throwable -> L4a
            goto L4a
        L43:
            goto L47
        L45:
            r4 = r0
        L47:
            if (r4 == 0) goto L4a
            goto L3f
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.utils.bTk.Zd(java.io.File):byte[]");
    }

    private static void bTk(File file) throws IOException {
        if (file.delete() && file.createNewFile()) {
            return;
        }
        throw new IOException("Error recreate zero-size file ".concat(String.valueOf(file)));
    }

    public static void lc(File file) {
        if (file != null && file.exists()) {
            if (file.isFile()) {
                try {
                    file.delete();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        lc(file2);
                    } else {
                        try {
                            file2.delete();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
            try {
                file.delete();
            } catch (Throwable unused3) {
            }
        }
    }

    private static void oA(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        long length = file.length();
        if (length == 0) {
            bTk(file);
            return;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "rwd");
            long j = length - 1;
            try {
                randomAccessFile.seek(j);
                byte readByte = randomAccessFile.readByte();
                randomAccessFile.seek(j);
                randomAccessFile.write(readByte);
                randomAccessFile.close();
            } catch (Throwable unused) {
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            }
        } catch (Throwable unused2) {
            randomAccessFile = null;
        }
    }

    public static void NP(File file) throws IOException {
        if (file.exists()) {
            ypP.EW("splashLoadAd", "update file modify time");
            long currentTimeMillis = System.currentTimeMillis();
            if (file.setLastModified(currentTimeMillis)) {
                return;
            }
            oA(file);
            if (file.lastModified() < currentTimeMillis) {
                new Date(file.lastModified()).toString();
                file.getAbsolutePath();
            }
        }
    }

    public static File EW(Context context, boolean z, String str) {
        String absolutePath = context.getCacheDir().getAbsolutePath();
        if (z) {
            str = EW(context) + "-" + str;
        }
        if (absolutePath != null) {
            String str2 = File.separator;
            if (!absolutePath.endsWith(str2)) {
                absolutePath = absolutePath + str2;
            }
        }
        File file = new File(absolutePath + str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static List<File> EW(File file) {
        LinkedList linkedList = new LinkedList();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            List<File> asList = Arrays.asList(listFiles);
            Collections.sort(asList, new EW(null));
            return asList;
        }
        return linkedList;
    }

    public static String EW(Context context) {
        String EW2 = UtC.EW(context);
        return (TextUtils.isEmpty(EW2) || !EW2.contains(":")) ? EW2 : EW2.replace(":", "-");
    }
}
