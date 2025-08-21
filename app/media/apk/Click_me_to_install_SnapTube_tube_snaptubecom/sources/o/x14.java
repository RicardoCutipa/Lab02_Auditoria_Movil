package o;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* loaded from: classes4.dex */
public class x14 {
    public static List a = new ArrayList();

    public static void a(File file) {
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    file2.getName();
                    if (!file2.delete()) {
                        Log.e("LibraryLoaderHelper", "Failed to remove " + file2.getAbsolutePath());
                    }
                }
            }
            if (!file.delete()) {
                Log.w("LibraryLoaderHelper", "Failed to remove " + file.getAbsolutePath());
            }
        } catch (Exception e) {
            Log.e("LibraryLoaderHelper", "Failed to remove old libs, ", e);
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
        synchronized (x14.class) {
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
        ZipEntry entry;
        File c;
        FileOutputStream fileOutputStream;
        File b = b(context);
        a(b);
        FileOutputStream fileOutputStream2 = null;
        try {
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
                        entry = zipFile.getEntry(sb2);
                        if (entry == null) {
                            Log.e("LibraryLoaderHelper", applicationInfo.sourceDir + " doesn't have file " + sb2);
                            int indexOf = str2.indexOf(45);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("lib/");
                            if (indexOf <= 0) {
                                indexOf = str2.length();
                            }
                            sb3.append(str2.substring(0, indexOf));
                            sb3.append("/");
                            sb3.append(System.mapLibraryName(str));
                            String sb4 = sb3.toString();
                            entry = zipFile.getEntry(sb4);
                            if (entry == null) {
                                Log.e("LibraryLoaderHelper", applicationInfo.sourceDir + " doesn't have file " + sb4);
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
                        c = c(context, str);
                        Log.i("LibraryLoaderHelper", "Extracting native libraries into " + c.getAbsolutePath());
                    } catch (IOException e2) {
                        e = e2;
                        str = 0;
                    } catch (NoSuchMethodError e3) {
                        e = e3;
                        str = 0;
                    } catch (Throwable th) {
                        th = th;
                        str = 0;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e4) {
                e = e4;
                str = 0;
                zipFile = null;
            } catch (NoSuchMethodError e5) {
                e = e5;
                str = 0;
                zipFile = null;
            } catch (Throwable th3) {
                th = th3;
                str = 0;
                zipFile = null;
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        if (!c.createNewFile()) {
            try {
                zipFile.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return false;
        }
        str = zipFile.getInputStream(entry);
        try {
            fileOutputStream = new FileOutputStream(c);
        } catch (IOException e8) {
            e = e8;
        } catch (NoSuchMethodError e9) {
            e = e9;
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
            c.setReadable(true, false);
            c.setExecutable(true, false);
            c.setWritable(true);
            fileOutputStream.close();
            str.close();
            zipFile.close();
        } catch (IOException e10) {
            e = e10;
            fileOutputStream2 = fileOutputStream;
            Log.e("LibraryLoaderHelper", "Failed to unpack native libraries", e);
            a(b);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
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
        } catch (NoSuchMethodError e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            if (str != 0) {
                str.close();
            }
            if (zipFile != null) {
                zipFile.close();
            }
            return true;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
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
        return true;
    }
}
