package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.vungle.ads.internal.protos.Sdk;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.mozilla.javascript.Token;
/* loaded from: classes5.dex */
public final class m73 {
    public static final b k = new b(null);
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    /* loaded from: classes5.dex */
    public static final class a {
        public static final C0538a i = new C0538a(null);
        public String a;
        public String d;
        public final List f;
        public List g;
        public String h;
        public String b = "";
        public String c = "";
        public int e = -1;

        /* renamed from: o.m73$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0538a {
            public C0538a() {
            }

            public final int e(String str, int i, int i2) {
                try {
                    int parseInt = Integer.parseInt(b.b(m73.k, str, i, i2, "", false, false, false, false, null, 248, null));
                    if (1 > parseInt || parseInt >= 65536) {
                        return -1;
                    }
                    return parseInt;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            public final int f(String str, int i, int i2) {
                while (i < i2) {
                    char charAt = str.charAt(i);
                    if (charAt == '[') {
                        do {
                            i++;
                            if (i < i2) {
                            }
                        } while (str.charAt(i) != ']');
                    } else if (charAt == ':') {
                        return i;
                    }
                    i++;
                }
                return i2;
            }

            public final int g(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char charAt = str.charAt(i);
                if ((cr3.h(charAt, 97) < 0 || cr3.h(charAt, 122) > 0) && (cr3.h(charAt, 65) < 0 || cr3.h(charAt, 90) > 0)) {
                    return -1;
                }
                int i3 = i + 1;
                while (i3 < i2) {
                    int i4 = i3 + 1;
                    char charAt2 = str.charAt(i3);
                    if (('a' <= charAt2 && charAt2 < '{') || (('A' <= charAt2 && charAt2 < '[') || (('0' <= charAt2 && charAt2 < ':') || charAt2 == '+' || charAt2 == '-' || charAt2 == '.'))) {
                        i3 = i4;
                    } else if (charAt2 != ':') {
                        return -1;
                    } else {
                        return i3;
                    }
                }
                return -1;
            }

            public final int h(String str, int i, int i2) {
                int i3 = 0;
                while (i < i2) {
                    int i4 = i + 1;
                    char charAt = str.charAt(i);
                    if (charAt != '\\' && charAt != '/') {
                        break;
                    }
                    i3++;
                    i = i4;
                }
                return i3;
            }

            public /* synthetic */ C0538a(nf1 nf1Var) {
                this();
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        public final a A() {
            String replace;
            String b;
            String o2 = o();
            String str = null;
            if (o2 == null) {
                replace = null;
            } else {
                replace = new Regex("[\"<>^`{|}]").replace(o2, "");
            }
            L(replace);
            int size = l().size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                l().set(i3, b.b(m73.k, (String) l().get(i3), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List m = m();
            if (m != null) {
                int size2 = m.size();
                while (i2 < size2) {
                    int i4 = i2 + 1;
                    String str2 = (String) m.get(i2);
                    if (str2 == null) {
                        b = null;
                    } else {
                        b = b.b(m73.k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null);
                    }
                    m.set(i2, b);
                    i2 = i4;
                }
            }
            String j = j();
            if (j != null) {
                str = b.b(m73.k, j, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, Token.GENEXPR, null);
            }
            G(str);
            return this;
        }

        public final void B(String str) {
            List list = this.g;
            cr3.c(list);
            int size = list.size() - 2;
            int c = x56.c(size, 0, -2);
            if (c > size) {
                return;
            }
            while (true) {
                int i2 = size - 2;
                List list2 = this.g;
                cr3.c(list2);
                if (cr3.a(str, list2.get(size))) {
                    List list3 = this.g;
                    cr3.c(list3);
                    list3.remove(size + 1);
                    List list4 = this.g;
                    cr3.c(list4);
                    list4.remove(size);
                    List list5 = this.g;
                    cr3.c(list5);
                    if (list5.isEmpty()) {
                        this.g = null;
                        return;
                    }
                }
                if (size != c) {
                    size = i2;
                } else {
                    return;
                }
            }
        }

        public final a C(String str) {
            cr3.f(str, "encodedName");
            if (m() == null) {
                return this;
            }
            B(b.b(m73.k, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            return this;
        }

        public final a D(String str) {
            cr3.f(str, "name");
            if (m() == null) {
                return this;
            }
            B(b.b(m73.k, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, null));
            return this;
        }

        public final void E(String str, int i2, int i3) {
            boolean z;
            if (i2 == i3) {
                return;
            }
            char charAt = str.charAt(i2);
            if (charAt != '/' && charAt != '\\') {
                List list = this.f;
                list.set(list.size() - 1, "");
            } else {
                this.f.clear();
                this.f.add("");
                i2++;
            }
            while (true) {
                int i4 = i2;
                while (i4 < i3) {
                    i2 = si8.q(str, "/\\", i4, i3);
                    if (i2 < i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y(str, i4, i2, z, true);
                    if (z) {
                        i4 = i2 + 1;
                    }
                }
                return;
            }
        }

        public final a F(String str) {
            cr3.f(str, "scheme");
            if (wq7.x(str, "http", true)) {
                O("http");
            } else if (wq7.x(str, "https", true)) {
                O("https");
            } else {
                throw new IllegalArgumentException(cr3.o("unexpected scheme: ", str));
            }
            return this;
        }

        public final void G(String str) {
            this.h = str;
        }

        public final void H(String str) {
            cr3.f(str, "<set-?>");
            this.c = str;
        }

        public final void I(List list) {
            this.g = list;
        }

        public final a J(String str, String str2) {
            cr3.f(str, "encodedName");
            C(str);
            a(str, str2);
            return this;
        }

        public final void K(String str) {
            cr3.f(str, "<set-?>");
            this.b = str;
        }

        public final void L(String str) {
            this.d = str;
        }

        public final void M(int i2) {
            this.e = i2;
        }

        public final a N(String str, String str2) {
            cr3.f(str, "name");
            D(str);
            e(str, str2);
            return this;
        }

        public final void O(String str) {
            this.a = str;
        }

        public final a P(String str) {
            cr3.f(str, "username");
            K(b.b(m73.k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }

        public final a a(String str, String str2) {
            String b;
            cr3.f(str, "encodedName");
            if (m() == null) {
                I(new ArrayList());
            }
            List m = m();
            cr3.c(m);
            b bVar = m73.k;
            m.add(b.b(bVar, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List m2 = m();
            cr3.c(m2);
            if (str2 == null) {
                b = null;
            } else {
                b = b.b(bVar, str2, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null);
            }
            m2.add(b);
            return this;
        }

        public final a b(String str) {
            cr3.f(str, "pathSegment");
            y(str, 0, str.length(), false, false);
            return this;
        }

        public final a c(String str) {
            cr3.f(str, "pathSegments");
            return d(str, false);
        }

        public final a d(String str, boolean z) {
            boolean z2;
            int i2 = 0;
            do {
                int q = si8.q(str, "/\\", i2, str.length());
                if (q < str.length()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y(str, i2, q, z2, z);
                i2 = q + 1;
            } while (i2 <= str.length());
            return this;
        }

        public final a e(String str, String str2) {
            String b;
            cr3.f(str, "name");
            if (m() == null) {
                I(new ArrayList());
            }
            List m = m();
            cr3.c(m);
            b bVar = m73.k;
            m.add(b.b(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, null));
            List m2 = m();
            cr3.c(m2);
            if (str2 == null) {
                b = null;
            } else {
                b = b.b(bVar, str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, null);
            }
            m2.add(b);
            return this;
        }

        public final m73 f() {
            ArrayList arrayList;
            String h;
            String h2;
            String str = this.a;
            if (str != null) {
                b bVar = m73.k;
                String h3 = b.h(bVar, this.b, 0, 0, false, 7, null);
                String h4 = b.h(bVar, this.c, 0, 0, false, 7, null);
                String str2 = this.d;
                if (str2 != null) {
                    int g = g();
                    List<String> list = this.f;
                    ArrayList arrayList2 = new ArrayList(wu0.t(list, 10));
                    for (String str3 : list) {
                        arrayList2.add(b.h(m73.k, str3, 0, 0, false, 7, null));
                    }
                    List<String> list2 = this.g;
                    if (list2 == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(wu0.t(list2, 10));
                        for (String str4 : list2) {
                            if (str4 == null) {
                                h = null;
                            } else {
                                h = b.h(m73.k, str4, 0, 0, true, 3, null);
                            }
                            arrayList.add(h);
                        }
                    }
                    String str5 = this.h;
                    if (str5 == null) {
                        h2 = null;
                    } else {
                        h2 = b.h(m73.k, str5, 0, 0, false, 7, null);
                    }
                    return new m73(str, h3, h4, str2, g, arrayList2, arrayList, h2, toString());
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public final int g() {
            int i2 = this.e;
            if (i2 == -1) {
                b bVar = m73.k;
                String str = this.a;
                cr3.c(str);
                return bVar.c(str);
            }
            return i2;
        }

        public final a h(String str) {
            List list = null;
            if (str != null) {
                b bVar = m73.k;
                String b = b.b(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null);
                if (b != null) {
                    list = bVar.j(b);
                }
            }
            I(list);
            return this;
        }

        public final a i(String str) {
            String b;
            if (str == null) {
                b = null;
            } else {
                b = b.b(m73.k, str, 0, 0, "", false, false, false, true, null, 187, null);
            }
            G(b);
            return this;
        }

        public final String j() {
            return this.h;
        }

        public final String k() {
            return this.c;
        }

        public final List l() {
            return this.f;
        }

        public final List m() {
            return this.g;
        }

        public final String n() {
            return this.b;
        }

        public final String o() {
            return this.d;
        }

        public final int p() {
            return this.e;
        }

        public final String q() {
            return this.a;
        }

        public final a r(String str) {
            cr3.f(str, SiteExtractLog.INFO_HOST);
            String e = o53.e(b.h(m73.k, str, 0, 0, false, 7, null));
            if (e != null) {
                L(e);
                return this;
            }
            throw new IllegalArgumentException(cr3.o("unexpected host: ", str));
        }

        public final boolean s(String str) {
            if (cr3.a(str, ".") || wq7.x(str, "%2e", true)) {
                return true;
            }
            return false;
        }

        public final boolean t(String str) {
            if (cr3.a(str, "..") || wq7.x(str, "%2e.", true) || wq7.x(str, ".%2e", true) || wq7.x(str, "%2e%2e", true)) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a7, code lost:
            if (r1 != r3.c(r4)) goto L31;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.q()
                if (r1 == 0) goto L18
                java.lang.String r1 = r6.q()
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                goto L1d
            L18:
                java.lang.String r1 = "//"
                r0.append(r1)
            L1d:
                java.lang.String r1 = r6.n()
                int r1 = r1.length()
                r2 = 58
                if (r1 <= 0) goto L2a
                goto L34
            L2a:
                java.lang.String r1 = r6.k()
                int r1 = r1.length()
                if (r1 <= 0) goto L54
            L34:
                java.lang.String r1 = r6.n()
                r0.append(r1)
                java.lang.String r1 = r6.k()
                int r1 = r1.length()
                if (r1 <= 0) goto L4f
                r0.append(r2)
                java.lang.String r1 = r6.k()
                r0.append(r1)
            L4f:
                r1 = 64
                r0.append(r1)
            L54:
                java.lang.String r1 = r6.o()
                if (r1 == 0) goto L83
                java.lang.String r1 = r6.o()
                o.cr3.c(r1)
                r3 = 2
                r4 = 0
                r5 = 0
                boolean r1 = kotlin.text.StringsKt__StringsKt.Q(r1, r2, r5, r3, r4)
                if (r1 == 0) goto L7c
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.o()
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L83
            L7c:
                java.lang.String r1 = r6.o()
                r0.append(r1)
            L83:
                int r1 = r6.p()
                r3 = -1
                if (r1 != r3) goto L90
                java.lang.String r1 = r6.q()
                if (r1 == 0) goto Laf
            L90:
                int r1 = r6.g()
                java.lang.String r3 = r6.q()
                if (r3 == 0) goto La9
                o.m73$b r3 = o.m73.k
                java.lang.String r4 = r6.q()
                o.cr3.c(r4)
                int r3 = r3.c(r4)
                if (r1 == r3) goto Laf
            La9:
                r0.append(r2)
                r0.append(r1)
            Laf:
                o.m73$b r1 = o.m73.k
                java.util.List r2 = r6.l()
                r1.i(r2, r0)
                java.util.List r2 = r6.m()
                if (r2 == 0) goto Lcd
                r2 = 63
                r0.append(r2)
                java.util.List r2 = r6.m()
                o.cr3.c(r2)
                r1.k(r2, r0)
            Lcd:
                java.lang.String r1 = r6.j()
                if (r1 == 0) goto Ldf
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.j()
                r0.append(r1)
            Ldf:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                o.cr3.e(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: o.m73.a.toString():java.lang.String");
        }

        public final a u(m73 m73Var, String str) {
            int q;
            char c;
            int i2;
            int i3;
            int i4;
            boolean z;
            String str2 = str;
            cr3.f(str2, MetricTracker.Object.INPUT);
            int A = si8.A(str2, 0, 0, 3, null);
            int C = si8.C(str2, A, 0, 2, null);
            C0538a c0538a = i;
            int g = c0538a.g(str2, A, C);
            char c2 = 65535;
            if (g != -1) {
                if (wq7.J(str2, "https:", A, true)) {
                    this.a = "https";
                    A += 6;
                } else if (wq7.J(str2, "http:", A, true)) {
                    this.a = "http";
                    A += 5;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Expected URL scheme 'http' or 'https' but was '");
                    String substring = str2.substring(0, g);
                    cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb.append(substring);
                    sb.append('\'');
                    throw new IllegalArgumentException(sb.toString());
                }
            } else if (m73Var != null) {
                this.a = m73Var.w();
            } else {
                if (str.length() > 6) {
                    str2 = cr3.o(yq7.f1(str2, 6), "...");
                }
                throw new IllegalArgumentException(cr3.o("Expected URL scheme 'http' or 'https' but no scheme was found for ", str2));
            }
            int h = c0538a.h(str2, A, C);
            char c3 = '?';
            char c4 = '#';
            if (h < 2 && m73Var != null && cr3.a(m73Var.w(), this.a)) {
                this.b = m73Var.g();
                this.c = m73Var.c();
                this.d = m73Var.i();
                this.e = m73Var.o();
                this.f.clear();
                this.f.addAll(m73Var.e());
                if (A == C || str2.charAt(A) == '#') {
                    h(m73Var.f());
                }
                i2 = C;
            } else {
                int i5 = A + h;
                boolean z2 = false;
                boolean z3 = false;
                while (true) {
                    q = si8.q(str2, "@/\\?#", i5, C);
                    if (q != C) {
                        c = str2.charAt(q);
                    } else {
                        c = 65535;
                    }
                    if (c == c2 || c == c4 || c == '/' || c == '\\' || c == c3) {
                        break;
                    } else if (c == '@') {
                        if (!z2) {
                            int p = si8.p(str2, ':', i5, q);
                            b bVar = m73.k;
                            String b = b.b(bVar, str, i5, p, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z3) {
                                b = this.b + "%40" + b;
                            }
                            this.b = b;
                            if (p != q) {
                                i3 = q;
                                this.c = b.b(bVar, str, p + 1, q, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z = true;
                            } else {
                                i3 = q;
                                z = z2;
                            }
                            z2 = z;
                            i4 = C;
                            z3 = true;
                        } else {
                            i3 = q;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.c);
                            sb2.append("%40");
                            i4 = C;
                            sb2.append(b.b(m73.k, str, i5, i3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.c = sb2.toString();
                        }
                        i5 = i3 + 1;
                        C = i4;
                        c4 = '#';
                        c3 = '?';
                        c2 = 65535;
                    }
                }
                i2 = C;
                C0538a c0538a2 = i;
                int f = c0538a2.f(str2, i5, q);
                int i6 = f + 1;
                if (i6 < q) {
                    this.d = o53.e(b.h(m73.k, str, i5, f, false, 4, null));
                    int e = c0538a2.e(str2, i6, q);
                    this.e = e;
                    if (e == -1) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String substring2 = str2.substring(i6, q);
                        cr3.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(substring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    b bVar2 = m73.k;
                    this.d = o53.e(b.h(bVar2, str, i5, f, false, 4, null));
                    String str3 = this.a;
                    cr3.c(str3);
                    this.e = bVar2.c(str3);
                }
                if (this.d != null) {
                    A = q;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String substring3 = str2.substring(i5, f);
                    cr3.e(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb4.append(substring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
            }
            int i7 = i2;
            int q2 = si8.q(str2, "?#", A, i7);
            E(str2, A, q2);
            if (q2 < i7 && str2.charAt(q2) == '?') {
                int p2 = si8.p(str2, '#', q2, i7);
                b bVar3 = m73.k;
                this.g = bVar3.j(b.b(bVar3, str, q2 + 1, p2, " \"'<>#", true, false, true, false, null, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, null));
                q2 = p2;
            }
            if (q2 < i7 && str2.charAt(q2) == '#') {
                this.h = b.b(m73.k, str, q2 + 1, i7, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a v(String str) {
            cr3.f(str, "password");
            H(b.b(m73.k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }

        public final void w() {
            List list = this.f;
            if (((String) list.remove(list.size() - 1)).length() == 0 && (!this.f.isEmpty())) {
                List list2 = this.f;
                list2.set(list2.size() - 1, "");
                return;
            }
            this.f.add("");
        }

        public final a x(int i2) {
            if (1 <= i2 && i2 < 65536) {
                M(i2);
                return this;
            }
            throw new IllegalArgumentException(cr3.o("unexpected port: ", Integer.valueOf(i2)).toString());
        }

        public final void y(String str, int i2, int i3, boolean z, boolean z2) {
            String b = b.b(m73.k, str, i2, i3, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (s(b)) {
                return;
            }
            if (t(b)) {
                w();
                return;
            }
            List list = this.f;
            if (((CharSequence) list.get(list.size() - 1)).length() == 0) {
                List list2 = this.f;
                list2.set(list2.size() - 1, b);
            } else {
                this.f.add(b);
            }
            if (z) {
                this.f.add("");
            }
        }

        public final a z(String str) {
            List list = null;
            if (str != null) {
                b bVar = m73.k;
                String b = b.b(bVar, str, 0, 0, " \"'<>#", false, false, true, false, null, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, null);
                if (b != null) {
                    list = bVar.j(b);
                }
            }
            I(list);
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public static /* synthetic */ String b(b bVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            int i4;
            int i5;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            Charset charset2;
            if ((i3 & 1) != 0) {
                i4 = 0;
            } else {
                i4 = i;
            }
            if ((i3 & 2) != 0) {
                i5 = str.length();
            } else {
                i5 = i2;
            }
            if ((i3 & 8) != 0) {
                z5 = false;
            } else {
                z5 = z;
            }
            if ((i3 & 16) != 0) {
                z6 = false;
            } else {
                z6 = z2;
            }
            if ((i3 & 32) != 0) {
                z7 = false;
            } else {
                z7 = z3;
            }
            if ((i3 & 64) != 0) {
                z8 = false;
            } else {
                z8 = z4;
            }
            if ((i3 & 128) != 0) {
                charset2 = null;
            } else {
                charset2 = charset;
            }
            return bVar.a(str, i4, i5, str2, z5, z6, z7, z8, charset2);
        }

        public static /* synthetic */ String h(b bVar, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return bVar.g(str, i, i2, z);
        }

        public final String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            cr3.f(str, "<this>");
            cr3.f(str2, "encodeSet");
            int i3 = i;
            while (i3 < i2) {
                int codePointAt = str.codePointAt(i3);
                if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || z4) && !StringsKt__StringsKt.Q(str2, (char) codePointAt, false, 2, null))) {
                    if (codePointAt == 37) {
                        if (z) {
                            if (z2) {
                                if (!e(str, i3, i2)) {
                                    qd0 qd0Var = new qd0();
                                    qd0Var.writeUtf8(str, i, i3);
                                    l(qd0Var, str, i3, i2, str2, z, z2, z3, z4, charset);
                                    return qd0Var.readUtf8();
                                }
                                if (codePointAt == 43 || !z3) {
                                    i3 += Character.charCount(codePointAt);
                                } else {
                                    qd0 qd0Var2 = new qd0();
                                    qd0Var2.writeUtf8(str, i, i3);
                                    l(qd0Var2, str, i3, i2, str2, z, z2, z3, z4, charset);
                                    return qd0Var2.readUtf8();
                                }
                            }
                        }
                    }
                    if (codePointAt == 43) {
                    }
                    i3 += Character.charCount(codePointAt);
                }
                qd0 qd0Var22 = new qd0();
                qd0Var22.writeUtf8(str, i, i3);
                l(qd0Var22, str, i3, i2, str2, z, z2, z3, z4, charset);
                return qd0Var22.readUtf8();
            }
            String substring = str.substring(i, i2);
            cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public final int c(String str) {
            cr3.f(str, "scheme");
            if (cr3.a(str, "http")) {
                return 80;
            }
            if (cr3.a(str, "https")) {
                return 443;
            }
            return -1;
        }

        public final m73 d(String str) {
            cr3.f(str, "<this>");
            return new a().u(null, str).f();
        }

        public final boolean e(String str, int i, int i2) {
            int i3 = i + 2;
            if (i3 < i2 && str.charAt(i) == '%' && si8.I(str.charAt(i + 1)) != -1 && si8.I(str.charAt(i3)) != -1) {
                return true;
            }
            return false;
        }

        public final m73 f(String str) {
            cr3.f(str, "<this>");
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i, int i2, boolean z) {
            cr3.f(str, "<this>");
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char charAt = str.charAt(i3);
                if (charAt != '%' && (charAt != '+' || !z)) {
                    i3 = i4;
                } else {
                    qd0 qd0Var = new qd0();
                    qd0Var.writeUtf8(str, i, i3);
                    m(qd0Var, str, i3, i2, z);
                    return qd0Var.readUtf8();
                }
            }
            String substring = str.substring(i, i2);
            cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public final void i(List list, StringBuilder sb) {
            cr3.f(list, "<this>");
            cr3.f(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append((String) list.get(i));
            }
        }

        public final List j(String str) {
            cr3.f(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int b0 = StringsKt__StringsKt.b0(str, '&', i, false, 4, null);
                if (b0 == -1) {
                    b0 = str.length();
                }
                int i2 = b0;
                int b02 = StringsKt__StringsKt.b0(str, '=', i, false, 4, null);
                if (b02 != -1 && b02 <= i2) {
                    String substring = str.substring(i, b02);
                    cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    String substring2 = str.substring(b02 + 1, i2);
                    cr3.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                } else {
                    String substring3 = str.substring(i, i2);
                    cr3.e(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring3);
                    arrayList.add(null);
                }
                i = i2 + 1;
            }
            return arrayList;
        }

        public final void k(List list, StringBuilder sb) {
            cr3.f(list, "<this>");
            cr3.f(sb, "out");
            np3 o2 = tb6.o(tb6.p(0, list.size()), 2);
            int d = o2.d();
            int e = o2.e();
            int f = o2.f();
            if ((f <= 0 || d > e) && (f >= 0 || e > d)) {
                return;
            }
            while (true) {
                int i = d + f;
                String str = (String) list.get(d);
                String str2 = (String) list.get(d + 1);
                if (d > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (d != e) {
                    d = i;
                } else {
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
            if (e(r16, r5, r18) == false) goto L39;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void l(o.qd0 r15, java.lang.String r16, int r17, int r18, java.lang.String r19, boolean r20, boolean r21, boolean r22, boolean r23, java.nio.charset.Charset r24) {
            /*
                r14 = this;
                r0 = r15
                r1 = r16
                r2 = r18
                r3 = r24
                r4 = 0
                r5 = r17
                r6 = r4
            Lb:
                if (r5 >= r2) goto Lbc
                int r7 = r1.codePointAt(r5)
                if (r20 == 0) goto L28
                r8 = 9
                if (r7 == r8) goto L23
                r8 = 10
                if (r7 == r8) goto L23
                r8 = 12
                if (r7 == r8) goto L23
                r8 = 13
                if (r7 != r8) goto L28
            L23:
                r8 = r14
                r12 = r19
                goto Lb5
            L28:
                r8 = 43
                if (r7 != r8) goto L39
                if (r22 == 0) goto L39
                if (r20 == 0) goto L33
                java.lang.String r8 = "+"
                goto L35
            L33:
                java.lang.String r8 = "%2B"
            L35:
                r15.writeUtf8(r8)
                goto L23
            L39:
                r8 = 32
                r9 = 37
                if (r7 < r8) goto L4a
                r8 = 127(0x7f, float:1.78E-43)
                if (r7 == r8) goto L4a
                r8 = 128(0x80, float:1.794E-43)
                if (r7 < r8) goto L4e
                if (r23 == 0) goto L4a
                goto L4e
            L4a:
                r8 = r14
                r12 = r19
                goto L6f
            L4e:
                char r8 = (char) r7
                r10 = 0
                r11 = 2
                r12 = r19
                boolean r8 = kotlin.text.StringsKt__StringsKt.Q(r12, r8, r10, r11, r4)
                if (r8 != 0) goto L69
                if (r7 != r9) goto L67
                if (r20 == 0) goto L69
                if (r21 == 0) goto L67
                r8 = r14
                boolean r10 = r14.e(r1, r5, r2)
                if (r10 != 0) goto L6b
                goto L6f
            L67:
                r8 = r14
                goto L6b
            L69:
                r8 = r14
                goto L6f
            L6b:
                r15.C0(r7)
                goto Lb5
            L6f:
                if (r6 != 0) goto L76
                o.qd0 r6 = new o.qd0
                r6.<init>()
            L76:
                if (r3 == 0) goto L8a
                java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
                boolean r10 = o.cr3.a(r3, r10)
                if (r10 == 0) goto L81
                goto L8a
            L81:
                int r10 = java.lang.Character.charCount(r7)
                int r10 = r10 + r5
                r6.y0(r1, r5, r10, r3)
                goto L8d
            L8a:
                r6.C0(r7)
            L8d:
                boolean r10 = r6.exhausted()
                if (r10 != 0) goto Lb5
                byte r10 = r6.readByte()
                r11 = r10 & 255(0xff, float:3.57E-43)
                r15.writeByte(r9)
                char[] r13 = o.m73.a()
                int r11 = r11 >> 4
                r11 = r11 & 15
                char r11 = r13[r11]
                r15.writeByte(r11)
                char[] r11 = o.m73.a()
                r10 = r10 & 15
                char r10 = r11[r10]
                r15.writeByte(r10)
                goto L8d
            Lb5:
                int r7 = java.lang.Character.charCount(r7)
                int r5 = r5 + r7
                goto Lb
            Lbc:
                r8 = r14
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.m73.b.l(o.qd0, java.lang.String, int, int, java.lang.String, boolean, boolean, boolean, boolean, java.nio.charset.Charset):void");
        }

        public final void m(qd0 qd0Var, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                int codePointAt = str.codePointAt(i);
                if (codePointAt == 37 && (i3 = i + 2) < i2) {
                    int I = si8.I(str.charAt(i + 1));
                    int I2 = si8.I(str.charAt(i3));
                    if (I != -1 && I2 != -1) {
                        qd0Var.writeByte((I << 4) + I2);
                        i = Character.charCount(codePointAt) + i3;
                    }
                    qd0Var.C0(codePointAt);
                    i += Character.charCount(codePointAt);
                } else {
                    if (codePointAt == 43 && z) {
                        qd0Var.writeByte(32);
                        i++;
                    }
                    qd0Var.C0(codePointAt);
                    i += Character.charCount(codePointAt);
                }
            }
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public m73(String str, String str2, String str3, String str4, int i, List list, List list2, String str5, String str6) {
        cr3.f(str, "scheme");
        cr3.f(str2, "username");
        cr3.f(str3, "password");
        cr3.f(str4, SiteExtractLog.INFO_HOST);
        cr3.f(list, "pathSegments");
        cr3.f(str6, "url");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = list;
        this.g = list2;
        this.h = str5;
        this.i = str6;
        this.j = cr3.a(str, "https");
    }

    public static final m73 h(String str) {
        return k.d(str);
    }

    public static final m73 m(String str) {
        return k.f(str);
    }

    public final String b() {
        if (this.h == null) {
            return null;
        }
        String substring = this.i.substring(StringsKt__StringsKt.b0(this.i, '#', 0, false, 6, null) + 1);
        cr3.e(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public final String c() {
        if (this.c.length() == 0) {
            return "";
        }
        int b0 = StringsKt__StringsKt.b0(this.i, '@', 0, false, 6, null);
        String substring = this.i.substring(StringsKt__StringsKt.b0(this.i, ':', this.a.length() + 3, false, 4, null) + 1, b0);
        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String d() {
        int b0 = StringsKt__StringsKt.b0(this.i, '/', this.a.length() + 3, false, 4, null);
        String str = this.i;
        String substring = this.i.substring(b0, si8.q(str, "?#", b0, str.length()));
        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final List e() {
        int b0 = StringsKt__StringsKt.b0(this.i, '/', this.a.length() + 3, false, 4, null);
        String str = this.i;
        int q = si8.q(str, "?#", b0, str.length());
        ArrayList arrayList = new ArrayList();
        while (b0 < q) {
            int i = b0 + 1;
            int p = si8.p(this.i, '/', i, q);
            String substring = this.i.substring(i, p);
            cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            b0 = p;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof m73) && cr3.a(((m73) obj).i, this.i)) {
            return true;
        }
        return false;
    }

    public final String f() {
        if (this.g == null) {
            return null;
        }
        int b0 = StringsKt__StringsKt.b0(this.i, '?', 0, false, 6, null) + 1;
        String str = this.i;
        String substring = this.i.substring(b0, si8.p(str, '#', b0, str.length()));
        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String g() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        String substring = this.i.substring(length, si8.q(str, ":@", length, str.length()));
        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    public final String i() {
        return this.d;
    }

    public final boolean j() {
        return this.j;
    }

    public final a k() {
        int i;
        a aVar = new a();
        aVar.O(this.a);
        aVar.K(g());
        aVar.H(c());
        aVar.L(this.d);
        if (this.e != k.c(this.a)) {
            i = this.e;
        } else {
            i = -1;
        }
        aVar.M(i);
        aVar.l().clear();
        aVar.l().addAll(e());
        aVar.h(f());
        aVar.G(b());
        return aVar;
    }

    public final a l(String str) {
        cr3.f(str, ActionType.LINK);
        try {
            return new a().u(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final List n() {
        return this.f;
    }

    public final int o() {
        return this.e;
    }

    public final String p() {
        if (this.g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        k.k(this.g, sb);
        return sb.toString();
    }

    public final String q(String str) {
        cr3.f(str, "name");
        List list = this.g;
        if (list == null) {
            return null;
        }
        np3 o2 = tb6.o(tb6.p(0, list.size()), 2);
        int d = o2.d();
        int e = o2.e();
        int f = o2.f();
        if ((f > 0 && d <= e) || (f < 0 && e <= d)) {
            while (true) {
                int i = d + f;
                if (cr3.a(str, this.g.get(d))) {
                    return (String) this.g.get(d + 1);
                }
                if (d == e) {
                    break;
                }
                d = i;
            }
        }
        return null;
    }

    public final String r(int i) {
        List list = this.g;
        if (list != null) {
            Object obj = list.get(i * 2);
            cr3.c(obj);
            return (String) obj;
        }
        throw new IndexOutOfBoundsException();
    }

    public final String s(int i) {
        List list = this.g;
        if (list != null) {
            return (String) list.get((i * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int t() {
        List list = this.g;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public String toString() {
        return this.i;
    }

    public final String u() {
        a l2 = l("/...");
        cr3.c(l2);
        return l2.P("").v("").f().toString();
    }

    public final m73 v(String str) {
        cr3.f(str, ActionType.LINK);
        a l2 = l(str);
        if (l2 == null) {
            return null;
        }
        return l2.f();
    }

    public final String w() {
        return this.a;
    }

    public final URI x() {
        String aVar = k().A().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e) {
            try {
                URI create = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(aVar, ""));
                cr3.e(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final URL y() {
        try {
            return new URL(this.i);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
