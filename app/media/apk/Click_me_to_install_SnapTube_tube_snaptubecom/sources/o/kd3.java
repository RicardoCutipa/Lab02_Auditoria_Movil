package o;

import java.io.Closeable;
/* loaded from: classes5.dex */
public class kd3 {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
