package org.mozilla.javascript;

import com.vungle.ads.internal.protos.Sdk;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class NativeDate extends IdScriptableObject {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ConstructorId_UTC = -1;
    private static final int ConstructorId_now = -3;
    private static final int ConstructorId_parse = -2;
    private static final Object DATE_TAG = "Date";
    private static final double HalfTimeDomain = 8.64E15d;
    private static final double HoursPerDay = 24.0d;
    private static final int Id_constructor = 1;
    private static final int Id_getDate = 17;
    private static final int Id_getDay = 19;
    private static final int Id_getFullYear = 13;
    private static final int Id_getHours = 21;
    private static final int Id_getMilliseconds = 27;
    private static final int Id_getMinutes = 23;
    private static final int Id_getMonth = 15;
    private static final int Id_getSeconds = 25;
    private static final int Id_getTime = 11;
    private static final int Id_getTimezoneOffset = 29;
    private static final int Id_getUTCDate = 18;
    private static final int Id_getUTCDay = 20;
    private static final int Id_getUTCFullYear = 14;
    private static final int Id_getUTCHours = 22;
    private static final int Id_getUTCMilliseconds = 28;
    private static final int Id_getUTCMinutes = 24;
    private static final int Id_getUTCMonth = 16;
    private static final int Id_getUTCSeconds = 26;
    private static final int Id_getYear = 12;
    private static final int Id_setDate = 39;
    private static final int Id_setFullYear = 43;
    private static final int Id_setHours = 37;
    private static final int Id_setMilliseconds = 31;
    private static final int Id_setMinutes = 35;
    private static final int Id_setMonth = 41;
    private static final int Id_setSeconds = 33;
    private static final int Id_setTime = 30;
    private static final int Id_setUTCDate = 40;
    private static final int Id_setUTCFullYear = 44;
    private static final int Id_setUTCHours = 38;
    private static final int Id_setUTCMilliseconds = 32;
    private static final int Id_setUTCMinutes = 36;
    private static final int Id_setUTCMonth = 42;
    private static final int Id_setUTCSeconds = 34;
    private static final int Id_setYear = 45;
    private static final int Id_toDateString = 4;
    private static final int Id_toGMTString = 8;
    private static final int Id_toISOString = 46;
    private static final int Id_toJSON = 47;
    private static final int Id_toLocaleDateString = 7;
    private static final int Id_toLocaleString = 5;
    private static final int Id_toLocaleTimeString = 6;
    private static final int Id_toSource = 9;
    private static final int Id_toString = 2;
    private static final int Id_toTimeString = 3;
    private static final int Id_toUTCString = 8;
    private static final int Id_valueOf = 10;
    private static final double LocalTZA;
    private static final int MAXARGS = 7;
    private static final int MAX_PROTOTYPE_ID = 47;
    private static final double MinutesPerDay = 1440.0d;
    private static final double MinutesPerHour = 60.0d;
    private static final double SecondsPerDay = 86400.0d;
    private static final double SecondsPerHour = 3600.0d;
    private static final double SecondsPerMinute = 60.0d;
    private static final String js_NaN_date_str = "Invalid Date";
    private static final double msPerDay = 8.64E7d;
    private static final double msPerHour = 3600000.0d;
    private static final double msPerMinute = 60000.0d;
    private static final double msPerSecond = 1000.0d;
    private static final long serialVersionUID = -8307438915861678966L;
    private double date;
    private static final TimeZone thisTimeZone = TimeZone.getDefault();
    private static final DateFormat timeZoneFormatter = new SimpleDateFormat("zzz");
    private static final DateFormat localeDateTimeFormatter = new SimpleDateFormat("MMMM d, yyyy h:mm:ss a z");
    private static final DateFormat localeDateFormatter = new SimpleDateFormat("MMMM d, yyyy");
    private static final DateFormat localeTimeFormatter = new SimpleDateFormat("h:mm:ss a z");

    static {
        TimeZone timeZone;
        LocalTZA = timeZone.getRawOffset();
    }

    private NativeDate() {
    }

    private static int DateFromTime(double d) {
        int YearFromTime = YearFromTime(d);
        int Day = (int) (Day(d) - DayFromYear(YearFromTime));
        int i = Day - 59;
        if (i < 0) {
            if (i < -28) {
                return Day + 1;
            }
            return Day - 30;
        }
        if (IsLeapYear(YearFromTime)) {
            if (i == 0) {
                return 29;
            }
            i = Day - 60;
        }
        int i2 = 30;
        int i3 = 31;
        switch (i / 30) {
            case 0:
                return i + 1;
            case 1:
                i2 = 31;
                break;
            case 2:
                i3 = 61;
                break;
            case 3:
                i2 = 31;
                i3 = 92;
                break;
            case 4:
                i3 = 122;
                break;
            case 5:
                i2 = 31;
                i3 = Token.SET;
                break;
            case 6:
                i2 = 31;
                i3 = 184;
                break;
            case 7:
                i3 = Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE;
                break;
            case 8:
                i2 = 31;
                i3 = 245;
                break;
            case 9:
                i3 = 275;
                break;
            case 10:
                return i - 274;
            default:
                throw Kit.codeBug();
        }
        int i4 = i - i3;
        if (i4 < 0) {
            i4 += i2;
        }
        return i4 + 1;
    }

    private static double Day(double d) {
        return Math.floor(d / msPerDay);
    }

    private static double DayFromMonth(int i, int i2) {
        int i3;
        int i4;
        int i5 = i * 30;
        if (i >= 7) {
            i4 = i / 2;
        } else if (i >= 2) {
            i4 = (i - 1) / 2;
        } else {
            i3 = i5 + i;
            if (i >= 2 && IsLeapYear(i2)) {
                i3++;
            }
            return i3;
        }
        i3 = i5 + (i4 - 1);
        if (i >= 2) {
            i3++;
        }
        return i3;
    }

    private static double DayFromYear(double d) {
        return ((((d - 1970.0d) * 365.0d) + Math.floor((d - 1969.0d) / 4.0d)) - Math.floor((d - 1901.0d) / 100.0d)) + Math.floor((d - 1601.0d) / 400.0d);
    }

    private static double DaylightSavingTA(double d) {
        if (d < LocalTZA) {
            d = MakeDate(MakeDay(EquivalentYear(YearFromTime(d)), MonthFromTime(d), DateFromTime(d)), TimeWithinDay(d));
        }
        if (!thisTimeZone.inDaylightTime(new Date((long) d))) {
            return LocalTZA;
        }
        return msPerHour;
    }

    private static int DaysInMonth(int i, int i2) {
        if (i2 == 2) {
            if (IsLeapYear(i)) {
                return 29;
            }
            return 28;
        } else if (i2 >= 8) {
            return 31 - (i2 & 1);
        } else {
            return (i2 & 1) + 30;
        }
    }

    private static double DaysInYear(double d) {
        if (!Double.isInfinite(d) && !Double.isNaN(d)) {
            if (IsLeapYear((int) d)) {
                return 366.0d;
            }
            return 365.0d;
        }
        return Double.NaN;
    }

    private static int EquivalentYear(int i) {
        int DayFromYear = (((int) DayFromYear(i)) + 4) % 7;
        if (DayFromYear < 0) {
            DayFromYear += 7;
        }
        if (IsLeapYear(i)) {
            switch (DayFromYear) {
                case 0:
                    return 1984;
                case 1:
                    return 1996;
                case 2:
                    return 1980;
                case 3:
                    return 1992;
                case 4:
                    return 1976;
                case 5:
                    return 1988;
                case 6:
                    return 1972;
            }
        }
        switch (DayFromYear) {
            case 0:
                return 1978;
            case 1:
                return 1973;
            case 2:
                return 1985;
            case 3:
                return 1986;
            case 4:
                return 1981;
            case 5:
                return 1971;
            case 6:
                return 1977;
        }
        throw Kit.codeBug();
    }

    private static int HourFromTime(double d) {
        double floor = Math.floor(d / msPerHour) % HoursPerDay;
        if (floor < LocalTZA) {
            floor += HoursPerDay;
        }
        return (int) floor;
    }

    private static boolean IsLeapYear(int i) {
        if (i % 4 == 0 && (i % 100 != 0 || i % 400 == 0)) {
            return true;
        }
        return false;
    }

    private static double LocalTime(double d) {
        return LocalTZA + d + DaylightSavingTA(d);
    }

    private static double MakeDate(double d, double d2) {
        return (d * msPerDay) + d2;
    }

    private static double MakeDay(double d, double d2, double d3) {
        double floor = d + Math.floor(d2 / 12.0d);
        double d4 = d2 % 12.0d;
        if (d4 < LocalTZA) {
            d4 += 12.0d;
        }
        return ((Math.floor(TimeFromYear(floor) / msPerDay) + DayFromMonth((int) d4, (int) floor)) + d3) - 1.0d;
    }

    private static double MakeTime(double d, double d2, double d3, double d4) {
        return (((((d * 60.0d) + d2) * 60.0d) + d3) * msPerSecond) + d4;
    }

    private static int MinFromTime(double d) {
        double floor = Math.floor(d / msPerMinute) % 60.0d;
        if (floor < LocalTZA) {
            floor += 60.0d;
        }
        return (int) floor;
    }

    private static int MonthFromTime(double d) {
        int i;
        int YearFromTime = YearFromTime(d);
        int Day = (int) (Day(d) - DayFromYear(YearFromTime));
        int i2 = Day - 59;
        if (i2 < 0) {
            if (i2 >= -28) {
                return 1;
            }
            return 0;
        }
        if (IsLeapYear(YearFromTime)) {
            if (i2 == 0) {
                return 1;
            }
            i2 = Day - 60;
        }
        int i3 = i2 / 30;
        switch (i3) {
            case 0:
                return 2;
            case 1:
                i = 31;
                break;
            case 2:
                i = 61;
                break;
            case 3:
                i = 92;
                break;
            case 4:
                i = 122;
                break;
            case 5:
                i = Token.SET;
                break;
            case 6:
                i = 184;
                break;
            case 7:
                i = Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE;
                break;
            case 8:
                i = 245;
                break;
            case 9:
                i = 275;
                break;
            case 10:
                return 11;
            default:
                throw Kit.codeBug();
        }
        if (i2 >= i) {
            return i3 + 2;
        }
        return i3 + 1;
    }

    private static int SecFromTime(double d) {
        double floor = Math.floor(d / msPerSecond) % 60.0d;
        if (floor < LocalTZA) {
            floor += 60.0d;
        }
        return (int) floor;
    }

    private static double TimeClip(double d) {
        if (!Double.isNaN(d) && d != Double.POSITIVE_INFINITY && d != Double.NEGATIVE_INFINITY && Math.abs(d) <= HalfTimeDomain) {
            if (d > LocalTZA) {
                return Math.floor(d + LocalTZA);
            }
            return Math.ceil(d + LocalTZA);
        }
        return Double.NaN;
    }

    private static double TimeFromYear(double d) {
        return DayFromYear(d) * msPerDay;
    }

    private static double TimeWithinDay(double d) {
        double d2 = d % msPerDay;
        return d2 < LocalTZA ? d2 + msPerDay : d2;
    }

    private static int WeekDay(double d) {
        double Day = (Day(d) + 4.0d) % 7.0d;
        if (Day < LocalTZA) {
            Day += 7.0d;
        }
        return (int) Day;
    }

    private static int YearFromTime(double d) {
        if (!Double.isInfinite(d) && !Double.isNaN(d)) {
            double floor = Math.floor(d / 3.1556952E10d) + 1970.0d;
            double TimeFromYear = TimeFromYear(floor);
            if (TimeFromYear > d) {
                floor -= 1.0d;
            } else if (TimeFromYear + (DaysInYear(floor) * msPerDay) <= d) {
                floor += 1.0d;
            }
            return (int) floor;
        }
        return 0;
    }

    private static void append0PaddedUint(StringBuilder sb, int i, int i2) {
        int i3;
        if (i < 0) {
            Kit.codeBug();
        }
        int i4 = i2 - 1;
        if (i >= 10) {
            i3 = 1000000000;
            if (i < 1000000000) {
                i3 = 1;
                while (true) {
                    int i5 = i3 * 10;
                    if (i < i5) {
                        break;
                    }
                    i4--;
                    i3 = i5;
                }
            } else {
                i4 = i2 - 10;
            }
        } else {
            i3 = 1;
        }
        while (i4 > 0) {
            sb.append('0');
            i4--;
        }
        while (i3 != 1) {
            sb.append((char) ((i / i3) + 48));
            i %= i3;
            i3 /= 10;
        }
        sb.append((char) (i + 48));
    }

    private static void appendMonthName(StringBuilder sb, int i) {
        int i2 = i * 3;
        for (int i3 = 0; i3 != 3; i3++) {
            sb.append("JanFebMarAprMayJunJulAugSepOctNovDec".charAt(i2 + i3));
        }
    }

    private static void appendWeekDayName(StringBuilder sb, int i) {
        int i2 = i * 3;
        for (int i3 = 0; i3 != 3; i3++) {
            sb.append("SunMonTueWedThuFriSat".charAt(i2 + i3));
        }
    }

    private static String date_format(double d, int i) {
        StringBuilder sb = new StringBuilder(60);
        double LocalTime = LocalTime(d);
        if (i != 3) {
            appendWeekDayName(sb, WeekDay(LocalTime));
            sb.append(' ');
            appendMonthName(sb, MonthFromTime(LocalTime));
            sb.append(' ');
            append0PaddedUint(sb, DateFromTime(LocalTime), 2);
            sb.append(' ');
            int YearFromTime = YearFromTime(LocalTime);
            if (YearFromTime < 0) {
                sb.append('-');
                YearFromTime = -YearFromTime;
            }
            append0PaddedUint(sb, YearFromTime, 4);
            if (i != 4) {
                sb.append(' ');
            }
        }
        if (i != 4) {
            append0PaddedUint(sb, HourFromTime(LocalTime), 2);
            sb.append(':');
            append0PaddedUint(sb, MinFromTime(LocalTime), 2);
            sb.append(':');
            append0PaddedUint(sb, SecFromTime(LocalTime), 2);
            int floor = (int) Math.floor((LocalTZA + DaylightSavingTA(d)) / msPerMinute);
            int i2 = ((floor / 60) * 100) + (floor % 60);
            if (i2 > 0) {
                sb.append(" GMT+");
            } else {
                sb.append(" GMT-");
                i2 = -i2;
            }
            append0PaddedUint(sb, i2, 4);
            if (d < LocalTZA) {
                d = MakeDate(MakeDay(EquivalentYear(YearFromTime(LocalTime)), MonthFromTime(d), DateFromTime(d)), TimeWithinDay(d));
            }
            sb.append(" (");
            Date date = new Date((long) d);
            DateFormat dateFormat = timeZoneFormatter;
            synchronized (dateFormat) {
                sb.append(dateFormat.format(date));
            }
            sb.append(')');
        }
        return sb.toString();
    }

    private static double date_msecFromArgs(Object[] objArr) {
        double[] dArr = new double[7];
        for (int i = 0; i < 7; i++) {
            if (i < objArr.length) {
                double number = ScriptRuntime.toNumber(objArr[i]);
                if (!Double.isNaN(number) && !Double.isInfinite(number)) {
                    dArr[i] = ScriptRuntime.toInteger(objArr[i]);
                } else {
                    return Double.NaN;
                }
            } else if (i == 2) {
                dArr[i] = 1.0d;
            } else {
                dArr[i] = 0.0d;
            }
        }
        double d = dArr[0];
        if (d >= LocalTZA && d <= 99.0d) {
            dArr[0] = d + 1900.0d;
        }
        return date_msecFromDate(dArr[0], dArr[1], dArr[2], dArr[3], dArr[4], dArr[5], dArr[6]);
    }

    private static double date_msecFromDate(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        return MakeDate(MakeDay(d, d2, d3), MakeTime(d4, d5, d6, d7));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x014b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static double date_parseString(java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeDate.date_parseString(java.lang.String):double");
    }

    public static void init(Scriptable scriptable, boolean z) {
        NativeDate nativeDate = new NativeDate();
        nativeDate.date = Double.NaN;
        nativeDate.exportAsJSClass(47, scriptable, z);
    }

    private static double internalUTC(double d) {
        double d2 = LocalTZA;
        return (d - d2) - DaylightSavingTA(d - d2);
    }

    private static Object jsConstructor(Object[] objArr) {
        double number;
        NativeDate nativeDate = new NativeDate();
        if (objArr.length == 0) {
            nativeDate.date = now();
            return nativeDate;
        } else if (objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof NativeDate) {
                nativeDate.date = ((NativeDate) obj).date;
                return nativeDate;
            }
            if (obj instanceof Scriptable) {
                obj = ((Scriptable) obj).getDefaultValue(null);
            }
            if (obj instanceof CharSequence) {
                number = date_parseString(obj.toString());
            } else {
                number = ScriptRuntime.toNumber(obj);
            }
            nativeDate.date = TimeClip(number);
            return nativeDate;
        } else {
            double date_msecFromArgs = date_msecFromArgs(objArr);
            if (!Double.isNaN(date_msecFromArgs) && !Double.isInfinite(date_msecFromArgs)) {
                date_msecFromArgs = TimeClip(internalUTC(date_msecFromArgs));
            }
            nativeDate.date = date_msecFromArgs;
            return nativeDate;
        }
    }

    private static double jsStaticFunction_UTC(Object[] objArr) {
        if (objArr.length == 0) {
            return Double.NaN;
        }
        return TimeClip(date_msecFromArgs(objArr));
    }

    private static String js_toISOString(double d) {
        StringBuilder sb = new StringBuilder(27);
        int YearFromTime = YearFromTime(d);
        if (YearFromTime < 0) {
            sb.append('-');
            append0PaddedUint(sb, -YearFromTime, 6);
        } else if (YearFromTime > 9999) {
            append0PaddedUint(sb, YearFromTime, 6);
        } else {
            append0PaddedUint(sb, YearFromTime, 4);
        }
        sb.append('-');
        append0PaddedUint(sb, MonthFromTime(d) + 1, 2);
        sb.append('-');
        append0PaddedUint(sb, DateFromTime(d), 2);
        sb.append('T');
        append0PaddedUint(sb, HourFromTime(d), 2);
        sb.append(':');
        append0PaddedUint(sb, MinFromTime(d), 2);
        sb.append(':');
        append0PaddedUint(sb, SecFromTime(d), 2);
        sb.append('.');
        append0PaddedUint(sb, msFromTime(d), 3);
        sb.append('Z');
        return sb.toString();
    }

    private static String js_toUTCString(double d) {
        StringBuilder sb = new StringBuilder(60);
        appendWeekDayName(sb, WeekDay(d));
        sb.append(", ");
        append0PaddedUint(sb, DateFromTime(d), 2);
        sb.append(' ');
        appendMonthName(sb, MonthFromTime(d));
        sb.append(' ');
        int YearFromTime = YearFromTime(d);
        if (YearFromTime < 0) {
            sb.append('-');
            YearFromTime = -YearFromTime;
        }
        append0PaddedUint(sb, YearFromTime, 4);
        sb.append(' ');
        append0PaddedUint(sb, HourFromTime(d), 2);
        sb.append(':');
        append0PaddedUint(sb, MinFromTime(d), 2);
        sb.append(':');
        append0PaddedUint(sb, SecFromTime(d), 2);
        sb.append(" GMT");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static double makeDate(double r19, java.lang.Object[] r21, int r22) {
        /*
            r0 = r21
            int r1 = r0.length
            r2 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            if (r1 != 0) goto L8
            return r2
        L8:
            r1 = 2
            r4 = 3
            r5 = 0
            r6 = 1
            switch(r22) {
                case 39: goto L20;
                case 40: goto L1e;
                case 41: goto L1b;
                case 42: goto L19;
                case 43: goto L16;
                case 44: goto L14;
                default: goto Lf;
            }
        Lf:
            java.lang.RuntimeException r0 = org.mozilla.javascript.Kit.codeBug()
            throw r0
        L14:
            r7 = 0
            goto L17
        L16:
            r7 = 1
        L17:
            r8 = 3
            goto L22
        L19:
            r7 = 0
            goto L1c
        L1b:
            r7 = 1
        L1c:
            r8 = 2
            goto L22
        L1e:
            r7 = 0
            goto L21
        L20:
            r7 = 1
        L21:
            r8 = 1
        L22:
            int r9 = r0.length
            if (r9 >= r8) goto L27
            int r9 = r0.length
            goto L28
        L27:
            r9 = r8
        L28:
            double[] r10 = new double[r4]
            r11 = 0
            r12 = 0
        L2c:
            if (r11 >= r9) goto L4c
            r13 = r0[r11]
            double r13 = org.mozilla.javascript.ScriptRuntime.toNumber(r13)
            boolean r15 = java.lang.Double.isNaN(r13)
            if (r15 != 0) goto L48
            boolean r15 = java.lang.Double.isInfinite(r13)
            if (r15 == 0) goto L41
            goto L48
        L41:
            double r13 = org.mozilla.javascript.ScriptRuntime.toInteger(r13)
            r10[r11] = r13
            goto L49
        L48:
            r12 = 1
        L49:
            int r11 = r11 + 1
            goto L2c
        L4c:
            if (r12 == 0) goto L4f
            return r2
        L4f:
            boolean r0 = java.lang.Double.isNaN(r19)
            if (r0 == 0) goto L5b
            if (r8 >= r4) goto L58
            return r2
        L58:
            r2 = 0
            goto L64
        L5b:
            if (r7 == 0) goto L62
            double r2 = LocalTime(r19)
            goto L64
        L62:
            r2 = r19
        L64:
            if (r8 < r4) goto L6d
            if (r9 <= 0) goto L6d
            r4 = r10[r5]
            r13 = r4
            r5 = 1
            goto L73
        L6d:
            int r0 = YearFromTime(r2)
            double r11 = (double) r0
            r13 = r11
        L73:
            if (r8 < r1) goto L7e
            if (r5 >= r9) goto L7e
            int r0 = r5 + 1
            r4 = r10[r5]
            r15 = r4
            r5 = r0
            goto L84
        L7e:
            int r0 = MonthFromTime(r2)
            double r0 = (double) r0
            r15 = r0
        L84:
            if (r8 < r6) goto L8d
            if (r5 >= r9) goto L8d
            r0 = r10[r5]
        L8a:
            r17 = r0
            goto L93
        L8d:
            int r0 = DateFromTime(r2)
            double r0 = (double) r0
            goto L8a
        L93:
            double r0 = MakeDay(r13, r15, r17)
            double r2 = TimeWithinDay(r2)
            double r0 = MakeDate(r0, r2)
            if (r7 == 0) goto La5
            double r0 = internalUTC(r0)
        La5:
            double r0 = TimeClip(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeDate.makeDate(double, java.lang.Object[], int):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static double makeTime(double r22, java.lang.Object[] r24, int r25) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeDate.makeTime(double, java.lang.Object[], int):double");
    }

    private static int msFromTime(double d) {
        double d2 = d % msPerSecond;
        if (d2 < LocalTZA) {
            d2 += msPerSecond;
        }
        return (int) d2;
    }

    private static double now() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
        r13 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0097, code lost:
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ac, code lost:
        if (r2 != 6) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00af, code lost:
        r13 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d1, code lost:
        if (r10 != '-') goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d4, code lost:
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e5, code lost:
        if (r10 != '-') goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b9 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static double parseISOString(java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeDate.parseISOString(java.lang.String):double");
    }

    private static String toLocale_helper(double d, int i) {
        DateFormat dateFormat;
        String format;
        if (i != 5) {
            if (i != 6) {
                if (i == 7) {
                    dateFormat = localeDateFormatter;
                } else {
                    throw new AssertionError();
                }
            } else {
                dateFormat = localeTimeFormatter;
            }
        } else {
            dateFormat = localeDateTimeFormatter;
        }
        synchronized (dateFormat) {
            format = dateFormat.format(new Date((long) d));
        }
        return format;
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double d;
        if (!idFunctionObject.hasTag(DATE_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int methodId = idFunctionObject.methodId();
        if (methodId != -3) {
            if (methodId != -2) {
                if (methodId != -1) {
                    if (methodId == 1) {
                        if (scriptable2 != null) {
                            return date_format(now(), 2);
                        }
                        return jsConstructor(objArr);
                    } else if (methodId != 47) {
                        if (scriptable2 instanceof NativeDate) {
                            NativeDate nativeDate = (NativeDate) scriptable2;
                            double d2 = nativeDate.date;
                            switch (methodId) {
                                case 2:
                                case 3:
                                case 4:
                                    if (Double.isNaN(d2)) {
                                        return js_NaN_date_str;
                                    }
                                    return date_format(d2, methodId);
                                case 5:
                                case 6:
                                case 7:
                                    if (Double.isNaN(d2)) {
                                        return js_NaN_date_str;
                                    }
                                    return toLocale_helper(d2, methodId);
                                case 8:
                                    if (Double.isNaN(d2)) {
                                        return js_NaN_date_str;
                                    }
                                    return js_toUTCString(d2);
                                case 9:
                                    return "(new Date(" + ScriptRuntime.toString(d2) + "))";
                                case 10:
                                case 11:
                                    return ScriptRuntime.wrapNumber(d2);
                                case 12:
                                case 13:
                                case 14:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId != 14) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = YearFromTime(d2);
                                        if (methodId == 12 && (!context.hasFeature(1) || (1900.0d <= d2 && d2 < 2000.0d))) {
                                            d2 -= 1900.0d;
                                        }
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 15:
                                case 16:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId == 15) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = MonthFromTime(d2);
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 17:
                                case 18:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId == 17) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = DateFromTime(d2);
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 19:
                                case 20:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId == 19) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = WeekDay(d2);
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 21:
                                case 22:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId == 21) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = HourFromTime(d2);
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 23:
                                case 24:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId == 23) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = MinFromTime(d2);
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 25:
                                case 26:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId == 25) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = SecFromTime(d2);
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 27:
                                case 28:
                                    if (!Double.isNaN(d2)) {
                                        if (methodId == 27) {
                                            d2 = LocalTime(d2);
                                        }
                                        d2 = msFromTime(d2);
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 29:
                                    if (!Double.isNaN(d2)) {
                                        d2 = (d2 - LocalTime(d2)) / msPerMinute;
                                    }
                                    return ScriptRuntime.wrapNumber(d2);
                                case 30:
                                    double TimeClip = TimeClip(ScriptRuntime.toNumber(objArr, 0));
                                    nativeDate.date = TimeClip;
                                    return ScriptRuntime.wrapNumber(TimeClip);
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case 37:
                                case 38:
                                    double makeTime = makeTime(d2, objArr, methodId);
                                    nativeDate.date = makeTime;
                                    return ScriptRuntime.wrapNumber(makeTime);
                                case 39:
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                case 44:
                                    double makeDate = makeDate(d2, objArr, methodId);
                                    nativeDate.date = makeDate;
                                    return ScriptRuntime.wrapNumber(makeDate);
                                case 45:
                                    double number = ScriptRuntime.toNumber(objArr, 0);
                                    if (Double.isNaN(number) || Double.isInfinite(number)) {
                                        d = Double.NaN;
                                    } else {
                                        double LocalTime = Double.isNaN(d2) ? 0.0d : LocalTime(d2);
                                        if (number >= LocalTZA && number <= 99.0d) {
                                            number += 1900.0d;
                                        }
                                        d = TimeClip(internalUTC(MakeDate(MakeDay(number, MonthFromTime(LocalTime), DateFromTime(LocalTime)), TimeWithinDay(LocalTime))));
                                    }
                                    nativeDate.date = d;
                                    return ScriptRuntime.wrapNumber(d);
                                case 46:
                                    if (!Double.isNaN(d2)) {
                                        return js_toISOString(d2);
                                    }
                                    throw ScriptRuntime.rangeError(ScriptRuntime.getMessage0("msg.invalid.date"));
                                default:
                                    throw new IllegalArgumentException(String.valueOf(methodId));
                            }
                        }
                        throw IdScriptableObject.incompatibleCallError(idFunctionObject);
                    } else {
                        Scriptable object = ScriptRuntime.toObject(context, scriptable, scriptable2);
                        Object primitive = ScriptRuntime.toPrimitive(object, ScriptRuntime.NumberClass);
                        if (primitive instanceof Number) {
                            double doubleValue = ((Number) primitive).doubleValue();
                            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                                return null;
                            }
                        }
                        Object property = ScriptableObject.getProperty(object, "toISOString");
                        if (property != Scriptable.NOT_FOUND) {
                            if (!(property instanceof Callable)) {
                                throw ScriptRuntime.typeError3("msg.isnt.function.in", "toISOString", ScriptRuntime.toString(object), ScriptRuntime.toString(property));
                            }
                            Object call = ((Callable) property).call(context, scriptable, object, ScriptRuntime.emptyArgs);
                            if (ScriptRuntime.isPrimitive(call)) {
                                return call;
                            }
                            throw ScriptRuntime.typeError1("msg.toisostring.must.return.primitive", ScriptRuntime.toString(call));
                        }
                        throw ScriptRuntime.typeError2("msg.function.not.found.in", "toISOString", ScriptRuntime.toString(object));
                    }
                }
                return ScriptRuntime.wrapNumber(jsStaticFunction_UTC(objArr));
            }
            return ScriptRuntime.wrapNumber(date_parseString(ScriptRuntime.toString(objArr, 0)));
        }
        return ScriptRuntime.wrapNumber(now());
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void fillConstructorProperties(IdFunctionObject idFunctionObject) {
        Object obj = DATE_TAG;
        addIdFunctionProperty(idFunctionObject, obj, -3, "now", 0);
        addIdFunctionProperty(idFunctionObject, obj, -2, "parse", 1);
        addIdFunctionProperty(idFunctionObject, obj, -1, "UTC", 7);
        super.fillConstructorProperties(idFunctionObject);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0219 A[FALL_THROUGH] */
    @Override // org.mozilla.javascript.IdScriptableObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int findPrototypeId(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.NativeDate.findPrototypeId(java.lang.String):int");
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Date";
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public Object getDefaultValue(Class<?> cls) {
        if (cls == null) {
            cls = ScriptRuntime.StringClass;
        }
        return super.getDefaultValue(cls);
    }

    public double getJSTimeValue() {
        return this.date;
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        String str2;
        int i2 = 0;
        switch (i) {
            case 1:
                str = "constructor";
                i2 = 7;
                break;
            case 2:
                str = "toString";
                break;
            case 3:
                str = "toTimeString";
                break;
            case 4:
                str = "toDateString";
                break;
            case 5:
                str = "toLocaleString";
                break;
            case 6:
                str = "toLocaleTimeString";
                break;
            case 7:
                str = "toLocaleDateString";
                break;
            case 8:
                str = "toUTCString";
                break;
            case 9:
                str = "toSource";
                break;
            case 10:
                str = "valueOf";
                break;
            case 11:
                str = "getTime";
                break;
            case 12:
                str = "getYear";
                break;
            case 13:
                str = "getFullYear";
                break;
            case 14:
                str = "getUTCFullYear";
                break;
            case 15:
                str = "getMonth";
                break;
            case 16:
                str = "getUTCMonth";
                break;
            case 17:
                str = "getDate";
                break;
            case 18:
                str = "getUTCDate";
                break;
            case 19:
                str = "getDay";
                break;
            case 20:
                str = "getUTCDay";
                break;
            case 21:
                str = "getHours";
                break;
            case 22:
                str = "getUTCHours";
                break;
            case 23:
                str = "getMinutes";
                break;
            case 24:
                str = "getUTCMinutes";
                break;
            case 25:
                str = "getSeconds";
                break;
            case 26:
                str = "getUTCSeconds";
                break;
            case 27:
                str = "getMilliseconds";
                break;
            case 28:
                str = "getUTCMilliseconds";
                break;
            case 29:
                str = "getTimezoneOffset";
                break;
            case 30:
                str = "setTime";
                i2 = 1;
                break;
            case 31:
                str = "setMilliseconds";
                i2 = 1;
                break;
            case 32:
                str = "setUTCMilliseconds";
                i2 = 1;
                break;
            case 33:
                str = "setSeconds";
                i2 = 2;
                break;
            case 34:
                str = "setUTCSeconds";
                i2 = 2;
                break;
            case 35:
                str = "setMinutes";
                i2 = 3;
                break;
            case 36:
                str = "setUTCMinutes";
                i2 = 3;
                break;
            case 37:
                str2 = "setHours";
                str = str2;
                i2 = 4;
                break;
            case 38:
                str2 = "setUTCHours";
                str = str2;
                i2 = 4;
                break;
            case 39:
                str = "setDate";
                i2 = 1;
                break;
            case 40:
                str = "setUTCDate";
                i2 = 1;
                break;
            case 41:
                str = "setMonth";
                i2 = 2;
                break;
            case 42:
                str = "setUTCMonth";
                i2 = 2;
                break;
            case 43:
                str = "setFullYear";
                i2 = 3;
                break;
            case 44:
                str = "setUTCFullYear";
                i2 = 3;
                break;
            case 45:
                str = "setYear";
                i2 = 1;
                break;
            case 46:
                str = "toISOString";
                break;
            case 47:
                str = "toJSON";
                i2 = 1;
                break;
            default:
                throw new IllegalArgumentException(String.valueOf(i));
        }
        initPrototypeMethod(DATE_TAG, i, str, i2);
    }
}
