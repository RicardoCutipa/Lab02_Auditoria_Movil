package com.mbridge.msdk.foundation.tools;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
/* loaded from: classes3.dex */
public final class w {
    public static final char[] a;
    public static final int[] b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        a = charArray;
        int[] iArr = new int[256];
        b = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            b[a[i]] = i;
        }
        b[61] = 0;
    }

    public static String a(String str) {
        int i;
        int i2;
        byte[] bArr;
        int i3;
        int length = str.length();
        if (length == 0) {
            bArr = new byte[0];
        } else {
            int i4 = length - 1;
            int i5 = 0;
            while (i5 < i4 && b[str.charAt(i5) & 255] < 0) {
                i5++;
            }
            while (i4 > 0 && b[str.charAt(i4) & 255] < 0) {
                i4--;
            }
            if (str.charAt(i4) == '=') {
                if (str.charAt(i4 - 1) == '=') {
                    i = 2;
                } else {
                    i = 1;
                }
            } else {
                i = 0;
            }
            int i6 = (i4 - i5) + 1;
            if (length > 76) {
                if (str.charAt(76) == '\r') {
                    i3 = i6 / 78;
                } else {
                    i3 = 0;
                }
                i2 = i3 << 1;
            } else {
                i2 = 0;
            }
            int i7 = (((i6 - i2) * 6) >> 3) - i;
            byte[] bArr2 = new byte[i7];
            int i8 = (i7 / 3) * 3;
            int i9 = 0;
            int i10 = 0;
            while (i9 < i8) {
                int[] iArr = b;
                int i11 = i5 + 4;
                int i12 = iArr[str.charAt(i5 + 3)] | (iArr[str.charAt(i5 + 1)] << 12) | (iArr[str.charAt(i5)] << 18) | (iArr[str.charAt(i5 + 2)] << 6);
                bArr2[i9] = (byte) (i12 >> 16);
                int i13 = i9 + 2;
                bArr2[i9 + 1] = (byte) (i12 >> 8);
                i9 += 3;
                bArr2[i13] = (byte) i12;
                if (i2 > 0 && (i10 = i10 + 1) == 19) {
                    i5 += 6;
                    i10 = 0;
                } else {
                    i5 = i11;
                }
            }
            if (i9 < i7) {
                int i14 = 0;
                int i15 = 0;
                while (i5 <= i4 - i) {
                    i14 |= b[str.charAt(i5)] << (18 - (i15 * 6));
                    i15++;
                    i5++;
                }
                int i16 = 16;
                while (i9 < i7) {
                    bArr2[i9] = (byte) (i14 >> i16);
                    i16 -= 8;
                    i9++;
                }
            }
            bArr = bArr2;
        }
        if (bArr.length == 0) {
            return "";
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }
}
