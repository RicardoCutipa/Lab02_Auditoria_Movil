package o;

import okio.ByteString;
/* loaded from: classes5.dex */
public abstract class me9 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int c(byte[] bArr, int i) {
        int i2;
        byte b;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int length = bArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        loop0: while (i8 < length) {
            byte b2 = bArr[i8];
            if (b2 >= 0) {
                int i11 = i10 + 1;
                if (i10 == i) {
                    return i9;
                }
                if ((b2 != 10 && b2 != 13 && ((b2 >= 0 && b2 <= 31) || (Byte.MAX_VALUE <= b2 && b2 <= 159))) || b2 == 65533) {
                    return -1;
                }
                if (b2 < 65536) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                i9 += i2;
                i8++;
                while (true) {
                    i10 = i11;
                    if (i8 < length && (b = bArr[i8]) >= 0) {
                        i8++;
                        i11 = i10 + 1;
                        if (i10 == i) {
                            return i9;
                        }
                        if ((b == 10 || b == 13 || ((b < 0 || b > 31) && (Byte.MAX_VALUE > b || b > 159))) && b != 65533) {
                            if (b < 65536) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            i9 += i3;
                        }
                    }
                }
            } else {
                if ((b2 >> 5) == -2) {
                    int i12 = i8 + 1;
                    if (length <= i12) {
                        if (i10 != i) {
                            return -1;
                        }
                        return i9;
                    }
                    byte b3 = bArr[i12];
                    if ((b3 & 192) == 128) {
                        int i13 = (b3 ^ 3968) ^ (b2 << 6);
                        if (i13 < 128) {
                            if (i10 != i) {
                                return -1;
                            }
                            return i9;
                        }
                        i4 = i10 + 1;
                        if (i10 == i) {
                            return i9;
                        }
                        if ((i13 != 10 && i13 != 13 && ((i13 >= 0 && i13 <= 31) || (127 <= i13 && i13 <= 159))) || i13 == 65533) {
                            return -1;
                        }
                        if (i13 < 65536) {
                            i7 = 1;
                        } else {
                            i7 = 2;
                        }
                        i9 += i7;
                        dd8 dd8Var = dd8.a;
                        i8 += 2;
                    } else if (i10 != i) {
                        return -1;
                    } else {
                        return i9;
                    }
                } else if ((b2 >> 4) == -2) {
                    int i14 = i8 + 2;
                    if (length <= i14) {
                        if (i10 != i) {
                            return -1;
                        }
                        return i9;
                    }
                    byte b4 = bArr[i8 + 1];
                    if ((b4 & 192) == 128) {
                        byte b5 = bArr[i14];
                        if ((b5 & 192) == 128) {
                            int i15 = ((b4 << 6) ^ ((-123008) ^ b5)) ^ (b2 << 12);
                            if (i15 < 2048) {
                                if (i10 != i) {
                                    return -1;
                                }
                                return i9;
                            } else if (55296 <= i15 && i15 <= 57343) {
                                if (i10 != i) {
                                    return -1;
                                }
                                return i9;
                            } else {
                                i4 = i10 + 1;
                                if (i10 == i) {
                                    return i9;
                                }
                                if ((i15 != 10 && i15 != 13 && ((i15 >= 0 && i15 <= 31) || (127 <= i15 && i15 <= 159))) || i15 == 65533) {
                                    return -1;
                                }
                                if (i15 < 65536) {
                                    i6 = 1;
                                } else {
                                    i6 = 2;
                                }
                                i9 += i6;
                                dd8 dd8Var2 = dd8.a;
                                i8 += 3;
                            }
                        } else if (i10 != i) {
                            return -1;
                        } else {
                            return i9;
                        }
                    } else if (i10 != i) {
                        return -1;
                    } else {
                        return i9;
                    }
                } else if ((b2 >> 3) == -2) {
                    int i16 = i8 + 3;
                    if (length <= i16) {
                        if (i10 != i) {
                            return -1;
                        }
                        return i9;
                    }
                    byte b6 = bArr[i8 + 1];
                    if ((b6 & 192) == 128) {
                        byte b7 = bArr[i8 + 2];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i16];
                            if ((b8 & 192) == 128) {
                                int i17 = (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b2 << 18);
                                if (i17 > 1114111) {
                                    if (i10 != i) {
                                        return -1;
                                    }
                                    return i9;
                                } else if (55296 <= i17 && i17 <= 57343) {
                                    if (i10 != i) {
                                        return -1;
                                    }
                                    return i9;
                                } else if (i17 < 65536) {
                                    if (i10 != i) {
                                        return -1;
                                    }
                                    return i9;
                                } else {
                                    i4 = i10 + 1;
                                    if (i10 == i) {
                                        return i9;
                                    }
                                    if ((i17 != 10 && i17 != 13 && ((i17 >= 0 && i17 <= 31) || (127 <= i17 && i17 <= 159))) || i17 == 65533) {
                                        return -1;
                                    }
                                    if (i17 < 65536) {
                                        i5 = 1;
                                    } else {
                                        i5 = 2;
                                    }
                                    i9 += i5;
                                    dd8 dd8Var3 = dd8.a;
                                    i8 += 4;
                                }
                            } else if (i10 != i) {
                                return -1;
                            } else {
                                return i9;
                            }
                        } else if (i10 != i) {
                            return -1;
                        } else {
                            return i9;
                        }
                    } else if (i10 != i) {
                        return -1;
                    } else {
                        return i9;
                    }
                } else if (i10 != i) {
                    return -1;
                } else {
                    return i9;
                }
                i10 = i4;
            }
        }
        return i9;
    }

    public static final void d(ByteString byteString, qd0 qd0Var, int i, int i2) {
        cr3.f(byteString, "<this>");
        cr3.f(qd0Var, "buffer");
        qd0Var.write(byteString.getData$okio(), i, i2);
    }

    public static final int e(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('a' <= c && c <= 'f') {
            return c - 'W';
        }
        if ('A' <= c && c <= 'F') {
            return c - '7';
        }
        throw new IllegalArgumentException(cr3.o("Unexpected hex digit: ", Character.valueOf(c)));
    }

    public static final char[] f() {
        return a;
    }
}
