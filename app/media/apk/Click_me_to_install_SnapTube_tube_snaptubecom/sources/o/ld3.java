package o;

import java.io.Closeable;
import java.io.IOException;
/* loaded from: classes2.dex */
public abstract class ld3 {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
