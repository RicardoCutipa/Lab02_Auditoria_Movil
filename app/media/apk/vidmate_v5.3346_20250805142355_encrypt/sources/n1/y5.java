package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class y5 extends a2.a {
    public static int w(byte[] bArr, int i6, long j6, int i7) {
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 == 2) {
                    byte a6 = v5.a(bArr, j6);
                    byte a7 = v5.a(bArr, j6 + 1);
                    a2.a aVar = w5.f3121a;
                    if (i6 > -12 || a6 > -65 || a7 > -65) {
                        return -1;
                    }
                    return (i6 ^ (a6 << 8)) ^ (a7 << 16);
                }
                throw new AssertionError();
            }
            byte a8 = v5.a(bArr, j6);
            a2.a aVar2 = w5.f3121a;
            if (i6 > -12 || a8 > -65) {
                return -1;
            }
            return i6 ^ (a8 << 8);
        }
        a2.a aVar3 = w5.f3121a;
        if (i6 > -12) {
            return -1;
        }
        return i6;
    }

    @Override // a2.a
    public final int r(CharSequence charSequence, byte[] bArr, int i6, int i7) {
        long j6;
        char c6;
        long j7;
        int i8;
        long j8;
        long j9;
        char charAt;
        long j10 = i6;
        long j11 = i7 + j10;
        int length = charSequence.length();
        if (length <= i7 && bArr.length - i7 >= i6) {
            int i9 = 0;
            while (true) {
                j6 = 1;
                c6 = 128;
                if (i9 >= length || (charAt = charSequence.charAt(i9)) >= 128) {
                    break;
                }
                v5.g(bArr, j10, (byte) charAt);
                i9++;
                j10 = 1 + j10;
            }
            if (i9 == length) {
                return (int) j10;
            }
            while (i9 < length) {
                char charAt2 = charSequence.charAt(i9);
                if (charAt2 < c6 && j10 < j11) {
                    j7 = j10 + j6;
                    v5.g(bArr, j10, (byte) charAt2);
                } else {
                    if (charAt2 < 2048 && j10 <= j11 - 2) {
                        long j12 = j10 + j6;
                        v5.g(bArr, j10, (byte) ((charAt2 >>> 6) | 960));
                        v5.g(bArr, j12, (byte) ((charAt2 & '?') | 128));
                        j9 = j12 + j6;
                        j8 = j6;
                    } else if ((charAt2 < 55296 || 57343 < charAt2) && j10 <= j11 - 3) {
                        long j13 = j10 + j6;
                        v5.g(bArr, j10, (byte) ((charAt2 >>> '\f') | 480));
                        long j14 = j13 + j6;
                        v5.g(bArr, j13, (byte) (((charAt2 >>> 6) & 63) | 128));
                        v5.g(bArr, j14, (byte) ((charAt2 & '?') | 128));
                        j7 = j14 + 1;
                    } else if (j10 <= j11 - 4) {
                        int i10 = i9 + 1;
                        if (i10 != length) {
                            char charAt3 = charSequence.charAt(i10);
                            if (Character.isSurrogatePair(charAt2, charAt3)) {
                                int codePoint = Character.toCodePoint(charAt2, charAt3);
                                long j15 = j10 + 1;
                                v5.g(bArr, j10, (byte) ((codePoint >>> 18) | 240));
                                long j16 = j15 + 1;
                                v5.g(bArr, j15, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j17 = j16 + 1;
                                v5.g(bArr, j16, (byte) (((codePoint >>> 6) & 63) | 128));
                                j8 = 1;
                                j9 = j17 + 1;
                                v5.g(bArr, j17, (byte) ((codePoint & 63) | 128));
                                i9 = i10;
                            } else {
                                i9 = i10;
                            }
                        }
                        throw new z5(i9 - 1, length);
                    } else if (55296 <= charAt2 && charAt2 <= 57343 && ((i8 = i9 + 1) == length || !Character.isSurrogatePair(charAt2, charSequence.charAt(i8)))) {
                        throw new z5(i9, length);
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Failed writing ");
                        sb.append(charAt2);
                        sb.append(" at index ");
                        sb.append(j10);
                        throw new ArrayIndexOutOfBoundsException(sb.toString());
                    }
                    i9++;
                    c6 = 128;
                    long j18 = j8;
                    j10 = j9;
                    j6 = j18;
                }
                j9 = j7;
                j8 = 1;
                i9++;
                c6 = 128;
                long j182 = j8;
                j10 = j9;
                j6 = j182;
            }
            return (int) j10;
        }
        char charAt4 = charSequence.charAt(length - 1);
        StringBuilder sb2 = new StringBuilder(37);
        sb2.append("Failed writing ");
        sb2.append(charAt4);
        sb2.append(" at index ");
        sb2.append(i6 + i7);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b0, code lost:
        return -1;
     */
    @Override // a2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int s(byte[] r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.y5.s(byte[], int, int):int");
    }

    @Override // a2.a
    public final String t(byte[] bArr, int i6, int i7) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        if ((i6 | i7 | ((bArr.length - i6) - i7)) >= 0) {
            int i8 = i6 + i7;
            char[] cArr = new char[i7];
            int i9 = 0;
            while (i6 < i8) {
                byte a6 = v5.a(bArr, i6);
                if (a6 >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    break;
                }
                i6++;
                cArr[i9] = (char) a6;
                i9++;
            }
            int i10 = i9;
            while (i6 < i8) {
                int i11 = i6 + 1;
                byte a7 = v5.a(bArr, i6);
                if (a7 >= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    int i12 = i10 + 1;
                    cArr[i10] = (char) a7;
                    i6 = i11;
                    while (true) {
                        i10 = i12;
                        if (i6 >= i8) {
                            break;
                        }
                        byte a8 = v5.a(bArr, i6);
                        if (a8 >= 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            i6++;
                            i12 = i10 + 1;
                            cArr[i10] = (char) a8;
                        }
                    }
                } else {
                    if (a7 < -32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        if (i11 < i8) {
                            int i13 = i11 + 1;
                            byte a9 = v5.a(bArr, i11);
                            int i14 = i10 + 1;
                            if (a7 >= -62 && !u1.a.S(a9)) {
                                cArr[i10] = (char) (((a7 & 31) << 6) | (a9 & 63));
                                i6 = i13;
                                i10 = i14;
                            } else {
                                throw p3.d();
                            }
                        } else {
                            throw p3.d();
                        }
                    } else {
                        if (a7 < -16) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            if (i11 < i8 - 1) {
                                int i15 = i11 + 1;
                                u1.a.J(a7, v5.a(bArr, i11), v5.a(bArr, i15), cArr, i10);
                                i6 = i15 + 1;
                                i10++;
                            } else {
                                throw p3.d();
                            }
                        } else if (i11 < i8 - 2) {
                            int i16 = i11 + 1;
                            int i17 = i16 + 1;
                            u1.a.I(a7, v5.a(bArr, i11), v5.a(bArr, i16), v5.a(bArr, i17), cArr, i10);
                            i10 = i10 + 1 + 1;
                            i6 = i17 + 1;
                        } else {
                            throw p3.d();
                        }
                    }
                }
            }
            return new String(cArr, 0, i10);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i6), Integer.valueOf(i7)));
    }
}
