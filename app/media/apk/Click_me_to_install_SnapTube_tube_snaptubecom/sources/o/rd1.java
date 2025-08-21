package o;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import com.vungle.ads.internal.signals.SignalManager;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
/* loaded from: classes3.dex */
public class rd1 {
    public static final ThreadLocal a = new d(TimeUtils.YYYY_MM_DD);
    public static final ThreadLocal b = new d("HH:mm");
    public static final ThreadLocal c = new a();
    public static ThreadLocal d = new b();
    public static ThreadLocal e = new c();

    /* loaded from: classes3.dex */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            return new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
        }
    }

    /* loaded from: classes3.dex */
    public class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            return new SimpleDateFormat(TimeUtils.YYYY_MM_DD, Locale.ENGLISH);
        }
    }

    /* loaded from: classes3.dex */
    public class c extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            return new SimpleDateFormat("MM-dd", Locale.ENGLISH);
        }
    }

    /* loaded from: classes3.dex */
    public static class d extends ThreadLocal {
        public final String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            return new SimpleDateFormat(this.a, Locale.US);
        }
    }

    public static String a(Date date) {
        if (date == null) {
            return null;
        }
        return ((DateFormat) a.get()).format(date);
    }

    public static String b(Context context, long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return c(context, calendar);
    }

    public static String c(Context context, Calendar calendar) {
        if (calendar == null) {
            return "";
        }
        Resources resources = context.getResources();
        Calendar calendar2 = Calendar.getInstance();
        long e2 = e(calendar2.getTimeInMillis(), calendar.getTimeInMillis());
        if (e2 < 0) {
            return ((DateFormat) d.get()).format(calendar.getTime());
        }
        if (e2 < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            return resources.getString(R$string.just_now);
        }
        if (e2 < 3600000) {
            int i = (int) (e2 / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            return resources.getQuantityString(R$plurals.minute_ago, i, Integer.valueOf(i));
        } else if (e2 < SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
            int i2 = (int) (e2 / 3600000);
            return resources.getQuantityString(R$plurals.hour_ago, i2, Integer.valueOf(i2));
        } else if (e2 <= 345600000) {
            int i3 = (int) (e2 / SignalManager.TWENTY_FOUR_HOURS_MILLIS);
            return resources.getQuantityString(R$plurals.day_ago, i3, Integer.valueOf(i3));
        } else if (calendar2.get(1) == calendar.get(1)) {
            return ((DateFormat) e.get()).format(calendar.getTime());
        } else {
            return ((DateFormat) d.get()).format(calendar.getTime());
        }
    }

    public static int d(long j, long j2) {
        return (int) ((j - j2) / SignalManager.TWENTY_FOUR_HOURS_MILLIS);
    }

    public static long e(long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0 && Math.abs(j3) < 1000) {
            return j3 + 1000;
        }
        return j3;
    }

    public static String f() {
        return ((DateFormat) b.get()).format(new Date());
    }

    public static String g() {
        return String.valueOf(((Calendar.getInstance(Locale.getDefault()).get(15) / 60) / 60) / 1000);
    }

    public static boolean h(long j, long j2) {
        if (Math.abs(j - j2) < SignalManager.TWENTY_FOUR_HOURS_MILLIS && k(j) == k(j2)) {
            return true;
        }
        return false;
    }

    public static Date i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return ((DateFormat) a.get()).parse(str);
        } catch (NullPointerException | ParseException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String j(long j, Locale locale) {
        if (j != 0) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm", locale).format(new Date(j));
            } catch (Exception unused) {
                return "";
            }
        }
        return "";
    }

    public static long k(long j) {
        return (j + TimeZone.getDefault().getOffset(j)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }
}
