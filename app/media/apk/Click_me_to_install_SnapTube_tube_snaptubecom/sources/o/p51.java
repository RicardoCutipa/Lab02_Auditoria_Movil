package o;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.thrid.okhttp.internal.http.HttpDate;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public final class p51 {
    public static final b j = new b(null);
    public static final Pattern k = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern m = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    /* loaded from: classes5.dex */
    public static final class a {
        public String a;
        public String b;
        public String d;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public long c = HttpDate.MAX_DATE;
        public String e = "/";

        public final p51 a() {
            String str = this.a;
            if (str != null) {
                String str2 = this.b;
                if (str2 != null) {
                    long j = this.c;
                    String str3 = this.d;
                    if (str3 != null) {
                        return new p51(str, str2, j, str3, this.e, this.f, this.g, this.h, this.i, null);
                    }
                    throw new NullPointerException("builder.domain == null");
                }
                throw new NullPointerException("builder.value == null");
            }
            throw new NullPointerException("builder.name == null");
        }

        public final a b(String str) {
            cr3.f(str, "domain");
            return c(str, false);
        }

        public final a c(String str, boolean z) {
            String e = o53.e(str);
            if (e != null) {
                this.d = e;
                this.i = z;
                return this;
            }
            throw new IllegalArgumentException(cr3.o("unexpected domain: ", str));
        }

        public final a d(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > HttpDate.MAX_DATE) {
                j = 253402300799999L;
            }
            this.c = j;
            this.h = true;
            return this;
        }

        public final a e(String str) {
            cr3.f(str, "domain");
            return c(str, true);
        }

        public final a f() {
            this.g = true;
            return this;
        }

        public final a g(String str) {
            cr3.f(str, "name");
            if (cr3.a(StringsKt__StringsKt.a1(str).toString(), str)) {
                this.a = str;
                return this;
            }
            throw new IllegalArgumentException("name is not trimmed".toString());
        }

        public final a h(String str) {
            cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            if (wq7.M(str, "/", false, 2, null)) {
                this.e = str;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'".toString());
        }

        public final a i() {
            this.f = true;
            return this;
        }

        public final a j(String str) {
            cr3.f(str, "value");
            if (cr3.a(StringsKt__StringsKt.a1(str).toString(), str)) {
                this.b = str;
                return this;
            }
            throw new IllegalArgumentException("value is not trimmed".toString());
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final int a(String str, int i, int i2, boolean z) {
            boolean z2;
            while (i < i2) {
                int i3 = i + 1;
                char charAt = str.charAt(i);
                if ((charAt >= ' ' || charAt == '\t') && charAt < 127 && ((charAt > '9' || '0' > charAt) && ((charAt > 'z' || 'a' > charAt) && ((charAt > 'Z' || 'A' > charAt) && charAt != ':')))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 == (!z)) {
                    return i;
                }
                i = i3;
            }
            return i2;
        }

        public final boolean b(String str, String str2) {
            if (cr3.a(str, str2)) {
                return true;
            }
            if (wq7.w(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !si8.i(str)) {
                return true;
            }
            return false;
        }

        public final p51 c(m73 m73Var, String str) {
            cr3.f(m73Var, "url");
            cr3.f(str, "setCookie");
            return d(System.currentTimeMillis(), m73Var, str);
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x00fe, code lost:
            if (r1 > com.mbridge.msdk.thrid.okhttp.internal.http.HttpDate.MAX_DATE) goto L84;
         */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final o.p51 d(long r26, o.m73 r28, java.lang.String r29) {
            /*
                Method dump skipped, instructions count: 362
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o.p51.b.d(long, o.m73, java.lang.String):o.p51");
        }

        public final List e(m73 m73Var, b23 b23Var) {
            cr3.f(m73Var, "url");
            cr3.f(b23Var, Format.Fields.HEADERS);
            List h = b23Var.h(HttpHeader.RESPONSE_KEY_COOKIE);
            int size = h.size();
            ArrayList arrayList = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                p51 c = c(m73Var, (String) h.get(i));
                if (c != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c);
                }
                i = i2;
            }
            if (arrayList != null) {
                List unmodifiableList = Collections.unmodifiableList(arrayList);
                cr3.e(unmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
                return unmodifiableList;
            }
            return vu0.j();
        }

        public final String f(String str) {
            if (!wq7.w(str, ".", false, 2, null)) {
                String e = o53.e(StringsKt__StringsKt.s0(str, "."));
                if (e != null) {
                    return e;
                }
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        public final long g(String str, int i, int i2) {
            int a = a(str, i, i2, false);
            Matcher matcher = p51.n.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            while (a < i2) {
                int a2 = a(str, a + 1, i2, true);
                matcher.region(a, a2);
                if (i4 == -1 && matcher.usePattern(p51.n).matches()) {
                    String group = matcher.group(1);
                    cr3.e(group, "matcher.group(1)");
                    i4 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    cr3.e(group2, "matcher.group(2)");
                    i7 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    cr3.e(group3, "matcher.group(3)");
                    i8 = Integer.parseInt(group3);
                } else if (i5 == -1 && matcher.usePattern(p51.m).matches()) {
                    String group4 = matcher.group(1);
                    cr3.e(group4, "matcher.group(1)");
                    i5 = Integer.parseInt(group4);
                } else if (i6 == -1 && matcher.usePattern(p51.l).matches()) {
                    String group5 = matcher.group(1);
                    cr3.e(group5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    cr3.e(locale, "US");
                    String lowerCase = group5.toLowerCase(locale);
                    cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String pattern = p51.l.pattern();
                    cr3.e(pattern, "MONTH_PATTERN.pattern()");
                    i6 = StringsKt__StringsKt.c0(pattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i3 == -1 && matcher.usePattern(p51.k).matches()) {
                    String group6 = matcher.group(1);
                    cr3.e(group6, "matcher.group(1)");
                    i3 = Integer.parseInt(group6);
                }
                a = a(str, a2 + 1, i2, false);
            }
            if (70 <= i3 && i3 < 100) {
                i3 += 1900;
            }
            if (i3 >= 0 && i3 < 70) {
                i3 += 2000;
            }
            if (i3 >= 1601) {
                if (i6 != -1) {
                    if (1 <= i5 && i5 < 32) {
                        if (i4 >= 0 && i4 < 24) {
                            if (i7 >= 0 && i7 < 60) {
                                if (i8 >= 0 && i8 < 60) {
                                    GregorianCalendar gregorianCalendar = new GregorianCalendar(si8.f);
                                    gregorianCalendar.setLenient(false);
                                    gregorianCalendar.set(1, i3);
                                    gregorianCalendar.set(2, i6 - 1);
                                    gregorianCalendar.set(5, i5);
                                    gregorianCalendar.set(11, i4);
                                    gregorianCalendar.set(12, i7);
                                    gregorianCalendar.set(13, i8);
                                    gregorianCalendar.set(14, 0);
                                    return gregorianCalendar.getTimeInMillis();
                                }
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        public final long h(String str) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong <= 0) {
                    return Long.MIN_VALUE;
                }
                return parseLong;
            } catch (NumberFormatException e) {
                if (new Regex("-?\\d+").matches(str)) {
                    if (wq7.M(str, "-", false, 2, null)) {
                        return Long.MIN_VALUE;
                    }
                    return Long.MAX_VALUE;
                }
                throw e;
            }
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ p51(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, nf1 nf1Var) {
        this(str, str2, j2, str3, str4, z, z2, z3, z4);
    }

    public static final p51 j(m73 m73Var, String str) {
        return j.c(m73Var, str);
    }

    public final String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p51) {
            p51 p51Var = (p51) obj;
            if (cr3.a(p51Var.a, this.a) && cr3.a(p51Var.b, this.b) && p51Var.c == this.c && cr3.a(p51Var.d, this.d) && cr3.a(p51Var.e, this.e) && p51Var.f == this.f && p51Var.g == this.g && p51Var.h == this.h && p51Var.i == this.i) {
                return true;
            }
        }
        return false;
    }

    public final long f() {
        return this.c;
    }

    public final boolean g() {
        return this.i;
    }

    public final boolean h() {
        return this.g;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + gq5.a(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + b54.a(this.f)) * 31) + b54.a(this.g)) * 31) + b54.a(this.h)) * 31) + b54.a(this.i);
    }

    public final String i() {
        return this.a;
    }

    public final String k() {
        return this.e;
    }

    public final boolean l() {
        return this.h;
    }

    public final boolean m() {
        return this.f;
    }

    public final String n(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(i());
        sb.append('=');
        sb.append(o());
        if (l()) {
            if (f() == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(sd1.b(new Date(f())));
            }
        }
        if (!g()) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(e());
        }
        sb.append("; path=");
        sb.append(k());
        if (m()) {
            sb.append("; secure");
        }
        if (h()) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "toString()");
        return sb2;
    }

    public final String o() {
        return this.b;
    }

    public String toString() {
        return n(false);
    }

    public p51(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }
}
