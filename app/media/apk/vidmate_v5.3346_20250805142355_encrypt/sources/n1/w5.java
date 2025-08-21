package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class w5 {

    /* renamed from: a  reason: collision with root package name */
    public static final a2.a f3121a;

    static {
        boolean z5;
        a2.a x5Var;
        if (v5.f3109f && v5.e) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 && !i2.a()) {
            x5Var = new y5();
        } else {
            x5Var = new x5();
        }
        f3121a = x5Var;
    }

    public static int a(CharSequence charSequence) {
        int length = charSequence.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < length && charSequence.charAt(i7) < 128) {
            i7++;
        }
        int i8 = length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i7);
            if (charAt < 2048) {
                i8 += (127 - charAt) >>> 31;
                i7++;
            } else {
                int length2 = charSequence.length();
                while (i7 < length2) {
                    char charAt2 = charSequence.charAt(i7);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i7) >= 65536) {
                                i7++;
                            } else {
                                throw new z5(i7, length2);
                            }
                        }
                    }
                    i7++;
                }
                i8 += i6;
            }
        }
        if (i8 >= length) {
            return i8;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(i8 + 4294967296L);
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean b(byte[] bArr, int i6, int i7) {
        if (f3121a.s(bArr, i6, i7) == 0) {
            return true;
        }
        return false;
    }

    public static int c(byte[] bArr, int i6, int i7) {
        byte b6 = bArr[i6 - 1];
        int i8 = i7 - i6;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    byte b7 = bArr[i6];
                    byte b8 = bArr[i6 + 1];
                    if (b6 > -12 || b7 > -65 || b8 > -65) {
                        return -1;
                    }
                    return ((b7 << 8) ^ b6) ^ (b8 << 16);
                }
                throw new AssertionError();
            }
            byte b9 = bArr[i6];
            if (b6 > -12 || b9 > -65) {
                return -1;
            }
            return b6 ^ (b9 << 8);
        }
        if (b6 > -12) {
            b6 = -1;
        }
        return b6;
    }
}
