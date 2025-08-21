package o;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes4.dex */
public class bw2 {
    public static AtomicLong a = new AtomicLong();
    public static volatile String b = "";

    public static long a(long j) {
        long currentTimeMillis = ((System.currentTimeMillis() / 1000) - j) / 86400;
        long j2 = 3650;
        if (currentTimeMillis < 3650) {
            if (currentTimeMillis >= 60) {
                return (currentTimeMillis / 30) * 30;
            }
            if (currentTimeMillis >= 30) {
                return 30L;
            }
            j2 = 28;
            if (currentTimeMillis < 28) {
                int i = (currentTimeMillis > 7L ? 1 : (currentTimeMillis == 7L ? 0 : -1));
                if (i >= 0) {
                    return (currentTimeMillis / 7) * 7;
                }
                int i2 = (currentTimeMillis > 0L ? 1 : (currentTimeMillis == 0L ? 0 : -1));
                if ((i2 < 0 || i >= 0) && i2 < 0) {
                    return -1L;
                }
                return currentTimeMillis;
            }
        }
        return j2;
    }

    public static void b() {
        boolean c = no5.c();
        Context y = PhoenixApplication.y();
        lc8 h = eb8.h(y, c);
        long b2 = h.b();
        boolean a2 = h.a();
        boolean z = true;
        if (b2 == 0) {
            b2 = Config.c0().getLong("key_install_time", -1L);
            if (b2 > 0) {
                a2 = true;
            }
        }
        if (b2 < 0) {
            b2 = System.currentTimeMillis() / 1000;
        } else {
            z = a2;
        }
        if (a.compareAndSet(0L, b2) && z) {
            eb8.q(y, b2);
            Config.c0().edit().putLong("key_install_time", b2).apply();
        }
    }

    public static Long c() {
        if (a.get() == 0) {
            b();
        }
        if (a.get() < 0) {
            return -1L;
        }
        return Long.valueOf(a(a.get()));
    }

    public static String d() {
        Long c = c();
        if (c == null) {
            return null;
        }
        return String.valueOf(c);
    }

    public static Long e() {
        return Long.valueOf(a(Config.p0()));
    }

    public static String f() {
        Long e = e();
        if (e == null) {
            return null;
        }
        return String.valueOf(e);
    }

    public static String g(String str) {
        if (tc8.d(str)) {
            return "sabr";
        }
        return "normal";
    }

    public static synchronized String h() {
        String str;
        synchronized (bw2.class) {
            str = b;
        }
        return str;
    }

    public static long i(long j) {
        return Math.max(0L, j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
    }

    public static long j(long j) {
        return Math.max(0L, j / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    public static String k(String str) {
        if (q99.I(str)) {
            return "_direct_download";
        }
        return str;
    }

    public static void l(String str) {
        b = str;
    }
}
