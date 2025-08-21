package m0;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import o0.e;
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: c  reason: collision with root package name */
    public static final String f2454c = c1.a.r("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");

    /* renamed from: d  reason: collision with root package name */
    public static final Set<l0.b> f2455d;
    public static final a e;

    /* renamed from: a  reason: collision with root package name */
    public final String f2456a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2457b;

    static {
        String r6 = c1.a.r("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String r7 = c1.a.r("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f2455d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new l0.b("proto"), new l0.b("json"))));
        e = new a(r6, r7);
    }

    public a(String str, String str2) {
        this.f2456a = str;
        this.f2457b = str2;
    }

    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new a(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    public final byte[] b() {
        String str = this.f2457b;
        if (str == null && this.f2456a == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = this.f2456a;
        objArr[2] = "\\";
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }
}
