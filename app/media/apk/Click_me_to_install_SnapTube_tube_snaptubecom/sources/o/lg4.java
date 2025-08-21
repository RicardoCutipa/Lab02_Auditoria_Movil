package o;

import android.content.Context;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.twmacinta.util.MD5;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* loaded from: classes4.dex */
public abstract class lg4 {
    public static String a(Context context, String str) {
        try {
            return MD5.n(MD5.o(context, new File(str)));
        } catch (IOException unused) {
            return null;
        }
    }

    public static String b(MD5 md5) {
        return c(md5.c());
    }

    public static String c(byte[] bArr) {
        return MD5.n(bArr);
    }

    public static String d(Context context, InputStream inputStream) {
        return MD5.n(new kg4(context, inputStream).a());
    }

    public static String e(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(bArr);
            return c(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void f(MD5 md5, byte[] bArr, int i, int i2) {
        md5.k(bArr, i, i2);
    }
}
