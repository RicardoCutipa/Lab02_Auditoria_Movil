package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class x5 extends a2.a {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        return r10 + r0;
     */
    @Override // a2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int r(java.lang.CharSequence r8, byte[] r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.x5.r(java.lang.CharSequence, byte[], int, int):int");
    }

    @Override // a2.a
    public final int s(byte[] bArr, int i6, int i7) {
        while (i6 < i7 && bArr[i6] >= 0) {
            i6++;
        }
        if (i6 >= i7) {
            return 0;
        }
        while (i6 < i7) {
            int i8 = i6 + 1;
            byte b6 = bArr[i6];
            if (b6 < 0) {
                if (b6 < -32) {
                    if (i8 >= i7) {
                        return b6;
                    }
                    if (b6 >= -62) {
                        i6 = i8 + 1;
                        if (bArr[i8] > -65) {
                        }
                    }
                    return -1;
                } else if (b6 < -16) {
                    if (i8 >= i7 - 1) {
                        return w5.c(bArr, i8, i7);
                    }
                    int i9 = i8 + 1;
                    byte b7 = bArr[i8];
                    if (b7 <= -65 && ((b6 != -32 || b7 >= -96) && (b6 != -19 || b7 < -96))) {
                        i6 = i9 + 1;
                        if (bArr[i9] > -65) {
                        }
                    }
                    return -1;
                } else if (i8 >= i7 - 2) {
                    return w5.c(bArr, i8, i7);
                } else {
                    int i10 = i8 + 1;
                    byte b8 = bArr[i8];
                    if (b8 <= -65) {
                        if ((((b8 + 112) + (b6 << 28)) >> 30) == 0) {
                            int i11 = i10 + 1;
                            if (bArr[i10] <= -65) {
                                i8 = i11 + 1;
                                if (bArr[i11] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
            }
            i6 = i8;
        }
        return 0;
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
                byte b6 = bArr[i6];
                if (b6 >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    break;
                }
                i6++;
                cArr[i9] = (char) b6;
                i9++;
            }
            int i10 = i9;
            while (i6 < i8) {
                int i11 = i6 + 1;
                byte b7 = bArr[i6];
                if (b7 >= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    int i12 = i10 + 1;
                    cArr[i10] = (char) b7;
                    i6 = i11;
                    while (true) {
                        i10 = i12;
                        if (i6 >= i8) {
                            break;
                        }
                        byte b8 = bArr[i6];
                        if (b8 >= 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            i6++;
                            i12 = i10 + 1;
                            cArr[i10] = (char) b8;
                        }
                    }
                } else {
                    if (b7 < -32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        if (i11 < i8) {
                            int i13 = i11 + 1;
                            byte b9 = bArr[i11];
                            int i14 = i10 + 1;
                            if (b7 >= -62 && !u1.a.S(b9)) {
                                cArr[i10] = (char) (((b7 & 31) << 6) | (b9 & 63));
                                i6 = i13;
                                i10 = i14;
                            } else {
                                throw p3.d();
                            }
                        } else {
                            throw p3.d();
                        }
                    } else {
                        if (b7 < -16) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            if (i11 < i8 - 1) {
                                int i15 = i11 + 1;
                                u1.a.J(b7, bArr[i11], bArr[i15], cArr, i10);
                                i6 = i15 + 1;
                                i10++;
                            } else {
                                throw p3.d();
                            }
                        } else if (i11 < i8 - 2) {
                            int i16 = i11 + 1;
                            byte b10 = bArr[i11];
                            int i17 = i16 + 1;
                            u1.a.I(b7, b10, bArr[i16], bArr[i17], cArr, i10);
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
