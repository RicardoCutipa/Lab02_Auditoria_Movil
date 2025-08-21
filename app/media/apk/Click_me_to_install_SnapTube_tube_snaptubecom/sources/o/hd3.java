package o;

import java.io.File;
/* loaded from: classes2.dex */
public final class hd3 {
    public static final hd3 a = new hd3();

    public final String a(File file) {
        cr3.f(file, "file");
        return se5.d(se5.k(file)).readUtf8Line();
    }

    public final void b(File file, String str) {
        cr3.f(file, "file");
        cr3.f(str, "str");
        se5.c(se5.g(file, false)).writeUtf8(str).emit().close();
    }
}
