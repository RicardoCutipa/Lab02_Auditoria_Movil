package o;

import android.util.Base64;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;
/* loaded from: classes5.dex */
public class pb6 {
    public static final char[] a = new char[36];

    static {
        int i = 0;
        while (i < 26) {
            a[i] = (char) (i + 97);
            i++;
        }
        while (true) {
            char[] cArr = a;
            if (i < cArr.length) {
                cArr[i] = (char) (i + 22);
                i++;
            } else {
                return;
            }
        }
    }

    public static String a(int i) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i2 = 0; i2 < i; i2++) {
            char[] cArr = a;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    public static String b(int i) {
        SecureRandom secureRandom;
        try {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            secureRandom = null;
        }
        byte[] bArr = new byte[i];
        secureRandom.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }
}
