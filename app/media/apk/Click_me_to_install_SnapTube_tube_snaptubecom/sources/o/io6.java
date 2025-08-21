package o;

import com.snaptube.premium.app.PhoenixApplication;
import java.io.File;
/* loaded from: classes3.dex */
public class io6 {
    public static boolean a(File file, String str) {
        File file2 = new File(file, str);
        if (file2.exists() && file2.length() > 0 && no6.j(str)) {
            return true;
        }
        return false;
    }

    public static File b(File file, String str, String str2) {
        File file2 = new File(file, str2);
        File file3 = new File(str, str2);
        if (!di2.v(str)) {
            di2.T(str);
        }
        di2.W(file2.getAbsolutePath(), file3.getAbsolutePath());
        return file3;
    }

    public static boolean c(tl0 tl0Var) {
        if (tl0Var != null && z35.B(PhoenixApplication.y()) && lo6.d(tl0Var.c) < System.currentTimeMillis() && lo6.j(tl0Var.b) < System.currentTimeMillis() && tl0Var.e < System.currentTimeMillis()) {
            return true;
        }
        return false;
    }
}
