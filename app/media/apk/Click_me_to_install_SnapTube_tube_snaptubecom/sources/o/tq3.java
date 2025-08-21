package o;

import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public abstract class tq3 {
    public static boolean a() {
        if (System.currentTimeMillis() - hg2.a().longValue() < TimeUnit.DAYS.toMillis(ag2.h())) {
            return true;
        }
        return false;
    }
}
