package o;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* loaded from: classes4.dex */
public class w14 {
    public static List a = new ArrayList();

    public static void a(File file) {
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    file2.getName();
                    if (!file2.delete()) {
                        ProductionEnv.errorLog("LibraryLoaderHelper", "Failed to remove " + file2.getAbsolutePath());
                    }
                }
            }
            if (!file.delete()) {
                ProductionEnv.w("LibraryLoaderHelper", "Failed to remove " + file.getAbsolutePath());
            }
        } catch (Exception e) {
            ProductionEnv.errorLog("LibraryLoaderHelper", "Failed to remove old libs, ", e);
        }
    }

    public static File b(Context context) {
        File file = new File(context.getFilesDir(), "lib_so");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File c(Context context, String str) {
        return new File(b(context), System.mapLibraryName(str));
    }

    public static synchronized boolean d(Context context, String str) {
        synchronized (w14.class) {
            if (a.contains(str)) {
                return true;
            }
            zb6.a(context, str);
            a.add(str);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v14, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    public static boolean e(Context context, String str) {
        ZipFile zipFile;
        ApplicationInfo applicationInfo;
        FileOutputStream fileOutputStream;
        File b = b(context);
        a(b);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                zipFile = new ZipFile(new File(context.getApplicationInfo().sourceDir), 1);
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("lib/");
                    String str2 = Build.CPU_ABI;
                    sb.append(str2);
                    sb.append("/");
                    sb.append(System.mapLibraryName(str));
                    String sb2 = sb.toString();
                    ZipEntry entry = zipFile.getEntry(sb2);
                    if (entry == null) {
                        ProductionEnv.errorLog("LibraryLoaderHelper", applicationInfo.sourceDir + " doesn't have file " + sb2);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("lib/armeabi/");
                        sb3.append(System.mapLibraryName(str));
                        sb2 = sb3.toString();
                        entry = zipFile.getEntry(sb2);
                    }
                    if (entry == null) {
                        ProductionEnv.errorLog("LibraryLoaderHelper", applicationInfo.sourceDir + " doesn't have file " + sb2);
                        int indexOf = str2.indexOf(45);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("lib/");
                        if (indexOf <= 0) {
                            indexOf = str2.length();
                        }
                        sb4.append(str2.substring(0, indexOf));
                        sb4.append("/");
                        sb4.append(System.mapLibraryName(str));
                        String sb5 = sb4.toString();
                        entry = zipFile.getEntry(sb5);
                        if (entry == null) {
                            ProductionEnv.errorLog("LibraryLoaderHelper", applicationInfo.sourceDir + " doesn't have file " + sb5);
                            zipFile.close();
                            a(b);
                            try {
                                zipFile.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            return false;
                        }
                    }
                    File c = c(context, str);
                    ProductionEnv.i("LibraryLoaderHelper", "Extracting native libraries into " + c.getAbsolutePath());
                    if (!c.createNewFile()) {
                        try {
                            zipFile.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return false;
                    }
                    str = zipFile.getInputStream(entry);
                    try {
                        fileOutputStream = new FileOutputStream(c);
                    } catch (IOException e3) {
                        e = e3;
                    } catch (NoSuchMethodError e4) {
                        e = e4;
                    }
                    try {
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int read = str.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        di2.Y(c.getAbsolutePath(), 493);
                        try {
                            fileOutputStream.close();
                            str.close();
                            zipFile.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                        return true;
                    } catch (IOException e6) {
                        e = e6;
                        fileOutputStream2 = fileOutputStream;
                        ProductionEnv.errorLog("LibraryLoaderHelper", "Failed to unpack native libraries", e);
                        a(b);
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                                return false;
                            }
                        }
                        if (str != 0) {
                            str.close();
                        }
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (NoSuchMethodError e8) {
                        e = e8;
                        fileOutputStream2 = fileOutputStream;
                        e.printStackTrace();
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                                return false;
                            }
                        }
                        if (str != 0) {
                            str.close();
                        }
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                throw th;
                            }
                        }
                        if (str != 0) {
                            str.close();
                        }
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                    str = 0;
                } catch (NoSuchMethodError e12) {
                    e = e12;
                    str = 0;
                } catch (Throwable th2) {
                    th = th2;
                    str = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e = e13;
            str = 0;
            zipFile = null;
        } catch (NoSuchMethodError e14) {
            e = e14;
            str = 0;
            zipFile = null;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
            zipFile = null;
        }
    }
}
