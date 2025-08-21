package o;

import android.text.TextUtils;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
/* loaded from: classes4.dex */
public class ub2 {
    public static uw5 a;

    public static ClassLoader a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        uw5 uw5Var = a;
        if (uw5Var != null && uw5Var.a().equals(str)) {
            return a;
        }
        File file = new File(str);
        File parentFile = file.getParentFile();
        File file2 = new File(parentFile, "dex");
        File file3 = new File(parentFile, "lib");
        file2.mkdirs();
        file3.mkdirs();
        uw5 uw5Var2 = new uw5(file.getAbsolutePath(), file2.getAbsolutePath(), file3.getAbsolutePath(), ClassLoader.getSystemClassLoader(), GlobalConfig.getAppContext().getClass().getClassLoader());
        a = uw5Var2;
        return uw5Var2;
    }
}
