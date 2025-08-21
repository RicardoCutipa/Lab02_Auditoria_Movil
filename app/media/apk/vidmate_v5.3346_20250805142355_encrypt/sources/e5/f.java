package e5;
/* compiled from: StringNumberConversions.kt */
/* loaded from: classes.dex */
public class f extends e {
    public static final Long v(String str) {
        boolean z5;
        char c6;
        Long valueOf;
        boolean z6 = false;
        int i6 = 1;
        if (10 <= new b5.c(2, 36).f334b) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            int length = str.length();
            if (length == 0) {
                return null;
            }
            char charAt = str.charAt(0);
            if (charAt < '0') {
                c6 = 65535;
            } else if (charAt == '0') {
                c6 = 0;
            } else {
                c6 = 1;
            }
            long j6 = -9223372036854775807L;
            if (c6 < 0) {
                if (length == 1) {
                    return null;
                }
                if (charAt == '-') {
                    j6 = Long.MIN_VALUE;
                    z6 = true;
                } else if (charAt != '+') {
                    return null;
                }
            } else {
                i6 = 0;
            }
            long j7 = 0;
            long j8 = -256204778801521550L;
            long j9 = -256204778801521550L;
            while (i6 < length) {
                int digit = Character.digit((int) str.charAt(i6), 10);
                if (digit < 0) {
                    return null;
                }
                if (j7 < j9) {
                    if (j9 != j8) {
                        return null;
                    }
                    j9 = j6 / 10;
                    if (j7 < j9) {
                        return null;
                    }
                }
                long j10 = j7 * 10;
                long j11 = digit;
                if (j10 < j6 + j11) {
                    return null;
                }
                j7 = j10 - j11;
                i6++;
                j8 = -256204778801521550L;
            }
            if (z6) {
                valueOf = Long.valueOf(j7);
            } else {
                valueOf = Long.valueOf(-j7);
            }
            return valueOf;
        }
        throw new IllegalArgumentException("radix 10 was not in valid range " + new b5.c(2, 36));
    }
}
