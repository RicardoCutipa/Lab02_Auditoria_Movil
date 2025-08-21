package o;

import android.graphics.Color;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class e08 {
    public static b a = new b();
    public static e b = new e();
    public static c c = new c();
    public static d d = new d();
    public static final HashMap e = new HashMap();
    public static long f = 3600000;
    public static long g = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    public static long h = 1000;
    public static long i = 3600;
    public static long j = 60;
    public static long k = 1;
    public static final String l = c(10);

    /* loaded from: classes4.dex */
    public class a extends ThreadLocal {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(this.a, Locale.getDefault());
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DecimalFormat initialValue() {
            return e08.s("0.0");
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DecimalFormat initialValue() {
            return e08.s(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        }
    }

    /* loaded from: classes4.dex */
    public static class d extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public NumberFormat initialValue() {
            return e08.t(1);
        }

        public d() {
        }
    }

    /* loaded from: classes4.dex */
    public static class e extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DecimalFormat initialValue() {
            return e08.s("0.00");
        }
    }

    public static long A(String str) {
        String[] split;
        int length;
        long parseLong;
        long parseLong2;
        long parseLong3;
        if (TextUtils.isEmpty(str) || (length = (split = str.split(":")).length) > 3 || length == 1) {
            return -1L;
        }
        for (String str2 : split) {
            if (TextUtils.isEmpty(str2)) {
                return -1L;
            }
        }
        if (length == 3) {
            try {
                parseLong = Long.parseLong(split[0]);
                parseLong2 = Long.parseLong(split[1]);
                parseLong3 = Long.parseLong(split[2]);
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
                return -1L;
            }
        } else {
            parseLong = 0;
            parseLong2 = 0;
            parseLong3 = 0;
        }
        if (length == 2) {
            parseLong2 = Long.parseLong(split[0]);
            parseLong3 = Long.parseLong(split[1]);
        }
        return (parseLong * i) + (parseLong2 * j) + (parseLong3 * k);
    }

    public static long B(String str, long j2) {
        if (TextUtils.isEmpty(str)) {
            return j2;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        return lc5.f(sb.toString(), j2);
    }

    public static String C(long j2) {
        String D = D(Math.abs(j2));
        if (j2 >= 0) {
            return "+" + D;
        }
        return "-" + D;
    }

    public static String D(long j2) {
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.getDefault());
        long j3 = j2 / 1000;
        long j4 = j3 % 60;
        long j5 = (j3 / 60) % 60;
        long j6 = j3 / 3600;
        sb.setLength(0);
        if (j6 > 0) {
            return formatter.format("%d:%02d:%02d", Long.valueOf(j6), Long.valueOf(j5), Long.valueOf(j4)).toString();
        }
        return formatter.format("%02d:%02d", Long.valueOf(j5), Long.valueOf(j4)).toString();
    }

    public static String E(String str) {
        if (str != null) {
            return str.replaceAll("[\n\r]+", "");
        }
        return null;
    }

    public static void F() {
        a.set(s("0.0"));
        b.set(s("0.00"));
        c.set(s(MBridgeConstans.ENDCARD_URL_TYPE_PL));
        d.set(t(1));
    }

    public static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static String a(String str) {
        return b(str, ' ');
    }

    public static String b(String str, char c2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        int i2 = 0;
        while (true) {
            if (i2 >= charArray.length) {
                break;
            }
            char c3 = charArray[i2];
            if (c3 > 55295 && c3 < 57344) {
                if (i2 == charArray.length - 1) {
                    sb.append(c2);
                    break;
                }
                i2++;
                char c4 = charArray[i2];
                if (c4 < 56320) {
                    sb.append(c2);
                } else {
                    sb.append(c3);
                    sb.append(c4);
                }
            } else {
                sb.append(c3);
            }
            i2++;
        }
        return sb.toString();
    }

    public static String c(int i2) {
        StringBuilder sb = new StringBuilder(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(" ");
        }
        return sb.toString();
    }

    public static String d(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.getBytes().length <= i2) {
            return str;
        }
        int length = str.length();
        int i3 = length / 2;
        int i4 = 0;
        while (i3 != i4) {
            if (str.substring(0, i3).getBytes().length <= i2) {
                i4 = i3;
            } else {
                length = i3;
            }
            i3 = (i4 + length) / 2;
        }
        return str.substring(0, i3);
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArr = {"\\", "$", "(", ")", "*", "+", ".", "[", "]", "?", "^", "{", "}", "|"};
        for (int i2 = 0; i2 < 14; i2++) {
            String str2 = strArr[i2];
            if (str.contains(str2)) {
                str = str.replace(str2, "\\" + str2);
            }
        }
        return str;
    }

    public static int f(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            return str2.length() - str2.replaceAll(str, "").length();
        }
        return 0;
    }

    public static String g(long j2) {
        long currentTimeMillis = (System.currentTimeMillis() - j2) / TimeUnit.DAYS.toMillis(1L);
        StringBuilder sb = new StringBuilder();
        if (currentTimeMillis == 0) {
            sb.append(GlobalConfig.getAppContext().getString(R$string.today));
        } else if (currentTimeMillis < 7) {
            int i2 = (int) currentTimeMillis;
            sb.append(GlobalConfig.getAppContext().getResources().getQuantityString(R$plurals.clean_day_ago, i2, Integer.valueOf(i2)));
        } else {
            sb.append(h(j2));
        }
        return sb.toString();
    }

    public static String h(long j2) {
        return r("yyyy.MM.dd").format((Date) new java.sql.Date(j2));
    }

    public static String i(long j2) {
        StringBuilder sb = new StringBuilder();
        Formatter formatter = new Formatter(sb, Locale.ENGLISH);
        long j3 = j2 / 1000;
        long j4 = j3 % 60;
        long j5 = (j3 / 60) % 60;
        long j6 = j3 / 3600;
        sb.setLength(0);
        if (j6 > 0) {
            return formatter.format("%d:%02d:%02d", Long.valueOf(j6), Long.valueOf(j5), Long.valueOf(j4)).toString();
        }
        return formatter.format("%02d:%02d", Long.valueOf(j5), Long.valueOf(j4)).toString();
    }

    public static String j(long j2) {
        return k(j2);
    }

    public static String k(long j2) {
        String l2 = Long.toString(j2);
        if (j2 < 10000) {
            return l2;
        }
        DecimalFormat s = s("#.#");
        s.setMinimumFractionDigits(1);
        s.setMaximumFractionDigits(1);
        s.setRoundingMode(RoundingMode.FLOOR);
        if (j2 < 1000000) {
            return GlobalConfig.getAppContext().getString(R$string.unit_kilo, s.format(((float) j2) / 1000.0f));
        }
        return GlobalConfig.getAppContext().getString(R$string.unit_mega, s.format(((float) j2) / 1000000.0f));
    }

    public static String l(double d2) {
        NumberFormat numberFormat = (NumberFormat) d.get();
        if (numberFormat == null) {
            return "";
        }
        return numberFormat.format(d2 / 100.0d);
    }

    public static String m(double d2) {
        return n(d2, (DecimalFormat) a.get());
    }

    public static String n(double d2, DecimalFormat decimalFormat) {
        return o(d2, decimalFormat, PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
    }

    public static String o(double d2, DecimalFormat decimalFormat, long j2) {
        if (j2 == 0) {
            j2 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        long j3 = j2 * j2;
        long j4 = j3 * j2;
        if (decimalFormat == null) {
            decimalFormat = (DecimalFormat) a.get();
        }
        if (d2 <= 0.0d) {
            return p(MBridgeConstans.ENDCARD_URL_TYPE_PL, GlobalConfig.getAppContext().getString(R$string.KB));
        }
        double d3 = j4;
        if (d2 > d3) {
            return p(decimalFormat.format(d2 / d3), GlobalConfig.getAppContext().getString(R$string.GB));
        }
        double d4 = j3;
        if (d2 > d4) {
            return p(decimalFormat.format(d2 / d4), GlobalConfig.getAppContext().getString(R$string.MB));
        }
        double d5 = j2;
        if (d2 > d5) {
            return p(decimalFormat.format(d2 / d5), GlobalConfig.getAppContext().getString(R$string.KB));
        }
        return p(String.valueOf(d2), GlobalConfig.getAppContext().getString(R$string.B));
    }

    public static String p(String str, String str2) {
        return str + str2;
    }

    public static String q(long j2) {
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i2 < 0) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Time must be bigger than 0, found: " + j2));
            return "00:00";
        } else if (i2 == 0) {
            return "00:00";
        } else {
            StringBuilder sb = new StringBuilder();
            long j3 = f;
            if (j2 >= j3) {
                long j4 = j2 / j3;
                if (j4 < 10) {
                    sb.append('0');
                }
                sb.append(j4);
                sb.append(':');
            }
            long j5 = g;
            if (j2 >= j5) {
                long j6 = (j2 % f) / j5;
                if (j6 < 10) {
                    sb.append('0');
                }
                sb.append(j6);
                sb.append(':');
            } else {
                sb.append("00:");
            }
            if (i2 >= 0) {
                long j7 = ((j2 % f) % g) / h;
                if (j7 < 10) {
                    sb.append('0');
                }
                sb.append(j7);
            }
            return sb.toString();
        }
    }

    public static SimpleDateFormat r(String str) {
        HashMap hashMap = e;
        ThreadLocal threadLocal = (ThreadLocal) hashMap.get(str);
        if (threadLocal == null) {
            synchronized (e08.class) {
                try {
                    threadLocal = (ThreadLocal) hashMap.get(str);
                    if (threadLocal == null) {
                        threadLocal = new a(str);
                        hashMap.put(str, threadLocal);
                    }
                } finally {
                }
            }
        }
        return (SimpleDateFormat) threadLocal.get();
    }

    public static DecimalFormat s(String str) {
        String a2 = qz3.a();
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(qz3.b(a2));
        if ("ar".equals(a2)) {
            decimalFormatSymbols.setDecimalSeparator((char) 1548);
        }
        return new DecimalFormat(str, decimalFormatSymbols);
    }

    public static NumberFormat t(int i2) {
        NumberFormat percentInstance = NumberFormat.getPercentInstance(qz3.b(qz3.a()));
        percentInstance.setMinimumFractionDigits(i2);
        return percentInstance;
    }

    public static SpannableString u(String str, String str2) {
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(str2);
        if (indexOf > -1) {
            spannableString.setSpan(new StyleSpan(1), indexOf, str2.length() + indexOf, 33);
        }
        return spannableString;
    }

    public static SpannableString v(String str, String str2, String str3, int i2) {
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(str2);
        if (indexOf > -1) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str3)), indexOf, str2.length() + indexOf, 33);
            if (i2 > 0) {
                spannableString.setSpan(new AbsoluteSizeSpan(jk1.e(GlobalConfig.getAppContext(), i2)), indexOf, str2.length() + indexOf, 33);
            }
        }
        return spannableString;
    }

    public static boolean w(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0 && !"null".contentEquals(charSequence)) {
            return false;
        }
        return true;
    }

    public static boolean x(String str, int i2) {
        if (str != null && str.trim().length() > 0 && str.length() <= i2) {
            return true;
        }
        return false;
    }

    public static String y(List list, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str2 = (String) list.get(i2);
            if (str2 != null) {
                sb.append(str2);
            }
            if (i2 < list.size() - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static long z(String str) {
        long A = A(str);
        if (A == -1) {
            return -1L;
        }
        return 1000 * A;
    }
}
