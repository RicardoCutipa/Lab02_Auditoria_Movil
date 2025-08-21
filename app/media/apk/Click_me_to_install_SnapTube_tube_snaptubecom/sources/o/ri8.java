package o;

import java.io.Closeable;
/* loaded from: classes4.dex */
public class ri8 {
    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }
}
