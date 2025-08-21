package com.bytedance.sdk.component.utils;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;
/* loaded from: classes.dex */
public class dZO {
    private static final byte[] EW;
    private static final byte[] NP;
    private static final byte[] Zd;
    private static final byte[] bTk;
    private static final byte[] lc;
    private static final byte[] oA;
    private static final int oIF;

    static {
        byte[] bArr = {-1, -40, -1};
        EW = bArr;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        NP = bArr2;
        byte[] bArr3 = {0, 0, 1, 0};
        lc = bArr3;
        byte[] EW2 = EW("BM");
        Zd = EW2;
        oA = EW("GIF87a");
        bTk = EW("GIF89a");
        oIF = ((Integer) Collections.max(Arrays.asList(Integer.valueOf(bArr.length), Integer.valueOf(bArr2.length), Integer.valueOf(bArr3.length), Integer.valueOf(EW2.length), 6))).intValue();
    }

    public static int EW() {
        return oIF;
    }

    private static boolean NP(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = EW;
        if (length >= bArr2.length && EW(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    private static boolean Zd(byte[] bArr) {
        if ((bArr.length >= 6 && EW(bArr, oA)) || EW(bArr, bTk)) {
            return true;
        }
        return false;
    }

    private static boolean bTk(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = lc;
        if (length >= bArr2.length && EW(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    private static boolean lc(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = NP;
        if (length >= bArr2.length && EW(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    private static boolean oA(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = Zd;
        if (length >= bArr2.length && EW(bArr, bArr2)) {
            return true;
        }
        return false;
    }

    public static final String EW(byte[] bArr) {
        if (NP(bArr)) {
            return "jpeg";
        }
        if (lc(bArr)) {
            return "png";
        }
        if (Zd(bArr)) {
            return "gif";
        }
        if (oA(bArr)) {
            return "bmp";
        }
        if (bTk(bArr)) {
            return "ico";
        }
        return "other";
    }

    private static boolean EW(byte[] bArr, byte[] bArr2) {
        return EW(bArr, bArr2, 0);
    }

    private static boolean EW(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] EW(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }
}
