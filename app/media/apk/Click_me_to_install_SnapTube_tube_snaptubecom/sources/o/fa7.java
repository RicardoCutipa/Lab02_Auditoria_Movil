package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import java.security.MessageDigest;
/* loaded from: classes4.dex */
public class fa7 {
    public static String a;

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(String.format("%02x", Integer.valueOf(bArr[i] & 255)));
        }
        return sb.toString();
    }

    public static String b(byte[] bArr) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA");
        messageDigest.update(bArr);
        return a(messageDigest.digest());
    }

    public static String c() {
        if (!TextUtils.isEmpty(a) && !"unknown".equals(a)) {
            return a;
        }
        Context a2 = a51.a();
        if (a2 == null) {
            return "unknown";
        }
        try {
            a = d(a2.getPackageManager().getPackageInfo(a2.getPackageName(), 64));
        } catch (Throwable unused) {
            a = "unknown";
        }
        return a;
    }

    public static String d(PackageInfo packageInfo) {
        Signature[] signatureArr;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length != 1) {
            return null;
        }
        return b(signatureArr[0].toByteArray());
    }
}
