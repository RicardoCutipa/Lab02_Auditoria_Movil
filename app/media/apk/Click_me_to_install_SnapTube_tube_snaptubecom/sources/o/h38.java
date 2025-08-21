package o;

import java.util.Calendar;
import java.util.TimeZone;
/* loaded from: classes2.dex */
public class h38 {
    public static final h38 c = new h38(null, null);
    public final Long a;
    public final TimeZone b;

    public h38(Long l, TimeZone timeZone) {
        this.a = l;
        this.b = timeZone;
    }

    public static h38 c() {
        return c;
    }

    public Calendar a() {
        return b(this.b);
    }

    public Calendar b(TimeZone timeZone) {
        Calendar calendar;
        if (timeZone == null) {
            calendar = Calendar.getInstance();
        } else {
            calendar = Calendar.getInstance(timeZone);
        }
        Long l = this.a;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
