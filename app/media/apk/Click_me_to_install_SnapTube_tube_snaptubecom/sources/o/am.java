package o;

import android.content.Context;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* loaded from: classes3.dex */
public class am {
    public static String a;

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }

    public static X509Certificate b(Context context) {
        try {
            ZipFile zipFile = new ZipFile(context.getPackageCodePath());
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (!name.startsWith("META-INF/") || (!name.endsWith(".RSA") && !name.endsWith(".DSA") && !name.endsWith(".EC"))) {
                }
                InputStream inputStream = zipFile.getInputStream(nextElement);
                try {
                    X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    zipFile.close();
                    return x509Certificate;
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            zipFile.close();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String c(Context context) {
        String str = a;
        if (str != null) {
            return str;
        }
        String d = d(context, "SHA1");
        a = d;
        if (d == null) {
            a = "";
        }
        return a;
    }

    public static String d(Context context, String str) {
        try {
            X509Certificate b = b(context);
            if (b == null) {
                return null;
            }
            return a(MessageDigest.getInstance(str).digest(b.getEncoded()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
