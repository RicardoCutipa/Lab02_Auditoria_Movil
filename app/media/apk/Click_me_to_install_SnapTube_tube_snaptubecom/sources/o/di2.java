package o;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.model.AdPayload;
import com.wandoujia.base.reflect.JavaCalls;
import com.wandoujia.base.utils.MediaScanUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Random;
import o.x21;
/* loaded from: classes4.dex */
public class di2 {
    public static final String a = x21.a.b();
    public static File b;
    public static File c;
    public static File d;

    /* loaded from: classes4.dex */
    public interface a {
        void a(int i, long j);
    }

    public static synchronized File A(Context context) {
        File file;
        synchronized (di2.class) {
            try {
                if (b == null) {
                    b = context.getExternalCacheDir();
                }
                file = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public static synchronized File B(Context context) {
        File file;
        synchronized (di2.class) {
            try {
                if (c == null) {
                    c = context.getExternalFilesDir(null);
                }
                file = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public static String C(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(".")) < 0 || lastIndexOf >= str.length() - 1) {
            return "";
        }
        return str.substring(lastIndexOf + 1).toUpperCase();
    }

    public static String D(String str) {
        if (str == null) {
            return null;
        }
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf > 0 && lastIndexOf < str.length() - 1) {
            return str.substring(lastIndexOf + 1);
        }
        return str;
    }

    public static String E(String str) {
        int lastIndexOf;
        String D = D(str);
        if (D != null && D.length() > 0 && (lastIndexOf = D.lastIndexOf(46)) > 0) {
            return D.substring(0, lastIndexOf);
        }
        return D;
    }

    public static long F(File file) {
        if (file == null) {
            return 0L;
        }
        if (file.isDirectory()) {
            return J(file);
        }
        return file.length();
    }

    public static long G(File file) {
        File[] listFiles;
        if (file == null || !file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                try {
                    length += H(file2.getAbsolutePath());
                } catch (OutOfMemoryError e) {
                    e.printStackTrace();
                    return 0L;
                } catch (StackOverflowError e2) {
                    e2.printStackTrace();
                    return 0L;
                }
            }
        }
        return length;
    }

    public static long H(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return G(new File(str));
    }

    public static synchronized File I(Context context) {
        File file;
        synchronized (di2.class) {
            try {
                if (d == null) {
                    d = context.getFilesDir();
                }
                file = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public static long J(File file) {
        long length;
        long j = 0;
        try {
            File[] listFiles = file.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory()) {
                    length = J(listFiles[i]);
                } else {
                    length = listFiles[i].length();
                }
                j += length;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    public static File K(Context context) {
        File file = null;
        try {
            if (vv7.d()) {
                file = A(context);
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
        if (file != null && d(file)) {
            if (y(file.getAbsolutePath()) <= y(context.getCacheDir().getAbsolutePath())) {
                return context.getCacheDir();
            }
            return file;
        }
        return context.getCacheDir();
    }

    public static int L(String str) {
        return MediaScanUtil.c(ws4.d(ws4.b(str)));
    }

    public static String M(String str) {
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf >= 0) {
            return str.substring(0, lastIndexOf);
        }
        return null;
    }

    public static String N(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (IOException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        jd3.b(bufferedReader);
                        return sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        jd3.b(bufferedReader);
                        throw th;
                    }
                }
                jd3.b(bufferedReader2);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        return sb.toString();
    }

    public static boolean O(String str, String... strArr) {
        for (String str2 : strArr) {
            if (P(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean P(String str, String str2) {
        return str2.equalsIgnoreCase(C(str));
    }

    public static boolean Q(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (new File(str).isDirectory()) {
                String str2 = File.separator;
                if (!str.endsWith(str2)) {
                    str = str + str2;
                }
            }
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            String str3 = File.separator;
            if (!absolutePath.endsWith(str3)) {
                absolutePath = absolutePath + str3;
            }
            return str.startsWith(absolutePath);
        }
        return false;
    }

    public static int R(String str) {
        String[] list;
        File file = new File(str);
        if (file.exists() && file.isDirectory() && (list = file.list()) != null) {
            return list.length;
        }
        return 0;
    }

    public static boolean S(File file) {
        if (file.exists() && !file.isDirectory() && file.canWrite()) {
            file.delete();
        }
        return file.mkdirs();
    }

    public static boolean T(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.mkdirs() && !file.exists()) {
            return false;
        }
        return true;
    }

    public static boolean U(String str, String str2) {
        boolean z;
        File file = new File(str);
        try {
        } catch (Exception e) {
            e.printStackTrace();
            z = false;
        }
        if (!file.exists()) {
            return false;
        }
        z = file.renameTo(new File(str2));
        if (z) {
            return true;
        }
        if (!d(file.getParentFile()) || !h(str, str2)) {
            return false;
        }
        s(str);
        return true;
    }

    public static void V(File file) {
        if (file != null && file.exists()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(file);
            for (int i = 0; i < arrayList.size(); i++) {
                File[] listFiles = ((File) arrayList.get(i)).listFiles();
                if (listFiles != null && listFiles.length != 0) {
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            arrayList.add(file2);
                        } else {
                            file2.delete();
                        }
                    }
                }
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((File) arrayList.get(size)).delete();
            }
        }
    }

    public static boolean W(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists()) {
            return false;
        }
        return file.renameTo(file2);
    }

    public static boolean X(File file, File file2) {
        if (file == null || file2 == null || !file.exists()) {
            return false;
        }
        if (file.renameTo(file2)) {
            return true;
        }
        if (g(file, file2)) {
            r(file);
            return true;
        }
        return false;
    }

    public static void Y(String str, int i) {
        JavaCalls.callStaticMethod("android.os.FileUtils", str, Integer.valueOf(i), -1, -1);
    }

    public static File a(Uri uri) {
        return new File(uri.getPath().replaceFirst(AdPayload.FILE_SCHEME, ""));
    }

    public static long b(long j) {
        return (j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
    }

    public static boolean c(String str) {
        File file = new File(str);
        if (file.exists() && file.canRead() && file.canWrite()) {
            return true;
        }
        return false;
    }

    public static boolean d(File file) {
        if (file != null && file.exists()) {
            File file2 = new File(file, "." + System.currentTimeMillis() + "_" + Thread.currentThread().getId() + "_" + new Random().nextLong());
            try {
                n(file2);
                if (!file2.delete()) {
                    return false;
                }
                File file3 = new File(file, "." + System.currentTimeMillis() + "_" + Thread.currentThread().getId() + "_" + new Random().nextLong());
                if (!file3.mkdir()) {
                    return false;
                }
                return file3.delete();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return d(new File(str));
    }

    public static synchronized void f() {
        synchronized (di2.class) {
            b = null;
            c = null;
            d = null;
        }
    }

    public static boolean g(File file, File file2) {
        return j(file, file2, null);
    }

    public static boolean h(String str, String str2) {
        return g(new File(str), new File(str2));
    }

    public static boolean i(File file, File file2) {
        BufferedOutputStream bufferedOutputStream;
        if (file2.exists()) {
            r(file2);
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            byte[] bArr = new byte[2048];
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                while (true) {
                    try {
                        int read = bufferedInputStream2.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, read);
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedOutputStream.flush();
                try {
                    bufferedInputStream2.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                try {
                    bufferedOutputStream.close();
                    return true;
                } catch (IOException e4) {
                    e4.printStackTrace();
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j(java.io.File r21, java.io.File r22, o.di2.a r23) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.di2.j(java.io.File, java.io.File, o.di2$a):boolean");
    }

    public static long k(int i) {
        return i * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    public static File l(String str) {
        File file = new File(str);
        if (file.getPath().contains(".secret")) {
            return new File(file.getName().replace("&", File.separator));
        }
        return file;
    }

    public static boolean m(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return file.mkdir();
        }
        return false;
    }

    public static void n(File file) {
        if (file != null) {
            if (!file.exists()) {
                if (!file.isDirectory()) {
                    new FileOutputStream(file).close();
                    return;
                }
                throw new IllegalArgumentException("file is directory");
            }
            throw new IllegalArgumentException("file already exists");
        }
        throw new IllegalArgumentException("file is null");
    }

    public static boolean o(File file) {
        if (!file.exists()) {
            try {
                return file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }
        return true;
    }

    public static void p(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        q(new File(str));
    }

    public static boolean q(File file) {
        u(file);
        return true;
    }

    public static void r(File file) {
        u(file);
    }

    public static void s(String str) {
        if (!TextUtils.isEmpty(str)) {
            r(new File(str));
        }
    }

    public static boolean t(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list == null) {
                return false;
            }
            for (String str : list) {
                if (!t(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static void u(File file) {
        if (file != null && file.exists()) {
            File file2 = new File(file.getPath() + System.currentTimeMillis());
            if (file.renameTo(file2)) {
                file = file2;
            }
            if (file.isDirectory()) {
                V(file);
            } else {
                file.delete();
            }
        }
    }

    public static boolean v(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static boolean w(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.canRead()) {
            return false;
        }
        return true;
    }

    public static long x(String str) {
        try {
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                return 0L;
            }
            StatFs statFs = new StatFs(str);
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static long y(String str) {
        try {
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                return 0L;
            }
            StatFs statFs = new StatFs(str);
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static String z(InputStream inputStream) {
        String str = "UTF-8";
        inputStream.mark(3);
        byte[] bArr = new byte[3];
        try {
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (inputStream.read(bArr, 0, 3) == -1) {
            return "UTF-8";
        }
        byte b2 = bArr[0];
        if (b2 == -1 && bArr[1] == -2) {
            str = "UTF-16LE";
        } else if (b2 == -2 && bArr[1] == -1) {
            str = "UTF-16BE";
        } else if ((b2 != -17 || bArr[1] != -69 || bArr[2] != -65) && (b2 != 10 || bArr[1] != 91 || bArr[2] != 48)) {
            if (b2 == 13 && bArr[1] == 10 && bArr[2] == 91) {
                str = "GBK";
            } else if (b2 == 91 && bArr[1] == 84) {
                if (bArr[2] == 73) {
                    str = "windows-1251";
                }
            }
        }
        try {
            inputStream.reset();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return str;
    }
}
