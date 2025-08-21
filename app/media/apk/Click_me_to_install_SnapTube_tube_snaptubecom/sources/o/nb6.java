package o;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Random;
/* loaded from: classes4.dex */
public class nb6 {
    public static volatile int a = -1;

    public static int a() {
        if (a >= 0) {
            return a;
        }
        synchronized (nb6.class) {
            try {
                if (a >= 0) {
                    return a;
                }
                SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0);
                int i = sharedPreferences.getInt("key_random_id", -1);
                if (i < 0 || i >= 100) {
                    i = new Random(SystemClock.uptimeMillis()).nextInt(100);
                    sharedPreferences.edit().putInt("key_random_id", i).apply();
                }
                a = i;
                c();
                return a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean b() {
        if (a() < 50) {
            return true;
        }
        return false;
    }

    public static void d(int i) {
        synchronized (nb6.class) {
            if (i >= 100) {
                i = 99;
            }
            a = i;
            GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0).edit().putInt("key_random_id", a).apply();
            c();
        }
    }

    public static void c() {
    }
}
