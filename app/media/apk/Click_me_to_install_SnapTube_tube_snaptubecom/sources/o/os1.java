package o;

import android.text.TextUtils;
import com.snaptube.premium.configs.Config;
import java.io.File;
/* loaded from: classes3.dex */
public class os1 {
    public static String a() {
        if (Config.j3()) {
            return Config.K();
        }
        String K = Config.K();
        String O = Config.O();
        if (!TextUtils.equals(K, O)) {
            Config.u5(O);
        }
        return O;
    }

    public static String b(String str) {
        return c(str, false);
    }

    public static String c(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && com.phoenix.download.b.e(str, 10485760L)) {
            return str;
        }
        if (!z) {
            String a = a();
            if (!d42.a(new File(a)).equals("mounted")) {
                return ps1.d(-1L);
            }
            return a;
        }
        String K = Config.K();
        String X1 = Config.X1();
        if (!TextUtils.equals(K, X1)) {
            if (!di2.v(K)) {
                di2.T(K);
            }
            if (!di2.v(X1)) {
                di2.T(X1);
            }
            long y = di2.y(K);
            if (y < di2.y(X1) && di2.e(X1)) {
                if (!Config.j3()) {
                    Config.u5(X1);
                } else if (y >= 10485760) {
                    return K;
                }
                return X1;
            }
            return K;
        }
        return K;
    }

    public static void d() {
        ap7.n().y();
    }
}
