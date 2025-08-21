package o;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
/* loaded from: classes3.dex */
public abstract class jx5 {
    public static boolean a(ZipInputStream zipInputStream, File file) {
        if (zipInputStream == null || file == null) {
            return false;
        }
        if (file.exists() && !file.delete()) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (!file.createNewFile()) {
                    return false;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = zipInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                        fileOutputStream2.flush();
                    }
                    file.setReadable(true);
                    file.setExecutable(true, false);
                    file.setWritable(true);
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e = e4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(com.dayuwuxian.em.api.proto.PluginInfo r3, java.lang.String r4, java.io.File r5) {
        /*
            r0 = 0
            if (r3 == 0) goto L94
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L94
            if (r5 != 0) goto Ld
            goto L94
        Ld:
            java.io.File r1 = new java.io.File
            r1.<init>(r4)
            boolean r4 = r1.exists()
            if (r4 == 0) goto L94
            boolean r4 = r1.isFile()
            if (r4 != 0) goto L20
            goto L94
        L20:
            boolean r4 = r5.isDirectory()
            if (r4 == 0) goto L30
            boolean r4 = r5.exists()
            if (r4 == 0) goto L30
            o.di2.q(r5)
            goto L33
        L30:
            o.di2.r(r5)
        L33:
            boolean r4 = r5.exists()
            if (r4 == 0) goto L3a
            return r0
        L3a:
            boolean r4 = r5.mkdirs()
            if (r4 != 0) goto L47
            boolean r4 = r5.exists()
            if (r4 != 0) goto L47
            return r0
        L47:
            java.lang.String r4 = o.ny5.f(r3)     // Catch: java.lang.Throwable -> L89
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L89
            if (r2 == 0) goto L5b
            boolean r3 = r5.exists()
            if (r3 == 0) goto L5a
            o.di2.q(r5)
        L5a:
            return r0
        L5b:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L89
            r2.<init>(r5, r4)     // Catch: java.lang.Throwable -> L89
            boolean r4 = o.di2.g(r1, r2)     // Catch: java.lang.Throwable -> L89
            if (r4 != 0) goto L70
            boolean r3 = r5.exists()
            if (r3 == 0) goto L6f
            o.di2.q(r5)
        L6f:
            return r0
        L70:
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "lib"
            r4.<init>(r5, r0)     // Catch: java.lang.Throwable -> L89
            java.lang.String r3 = r3.cpu_abi     // Catch: java.lang.Throwable -> L89
            boolean r3 = c(r1, r3, r4)     // Catch: java.lang.Throwable -> L89
            if (r3 != 0) goto L88
            boolean r4 = r5.exists()
            if (r4 == 0) goto L88
            o.di2.q(r5)
        L88:
            return r3
        L89:
            r3 = move-exception
            boolean r4 = r5.exists()
            if (r4 == 0) goto L93
            o.di2.q(r5)
        L93:
            throw r3
        L94:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.jx5.b(com.dayuwuxian.em.api.proto.PluginInfo, java.lang.String, java.io.File):boolean");
    }

    public static boolean c(File file, String str, File file2) {
        if (file == null || TextUtils.isEmpty(str) || file2 == null || !file.isFile() || !file.exists()) {
            return false;
        }
        if (!file2.exists() && !file2.mkdirs()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("lib");
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        String sb2 = sb.toString();
        ZipInputStream zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry != null) {
                            String name = nextEntry.getName();
                            if (name.startsWith(sb2) && !nextEntry.isDirectory() && !a(zipInputStream2, new File(file2, new File(name).getName()))) {
                                try {
                                    zipInputStream2.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                return false;
                            }
                        } else {
                            try {
                                zipInputStream2.close();
                                return true;
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                return true;
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        e.printStackTrace();
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        zipInputStream = zipInputStream2;
                        if (zipInputStream != null) {
                            try {
                                zipInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
    }
}
