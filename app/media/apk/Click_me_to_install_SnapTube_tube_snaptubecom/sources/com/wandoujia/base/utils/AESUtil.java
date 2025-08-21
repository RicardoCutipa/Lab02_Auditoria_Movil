package com.wandoujia.base.utils;

import android.os.Build;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;
import o.jn3;
import o.lc5;
/* loaded from: classes4.dex */
public class AESUtil {

    /* loaded from: classes4.dex */
    public @interface AESType {
    }

    /* loaded from: classes4.dex */
    public static final class CryptoProvider extends Provider {
        public CryptoProvider() {
            super("Crypto", 1.0d, "HARMONY (SHA1 digest; SecureRandom; SHA1withDSA signature)");
            put("SecureRandom.SHA1PRNG", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl");
            put("SecureRandom.SHA1PRNG ImplementedIn", "Software");
        }
    }

    public static SecretKeySpec a(String str) {
        return new SecretKeySpec(jn3.b(str.getBytes(StandardCharsets.US_ASCII), 32), "AES");
    }

    public static String b(String str, String str2, int i) {
        SecretKeySpec c;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (Build.VERSION.SDK_INT >= 28) {
                c = a(str2);
            } else {
                c = c(str2);
            }
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(i, c);
            if (i == 1) {
                return d(cipher.doFinal(str.getBytes("utf-8")));
            }
            return new String(cipher.doFinal(e(str)));
        }
        return null;
    }

    public static SecretKeySpec c(String str) {
        SecureRandom secureRandom;
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        if (Build.VERSION.SDK_INT >= 24) {
            secureRandom = SecureRandom.getInstance("SHA1PRNG", new CryptoProvider());
        } else {
            secureRandom = SecureRandom.getInstance("SHA1PRNG", "Crypto");
        }
        secureRandom.setSeed(str.getBytes());
        keyGenerator.init(128, secureRandom);
        return new SecretKeySpec(keyGenerator.generateKey().getEncoded(), "AES");
    }

    public static String d(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            sb.append(hexString.toUpperCase());
        }
        return sb.toString();
    }

    public static byte[] e(String str) {
        if (str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < str.length() / 2; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            bArr[i] = (byte) ((lc5.d(str.substring(i2, i3), 16) * 16) + lc5.d(str.substring(i3, i2 + 2), 16));
        }
        return bArr;
    }
}
