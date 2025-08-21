package com.airbnb.lottie.parser.moshi;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.EOFException;
import o.qd0;
import o.ud0;
import okio.ByteString;
/* loaded from: classes.dex */
public final class a extends JsonReader {
    public static final ByteString n = ByteString.encodeUtf8("'\\");

    /* renamed from: o  reason: collision with root package name */
    public static final ByteString f74o = ByteString.encodeUtf8("\"\\");
    public static final ByteString p = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString q = ByteString.encodeUtf8("\n\r");
    public static final ByteString r = ByteString.encodeUtf8("*/");
    public final ud0 h;
    public final qd0 i;
    public int j = 0;
    public long k;
    public int l;
    public String m;

    public a(ud0 ud0Var) {
        if (ud0Var != null) {
            this.h = ud0Var;
            this.i = ud0Var.buffer();
            v(6);
            return;
        }
        throw new NullPointerException("source == null");
    }

    public final void A0() {
        long n2 = this.h.n(p);
        qd0 qd0Var = this.i;
        if (n2 == -1) {
            n2 = qd0Var.x();
        }
        qd0Var.skip(n2);
    }

    public final void Z() {
        if (this.e) {
            return;
        }
        throw Y("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void b() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 3) {
            v(1);
            this.d[this.a - 1] = 0;
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_ARRAY but was " + u() + " at path " + z());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void c() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 1) {
            v(3);
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + u() + " at path " + z());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.j = 0;
        this.b[0] = 8;
        this.a = 1;
        this.i.a();
        this.h.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void d() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 4) {
            int i2 = this.a;
            this.a = i2 - 1;
            int[] iArr = this.d;
            int i3 = i2 - 2;
            iArr[i3] = iArr[i3] + 1;
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected END_ARRAY but was " + u() + " at path " + z());
    }

    public final int d0() {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int l0 = l0(true);
            this.i.readByte();
            if (l0 != 44) {
                if (l0 != 59) {
                    if (l0 == 93) {
                        this.j = 4;
                        return 4;
                    }
                    throw Y("Unterminated array");
                }
                Z();
            }
        } else if (i2 != 3 && i2 != 5) {
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int l02 = l0(true);
                this.i.readByte();
                if (l02 != 58) {
                    if (l02 == 61) {
                        Z();
                        if (this.h.request(1L) && this.i.m(0L) == 62) {
                            this.i.readByte();
                        }
                    } else {
                        throw Y("Expected ':'");
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (l0(false) == -1) {
                    this.j = 18;
                    return 18;
                }
                Z();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        } else {
            iArr[i - 1] = 4;
            if (i2 == 5) {
                int l03 = l0(true);
                this.i.readByte();
                if (l03 != 44) {
                    if (l03 != 59) {
                        if (l03 == 125) {
                            this.j = 2;
                            return 2;
                        }
                        throw Y("Unterminated object");
                    }
                    Z();
                }
            }
            int l04 = l0(true);
            if (l04 != 34) {
                if (l04 != 39) {
                    if (l04 != 125) {
                        Z();
                        if (g0((char) l04)) {
                            this.j = 14;
                            return 14;
                        }
                        throw Y("Expected name");
                    } else if (i2 != 5) {
                        this.i.readByte();
                        this.j = 2;
                        return 2;
                    } else {
                        throw Y("Expected name");
                    }
                }
                this.i.readByte();
                Z();
                this.j = 12;
                return 12;
            }
            this.i.readByte();
            this.j = 13;
            return 13;
        }
        int l05 = l0(true);
        if (l05 != 34) {
            if (l05 != 39) {
                if (l05 != 44 && l05 != 59) {
                    if (l05 != 91) {
                        if (l05 != 93) {
                            if (l05 != 123) {
                                int q0 = q0();
                                if (q0 != 0) {
                                    return q0;
                                }
                                int r0 = r0();
                                if (r0 != 0) {
                                    return r0;
                                }
                                if (g0(this.i.m(0L))) {
                                    Z();
                                    this.j = 10;
                                    return 10;
                                }
                                throw Y("Expected value");
                            }
                            this.i.readByte();
                            this.j = 1;
                            return 1;
                        } else if (i2 == 1) {
                            this.i.readByte();
                            this.j = 4;
                            return 4;
                        }
                    } else {
                        this.i.readByte();
                        this.j = 3;
                        return 3;
                    }
                }
                if (i2 != 1 && i2 != 2) {
                    throw Y("Unexpected value");
                }
                Z();
                this.j = 7;
                return 7;
            }
            Z();
            this.i.readByte();
            this.j = 8;
            return 8;
        }
        this.i.readByte();
        this.j = 9;
        return 9;
    }

    public final int e0(String str, JsonReader.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.j = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void f() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 2) {
            int i2 = this.a;
            int i3 = i2 - 1;
            this.a = i3;
            this.c[i3] = null;
            int[] iArr = this.d;
            int i4 = i2 - 2;
            iArr[i4] = iArr[i4] + 1;
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected END_OBJECT but was " + u() + " at path " + z());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean g() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i != 2 && i != 4 && i != 18) {
            return true;
        }
        return false;
    }

    public final boolean g0(int i) {
        if (i != 9 && i != 10 && i != 12 && i != 13 && i != 32) {
            if (i != 35) {
                if (i != 44) {
                    if (i != 47 && i != 61) {
                        if (i != 123 && i != 125 && i != 58) {
                            if (i != 59) {
                                switch (i) {
                                    case 91:
                                    case 93:
                                        return false;
                                    case 92:
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            Z();
            return false;
        }
        return false;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean k() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 5) {
            this.j = 0;
            int[] iArr = this.d;
            int i2 = this.a - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.j = 0;
            int[] iArr2 = this.d;
            int i3 = this.a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new JsonDataException("Expected a boolean but was " + u() + " at path " + z());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public double l() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 16) {
            this.j = 0;
            int[] iArr = this.d;
            int i2 = this.a - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.k;
        }
        if (i == 17) {
            this.m = this.i.readUtf8(this.l);
        } else if (i == 9) {
            this.m = n0(f74o);
        } else if (i == 8) {
            this.m = n0(n);
        } else if (i == 10) {
            this.m = o0();
        } else if (i != 11) {
            throw new JsonDataException("Expected a double but was " + u() + " at path " + z());
        }
        this.j = 11;
        try {
            double parseDouble = Double.parseDouble(this.m);
            if (!this.e && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + parseDouble + " at path " + z());
            }
            this.m = null;
            this.j = 0;
            int[] iArr2 = this.d;
            int i3 = this.a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.m + " at path " + z());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
        r6.i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (r2 != 47) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
        if (r6.h.request(2) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
        Z();
        r3 = r6.i.m(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        if (r3 == 42) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
        if (r3 == 47) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
        r6.i.readByte();
        r6.i.readByte();
        z0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
        r6.i.readByte();
        r6.i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
        if (y0() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
        throw Y("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
        if (r2 != 35) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
        Z();
        z0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int l0(boolean r7) {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            o.ud0 r2 = r6.h
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            o.qd0 r2 = r6.i
            long r4 = (long) r1
            byte r2 = r2.m(r4)
            r4 = 10
            if (r2 == r4) goto L7e
            r4 = 32
            if (r2 == r4) goto L7e
            r4 = 13
            if (r2 == r4) goto L7e
            r4 = 9
            if (r2 != r4) goto L25
            goto L7e
        L25:
            o.qd0 r3 = r6.i
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            o.ud0 r3 = r6.h
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            return r2
        L3a:
            r6.Z()
            o.qd0 r3 = r6.i
            r4 = 1
            byte r3 = r3.m(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            return r2
        L4c:
            o.qd0 r1 = r6.i
            r1.readByte()
            o.qd0 r1 = r6.i
            r1.readByte()
            r6.z0()
            goto L1
        L5a:
            o.qd0 r1 = r6.i
            r1.readByte()
            o.qd0 r1 = r6.i
            r1.readByte()
            boolean r1 = r6.y0()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r7 = r6.Y(r7)
            throw r7
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.Z()
            r6.z0()
            goto L1
        L7d:
            return r2
        L7e:
            r1 = r3
            goto L2
        L80:
            if (r7 != 0) goto L84
            r7 = -1
            return r7
        L84:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.a.l0(boolean):int");
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int m() {
        String n0;
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 16) {
            long j = this.k;
            int i2 = (int) j;
            if (j == i2) {
                this.j = 0;
                int[] iArr = this.d;
                int i3 = this.a - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new JsonDataException("Expected an int but was " + this.k + " at path " + z());
        }
        if (i == 17) {
            this.m = this.i.readUtf8(this.l);
        } else if (i != 9 && i != 8) {
            if (i != 11) {
                throw new JsonDataException("Expected an int but was " + u() + " at path " + z());
            }
        } else {
            if (i == 9) {
                n0 = n0(f74o);
            } else {
                n0 = n0(n);
            }
            this.m = n0;
            try {
                int parseInt = Integer.parseInt(n0);
                this.j = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.j = 11;
        try {
            double parseDouble = Double.parseDouble(this.m);
            int i5 = (int) parseDouble;
            if (i5 == parseDouble) {
                this.m = null;
                this.j = 0;
                int[] iArr3 = this.d;
                int i6 = this.a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + z());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + z());
        }
    }

    public final String n0(ByteString byteString) {
        StringBuilder sb = null;
        while (true) {
            long n2 = this.h.n(byteString);
            if (n2 != -1) {
                if (this.i.m(n2) == 92) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.i.readUtf8(n2));
                    this.i.readByte();
                    sb.append(w0());
                } else if (sb == null) {
                    String readUtf8 = this.i.readUtf8(n2);
                    this.i.readByte();
                    return readUtf8;
                } else {
                    sb.append(this.i.readUtf8(n2));
                    this.i.readByte();
                    return sb.toString();
                }
            } else {
                throw Y("Unterminated string");
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String o() {
        String str;
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 14) {
            str = o0();
        } else if (i == 13) {
            str = n0(f74o);
        } else if (i == 12) {
            str = n0(n);
        } else if (i == 15) {
            str = this.m;
        } else {
            throw new JsonDataException("Expected a name but was " + u() + " at path " + z());
        }
        this.j = 0;
        this.c[this.a - 1] = str;
        return str;
    }

    public final String o0() {
        long n2 = this.h.n(p);
        if (n2 != -1) {
            return this.i.readUtf8(n2);
        }
        return this.i.readUtf8();
    }

    public final int q0() {
        String str;
        String str2;
        int i;
        byte m = this.i.m(0L);
        if (m != 116 && m != 84) {
            if (m != 102 && m != 70) {
                if (m != 110 && m != 78) {
                    return 0;
                }
                str = "null";
                str2 = "NULL";
                i = 7;
            } else {
                str = "false";
                str2 = "FALSE";
                i = 6;
            }
        } else {
            str = "true";
            str2 = "TRUE";
            i = 5;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.h.request(i3)) {
                return 0;
            }
            byte m2 = this.i.m(i2);
            if (m2 != str.charAt(i2) && m2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.h.request(length + 1) && g0(this.i.m(length))) {
            return 0;
        }
        this.i.skip(length);
        this.j = i;
        return i;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String r() {
        String readUtf8;
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i == 10) {
            readUtf8 = o0();
        } else if (i == 9) {
            readUtf8 = n0(f74o);
        } else if (i == 8) {
            readUtf8 = n0(n);
        } else if (i == 11) {
            readUtf8 = this.m;
            this.m = null;
        } else if (i == 16) {
            readUtf8 = Long.toString(this.k);
        } else if (i == 17) {
            readUtf8 = this.i.readUtf8(this.l);
        } else {
            throw new JsonDataException("Expected a string but was " + u() + " at path " + z());
        }
        this.j = 0;
        int[] iArr = this.d;
        int i2 = this.a - 1;
        iArr[i2] = iArr[i2] + 1;
        return readUtf8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
        if (g0(r11) != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0083, code lost:
        if (r6 != 2) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0085, code lost:
        if (r7 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008b, code lost:
        if (r8 != Long.MIN_VALUE) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008d, code lost:
        if (r10 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0091, code lost:
        if (r8 != 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
        if (r10 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
        if (r10 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0099, code lost:
        r16.k = r8;
        r16.i.skip(r5);
        r16.j = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a5, code lost:
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a6, code lost:
        if (r6 == 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
        if (r6 == 4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ac, code lost:
        if (r6 != 7) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00af, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b0, code lost:
        r16.l = r5;
        r16.j = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b6, code lost:
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b7, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int r0() {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.a.r0():int");
    }

    public String toString() {
        return "JsonReader(" + this.h + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public JsonReader.Token u() {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        switch (i) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int w(JsonReader.a aVar) {
        int i = this.j;
        if (i == 0) {
            i = d0();
        }
        if (i < 12 || i > 15) {
            return -1;
        }
        if (i == 15) {
            return e0(this.m, aVar);
        }
        int e = this.h.e(aVar.b);
        if (e != -1) {
            this.j = 0;
            this.c[this.a - 1] = aVar.a[e];
            return e;
        }
        String str = this.c[this.a - 1];
        String o2 = o();
        int e0 = e0(o2, aVar);
        if (e0 == -1) {
            this.j = 15;
            this.m = o2;
            this.c[this.a - 1] = str;
        }
        return e0;
    }

    public final char w0() {
        int i;
        if (this.h.request(1L)) {
            byte readByte = this.i.readByte();
            if (readByte != 10 && readByte != 34 && readByte != 39 && readByte != 47 && readByte != 92) {
                if (readByte != 98) {
                    if (readByte != 102) {
                        if (readByte == 110) {
                            return '\n';
                        }
                        if (readByte != 114) {
                            if (readByte != 116) {
                                if (readByte != 117) {
                                    if (this.e) {
                                        return (char) readByte;
                                    }
                                    throw Y("Invalid escape sequence: \\" + ((char) readByte));
                                } else if (this.h.request(4L)) {
                                    char c = 0;
                                    for (int i2 = 0; i2 < 4; i2++) {
                                        byte m = this.i.m(i2);
                                        char c2 = (char) (c << 4);
                                        if (m >= 48 && m <= 57) {
                                            i = m - 48;
                                        } else if (m >= 97 && m <= 102) {
                                            i = m - 87;
                                        } else if (m < 65 || m > 70) {
                                            throw Y("\\u" + this.i.readUtf8(4L));
                                        } else {
                                            i = m - 55;
                                        }
                                        c = (char) (c2 + i);
                                    }
                                    this.i.skip(4L);
                                    return c;
                                } else {
                                    throw new EOFException("Unterminated escape sequence at path " + z());
                                }
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
            return (char) readByte;
        }
        throw Y("Unterminated escape sequence");
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void x() {
        if (!this.f) {
            int i = this.j;
            if (i == 0) {
                i = d0();
            }
            if (i == 14) {
                A0();
            } else if (i == 13) {
                x0(f74o);
            } else if (i == 12) {
                x0(n);
            } else if (i != 15) {
                throw new JsonDataException("Expected a name but was " + u() + " at path " + z());
            }
            this.j = 0;
            this.c[this.a - 1] = "null";
            return;
        }
        throw new JsonDataException("Cannot skip unexpected " + u() + " at " + z());
    }

    public final void x0(ByteString byteString) {
        while (true) {
            long n2 = this.h.n(byteString);
            if (n2 != -1) {
                if (this.i.m(n2) == 92) {
                    this.i.skip(n2 + 1);
                    w0();
                } else {
                    this.i.skip(n2 + 1);
                    return;
                }
            } else {
                throw Y("Unterminated string");
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void y() {
        if (!this.f) {
            int i = 0;
            do {
                int i2 = this.j;
                if (i2 == 0) {
                    i2 = d0();
                }
                if (i2 == 3) {
                    v(1);
                } else if (i2 == 1) {
                    v(3);
                } else {
                    if (i2 == 4) {
                        i--;
                        if (i >= 0) {
                            this.a--;
                        } else {
                            throw new JsonDataException("Expected a value but was " + u() + " at path " + z());
                        }
                    } else if (i2 == 2) {
                        i--;
                        if (i >= 0) {
                            this.a--;
                        } else {
                            throw new JsonDataException("Expected a value but was " + u() + " at path " + z());
                        }
                    } else if (i2 != 14 && i2 != 10) {
                        if (i2 != 9 && i2 != 13) {
                            if (i2 != 8 && i2 != 12) {
                                if (i2 == 17) {
                                    this.i.skip(this.l);
                                } else if (i2 == 18) {
                                    throw new JsonDataException("Expected a value but was " + u() + " at path " + z());
                                }
                            } else {
                                x0(n);
                            }
                        } else {
                            x0(f74o);
                        }
                    } else {
                        A0();
                    }
                    this.j = 0;
                }
                i++;
                this.j = 0;
            } while (i != 0);
            int[] iArr = this.d;
            int i3 = this.a;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
            this.c[i3 - 1] = "null";
            return;
        }
        throw new JsonDataException("Cannot skip unexpected " + u() + " at " + z());
    }

    public final boolean y0() {
        boolean z;
        long x;
        ud0 ud0Var = this.h;
        ByteString byteString = r;
        long j = ud0Var.j(byteString);
        if (j != -1) {
            z = true;
        } else {
            z = false;
        }
        qd0 qd0Var = this.i;
        if (z) {
            x = j + byteString.size();
        } else {
            x = qd0Var.x();
        }
        qd0Var.skip(x);
        return z;
    }

    public final void z0() {
        long x;
        long n2 = this.h.n(q);
        qd0 qd0Var = this.i;
        if (n2 != -1) {
            x = n2 + 1;
        } else {
            x = qd0Var.x();
        }
        qd0Var.skip(x);
    }
}
