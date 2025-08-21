package o;

import android.text.TextUtils;
import com.snaptube.premium.configs.Config;
import java.io.File;
import java.util.List;
/* loaded from: classes4.dex */
public final class ps1 {
    public static String a(String str) {
        return di2.M(str);
    }

    public static String b(String str, String str2) {
        String[] split;
        int length;
        if (TextUtils.isEmpty(str2) || (length = (split = str2.split("/")).length) < 2) {
            return null;
        }
        return new File(new File(str, split[length - 2]), split[length - 1]).getAbsolutePath();
    }

    public static String c(File file) {
        if (file == null || TextUtils.isEmpty(file.getAbsolutePath())) {
            return null;
        }
        if (!file.isDirectory()) {
            file = file.getParentFile();
        }
        if (file == null) {
            return null;
        }
        List<String> l = ap7.n().l();
        if (l != null && l.size() != 0) {
            for (String str : l) {
                if (!TextUtils.isEmpty(str) && file.getAbsolutePath().startsWith(str)) {
                    return str;
                }
            }
            return file.getAbsolutePath();
        }
        return file.getAbsolutePath();
    }

    public static String d(long j) {
        String K = Config.K();
        String X1 = Config.X1();
        if (TextUtils.equals(K, X1)) {
            return K;
        }
        if (!di2.e(X1)) {
            return K;
        }
        if (!di2.e(K) && !TextUtils.isEmpty(X1)) {
            return X1;
        }
        long y = di2.y(K);
        long y2 = di2.y(X1);
        if (y2 > y && y2 - j > 10485760) {
            return X1;
        }
        return K;
    }
}
