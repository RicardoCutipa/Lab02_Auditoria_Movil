package o;

import java.io.File;
import java.io.RandomAccessFile;
/* loaded from: classes.dex */
public abstract class b05 {
    public static long a(String str, String str2) {
        File d = d(str, str2);
        if (d.exists()) {
            return d.length();
        }
        File c = c(str, str2);
        if (c.exists()) {
            return c.length();
        }
        return 0L;
    }

    public static void b(RandomAccessFile randomAccessFile, byte[] bArr, int i, int i2, String str) {
        try {
            randomAccessFile.seek(i);
            randomAccessFile.write(bArr, 0, i2);
        } catch (Throwable unused) {
        }
    }

    public static File c(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2 + ".temp");
    }

    public static File d(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }
}
