package com.google.ads.interactivemedia.v3.internal;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
/* loaded from: classes2.dex */
public class abu implements Closeable {
    private static final char[] b = ")]}'\n".toCharArray();
    private final Reader c;
    private long j;
    private int k;
    private String l;
    private int[] m;

    /* renamed from: o  reason: collision with root package name */
    private String[] f126o;
    private int[] p;
    private boolean d = false;
    private final char[] e = new char[1024];
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    int a = 0;
    private int n = 1;

    static {
        ym.a = new abv();
    }

    public abu(Reader reader) {
        int[] iArr = new int[32];
        this.m = iArr;
        iArr[0] = 6;
        this.f126o = new String[32];
        this.p = new int[32];
        if (reader != null) {
            this.c = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
        t();
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String o() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.f
            int r4 = r3 + r2
            int r5 = r6.g
            if (r4 >= r5) goto L4e
            char[] r4 = r6.e
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.t()
            goto L5c
        L4e:
            char[] r3 = r6.e
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.b(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.e
            int r4 = r6.f
            r0.append(r3, r4, r2)
            int r3 = r6.f
            int r3 = r3 + r2
            r6.f = r3
            r2 = 1
            boolean r2 = r6.b(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.e
            int r3 = r6.f
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.e
            int r3 = r6.f
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f
            int r2 = r2 + r1
            r6.f = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.abu.o():java.lang.String");
    }

    private final void t() throws IOException {
        if (this.d) {
            return;
        }
        throw a("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    private final void u() throws IOException {
        char c;
        do {
            if (this.f < this.g || b(1)) {
                char[] cArr = this.e;
                int i = this.f;
                int i2 = i + 1;
                this.f = i2;
                c = cArr[i];
                if (c == '\n') {
                    this.h++;
                    this.i = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    private final char v() throws IOException {
        int i;
        if (this.f == this.g && !b(1)) {
            throw a("Unterminated escape sequence");
        }
        char[] cArr = this.e;
        int i2 = this.f;
        int i3 = i2 + 1;
        this.f = i3;
        char c = cArr[i2];
        if (c != '\n') {
            if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
                if (c != 'b') {
                    if (c != 'f') {
                        if (c == 'n') {
                            return '\n';
                        }
                        if (c != 'r') {
                            if (c != 't') {
                                if (c == 'u') {
                                    if (i2 + 5 > this.g && !b(4)) {
                                        throw a("Unterminated escape sequence");
                                    }
                                    int i4 = this.f;
                                    int i5 = i4 + 4;
                                    char c2 = 0;
                                    while (i4 < i5) {
                                        char c3 = this.e[i4];
                                        char c4 = (char) (c2 << 4);
                                        if (c3 >= '0' && c3 <= '9') {
                                            i = c3 - '0';
                                        } else if (c3 >= 'a' && c3 <= 'f') {
                                            i = c3 - 'W';
                                        } else if (c3 >= 'A' && c3 <= 'F') {
                                            i = c3 - '7';
                                        } else {
                                            throw new NumberFormatException("\\u" + new String(this.e, this.f, 4));
                                        }
                                        c2 = (char) (c4 + i);
                                        i4++;
                                    }
                                    this.f += 4;
                                    return c2;
                                }
                                throw a("Invalid escape sequence");
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
        } else {
            this.h++;
            this.i = i3;
        }
        return c;
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public void b() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 4) {
            int i2 = this.n;
            this.n = i2 - 1;
            int[] iArr = this.p;
            int i3 = i2 - 2;
            iArr[i3] = iArr[i3] + 1;
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + f() + s());
    }

    public void c() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 1) {
            a(3);
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + f() + s());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a = 0;
        this.m[0] = 8;
        this.n = 1;
        this.c.close();
    }

    public void d() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 2) {
            int i2 = this.n;
            int i3 = i2 - 1;
            this.n = i3;
            this.f126o[i3] = null;
            int[] iArr = this.p;
            int i4 = i2 - 2;
            iArr[i4] = iArr[i4] + 1;
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + f() + s());
    }

    public boolean e() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i != 2 && i != 4) {
            return true;
        }
        return false;
    }

    public abw f() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        switch (i) {
            case 1:
                return abw.BEGIN_OBJECT;
            case 2:
                return abw.END_OBJECT;
            case 3:
                return abw.BEGIN_ARRAY;
            case 4:
                return abw.END_ARRAY;
            case 5:
            case 6:
                return abw.BOOLEAN;
            case 7:
                return abw.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return abw.STRING;
            case 12:
            case 13:
            case 14:
                return abw.NAME;
            case 15:
            case 16:
                return abw.NUMBER;
            case 17:
                return abw.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public String g() throws IOException {
        String b2;
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 14) {
            b2 = o();
        } else if (i == 12) {
            b2 = b('\'');
        } else if (i == 13) {
            b2 = b('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + f() + s());
        }
        this.a = 0;
        this.f126o[this.n - 1] = b2;
        return b2;
    }

    public String h() throws IOException {
        String str;
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 10) {
            str = o();
        } else if (i == 8) {
            str = b('\'');
        } else if (i == 9) {
            str = b('\"');
        } else if (i == 11) {
            str = this.l;
            this.l = null;
        } else if (i == 15) {
            str = Long.toString(this.j);
        } else if (i == 16) {
            str = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else {
            throw new IllegalStateException("Expected a string but was " + f() + s());
        }
        this.a = 0;
        int[] iArr = this.p;
        int i2 = this.n - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public boolean i() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 5) {
            this.a = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.a = 0;
            int[] iArr2 = this.p;
            int i3 = this.n - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + f() + s());
        }
    }

    public void j() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 7) {
            this.a = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + f() + s());
    }

    public double k() throws IOException {
        char c;
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 15) {
            this.a = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.j;
        }
        if (i == 16) {
            this.l = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else if (i != 8 && i != 9) {
            if (i == 10) {
                this.l = o();
            } else if (i != 11) {
                throw new IllegalStateException("Expected a double but was " + f() + s());
            }
        } else {
            if (i == 8) {
                c = '\'';
            } else {
                c = '\"';
            }
            this.l = b(c);
        }
        this.a = 11;
        double parseDouble = Double.parseDouble(this.l);
        if (!this.d && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new aby("JSON forbids NaN and infinities: " + parseDouble + s());
        }
        this.l = null;
        this.a = 0;
        int[] iArr2 = this.p;
        int i3 = this.n - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return parseDouble;
    }

    public long l() throws IOException {
        char c;
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 15) {
            this.a = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.j;
        }
        if (i == 16) {
            this.l = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else if (i != 8 && i != 9 && i != 10) {
            throw new IllegalStateException("Expected a long but was " + f() + s());
        } else {
            if (i == 10) {
                this.l = o();
            } else {
                if (i == 8) {
                    c = '\'';
                } else {
                    c = '\"';
                }
                this.l = b(c);
            }
            try {
                long parseLong = Long.parseLong(this.l);
                this.a = 0;
                int[] iArr2 = this.p;
                int i3 = this.n - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.a = 11;
        double parseDouble = Double.parseDouble(this.l);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.l = null;
            this.a = 0;
            int[] iArr3 = this.p;
            int i4 = this.n - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j;
        }
        throw new NumberFormatException("Expected a long but was " + this.l + s());
    }

    public int m() throws IOException {
        char c;
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 15) {
            long j = this.j;
            int i2 = (int) j;
            if (j == i2) {
                this.a = 0;
                int[] iArr = this.p;
                int i3 = this.n - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.j + s());
        }
        if (i == 16) {
            this.l = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else if (i != 8 && i != 9 && i != 10) {
            throw new IllegalStateException("Expected an int but was " + f() + s());
        } else {
            if (i == 10) {
                this.l = o();
            } else {
                if (i == 8) {
                    c = '\'';
                } else {
                    c = '\"';
                }
                this.l = b(c);
            }
            try {
                int parseInt = Integer.parseInt(this.l);
                this.a = 0;
                int[] iArr2 = this.p;
                int i4 = this.n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.a = 11;
        double parseDouble = Double.parseDouble(this.l);
        int i5 = (int) parseDouble;
        if (i5 == parseDouble) {
            this.l = null;
            this.a = 0;
            int[] iArr3 = this.p;
            int i6 = this.n - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.l + s());
    }

    public void n() throws IOException {
        int i = 0;
        do {
            int i2 = this.a;
            if (i2 == 0) {
                i2 = r();
            }
            if (i2 == 3) {
                a(1);
            } else if (i2 == 1) {
                a(3);
            } else {
                if (i2 == 4) {
                    this.n--;
                } else if (i2 == 2) {
                    this.n--;
                } else {
                    if (i2 != 14 && i2 != 10) {
                        if (i2 != 8 && i2 != 12) {
                            if (i2 != 9 && i2 != 13) {
                                if (i2 == 16) {
                                    this.f += this.k;
                                }
                            } else {
                                c('\"');
                            }
                        } else {
                            c('\'');
                        }
                    } else {
                        do {
                            int i3 = 0;
                            while (true) {
                                int i4 = this.f;
                                if (i4 + i3 < this.g) {
                                    char c = this.e[i4 + i3];
                                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                                        if (c != '#') {
                                            if (c != ',') {
                                                if (c != '/' && c != '=') {
                                                    if (c != '{' && c != '}' && c != ':') {
                                                        if (c != ';') {
                                                            switch (c) {
                                                                case '[':
                                                                case ']':
                                                                    break;
                                                                case '\\':
                                                                    break;
                                                                default:
                                                                    i3++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    this.f = i4 + i3;
                                }
                            }
                            t();
                            this.f += i3;
                        } while (b(1));
                    }
                    this.a = 0;
                }
                i--;
                this.a = 0;
            }
            i++;
            this.a = 0;
        } while (i != 0);
        int[] iArr = this.p;
        int i5 = this.n;
        int i6 = i5 - 1;
        iArr[i6] = iArr[i6] + 1;
        this.f126o[i5 - 1] = "null";
    }

    public String p() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.m[i2];
            if (i3 != 1 && i3 != 2) {
                if (i3 == 3 || i3 == 4 || i3 == 5) {
                    sb.append('.');
                    String str = this.f126o[i2];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            } else {
                sb.append('[');
                sb.append(this.p[i2]);
                sb.append(']');
            }
        }
        return sb.toString();
    }

    public final boolean q() {
        return this.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0206, code lost:
        if (a(r4) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x020a, code lost:
        if (r8 != 2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x020c, code lost:
        if (r11 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0212, code lost:
        if (r12 != Long.MIN_VALUE) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0214, code lost:
        if (r16 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x021a, code lost:
        if (r12 != 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x021c, code lost:
        if (r16 != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x021e, code lost:
        if (r16 == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0221, code lost:
        r12 = -r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0222, code lost:
        r19.j = r12;
        r19.f += r9;
        r4 = 15;
        r19.a = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x022e, code lost:
        if (r8 == 2) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0231, code lost:
        if (r8 == 4) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0234, code lost:
        if (r8 != 7) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0236, code lost:
        r19.k = r9;
        r4 = 16;
        r19.a = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0176 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0263 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0264  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int r() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.abu.r():int");
    }

    public final String s() {
        return " at line " + (this.h + 1) + " column " + ((this.f - this.i) + 1) + " path " + p();
    }

    public String toString() {
        return getClass().getSimpleName() + s();
    }

    public void a() throws IOException {
        int i = this.a;
        if (i == 0) {
            i = r();
        }
        if (i == 3) {
            a(1);
            this.p[this.n - 1] = 0;
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + f() + s());
    }

    private final void c(char c) throws IOException {
        char[] cArr = this.e;
        do {
            int i = this.f;
            int i2 = this.g;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f = i3;
                    return;
                } else if (c2 == '\\') {
                    this.f = i3;
                    v();
                    i = this.f;
                    i2 = this.g;
                } else {
                    if (c2 == '\n') {
                        this.h++;
                        this.i = i3;
                    }
                    i = i3;
                }
            }
            this.f = i;
        } while (b(1));
        throw a("Unterminated string");
    }

    private final String b(char c) throws IOException {
        char[] cArr = this.e;
        StringBuilder sb = null;
        do {
            int i = this.f;
            int i2 = this.g;
            int i3 = i;
            while (i < i2) {
                int i4 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f = i4;
                    int i5 = (i4 - i3) - 1;
                    if (sb == null) {
                        return new String(cArr, i3, i5);
                    }
                    sb.append(cArr, i3, i5);
                    return sb.toString();
                } else if (c2 == '\\') {
                    this.f = i4;
                    int i6 = i4 - i3;
                    int i7 = i6 - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i6 << 1, 16));
                    }
                    sb.append(cArr, i3, i7);
                    sb.append(v());
                    i3 = this.f;
                    i2 = this.g;
                    i = i3;
                } else {
                    if (c2 == '\n') {
                        this.h++;
                        this.i = i4;
                    }
                    i = i4;
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i - i3) << 1, 16));
            }
            sb.append(cArr, i3, i - i3);
            this.f = i;
        } while (b(1));
        throw a("Unterminated string");
    }

    private final boolean a(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        t();
        return false;
    }

    private final void a(int i) {
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 << 1];
            int[] iArr3 = new int[i2 << 1];
            String[] strArr = new String[i2 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.p, 0, iArr3, 0, this.n);
            System.arraycopy(this.f126o, 0, strArr, 0, this.n);
            this.m = iArr2;
            this.p = iArr3;
            this.f126o = strArr;
        }
        int[] iArr4 = this.m;
        int i3 = this.n;
        this.n = i3 + 1;
        iArr4[i3] = i;
    }

    private final IOException a(String str) throws IOException {
        throw new aby(str + s());
    }

    private final boolean b(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.e;
        int i4 = this.i;
        int i5 = this.f;
        this.i = i4 - i5;
        int i6 = this.g;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.g = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.g = 0;
        }
        this.f = 0;
        do {
            Reader reader = this.c;
            int i8 = this.g;
            int read = reader.read(cArr, i8, cArr.length - i8);
            if (read == -1) {
                return false;
            }
            i2 = this.g + read;
            this.g = i2;
            if (this.h == 0 && (i3 = this.i) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f++;
                this.i = i3 + 1;
                i++;
                continue;
            }
        } while (i2 < i);
        return true;
    }

    private final int b(boolean z) throws IOException {
        int i;
        char[] cArr = this.e;
        int i2 = this.f;
        int i3 = this.g;
        while (true) {
            if (i2 == i3) {
                this.f = i2;
                if (!b(1)) {
                    if (z) {
                        throw new EOFException("End of input" + s());
                    }
                    return -1;
                }
                i2 = this.f;
                i3 = this.g;
            }
            int i4 = i2 + 1;
            char c = cArr[i2];
            if (c == '\n') {
                this.h++;
                this.i = i4;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.f = i4;
                    if (i4 == i3) {
                        this.f = i2;
                        boolean b2 = b(2);
                        this.f++;
                        if (!b2) {
                            return c;
                        }
                    }
                    t();
                    int i5 = this.f;
                    char c2 = cArr[i5];
                    if (c2 == '*') {
                        this.f = i5 + 1;
                        while (true) {
                            if (this.f + 2 > this.g && !b(2)) {
                                throw a("Unterminated comment");
                            }
                            char[] cArr2 = this.e;
                            int i6 = this.f;
                            if (cArr2[i6] == '\n') {
                                this.h++;
                                this.i = i6 + 1;
                            } else {
                                while (i < 2) {
                                    i = this.e[this.f + i] == "*/".charAt(i) ? i + 1 : 0;
                                }
                                i2 = this.f + 2;
                                i3 = this.g;
                                break;
                            }
                            this.f++;
                        }
                    } else if (c2 != '/') {
                        return c;
                    } else {
                        this.f = i5 + 1;
                        u();
                        i2 = this.f;
                        i3 = this.g;
                    }
                } else if (c == '#') {
                    this.f = i4;
                    t();
                    u();
                    i2 = this.f;
                    i3 = this.g;
                } else {
                    this.f = i4;
                    return c;
                }
            }
            i2 = i4;
        }
    }
}
