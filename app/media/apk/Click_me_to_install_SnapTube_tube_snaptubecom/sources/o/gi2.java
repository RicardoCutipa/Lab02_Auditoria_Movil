package o;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes5.dex */
public abstract class gi2 {

    /* loaded from: classes5.dex */
    public static final class a extends SimpleFileVisitor {
        public final /* synthetic */ AtomicLong a;

        public a(AtomicLong atomicLong) {
            this.a = atomicLong;
        }

        public FileVisitResult a(Path path, IOException iOException) {
            FileVisitResult fileVisitResult;
            cr3.f(path, "dir");
            fileVisitResult = FileVisitResult.CONTINUE;
            return fileVisitResult;
        }

        public FileVisitResult b(Path path, BasicFileAttributes basicFileAttributes) {
            long size;
            FileVisitResult fileVisitResult;
            cr3.f(path, "file");
            cr3.f(basicFileAttributes, "attrs");
            AtomicLong atomicLong = this.a;
            size = basicFileAttributes.size();
            atomicLong.addAndGet(size);
            fileVisitResult = FileVisitResult.CONTINUE;
            return fileVisitResult;
        }

        public FileVisitResult c(Path path, IOException iOException) {
            FileVisitResult fileVisitResult;
            cr3.f(path, "file");
            fileVisitResult = FileVisitResult.CONTINUE;
            return fileVisitResult;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
            return a(rv6.a(obj), iOException);
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
            return b(rv6.a(obj), basicFileAttributes);
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Object obj, IOException iOException) {
            return c(rv6.a(obj), iOException);
        }
    }

    public static final boolean a(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list == null) {
                return false;
            }
            for (String str : list) {
                if (!a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static final boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static final il c(String str) {
        il ilVar = new il();
        try {
            PackageManager c = rs.c(s20.a.a());
            cr3.c(str);
            PackageInfo packageArchiveInfo = c.getPackageArchiveInfo(str, 1);
            if (packageArchiveInfo != null) {
                ilVar.c(packageArchiveInfo.applicationInfo.packageName);
                ilVar.e(packageArchiveInfo.versionName);
                ilVar.d(packageArchiveInfo.versionCode);
                return ilVar;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final long d(File file) {
        cr3.f(file, "directory");
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return 0L;
        }
        long j = 0;
        for (File file2 : listFiles) {
            try {
                cr3.e(file2, "file");
                if (!j(file2)) {
                    j += n(file2);
                    if (j < 0) {
                        break;
                    }
                } else {
                    continue;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return j;
    }

    public static final String e(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        String str2 = File.pathSeparator;
        cr3.e(str2, "pathSeparator");
        boolean z = false;
        Object[] array = new Regex(str2).split(str, 0).toArray(new String[0]);
        cr3.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length == 0) {
            z = true;
        }
        if (!z) {
            return str2 + strArr[strArr.length - 1];
        }
        return str2;
    }

    public static final void f(JunkInfo junkInfo, File file, boolean z) {
        cr3.f(junkInfo, "junkInfo");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(file);
        int i = 0;
        while (!linkedList.isEmpty()) {
            int size = linkedList.size();
            i++;
            if (!z || i <= 7) {
                for (int i2 = 0; i2 < size; i2++) {
                    k(linkedList, junkInfo);
                }
            } else {
                return;
            }
        }
    }

    public static final boolean g(String str) {
        cr3.f(str, "name");
        Locale locale = Locale.getDefault();
        cr3.e(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (cr3.a("awcn_strategy", lowerCase) || cr3.a("baidu", lowerCase) || cr3.a("ad", lowerCase) || StringsKt__StringsKt.R(lowerCase, "log", false, 2, null) || StringsKt__StringsKt.R(lowerCase, "cache", false, 2, null) || StringsKt__StringsKt.R(lowerCase, ".cloud", false, 2, null) || StringsKt__StringsKt.R(lowerCase, "update", false, 2, null) || cr3.a("apps", lowerCase) || StringsKt__StringsKt.R(lowerCase, "trash", false, 2, null) || StringsKt__StringsKt.R(lowerCase, "recycle", false, 2, null)) {
            return true;
        }
        return false;
    }

    public static final boolean h(String str) {
        cr3.f(str, "filePath");
        if (!wq7.w(str, "/awcn_strategy", false, 2, null) && !wq7.w(str, "/baidu", false, 2, null) && !wq7.w(str, "/ad", false, 2, null) && !StringsKt__StringsKt.R(str, "log", false, 2, null) && !StringsKt__StringsKt.R(str, "cache", false, 2, null) && !StringsKt__StringsKt.R(str, ".cloud", false, 2, null) && !StringsKt__StringsKt.R(str, "update", false, 2, null) && !wq7.w(str, "/apps", false, 2, null) && !StringsKt__StringsKt.R(str, "trash", false, 2, null) && !StringsKt__StringsKt.R(str, "recycle", false, 2, null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x005f -> B:49:0x0076). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean i(java.io.File r5) {
        /*
            java.lang.String r0 = "<this>"
            o.cr3.f(r5, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            r2 = 1
            r3 = 0
            if (r0 < r1) goto L19
            java.io.File[] r5 = r5.listFiles()
            if (r5 == 0) goto L18
            int r5 = r5.length
            if (r5 != 0) goto L17
            goto L18
        L17:
            r2 = 0
        L18:
            return r2
        L19:
            java.lang.String[] r0 = r5.list()     // Catch: java.lang.OutOfMemoryError -> L25
            if (r0 == 0) goto L76
            int r5 = r0.length     // Catch: java.lang.OutOfMemoryError -> L25
            if (r5 != 0) goto L23
            goto L76
        L23:
            r2 = 0
            goto L76
        L25:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ls -R /"
            r0.<init>(r1)
            java.lang.String r5 = r5.getAbsolutePath()
            r0.append(r5)
            r5 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            java.lang.Process r0 = r1.exec(r0)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6b
            r5 = 0
        L4f:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L65
            if (r0 == 0) goto L5a
            int r5 = r5 + r2
            r0 = 2
            if (r5 <= r0) goto L4f
            r2 = 0
        L5a:
            r1.close()     // Catch: java.io.IOException -> L5e
            goto L76
        L5e:
            r5 = move-exception
            r5.printStackTrace()
            goto L76
        L63:
            r5 = move-exception
            goto L77
        L65:
            r5 = move-exception
            goto L6e
        L67:
            r0 = move-exception
            r1 = r5
            r5 = r0
            goto L77
        L6b:
            r0 = move-exception
            r1 = r5
            r5 = r0
        L6e:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L63
            if (r1 == 0) goto L76
            r1.close()     // Catch: java.io.IOException -> L5e
        L76:
            return r2
        L77:
            if (r1 == 0) goto L81
            r1.close()     // Catch: java.io.IOException -> L7d
            goto L81
        L7d:
            r0 = move-exception
            r0.printStackTrace()
        L81:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o.gi2.i(java.io.File):boolean");
    }

    public static final boolean j(File file) {
        if (file.getParent() != null) {
            file = new File(file.getParentFile().getCanonicalFile(), file.getName());
        }
        return !cr3.a(file.getCanonicalFile(), file.getAbsoluteFile());
    }

    public static final void k(Queue queue, JunkInfo junkInfo) {
        File[] listFiles;
        File file = (File) queue.poll();
        if (file != null && (listFiles = file.listFiles()) != null) {
            try {
                if (listFiles.length == 0) {
                    a(file);
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    junkInfo.setFilesCount(junkInfo.getFilesCount() + 1);
                    junkInfo.setJunkSize(junkInfo.getJunkSize() + file2.length());
                    queue.offer(file2);
                } else {
                    junkInfo.setFilesCount(junkInfo.getFilesCount() + 1);
                    junkInfo.setJunkSize(junkInfo.getJunkSize() + file2.length());
                }
            }
        }
    }

    public static final JunkInfo l(File file, boolean z) {
        JunkInfo junkInfo = new JunkInfo();
        junkInfo.setChild(true);
        f(junkInfo, file, z);
        return junkInfo;
    }

    public static final long m(Path path) {
        cr3.f(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        AtomicLong atomicLong = new AtomicLong(0L);
        try {
            Files.walkFileTree(path, fi2.a(new a(atomicLong)));
        } catch (IOException unused) {
        }
        return atomicLong.get();
    }

    public static final long n(File file) {
        if (file.isDirectory()) {
            return d(file);
        }
        return file.length();
    }
}
