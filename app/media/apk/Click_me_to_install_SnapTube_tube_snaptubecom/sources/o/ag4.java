package o;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class ag4 {
    public static final long a = TimeUnit.DAYS.toMillis(2);
    public static final LruCache b = new LruCache(4);

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void b(String str) {
        File[] listFiles;
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (file.isDirectory() && file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    b(file2.getAbsolutePath());
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    public static void c(String str) {
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (file.isFile() && file.exists() && !file.delete()) {
            File file2 = new File(file.getAbsolutePath() + System.currentTimeMillis());
            if (file.renameTo(file2)) {
                file = file2;
            }
            file.delete();
        }
    }

    public static void d(String str) {
        if (str != null && str.endsWith(".ts")) {
            b(i(str));
        }
    }

    public static synchronized byte[] e() {
        byte[] bArr;
        synchronized (ag4.class) {
            bArr = (byte[]) b.remove(Integer.valueOf((int) FragmentTransaction.TRANSIT_EXIT_MASK));
            if (bArr == null) {
                bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
            }
        }
        return bArr;
    }

    public static long f(String str) {
        if (str == null) {
            return -1L;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            return -1L;
        }
        return file.length();
    }

    public static String g(byte[] bArr) {
        return String.format("%032x", new BigInteger(1, bArr));
    }

    public static String h(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            return o(str);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            String h = h(str);
            if (h != null && !h.isEmpty()) {
                File parentFile = new File(str).getParentFile();
                return new File(parentFile, "m3u8/" + h).getAbsolutePath();
            }
            return h;
        }
        return str;
    }

    public static boolean j(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || file.length() <= 0 || file.lastModified() + a <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public static boolean k(String str) {
        if (str != null && str.endsWith(".ts")) {
            return true;
        }
        return false;
    }

    public static boolean l(String str) {
        String path;
        if (str == null || str.length() == 0 || (path = Uri.parse(str).getPath()) == null) {
            return false;
        }
        if (!path.endsWith(".m3u8") && !path.endsWith(".m3u") && !path.contains("playlist.m3u8")) {
            return false;
        }
        return true;
    }

    public static String m(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = File.separator;
            if (str2.startsWith(str3)) {
                return str2;
            }
            if (str.endsWith(str3)) {
                return str + str2;
            }
            return str + str3 + str2;
        }
        return null;
    }

    public static String o(String str) {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        messageDigest.update(str.getBytes());
        return g(messageDigest.digest());
    }

    public static synchronized void p(byte[] bArr) {
        synchronized (ag4.class) {
            if (bArr != null) {
                if (bArr.length == 8192) {
                    b.put(Integer.valueOf(bArr.length), bArr);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    public static String q(String str) {
        FileInputStream fileInputStream;
        Throwable th;
        ?? r7;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] e = e();
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th2) {
                th = th2;
                r7 = str;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = fileInputStream.read(e);
                        if (read != -1) {
                            byteArrayOutputStream.write(e, 0, read);
                        } else {
                            String str2 = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                            a(fileInputStream);
                            a(byteArrayOutputStream);
                            p(e);
                            return str2;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        a(fileInputStream);
                        a(byteArrayOutputStream);
                        p(e);
                        return null;
                    }
                }
            } catch (IOException e3) {
                e = e3;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                r7 = 0;
                a(fileInputStream);
                a(r7);
                p(e);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            r7 = 0;
        }
    }

    public static boolean r(String str, String str2) {
        if (str != null && str2 != null) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file2.exists()) {
                file2.delete();
            }
            if (!file2.getParentFile().exists()) {
                file2.getParentFile().mkdirs();
            }
            return file.renameTo(file2);
        }
        return false;
    }

    public static void n(String... strArr) {
    }
}
