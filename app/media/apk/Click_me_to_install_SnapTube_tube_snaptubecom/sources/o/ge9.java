package o;

import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
/* loaded from: classes4.dex */
public class ge9 {
    public static void a(String str, String str2) {
        ProductionEnv.v("ZipUtils", "unZipFolder(String, String)");
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        String str3 = File.separator;
        if (!str2.endsWith(str3)) {
            str2 = str2 + str3;
        }
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry != null) {
                String name = nextEntry.getName();
                if (nextEntry.isDirectory()) {
                    new File(str2 + name.substring(0, name.length() - 1)).mkdirs();
                } else {
                    File file = new File(str2 + name);
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = zipInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                        fileOutputStream.flush();
                    }
                    fileOutputStream.close();
                }
            } else {
                zipInputStream.close();
                return;
            }
        }
    }

    public static void b(String str, String str2) {
        ZipOutputStream zipOutputStream;
        Throwable th;
        ProductionEnv.v("ZipUtils", "zipFile(String, String)");
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            try {
                zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
                try {
                    zipOutputStream.setMethod(8);
                    c(file.getParent() + File.separator, file.getName(), zipOutputStream);
                    zipOutputStream.finish();
                    jd3.b(zipOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    jd3.b(zipOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                zipOutputStream = null;
                th = th3;
            }
        }
    }

    public static void c(String str, String str2, ZipOutputStream zipOutputStream) {
        ProductionEnv.v("ZipUtils", "zipFiles(String, String, ZipOutputStream)");
        if (zipOutputStream == null) {
            return;
        }
        File file = new File(str + str2);
        if (file.isFile()) {
            ZipEntry zipEntry = new ZipEntry(str2);
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    zipOutputStream.putNextEntry(zipEntry);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = fileInputStream2.read(bArr);
                        if (read != -1) {
                            zipOutputStream.write(bArr, 0, read);
                        } else {
                            jd3.b(fileInputStream2);
                            zipOutputStream.closeEntry();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    jd3.b(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            String[] list = file.list();
            if (str2.length() > 0) {
                str2 = str2 + File.separator;
            }
            if (list.length <= 0) {
                zipOutputStream.putNextEntry(new ZipEntry(str2));
                zipOutputStream.closeEntry();
            }
            for (int i = 0; i < list.length; i++) {
                c(str, str2 + list[i], zipOutputStream);
            }
        }
    }

    public static void d(String str, String str2, boolean z) {
        ProductionEnv.v("ZipUtils", "zipFolder(String, String)");
        ZipOutputStream zipOutputStream = null;
        try {
            File file = new File(str);
            if (!file.isDirectory()) {
                jd3.b(null);
                return;
            }
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(str2));
            try {
                zipOutputStream2.setMethod(8);
                String str3 = File.separator;
                if (!str.endsWith(str3)) {
                    str = str + str3;
                }
                if (z) {
                    c(file.getParent() + str3, file.getName(), zipOutputStream2);
                } else {
                    c(str, "", zipOutputStream2);
                }
                zipOutputStream2.finish();
                jd3.b(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                jd3.b(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
