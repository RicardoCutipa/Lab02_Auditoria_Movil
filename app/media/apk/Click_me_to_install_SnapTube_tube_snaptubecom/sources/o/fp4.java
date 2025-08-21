package o;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes5.dex */
public final class fp4 {
    public static final a e = new a(null);
    public static final Pattern f = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern g = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    public final String a;
    public final String b;
    public final String c;
    public final String[] d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final fp4 a(String str) {
            cr3.f(str, "<this>");
            Matcher matcher = fp4.f.matcher(str);
            if (matcher.lookingAt()) {
                String group = matcher.group(1);
                cr3.e(group, "typeSubtype.group(1)");
                Locale locale = Locale.US;
                cr3.e(locale, "US");
                String lowerCase = group.toLowerCase(locale);
                cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                String group2 = matcher.group(2);
                cr3.e(group2, "typeSubtype.group(2)");
                cr3.e(locale, "US");
                String lowerCase2 = group2.toLowerCase(locale);
                cr3.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                ArrayList arrayList = new ArrayList();
                Matcher matcher2 = fp4.g.matcher(str);
                int end = matcher.end();
                while (end < str.length()) {
                    matcher2.region(end, str.length());
                    if (matcher2.lookingAt()) {
                        String group3 = matcher2.group(1);
                        if (group3 == null) {
                            end = matcher2.end();
                        } else {
                            String group4 = matcher2.group(2);
                            if (group4 == null) {
                                group4 = matcher2.group(3);
                            } else if (wq7.M(group4, "'", false, 2, null) && wq7.w(group4, "'", false, 2, null) && group4.length() > 2) {
                                group4 = group4.substring(1, group4.length() - 1);
                                cr3.e(group4, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                            arrayList.add(group3);
                            arrayList.add(group4);
                            end = matcher2.end();
                        }
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Parameter is not formatted correctly: \"");
                        String substring = str.substring(end);
                        cr3.e(substring, "this as java.lang.String).substring(startIndex)");
                        sb.append(substring);
                        sb.append("\" for: \"");
                        sb.append(str);
                        sb.append('\"');
                        throw new IllegalArgumentException(sb.toString().toString());
                    }
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    return new fp4(str, lowerCase, lowerCase2, (String[]) array, null);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }

        public final fp4 b(String str) {
            cr3.f(str, "<this>");
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ fp4(String str, String str2, String str3, String[] strArr, nf1 nf1Var) {
        this(str, str2, str3, strArr);
    }

    public static /* synthetic */ Charset e(fp4 fp4Var, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return fp4Var.d(charset);
    }

    public static final fp4 f(String str) {
        return e.a(str);
    }

    public static final fp4 h(String str) {
        return e.b(str);
    }

    public final Charset c() {
        return e(this, null, 1, null);
    }

    public final Charset d(Charset charset) {
        String g2 = g("charset");
        if (g2 == null) {
            return charset;
        }
        try {
            return Charset.forName(g2);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof fp4) && cr3.a(((fp4) obj).a, this.a)) {
            return true;
        }
        return false;
    }

    public final String g(String str) {
        cr3.f(str, "name");
        int i = 0;
        int c = x56.c(0, this.d.length - 1, 2);
        if (c < 0) {
            return null;
        }
        while (true) {
            int i2 = i + 2;
            if (wq7.x(this.d[i], str, true)) {
                return this.d[i + 1];
            }
            if (i != c) {
                i = i2;
            } else {
                return null;
            }
        }
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final String i() {
        return this.c;
    }

    public final String j() {
        return this.b;
    }

    public String toString() {
        return this.a;
    }

    public fp4(String str, String str2, String str3, String[] strArr) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = strArr;
    }
}
