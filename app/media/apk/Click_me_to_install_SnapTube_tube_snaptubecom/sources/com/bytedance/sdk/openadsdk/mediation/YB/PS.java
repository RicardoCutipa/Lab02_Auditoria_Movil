package com.bytedance.sdk.openadsdk.mediation.YB;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* loaded from: classes.dex */
public class PS {
    private static final MessageDigest NP = EW();
    public static final Charset EW = Charset.forName("UTF-8");
    private static final char[] lc = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private PS() {
    }

    private static MessageDigest EW() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String EW(String str) {
        byte[] digest;
        MessageDigest messageDigest = NP;
        if (str == null) {
            return "";
        }
        byte[] bytes = str.getBytes(EW);
        synchronized (PS.class) {
            digest = messageDigest.digest(bytes);
        }
        return EW(digest);
    }

    public static String EW(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = lc;
            cArr[i] = cArr2[(b & 240) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
