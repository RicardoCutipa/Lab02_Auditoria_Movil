package g5;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
/* compiled from: MediaType.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f1677d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a  reason: collision with root package name */
    public final String f1678a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1679b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final String f1680c;

    public s(String str, String str2, @Nullable String str3) {
        this.f1678a = str;
        this.f1679b = str2;
        this.f1680c = str3;
    }

    public static s a(String str) {
        Matcher matcher = f1677d.matcher(str);
        if (matcher.lookingAt()) {
            String group = matcher.group(1);
            Locale locale = Locale.US;
            String lowerCase = group.toLowerCase(locale);
            matcher.group(2).toLowerCase(locale);
            String str2 = null;
            Matcher matcher2 = e.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (matcher2.lookingAt()) {
                    String group2 = matcher2.group(1);
                    if (group2 != null && group2.equalsIgnoreCase("charset")) {
                        String group3 = matcher2.group(2);
                        if (group3 != null) {
                            if (group3.startsWith("'") && group3.endsWith("'") && group3.length() > 2) {
                                group3 = group3.substring(1, group3.length() - 1);
                            }
                        } else {
                            group3 = matcher2.group(3);
                        }
                        if (str2 != null && !group3.equalsIgnoreCase(str2)) {
                            throw new IllegalArgumentException("Multiple charsets defined: \"" + str2 + "\" and: \"" + group3 + "\" for: \"" + str + '\"');
                        }
                        str2 = group3;
                    }
                } else {
                    StringBuilder c6 = c.b.c("Parameter is not formatted correctly: \"");
                    c6.append(str.substring(end));
                    c6.append("\" for: \"");
                    c6.append(str);
                    c6.append('\"');
                    throw new IllegalArgumentException(c6.toString());
                }
            }
            return new s(str, lowerCase, str2);
        }
        throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
    }

    public final boolean equals(@Nullable Object obj) {
        if ((obj instanceof s) && ((s) obj).f1678a.equals(this.f1678a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1678a.hashCode();
    }

    public final String toString() {
        return this.f1678a;
    }
}
