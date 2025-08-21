package g5;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
/* compiled from: Cookie.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: j  reason: collision with root package name */
    public static final Pattern f1634j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k  reason: collision with root package name */
    public static final Pattern f1635k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l  reason: collision with root package name */
    public static final Pattern f1636l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m  reason: collision with root package name */
    public static final Pattern f1637m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a  reason: collision with root package name */
    public final String f1638a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1639b;

    /* renamed from: c  reason: collision with root package name */
    public final long f1640c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1641d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f1642f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1643g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f1644h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f1645i;

    public i(String str, String str2, long j6, String str3, String str4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f1638a = str;
        this.f1639b = str2;
        this.f1640c = j6;
        this.f1641d = str3;
        this.e = str4;
        this.f1642f = z5;
        this.f1643g = z6;
        this.f1645i = z7;
        this.f1644h = z8;
    }

    public static int a(String str, int i6, int i7, boolean z5) {
        boolean z6;
        while (i6 < i7) {
            char charAt = str.charAt(i6);
            if ((charAt >= ' ' || charAt == '\t') && charAt < 127 && ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != ':')))) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6 == (!z5)) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static long b(String str, int i6) {
        int a6 = a(str, 0, i6, false);
        Matcher matcher = f1637m.matcher(str);
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        while (a6 < i6) {
            int a7 = a(str, a6 + 1, i6, true);
            matcher.region(a6, a7);
            if (i8 == -1 && matcher.usePattern(f1637m).matches()) {
                i8 = Integer.parseInt(matcher.group(1));
                i11 = Integer.parseInt(matcher.group(2));
                i12 = Integer.parseInt(matcher.group(3));
            } else if (i9 == -1 && matcher.usePattern(f1636l).matches()) {
                i9 = Integer.parseInt(matcher.group(1));
            } else {
                if (i10 == -1) {
                    Pattern pattern = f1635k;
                    if (matcher.usePattern(pattern).matches()) {
                        i10 = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                    }
                }
                if (i7 == -1 && matcher.usePattern(f1634j).matches()) {
                    i7 = Integer.parseInt(matcher.group(1));
                }
            }
            a6 = a(str, a7 + 1, i6, false);
        }
        if (i7 >= 70 && i7 <= 99) {
            i7 += 1900;
        }
        if (i7 >= 0 && i7 <= 69) {
            i7 += 2000;
        }
        if (i7 >= 1601) {
            if (i10 != -1) {
                if (i9 >= 1 && i9 <= 31) {
                    if (i8 >= 0 && i8 <= 23) {
                        if (i11 >= 0 && i11 <= 59) {
                            if (i12 >= 0 && i12 <= 59) {
                                GregorianCalendar gregorianCalendar = new GregorianCalendar(h5.c.f1859n);
                                gregorianCalendar.setLenient(false);
                                gregorianCalendar.set(1, i7);
                                gregorianCalendar.set(2, i10 - 1);
                                gregorianCalendar.set(5, i9);
                                gregorianCalendar.set(11, i8);
                                gregorianCalendar.set(12, i11);
                                gregorianCalendar.set(13, i12);
                                gregorianCalendar.set(14, 0);
                                return gregorianCalendar.getTimeInMillis();
                            }
                            throw new IllegalArgumentException();
                        }
                        throw new IllegalArgumentException();
                    }
                    throw new IllegalArgumentException();
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!iVar.f1638a.equals(this.f1638a) || !iVar.f1639b.equals(this.f1639b) || !iVar.f1641d.equals(this.f1641d) || !iVar.e.equals(this.e) || iVar.f1640c != this.f1640c || iVar.f1642f != this.f1642f || iVar.f1643g != this.f1643g || iVar.f1644h != this.f1644h || iVar.f1645i != this.f1645i) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f1639b.hashCode();
        int hashCode2 = this.f1641d.hashCode();
        int hashCode3 = this.e.hashCode();
        long j6 = this.f1640c;
        return ((((((((((hashCode3 + ((hashCode2 + ((hashCode + ((this.f1638a.hashCode() + 527) * 31)) * 31)) * 31)) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (!this.f1642f ? 1 : 0)) * 31) + (!this.f1643g ? 1 : 0)) * 31) + (!this.f1644h ? 1 : 0)) * 31) + (!this.f1645i ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1638a);
        sb.append('=');
        sb.append(this.f1639b);
        if (this.f1644h) {
            if (this.f1640c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(k5.d.f2181a.get().format(new Date(this.f1640c)));
            }
        }
        if (!this.f1645i) {
            sb.append("; domain=");
            sb.append(this.f1641d);
        }
        sb.append("; path=");
        sb.append(this.e);
        if (this.f1642f) {
            sb.append("; secure");
        }
        if (this.f1643g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
