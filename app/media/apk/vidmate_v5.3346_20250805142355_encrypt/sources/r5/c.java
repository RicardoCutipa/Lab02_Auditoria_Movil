package r5;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
/* compiled from: FileUtils.java */
/* loaded from: classes.dex */
public final class c {
    static {
        BigInteger valueOf = BigInteger.valueOf(1024L);
        valueOf.multiply(valueOf.multiply(valueOf.multiply(valueOf.multiply(valueOf.multiply(valueOf)))));
        valueOf.multiply(BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L)));
    }

    public static void a(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    IOException e = null;
                    for (File file2 : listFiles) {
                        try {
                            e(file2);
                        } catch (IOException e6) {
                            e = e6;
                        }
                    }
                    if (e == null) {
                        return;
                    }
                    throw e;
                }
                throw new IOException("Failed to list contents of " + file);
            }
            throw new IllegalArgumentException(file + " is not a directory");
        }
        throw new IllegalArgumentException(file + " does not exist");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0156 A[LOOP:2: B:69:0x0154->B:70:0x0156, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(java.io.File r23, java.io.File r24) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.c.b(java.io.File, java.io.File):void");
    }

    public static void c(InputStream inputStream, File file) {
        if (file.exists()) {
            if (!file.isDirectory()) {
                if (!file.canWrite()) {
                    throw new IOException("File '" + file + "' cannot be written to");
                }
            } else {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
        } else {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                throw new IOException("Directory '" + parentFile + "' could not be created");
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
        try {
            e.b(inputStream, fileOutputStream);
            fileOutputStream.close();
        } finally {
            e.a(fileOutputStream);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
        if (r0.length <= 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(java.io.File r5) {
        /*
            boolean r0 = r5.exists()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r5.f.f4321a
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L36
            java.lang.reflect.Method r0 = r5.f.f4323c     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            java.lang.Object r0 = r0.invoke(r5, r3)     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            java.lang.reflect.Method r3 = r5.f.f4322b     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            r4 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            r1[r2] = r0     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            java.lang.Object r0 = r3.invoke(r4, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            boolean r1 = r0.booleanValue()     // Catch: java.lang.reflect.InvocationTargetException -> L28 java.lang.IllegalAccessException -> L2f
            goto L91
        L28:
            r5 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5)
            throw r0
        L2f:
            r5 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5)
            throw r0
        L36:
            char r0 = r5.d.f4319a
            r3 = 92
            if (r0 != r3) goto L3e
            r0 = 1
            goto L3f
        L3e:
            r0 = 0
        L3f:
            if (r0 == 0) goto L42
            goto L90
        L42:
            java.lang.String r0 = r5.getParent()
            if (r0 != 0) goto L4a
            r3 = r5
            goto L5b
        L4a:
            java.io.File r0 = r5.getParentFile()
            java.io.File r0 = r0.getCanonicalFile()
            java.io.File r3 = new java.io.File
            java.lang.String r4 = r5.getName()
            r3.<init>(r0, r4)
        L5b:
            java.io.File r0 = r3.getCanonicalFile()
            java.io.File r3 = r3.getAbsoluteFile()
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L91
            boolean r0 = r5.exists()
            if (r0 == 0) goto L70
            goto L90
        L70:
            java.io.File r0 = r5.getCanonicalFile()
            java.io.File r3 = r0.getParentFile()
            if (r3 == 0) goto L90
            boolean r4 = r3.exists()
            if (r4 != 0) goto L81
            goto L90
        L81:
            r5.b r4 = new r5.b
            r4.<init>(r0)
            java.io.File[] r0 = r3.listFiles(r4)
            if (r0 == 0) goto L90
            int r0 = r0.length
            if (r0 <= 0) goto L90
            goto L91
        L90:
            r1 = 0
        L91:
            if (r1 != 0) goto L96
            a(r5)
        L96:
            boolean r0 = r5.delete()
            if (r0 == 0) goto L9d
            return
        L9d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unable to delete directory "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = "."
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.c.d(java.io.File):void");
    }

    public static void e(File file) {
        if (file.isDirectory()) {
            d(file);
            return;
        }
        boolean exists = file.exists();
        if (!file.delete()) {
            if (!exists) {
                throw new FileNotFoundException("File does not exist: " + file);
            }
            throw new IOException("Unable to delete file: " + file);
        }
    }

    public static void f(File file) {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " exists and is not a directory. Unable to create directory.");
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            throw new IOException("Unable to create directory " + file);
        }
    }

    public static void g(File file, File file2) {
        if (file != null) {
            if (file2 != null) {
                if (file.exists()) {
                    if (!file.isDirectory()) {
                        if (!file2.exists()) {
                            if (!file2.isDirectory()) {
                                if (!file.renameTo(file2)) {
                                    b(file, file2);
                                    if (!file.delete()) {
                                        try {
                                            if (file2.isDirectory()) {
                                                a(file2);
                                            }
                                        } catch (Exception unused) {
                                        }
                                        try {
                                            file2.delete();
                                        } catch (Exception unused2) {
                                        }
                                        throw new IOException("Failed to delete original file '" + file + "' after copy to '" + file2 + "'");
                                    }
                                    return;
                                }
                                return;
                            }
                            throw new IOException("Destination '" + file2 + "' is a directory");
                        }
                        throw new a("Destination '" + file2 + "' already exists");
                    }
                    throw new IOException("Source '" + file + "' is a directory");
                }
                throw new FileNotFoundException("Source '" + file + "' does not exist");
            }
            throw new NullPointerException("Destination must not be null");
        }
        throw new NullPointerException("Source must not be null");
    }
}
