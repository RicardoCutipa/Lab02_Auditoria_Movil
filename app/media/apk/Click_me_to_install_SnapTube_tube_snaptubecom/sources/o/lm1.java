package o;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* loaded from: classes4.dex */
public class lm1 {
    public static MessageDigest a(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static byte[] b(String str) {
        return c(oq7.e(str));
    }

    public static byte[] c(byte[] bArr) {
        return a(SameMD5.TAG).digest(bArr);
    }

    public static String d(String str) {
        return w23.c(b(str), true);
    }
}
