package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.b;
import net.pubnative.library.request.PubnativeAsset;
import o.cr3;
import o.i14;
import o.nf1;
import o.tu2;
import o.wq7;
/* loaded from: classes.dex */
public final class Version implements Comparable {
    public static final a f = new a(null);
    public static final Version g = new Version(0, 0, 0, "");
    public static final Version h = new Version(0, 1, 0, "");
    public static final Version i;
    public static final Version j;
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final i14 e;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final Version a() {
            return Version.h;
        }

        public final Version b(String str) {
            Integer valueOf;
            Integer valueOf2;
            Integer valueOf3;
            String str2;
            if (str == null || wq7.A(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String group = matcher.group(1);
            if (group == null) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(Integer.parseInt(group));
            }
            if (valueOf == null) {
                return null;
            }
            int intValue = valueOf.intValue();
            String group2 = matcher.group(2);
            if (group2 == null) {
                valueOf2 = null;
            } else {
                valueOf2 = Integer.valueOf(Integer.parseInt(group2));
            }
            if (valueOf2 == null) {
                return null;
            }
            int intValue2 = valueOf2.intValue();
            String group3 = matcher.group(3);
            if (group3 == null) {
                valueOf3 = null;
            } else {
                valueOf3 = Integer.valueOf(Integer.parseInt(group3));
            }
            if (valueOf3 == null) {
                return null;
            }
            int intValue3 = valueOf3.intValue();
            if (matcher.group(4) != null) {
                str2 = matcher.group(4);
            } else {
                str2 = "";
            }
            String str3 = str2;
            cr3.e(str3, PubnativeAsset.DESCRIPTION);
            return new Version(intValue, intValue2, intValue3, str3, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        Version version = new Version(1, 0, 0, "");
        i = version;
        j = version;
    }

    public /* synthetic */ Version(int i2, int i3, int i4, String str, nf1 nf1Var) {
        this(i2, i3, i4, str);
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(Version version) {
        cr3.f(version, "other");
        return c().compareTo(version.c());
    }

    public final BigInteger c() {
        Object value = this.e.getValue();
        cr3.e(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    public final int d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        if (this.a != version.a || this.b != version.b || this.c != version.c) {
            return false;
        }
        return true;
    }

    public final int f() {
        return this.b;
    }

    public final int g() {
        return this.c;
    }

    public int hashCode() {
        return ((((527 + this.a) * 31) + this.b) * 31) + this.c;
    }

    public String toString() {
        String str;
        if (!wq7.A(this.d)) {
            str = cr3.o("-", this.d);
        } else {
            str = "";
        }
        return this.a + '.' + this.b + '.' + this.c + str;
    }

    public Version(int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = str;
        this.e = b.b(new tu2() { // from class: androidx.window.core.Version$bigInteger$2
            {
                super(0);
            }

            @Override // o.tu2
            public final BigInteger invoke() {
                return BigInteger.valueOf(Version.this.d()).shiftLeft(32).or(BigInteger.valueOf(Version.this.f())).shiftLeft(32).or(BigInteger.valueOf(Version.this.g()));
            }
        });
    }
}
