package g5;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
/* compiled from: HttpUrl.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: j  reason: collision with root package name */
    public static final char[] f1661j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    public final String f1662a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1663b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1664c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1665d;
    public final int e;

    /* renamed from: f  reason: collision with root package name */
    public final List<String> f1666f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public final List<String> f1667g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final String f1668h;

    /* renamed from: i  reason: collision with root package name */
    public final String f1669i;

    /* compiled from: HttpUrl.java */
    /* loaded from: classes.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public String f1670a;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public String f1673d;

        /* renamed from: f  reason: collision with root package name */
        public final ArrayList f1674f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        public ArrayList f1675g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        public String f1676h;

        /* renamed from: b  reason: collision with root package name */
        public String f1671b = "";

        /* renamed from: c  reason: collision with root package name */
        public String f1672c = "";
        public int e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f1674f = arrayList;
            arrayList.add("");
        }

        public final q a() {
            if (this.f1670a != null) {
                if (this.f1673d != null) {
                    return new q(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:117:0x021c
            	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
            */
        public final void b(@javax.annotation.Nullable g5.q r22, java.lang.String r23) {
            /*
                Method dump skipped, instructions count: 991
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: g5.q.a.b(g5.q, java.lang.String):void");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f1670a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f1671b.isEmpty() || !this.f1672c.isEmpty()) {
                sb.append(this.f1671b);
                if (!this.f1672c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f1672c);
                }
                sb.append('@');
            }
            String str2 = this.f1673d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f1673d);
                    sb.append(']');
                } else {
                    sb.append(this.f1673d);
                }
            }
            int i6 = this.e;
            if (i6 != -1 || this.f1670a != null) {
                if (i6 == -1) {
                    i6 = q.c(this.f1670a);
                }
                String str3 = this.f1670a;
                if (str3 == null || i6 != q.c(str3)) {
                    sb.append(':');
                    sb.append(i6);
                }
            }
            ArrayList arrayList = this.f1674f;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                sb.append('/');
                sb.append((String) arrayList.get(i7));
            }
            if (this.f1675g != null) {
                sb.append('?');
                q.i(sb, this.f1675g);
            }
            if (this.f1676h != null) {
                sb.append('#');
                sb.append(this.f1676h);
            }
            return sb.toString();
        }
    }

    public q(a aVar) {
        List<String> list;
        this.f1662a = aVar.f1670a;
        String str = aVar.f1671b;
        this.f1663b = k(str, 0, str.length(), false);
        String str2 = aVar.f1672c;
        this.f1664c = k(str2, 0, str2.length(), false);
        this.f1665d = aVar.f1673d;
        int i6 = aVar.e;
        this.e = i6 == -1 ? c(aVar.f1670a) : i6;
        this.f1666f = l(aVar.f1674f, false);
        ArrayList arrayList = aVar.f1675g;
        if (arrayList != null) {
            list = l(arrayList, true);
        } else {
            list = null;
        }
        this.f1667g = list;
        String str3 = aVar.f1676h;
        this.f1668h = str3 != null ? k(str3, 0, str3.length(), false) : null;
        this.f1669i = aVar.toString();
    }

    public static String a(String str, int i6, int i7, String str2, boolean z5, boolean z6, boolean z7, boolean z8) {
        String str3;
        int i8 = i6;
        while (i8 < i7) {
            int codePointAt = str.codePointAt(i8);
            if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || !z8) && str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z5 && (!z6 || m(str, i8, i7)))) && (codePointAt != 43 || !z7)))) {
                i8 += Character.charCount(codePointAt);
            } else {
                q5.d dVar = new q5.d();
                dVar.S(str, i6, i8);
                q5.d dVar2 = null;
                while (i8 < i7) {
                    int codePointAt2 = str.codePointAt(i8);
                    if (!z5 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z7) {
                            if (z5) {
                                str3 = "+";
                            } else {
                                str3 = "%2B";
                            }
                            dVar.S(str3, 0, str3.length());
                        } else if (codePointAt2 >= 32 && codePointAt2 != 127 && ((codePointAt2 < 128 || !z8) && str2.indexOf(codePointAt2) == -1 && (codePointAt2 != 37 || (z5 && (!z6 || m(str, i8, i7)))))) {
                            dVar.T(codePointAt2);
                        } else {
                            if (dVar2 == null) {
                                dVar2 = new q5.d();
                            }
                            dVar2.T(codePointAt2);
                            while (!dVar2.n()) {
                                int readByte = dVar2.readByte() & 255;
                                dVar.N(37);
                                char[] cArr = f1661j;
                                dVar.N(cArr[(readByte >> 4) & 15]);
                                dVar.N(cArr[readByte & 15]);
                            }
                        }
                    }
                    i8 += Character.charCount(codePointAt2);
                }
                return dVar.J();
            }
        }
        return str.substring(i6, i7);
    }

    public static String b(String str, String str2, boolean z5, boolean z6, boolean z7, boolean z8) {
        return a(str, 0, str.length(), str2, z5, z6, z7, z8);
    }

    public static int c(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return 443;
        }
        return -1;
    }

    public static void i(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6 += 2) {
            String str = list.get(i6);
            String str2 = list.get(i6 + 1);
            if (i6 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static String k(String str, int i6, int i7, boolean z5) {
        int i8;
        int i9 = i6;
        while (i9 < i7) {
            char charAt = str.charAt(i9);
            if (charAt != '%' && (charAt != '+' || !z5)) {
                i9++;
            } else {
                q5.d dVar = new q5.d();
                dVar.S(str, i6, i9);
                while (i9 < i7) {
                    int codePointAt = str.codePointAt(i9);
                    if (codePointAt == 37 && (i8 = i9 + 2) < i7) {
                        int f6 = h5.c.f(str.charAt(i9 + 1));
                        int f7 = h5.c.f(str.charAt(i8));
                        if (f6 != -1 && f7 != -1) {
                            dVar.N((f6 << 4) + f7);
                            i9 = i8;
                        }
                        dVar.T(codePointAt);
                    } else {
                        if (codePointAt == 43 && z5) {
                            dVar.N(32);
                        }
                        dVar.T(codePointAt);
                    }
                    i9 += Character.charCount(codePointAt);
                }
                return dVar.J();
            }
        }
        return str.substring(i6, i7);
    }

    public static List l(List list, boolean z5) {
        String str;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            String str2 = (String) list.get(i6);
            if (str2 != null) {
                str = k(str2, 0, str2.length(), z5);
            } else {
                str = null;
            }
            arrayList.add(str);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static boolean m(String str, int i6, int i7) {
        int i8 = i6 + 2;
        if (i8 < i7 && str.charAt(i6) == '%' && h5.c.f(str.charAt(i6 + 1)) != -1 && h5.c.f(str.charAt(i8)) != -1) {
            return true;
        }
        return false;
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 <= str.length()) {
            int indexOf = str.indexOf(38, i6);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i6);
            if (indexOf2 != -1 && indexOf2 <= indexOf) {
                arrayList.add(str.substring(i6, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            } else {
                arrayList.add(str.substring(i6, indexOf));
                arrayList.add(null);
            }
            i6 = indexOf + 1;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f1664c.isEmpty()) {
            return "";
        }
        int indexOf = this.f1669i.indexOf(64);
        return this.f1669i.substring(this.f1669i.indexOf(58, this.f1662a.length() + 3) + 1, indexOf);
    }

    public final String e() {
        int indexOf = this.f1669i.indexOf(47, this.f1662a.length() + 3);
        String str = this.f1669i;
        return this.f1669i.substring(indexOf, h5.c.i(str, indexOf, str.length(), "?#"));
    }

    public final boolean equals(@Nullable Object obj) {
        if ((obj instanceof q) && ((q) obj).f1669i.equals(this.f1669i)) {
            return true;
        }
        return false;
    }

    public final ArrayList f() {
        int indexOf = this.f1669i.indexOf(47, this.f1662a.length() + 3);
        String str = this.f1669i;
        int i6 = h5.c.i(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < i6) {
            int i7 = indexOf + 1;
            int h6 = h5.c.h(this.f1669i, i7, i6, '/');
            arrayList.add(this.f1669i.substring(i7, h6));
            indexOf = h6;
        }
        return arrayList;
    }

    @Nullable
    public final String g() {
        if (this.f1667g == null) {
            return null;
        }
        int indexOf = this.f1669i.indexOf(63) + 1;
        String str = this.f1669i;
        return this.f1669i.substring(indexOf, h5.c.h(str, indexOf, str.length(), '#'));
    }

    public final String h() {
        if (this.f1663b.isEmpty()) {
            return "";
        }
        int length = this.f1662a.length() + 3;
        String str = this.f1669i;
        return this.f1669i.substring(length, h5.c.i(str, length, str.length(), ":@"));
    }

    public final int hashCode() {
        return this.f1669i.hashCode();
    }

    public final a j() {
        int i6;
        ArrayList arrayList;
        a aVar = new a();
        aVar.f1670a = this.f1662a;
        aVar.f1671b = h();
        aVar.f1672c = d();
        aVar.f1673d = this.f1665d;
        if (this.e != c(this.f1662a)) {
            i6 = this.e;
        } else {
            i6 = -1;
        }
        aVar.e = i6;
        aVar.f1674f.clear();
        aVar.f1674f.addAll(f());
        String g6 = g();
        String str = null;
        if (g6 != null) {
            arrayList = n(b(g6, " \"'<>#", true, false, true, true));
        } else {
            arrayList = null;
        }
        aVar.f1675g = arrayList;
        if (this.f1668h != null) {
            str = this.f1669i.substring(this.f1669i.indexOf(35) + 1);
        }
        aVar.f1676h = str;
        return aVar;
    }

    public final URI o() {
        a j6 = j();
        int size = j6.f1674f.size();
        for (int i6 = 0; i6 < size; i6++) {
            j6.f1674f.set(i6, b((String) j6.f1674f.get(i6), "[]", true, true, false, true));
        }
        ArrayList arrayList = j6.f1675g;
        if (arrayList != null) {
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                String str = (String) j6.f1675g.get(i7);
                if (str != null) {
                    j6.f1675g.set(i7, b(str, "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str2 = j6.f1676h;
        if (str2 != null) {
            j6.f1676h = b(str2, " \"#<>\\^`{|}", true, true, false, false);
        }
        String aVar = j6.toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e) {
            try {
                return URI.create(aVar.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final String toString() {
        return this.f1669i;
    }
}
