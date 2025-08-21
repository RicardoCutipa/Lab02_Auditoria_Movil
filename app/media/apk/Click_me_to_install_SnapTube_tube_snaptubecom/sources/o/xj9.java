package o;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
/* loaded from: classes4.dex */
public final class xj9 {
    public static final Mac a;

    static {
        try {
            a = Mac.getInstance("HmacSHA1");
        } catch (NoSuchAlgorithmException unused) {
            throw new RuntimeException("Fatal error: system missing standard encryption algorithm.");
        }
    }
}
