package q5;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
/* compiled from: Buffer.java */
/* loaded from: classes.dex */
public final class d implements f, e, Cloneable, ByteChannel {

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f4138c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public s f4139a;

    /* renamed from: b  reason: collision with root package name */
    public long f4140b;

    @Override // q5.e
    public final /* bridge */ /* synthetic */ e A(long j6) {
        O(j6);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a A[EDGE_INSN: B:42:0x009a->B:38:0x009a ?: BREAK  , SYNTHETIC] */
    @Override // q5.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long C() {
        /*
            r15 = this;
            long r0 = r15.f4140b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La1
            r0 = 0
            r1 = 0
            r4 = r2
        Lb:
            q5.s r6 = r15.f4139a
            byte[] r7 = r6.f4167a
            int r8 = r6.f4168b
            int r9 = r6.f4169c
        L13:
            if (r8 >= r9) goto L86
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L39
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-97)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6b
            r11 = 70
            if (r10 > r11) goto L6b
            int r11 = r10 + (-65)
        L37:
            int r11 = r11 + 10
        L39:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L49
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L49:
            q5.d r0 = new q5.d
            r0.<init>()
            r0.P(r4)
            r0.N(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r2 = "Number too large: "
            java.lang.StringBuilder r2 = c.b.c(r2)
            java.lang.String r0 = r0.J()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6b:
            if (r0 == 0) goto L6f
            r1 = 1
            goto L86
        L6f:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.StringBuilder r1 = c.b.c(r1)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L86:
            if (r8 != r9) goto L92
            q5.s r7 = r6.a()
            r15.f4139a = r7
            q5.t.a(r6)
            goto L94
        L92:
            r6.f4168b = r8
        L94:
            if (r1 != 0) goto L9a
            q5.s r6 = r15.f4139a
            if (r6 != 0) goto Lb
        L9a:
            long r1 = r15.f4140b
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.f4140b = r1
            return r4
        La1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.d.C():long");
    }

    @Override // q5.f
    public final boolean D(g gVar) {
        byte[] bArr = gVar.f4142a;
        int length = bArr.length;
        if (length < 0 || this.f4140b - 0 < length || bArr.length - 0 < length) {
            return false;
        }
        for (int i6 = 0; i6 < length; i6++) {
            if (F(i6 + 0) != gVar.f4142a[0 + i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // q5.f
    public final String E(Charset charset) {
        try {
            return I(this.f4140b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final byte F(long j6) {
        int i6;
        y.a(this.f4140b, j6, 1L);
        long j7 = this.f4140b;
        if (j7 - j6 > j6) {
            s sVar = this.f4139a;
            while (true) {
                int i7 = sVar.f4169c;
                int i8 = sVar.f4168b;
                long j8 = i7 - i8;
                if (j6 < j8) {
                    return sVar.f4167a[i8 + ((int) j6)];
                }
                j6 -= j8;
                sVar = sVar.f4171f;
            }
        } else {
            long j9 = j6 - j7;
            s sVar2 = this.f4139a;
            do {
                sVar2 = sVar2.f4172g;
                int i9 = sVar2.f4169c;
                i6 = sVar2.f4168b;
                j9 += i9 - i6;
            } while (j9 < 0);
            return sVar2.f4167a[i6 + ((int) j9)];
        }
    }

    public final long G(byte b6, long j6, long j7) {
        long j8;
        s sVar;
        long j9 = 0;
        if (j6 >= 0 && j7 >= j6) {
            long j10 = this.f4140b;
            if (j7 > j10) {
                j8 = j10;
            } else {
                j8 = j7;
            }
            if (j6 == j8 || (sVar = this.f4139a) == null) {
                return -1L;
            }
            if (j10 - j6 < j6) {
                while (j10 > j6) {
                    sVar = sVar.f4172g;
                    j10 -= sVar.f4169c - sVar.f4168b;
                }
            } else {
                while (true) {
                    long j11 = (sVar.f4169c - sVar.f4168b) + j9;
                    if (j11 >= j6) {
                        break;
                    }
                    sVar = sVar.f4171f;
                    j9 = j11;
                }
                j10 = j9;
            }
            long j12 = j6;
            while (j10 < j8) {
                byte[] bArr = sVar.f4167a;
                int min = (int) Math.min(sVar.f4169c, (sVar.f4168b + j8) - j10);
                for (int i6 = (int) ((sVar.f4168b + j12) - j10); i6 < min; i6++) {
                    if (bArr[i6] == b6) {
                        return (i6 - sVar.f4168b) + j10;
                    }
                }
                j10 += sVar.f4169c - sVar.f4168b;
                sVar = sVar.f4171f;
                j12 = j10;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f4140b), Long.valueOf(j6), Long.valueOf(j7)));
    }

    public final byte[] H(long j6) {
        y.a(this.f4140b, 0L, j6);
        if (j6 <= 2147483647L) {
            int i6 = (int) j6;
            byte[] bArr = new byte[i6];
            int i7 = 0;
            while (i7 < i6) {
                int read = read(bArr, i7, i6 - i7);
                if (read != -1) {
                    i7 += read;
                } else {
                    throw new EOFException();
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException(k3.e.d("byteCount > Integer.MAX_VALUE: ", j6));
    }

    public final String I(long j6, Charset charset) {
        y.a(this.f4140b, 0L, j6);
        if (charset != null) {
            if (j6 <= 2147483647L) {
                if (j6 == 0) {
                    return "";
                }
                s sVar = this.f4139a;
                int i6 = sVar.f4168b;
                if (i6 + j6 > sVar.f4169c) {
                    return new String(H(j6), charset);
                }
                String str = new String(sVar.f4167a, i6, (int) j6, charset);
                int i7 = (int) (sVar.f4168b + j6);
                sVar.f4168b = i7;
                this.f4140b -= j6;
                if (i7 == sVar.f4169c) {
                    this.f4139a = sVar.a();
                    t.a(sVar);
                }
                return str;
            }
            throw new IllegalArgumentException(k3.e.d("byteCount > Integer.MAX_VALUE: ", j6));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public final String J() {
        try {
            return I(this.f4140b, y.f4181a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final String K(long j6) {
        if (j6 > 0) {
            long j7 = j6 - 1;
            if (F(j7) == 13) {
                String I = I(j7, y.f4181a);
                skip(2L);
                return I;
            }
        }
        String I2 = I(j6, y.f4181a);
        skip(1L);
        return I2;
    }

    public final s L(int i6) {
        if (i6 >= 1 && i6 <= 8192) {
            s sVar = this.f4139a;
            if (sVar == null) {
                s b6 = t.b();
                this.f4139a = b6;
                b6.f4172g = b6;
                b6.f4171f = b6;
                return b6;
            }
            s sVar2 = sVar.f4172g;
            if (sVar2.f4169c + i6 > 8192 || !sVar2.e) {
                s b7 = t.b();
                sVar2.b(b7);
                return b7;
            }
            return sVar2;
        }
        throw new IllegalArgumentException();
    }

    public final void M(g gVar) {
        if (gVar != null) {
            gVar.s(this);
            return;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    public final void N(int i6) {
        s L = L(1);
        byte[] bArr = L.f4167a;
        int i7 = L.f4169c;
        L.f4169c = i7 + 1;
        bArr[i7] = (byte) i6;
        this.f4140b++;
    }

    public final d O(long j6) {
        int i6 = (j6 > 0L ? 1 : (j6 == 0L ? 0 : -1));
        if (i6 == 0) {
            N(48);
            return this;
        }
        boolean z5 = false;
        int i7 = 1;
        if (i6 < 0) {
            j6 = -j6;
            if (j6 < 0) {
                S("-9223372036854775808", 0, 20);
                return this;
            }
            z5 = true;
        }
        if (j6 < 100000000) {
            if (j6 < 10000) {
                if (j6 < 100) {
                    if (j6 >= 10) {
                        i7 = 2;
                    }
                } else if (j6 < 1000) {
                    i7 = 3;
                } else {
                    i7 = 4;
                }
            } else if (j6 < 1000000) {
                if (j6 < 100000) {
                    i7 = 5;
                } else {
                    i7 = 6;
                }
            } else if (j6 < 10000000) {
                i7 = 7;
            } else {
                i7 = 8;
            }
        } else if (j6 < 1000000000000L) {
            if (j6 < 10000000000L) {
                if (j6 < 1000000000) {
                    i7 = 9;
                } else {
                    i7 = 10;
                }
            } else if (j6 < 100000000000L) {
                i7 = 11;
            } else {
                i7 = 12;
            }
        } else if (j6 < 1000000000000000L) {
            if (j6 < 10000000000000L) {
                i7 = 13;
            } else if (j6 < 100000000000000L) {
                i7 = 14;
            } else {
                i7 = 15;
            }
        } else if (j6 < 100000000000000000L) {
            if (j6 < 10000000000000000L) {
                i7 = 16;
            } else {
                i7 = 17;
            }
        } else if (j6 < 1000000000000000000L) {
            i7 = 18;
        } else {
            i7 = 19;
        }
        if (z5) {
            i7++;
        }
        s L = L(i7);
        byte[] bArr = L.f4167a;
        int i8 = L.f4169c + i7;
        while (j6 != 0) {
            i8--;
            bArr[i8] = f4138c[(int) (j6 % 10)];
            j6 /= 10;
        }
        if (z5) {
            bArr[i8 - 1] = 45;
        }
        L.f4169c += i7;
        this.f4140b += i7;
        return this;
    }

    public final d P(long j6) {
        if (j6 == 0) {
            N(48);
            return this;
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j6)) / 4) + 1;
        s L = L(numberOfTrailingZeros);
        byte[] bArr = L.f4167a;
        int i6 = L.f4169c;
        int i7 = i6 + numberOfTrailingZeros;
        while (true) {
            i7--;
            if (i7 >= i6) {
                bArr[i7] = f4138c[(int) (15 & j6)];
                j6 >>>= 4;
            } else {
                L.f4169c += numberOfTrailingZeros;
                this.f4140b += numberOfTrailingZeros;
                return this;
            }
        }
    }

    public final void Q(int i6) {
        s L = L(4);
        byte[] bArr = L.f4167a;
        int i7 = L.f4169c;
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i6 >>> 24) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) ((i6 >>> 16) & 255);
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((i6 >>> 8) & 255);
        bArr[i10] = (byte) (i6 & 255);
        L.f4169c = i10 + 1;
        this.f4140b += 4;
    }

    public final void R(int i6) {
        s L = L(2);
        byte[] bArr = L.f4167a;
        int i7 = L.f4169c;
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i6 >>> 8) & 255);
        bArr[i8] = (byte) (i6 & 255);
        L.f4169c = i8 + 1;
        this.f4140b += 2;
    }

    public final void S(String str, int i6, int i7) {
        char charAt;
        char c6;
        if (str != null) {
            if (i6 >= 0) {
                if (i7 >= i6) {
                    if (i7 <= str.length()) {
                        while (i6 < i7) {
                            char charAt2 = str.charAt(i6);
                            if (charAt2 < 128) {
                                s L = L(1);
                                byte[] bArr = L.f4167a;
                                int i8 = L.f4169c - i6;
                                int min = Math.min(i7, 8192 - i8);
                                int i9 = i6 + 1;
                                bArr[i6 + i8] = (byte) charAt2;
                                while (true) {
                                    i6 = i9;
                                    if (i6 >= min || (charAt = str.charAt(i6)) >= 128) {
                                        break;
                                    }
                                    i9 = i6 + 1;
                                    bArr[i6 + i8] = (byte) charAt;
                                }
                                int i10 = L.f4169c;
                                int i11 = (i8 + i6) - i10;
                                L.f4169c = i10 + i11;
                                this.f4140b += i11;
                            } else {
                                if (charAt2 < 2048) {
                                    N((charAt2 >> 6) | 192);
                                    N((charAt2 & '?') | 128);
                                } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                    int i12 = i6 + 1;
                                    if (i12 < i7) {
                                        c6 = str.charAt(i12);
                                    } else {
                                        c6 = 0;
                                    }
                                    if (charAt2 <= 56319 && c6 >= 56320 && c6 <= 57343) {
                                        int i13 = (((charAt2 & 10239) << 10) | (9215 & c6)) + 65536;
                                        N((i13 >> 18) | 240);
                                        N(((i13 >> 12) & 63) | 128);
                                        N(((i13 >> 6) & 63) | 128);
                                        N((i13 & 63) | 128);
                                        i6 += 2;
                                    } else {
                                        N(63);
                                        i6 = i12;
                                    }
                                } else {
                                    N((charAt2 >> '\f') | 224);
                                    N(((charAt2 >> 6) & 63) | 128);
                                    N((charAt2 & '?') | 128);
                                }
                                i6++;
                            }
                        }
                        return;
                    }
                    throw new IllegalArgumentException("endIndex > string.length: " + i7 + " > " + str.length());
                }
                throw new IllegalArgumentException("endIndex < beginIndex: " + i7 + " < " + i6);
            }
            throw new IllegalArgumentException("beginIndex < 0: " + i6);
        }
        throw new IllegalArgumentException("string == null");
    }

    public final void T(int i6) {
        if (i6 < 128) {
            N(i6);
        } else if (i6 < 2048) {
            N((i6 >> 6) | 192);
            N((i6 & 63) | 128);
        } else if (i6 < 65536) {
            if (i6 >= 55296 && i6 <= 57343) {
                N(63);
                return;
            }
            N((i6 >> 12) | 224);
            N(((i6 >> 6) & 63) | 128);
            N((i6 & 63) | 128);
        } else if (i6 <= 1114111) {
            N((i6 >> 18) | 240);
            N(((i6 >> 12) & 63) | 128);
            N(((i6 >> 6) & 63) | 128);
            N((i6 & 63) | 128);
        } else {
            StringBuilder c6 = c.b.c("Unexpected code point: ");
            c6.append(Integer.toHexString(i6));
            throw new IllegalArgumentException(c6.toString());
        }
    }

    @Override // q5.f, q5.e
    public final d b() {
        return this;
    }

    @Override // q5.w
    public final x c() {
        return x.f4177d;
    }

    public final Object clone() {
        d dVar = new d();
        if (this.f4140b != 0) {
            s c6 = this.f4139a.c();
            dVar.f4139a = c6;
            c6.f4172g = c6;
            c6.f4171f = c6;
            s sVar = this.f4139a;
            while (true) {
                sVar = sVar.f4171f;
                if (sVar == this.f4139a) {
                    break;
                }
                dVar.f4139a.f4172g.b(sVar.c());
            }
            dVar.f4140b = this.f4140b;
        }
        return dVar;
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // q5.v
    public final void d(d dVar, long j6) {
        s sVar;
        s b6;
        int i6;
        if (dVar != null) {
            if (dVar != this) {
                y.a(dVar.f4140b, 0L, j6);
                while (j6 > 0) {
                    s sVar2 = dVar.f4139a;
                    int i7 = sVar2.f4169c - sVar2.f4168b;
                    int i8 = 0;
                    if (j6 < i7) {
                        s sVar3 = this.f4139a;
                        if (sVar3 != null) {
                            sVar = sVar3.f4172g;
                        } else {
                            sVar = null;
                        }
                        if (sVar != null && sVar.e) {
                            long j7 = sVar.f4169c + j6;
                            if (sVar.f4170d) {
                                i6 = 0;
                            } else {
                                i6 = sVar.f4168b;
                            }
                            if (j7 - i6 <= 8192) {
                                sVar2.d(sVar, (int) j6);
                                dVar.f4140b -= j6;
                                this.f4140b += j6;
                                return;
                            }
                        }
                        int i9 = (int) j6;
                        if (i9 > 0 && i9 <= i7) {
                            if (i9 >= 1024) {
                                b6 = sVar2.c();
                            } else {
                                b6 = t.b();
                                System.arraycopy(sVar2.f4167a, sVar2.f4168b, b6.f4167a, 0, i9);
                            }
                            b6.f4169c = b6.f4168b + i9;
                            sVar2.f4168b += i9;
                            sVar2.f4172g.b(b6);
                            dVar.f4139a = b6;
                        } else {
                            throw new IllegalArgumentException();
                        }
                    }
                    s sVar4 = dVar.f4139a;
                    long j8 = sVar4.f4169c - sVar4.f4168b;
                    dVar.f4139a = sVar4.a();
                    s sVar5 = this.f4139a;
                    if (sVar5 == null) {
                        this.f4139a = sVar4;
                        sVar4.f4172g = sVar4;
                        sVar4.f4171f = sVar4;
                    } else {
                        sVar5.f4172g.b(sVar4);
                        s sVar6 = sVar4.f4172g;
                        if (sVar6 != sVar4) {
                            if (sVar6.e) {
                                int i10 = sVar4.f4169c - sVar4.f4168b;
                                int i11 = 8192 - sVar6.f4169c;
                                if (!sVar6.f4170d) {
                                    i8 = sVar6.f4168b;
                                }
                                if (i10 <= i11 + i8) {
                                    sVar4.d(sVar6, i10);
                                    sVar4.a();
                                    t.a(sVar4);
                                }
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    }
                    dVar.f4140b -= j8;
                    this.f4140b += j8;
                    j6 -= j8;
                }
                return;
            }
            throw new IllegalArgumentException("source == this");
        }
        throw new IllegalArgumentException("source == null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        long j6 = this.f4140b;
        if (j6 != dVar.f4140b) {
            return false;
        }
        long j7 = 0;
        if (j6 == 0) {
            return true;
        }
        s sVar = this.f4139a;
        s sVar2 = dVar.f4139a;
        int i6 = sVar.f4168b;
        int i7 = sVar2.f4168b;
        while (j7 < this.f4140b) {
            long min = Math.min(sVar.f4169c - i6, sVar2.f4169c - i7);
            int i8 = 0;
            while (i8 < min) {
                int i9 = i6 + 1;
                int i10 = i7 + 1;
                if (sVar.f4167a[i6] != sVar2.f4167a[i7]) {
                    return false;
                }
                i8++;
                i6 = i9;
                i7 = i10;
            }
            if (i6 == sVar.f4169c) {
                sVar = sVar.f4171f;
                i6 = sVar.f4168b;
            }
            if (i7 == sVar2.f4169c) {
                sVar2 = sVar2.f4171f;
                i7 = sVar2.f4168b;
            }
            j7 += min;
        }
        return true;
    }

    @Override // q5.e, q5.v, java.io.Flushable
    public final void flush() {
    }

    @Override // q5.e
    public final long g(w wVar) {
        if (wVar != null) {
            long j6 = 0;
            while (true) {
                long p2 = wVar.p(this, 8192L);
                if (p2 != -1) {
                    j6 += p2;
                } else {
                    return j6;
                }
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    public final int hashCode() {
        s sVar = this.f4139a;
        if (sVar == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i7 = sVar.f4169c;
            for (int i8 = sVar.f4168b; i8 < i7; i8++) {
                i6 = (i6 * 31) + sVar.f4167a[i8];
            }
            sVar = sVar.f4171f;
        } while (sVar != this.f4139a);
        return i6;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // q5.e
    public final /* bridge */ /* synthetic */ e j(long j6) {
        P(j6);
        return this;
    }

    @Override // q5.f
    public final g k(long j6) {
        return new g(H(j6));
    }

    @Override // q5.f
    public final String l() {
        return s(Long.MAX_VALUE);
    }

    public final void m() {
        try {
            skip(this.f4140b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // q5.f
    public final boolean n() {
        if (this.f4140b == 0) {
            return true;
        }
        return false;
    }

    @Override // q5.w
    public final long p(d dVar, long j6) {
        if (dVar != null) {
            if (j6 >= 0) {
                long j7 = this.f4140b;
                if (j7 == 0) {
                    return -1L;
                }
                if (j6 > j7) {
                    j6 = j7;
                }
                dVar.d(this, j6);
                return j6;
            }
            throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // q5.e
    public final e q() {
        return this;
    }

    @Override // q5.e
    public final /* bridge */ /* synthetic */ e r(g gVar) {
        M(gVar);
        return this;
    }

    public final int read(byte[] bArr, int i6, int i7) {
        y.a(bArr.length, i6, i7);
        s sVar = this.f4139a;
        if (sVar == null) {
            return -1;
        }
        int min = Math.min(i7, sVar.f4169c - sVar.f4168b);
        System.arraycopy(sVar.f4167a, sVar.f4168b, bArr, i6, min);
        int i8 = sVar.f4168b + min;
        sVar.f4168b = i8;
        this.f4140b -= min;
        if (i8 == sVar.f4169c) {
            this.f4139a = sVar.a();
            t.a(sVar);
        }
        return min;
    }

    @Override // q5.f
    public final byte readByte() {
        long j6 = this.f4140b;
        if (j6 != 0) {
            s sVar = this.f4139a;
            int i6 = sVar.f4168b;
            int i7 = sVar.f4169c;
            int i8 = i6 + 1;
            byte b6 = sVar.f4167a[i6];
            this.f4140b = j6 - 1;
            if (i8 == i7) {
                this.f4139a = sVar.a();
                t.a(sVar);
            } else {
                sVar.f4168b = i8;
            }
            return b6;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // q5.f
    public final int readInt() {
        long j6 = this.f4140b;
        if (j6 >= 4) {
            s sVar = this.f4139a;
            int i6 = sVar.f4168b;
            int i7 = sVar.f4169c;
            if (i7 - i6 < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = sVar.f4167a;
            int i8 = i6 + 1;
            int i9 = i8 + 1;
            int i10 = ((bArr[i6] & 255) << 24) | ((bArr[i8] & 255) << 16);
            int i11 = i9 + 1;
            int i12 = i10 | ((bArr[i9] & 255) << 8);
            int i13 = i11 + 1;
            int i14 = i12 | (bArr[i11] & 255);
            this.f4140b = j6 - 4;
            if (i13 == i7) {
                this.f4139a = sVar.a();
                t.a(sVar);
            } else {
                sVar.f4168b = i13;
            }
            return i14;
        }
        StringBuilder c6 = c.b.c("size < 4: ");
        c6.append(this.f4140b);
        throw new IllegalStateException(c6.toString());
    }

    @Override // q5.f
    public final short readShort() {
        long j6 = this.f4140b;
        if (j6 >= 2) {
            s sVar = this.f4139a;
            int i6 = sVar.f4168b;
            int i7 = sVar.f4169c;
            if (i7 - i6 < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = sVar.f4167a;
            int i8 = i6 + 1;
            int i9 = i8 + 1;
            int i10 = ((bArr[i6] & 255) << 8) | (bArr[i8] & 255);
            this.f4140b = j6 - 2;
            if (i9 == i7) {
                this.f4139a = sVar.a();
                t.a(sVar);
            } else {
                sVar.f4168b = i9;
            }
            return (short) i10;
        }
        StringBuilder c6 = c.b.c("size < 2: ");
        c6.append(this.f4140b);
        throw new IllegalStateException(c6.toString());
    }

    @Override // q5.f
    public final String s(long j6) {
        if (j6 >= 0) {
            long j7 = Long.MAX_VALUE;
            if (j6 != Long.MAX_VALUE) {
                j7 = j6 + 1;
            }
            long G = G((byte) 10, 0L, j7);
            if (G != -1) {
                return K(G);
            }
            if (j7 < this.f4140b && F(j7 - 1) == 13 && F(j7) == 10) {
                return K(j7);
            }
            d dVar = new d();
            u(dVar, 0L, Math.min(32L, this.f4140b));
            StringBuilder c6 = c.b.c("\\n not found: limit=");
            c6.append(Math.min(this.f4140b, j6));
            c6.append(" content=");
            try {
                c6.append(new g(dVar.H(dVar.f4140b)).k());
                c6.append((char) 8230);
                throw new EOFException(c6.toString());
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
        throw new IllegalArgumentException(k3.e.d("limit < 0: ", j6));
    }

    @Override // q5.f
    public final void skip(long j6) {
        s sVar;
        while (j6 > 0) {
            if (this.f4139a != null) {
                int min = (int) Math.min(j6, sVar.f4169c - sVar.f4168b);
                long j7 = min;
                this.f4140b -= j7;
                j6 -= j7;
                s sVar2 = this.f4139a;
                int i6 = sVar2.f4168b + min;
                sVar2.f4168b = i6;
                if (i6 == sVar2.f4169c) {
                    this.f4139a = sVar2.a();
                    t.a(sVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final String toString() {
        g uVar;
        long j6 = this.f4140b;
        if (j6 <= 2147483647L) {
            int i6 = (int) j6;
            if (i6 == 0) {
                uVar = g.e;
            } else {
                uVar = new u(this, i6);
            }
            return uVar.toString();
        }
        StringBuilder c6 = c.b.c("size > Integer.MAX_VALUE: ");
        c6.append(this.f4140b);
        throw new IllegalArgumentException(c6.toString());
    }

    public final void u(d dVar, long j6, long j7) {
        if (dVar != null) {
            y.a(this.f4140b, j6, j7);
            if (j7 == 0) {
                return;
            }
            dVar.f4140b += j7;
            s sVar = this.f4139a;
            while (true) {
                long j8 = sVar.f4169c - sVar.f4168b;
                if (j6 < j8) {
                    break;
                }
                j6 -= j8;
                sVar = sVar.f4171f;
            }
            while (j7 > 0) {
                s c6 = sVar.c();
                int i6 = (int) (c6.f4168b + j6);
                c6.f4168b = i6;
                c6.f4169c = Math.min(i6 + ((int) j7), c6.f4169c);
                s sVar2 = dVar.f4139a;
                if (sVar2 == null) {
                    c6.f4172g = c6;
                    c6.f4171f = c6;
                    dVar.f4139a = c6;
                } else {
                    sVar2.f4172g.b(c6);
                }
                j7 -= c6.f4169c - c6.f4168b;
                sVar = sVar.f4171f;
                j6 = 0;
            }
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // q5.e
    public final /* bridge */ /* synthetic */ e write(byte[] bArr, int i6, int i7) {
        m3write(bArr, i6, i7);
        return this;
    }

    @Override // q5.e
    public final /* bridge */ /* synthetic */ e writeByte(int i6) {
        N(i6);
        return this;
    }

    @Override // q5.e
    public final /* bridge */ /* synthetic */ e writeInt(int i6) {
        Q(i6);
        return this;
    }

    @Override // q5.e
    public final /* bridge */ /* synthetic */ e writeShort(int i6) {
        R(i6);
        return this;
    }

    @Override // q5.f
    public final void y(long j6) {
        if (this.f4140b >= j6) {
            return;
        }
        throw new EOFException();
    }

    @Override // q5.e
    public final e z(String str) {
        S(str, 0, str.length());
        return this;
    }

    @Override // q5.e
    public final e write(byte[] bArr) {
        if (bArr != null) {
            m3write(bArr, 0, bArr.length);
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: write  reason: collision with other method in class */
    public final void m3write(byte[] bArr, int i6, int i7) {
        if (bArr != null) {
            long j6 = i7;
            y.a(bArr.length, i6, j6);
            int i8 = i7 + i6;
            while (i6 < i8) {
                s L = L(1);
                int min = Math.min(i8 - i6, 8192 - L.f4169c);
                System.arraycopy(bArr, i6, L.f4167a, L.f4169c, min);
                i6 += min;
                L.f4169c += min;
            }
            this.f4140b += j6;
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        s sVar = this.f4139a;
        if (sVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), sVar.f4169c - sVar.f4168b);
        byteBuffer.put(sVar.f4167a, sVar.f4168b, min);
        int i6 = sVar.f4168b + min;
        sVar.f4168b = i6;
        this.f4140b -= min;
        if (i6 == sVar.f4169c) {
            this.f4139a = sVar.a();
            t.a(sVar);
        }
        return min;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i6 = remaining;
            while (i6 > 0) {
                s L = L(1);
                int min = Math.min(i6, 8192 - L.f4169c);
                byteBuffer.get(L.f4167a, L.f4169c, min);
                i6 -= min;
                L.f4169c += min;
            }
            this.f4140b += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }
}
