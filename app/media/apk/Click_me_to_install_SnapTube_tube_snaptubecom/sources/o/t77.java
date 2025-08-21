package o;

import com.vungle.ads.internal.signals.SignalManager;
import com.wandoujia.base.config.GlobalConfig;
import java.util.TimeZone;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class t77 {
    public static final t77 a = new t77();

    public static final void a(String str, int i) {
        cr3.f(str, "key");
        s26 c = s26.c(GlobalConfig.getAppContext(), "day_times");
        String str2 = null;
        if (c != null) {
            str2 = c.getString(str, null);
        }
        if (str2 != null && str2.length() != 0) {
            try {
                int c0 = StringsKt__StringsKt.c0(str2, ":", 0, false, 6, null);
                String substring = str2.substring(0, c0);
                cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                long parseLong = Long.parseLong(substring);
                t77 t77Var = a;
                if (t77Var.d(parseLong, System.currentTimeMillis())) {
                    String substring2 = str2.substring(c0 + 1);
                    cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
                    int parseInt = Integer.parseInt(substring2) + i;
                    if (parseInt < 0) {
                        return;
                    }
                    s26.c(GlobalConfig.getAppContext(), "day_times").edit().putString(str, parseLong + ":" + parseInt).apply();
                } else {
                    t77Var.e(str);
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        a.e(str);
    }

    public static final int b(String str, int i) {
        cr3.f(str, "key");
        String string = s26.c(GlobalConfig.getAppContext(), "day_times").getString(str, null);
        if (string != null && string.length() != 0) {
            try {
                int c0 = StringsKt__StringsKt.c0(string, ":", 0, false, 6, null);
                String substring = string.substring(0, c0);
                cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                if (a.d(Long.parseLong(substring), System.currentTimeMillis())) {
                    String substring2 = string.substring(c0 + 1);
                    cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
                    return Integer.parseInt(substring2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return i;
    }

    public static /* synthetic */ int c(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return b(str, i);
    }

    public static final void g(String str) {
        cr3.f(str, "key");
        a(str, 1);
    }

    public final boolean d(long j, long j2) {
        if (Math.abs(j - j2) < SignalManager.TWENTY_FOUR_HOURS_MILLIS && f(j) == f(j2)) {
            return true;
        }
        return false;
    }

    public final void e(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        s26.c(GlobalConfig.getAppContext(), "day_times").edit().putString(str, currentTimeMillis + ":1").apply();
    }

    public final long f(long j) {
        return (j + TimeZone.getDefault().getOffset(j)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }
}
