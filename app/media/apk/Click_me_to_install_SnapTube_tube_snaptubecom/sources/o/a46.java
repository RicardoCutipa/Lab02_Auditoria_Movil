package o;

import java.io.File;
/* loaded from: classes2.dex */
public abstract class a46 {
    public static final wa3 a(File file) {
        cr3.f(file, "file");
        if (b46.c(file)) {
            return c(file);
        }
        return new t55(file);
    }

    public static final wa3 b(String str) {
        cr3.f(str, "filePath");
        return a(new File(str));
    }

    public static final ye3 c(File file) {
        cr3.f(file, "file");
        return new lg7(file);
    }

    public static final ze3 d() {
        return new mg7();
    }
}
