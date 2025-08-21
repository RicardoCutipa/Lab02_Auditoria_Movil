package o;

import java.io.Closeable;
import java.nio.charset.Charset;
/* loaded from: classes4.dex */
public class id3 {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static String b(byte[] bArr, String str) {
        Charset forName;
        if (str == null) {
            forName = Charset.defaultCharset();
        } else {
            forName = Charset.forName(str);
        }
        return new String(bArr, forName);
    }
}
