package o;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes4.dex */
public final class vj9 {
    public final String a;
    public final byte[] b;
    public wj9 c;
    public Key d;

    public vj9(String str, byte[] bArr) {
        this.a = cj9.b(str);
        this.b = (byte[]) ((byte[]) cj9.a(bArr)).clone();
        this.d = new SecretKeySpec(bArr, "HmacSHA1");
        this.c = new wj9(bArr);
    }

    public static byte[] a(Key key, byte[] bArr) {
        byte[] doFinal;
        Mac mac = xj9.a;
        synchronized (mac) {
            try {
                try {
                    mac.init(key);
                    doFinal = mac.doFinal(bArr);
                } catch (InvalidKeyException e) {
                    throw new RuntimeException("Fatal error: hmac key is invalid.", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return doFinal;
    }

    public final String b(byte[] bArr, int i) {
        byte[] a = a(this.d, bArr);
        if (i != 20) {
            a = fj9.c(a, 0, i);
        }
        return new String(Base64.encode(fj9.d(new byte[]{0}, (byte[]) this.c.a(), a), 3));
    }
}
