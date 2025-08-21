package o;

import android.util.Log;
import com.dywx.spf.core.InvalidHeaderException;
import com.dywx.spf.core.PrivateFileIOException;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
/* loaded from: classes2.dex */
public abstract class b46 {
    public static final File a(File file) {
        cr3.f(file, "$this$addSuffix");
        String name = file.getName();
        cr3.e(name, "name");
        if (wq7.v(name, ".spf", true)) {
            return file;
        }
        String parent = file.getParent();
        File file2 = new File(parent + File.separator + name + ".spf");
        file.renameTo(file2);
        return file2;
    }

    public static final void b(File file) {
        cr3.f(file, "file");
        if (file.exists()) {
            if (!file.isDirectory()) {
                if (file.isFile()) {
                    if (file.length() > 0) {
                        return;
                    }
                    throw new PrivateFileIOException(file.getPath() + " has file length: " + file.length());
                }
                throw new PrivateFileIOException(file.getPath() + " is not file");
            }
            throw new PrivateFileIOException(file.getPath() + " is directory");
        }
        throw new PrivateFileIOException(file.getPath() + " is not exist");
    }

    public static final boolean c(File file) {
        cr3.f(file, "file");
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            jg7 a = kg7.a(dataInputStream);
            Log.d("SPF", "isPrivateFile header: " + a);
            dataInputStream.close();
            return true;
        } catch (InvalidHeaderException unused) {
            dataInputStream.close();
            return false;
        } catch (Throwable th) {
            dataInputStream.close();
            throw th;
        }
    }

    public static final boolean d(String str) {
        cr3.f(str, "filePath");
        return c(new File(str));
    }

    public static final void e(byte[] bArr, int i, int i2) {
        cr3.f(bArr, "$this$xor");
        f(bArr, i, 0, i2);
    }

    public static final void f(byte[] bArr, int i, int i2, int i3) {
        cr3.f(bArr, "$this$xor");
        while (i2 < i3) {
            bArr[i2] = (byte) (bArr[i2] ^ ((byte) i));
            i2++;
        }
    }
}
