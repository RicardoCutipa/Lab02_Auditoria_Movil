package o;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
/* loaded from: classes4.dex */
public class rm {
    public static void a() {
        File[] i = i();
        if (i != null && i.length > 0) {
            for (File file : i) {
                if (file != null && file.isFile() && file.getName().endsWith(".apk")) {
                    file.delete();
                }
            }
        }
    }

    public static void b(Context context) {
        d(context.getCacheDir(), true);
        if (Environment.getExternalStorageState().equals("mounted")) {
            d(di2.A(context), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(android.content.Context r7) {
        /*
            r0 = 1
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r2.<init>()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            java.lang.String r3 = "pm clear "
            r2.append(r3)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            java.lang.String r3 = r7.getPackageName()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r2.append(r3)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r1.exec(r2)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            return r0
        L1e:
            r1 = move-exception
            goto L22
        L20:
            r1 = move-exception
            goto L26
        L22:
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r1)
            goto L29
        L26:
            r1.printStackTrace()
        L29:
            java.io.File r1 = k(r7)
            java.lang.String r2 = ".so"
            e(r1, r2)
            b(r7)
            java.io.File r7 = g(r7)
            if (r7 == 0) goto L6d
            boolean r1 = r7.exists()
            if (r1 == 0) goto L6d
            boolean r1 = r7.isDirectory()
            if (r1 == 0) goto L6d
            java.io.File[] r7 = r7.listFiles()
            int r1 = r7.length
            r2 = 0
            r3 = 0
        L4e:
            if (r3 >= r1) goto L6d
            r4 = r7[r3]
            if (r4 == 0) goto L67
            boolean r5 = r4.isDirectory()
            if (r5 == 0) goto L67
            java.lang.String r5 = "lib"
            java.lang.String r6 = r4.getName()
            boolean r5 = r5.endsWith(r6)
            if (r5 == 0) goto L67
            goto L6a
        L67:
            d(r4, r2)
        L6a:
            int r3 = r3 + 1
            goto L4e
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.rm.c(android.content.Context):boolean");
    }

    public static boolean d(File file, boolean z) {
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            for (String str : file.list()) {
                d(new File(file, str), true);
            }
        }
        if (z && !file.delete()) {
            return false;
        }
        return true;
    }

    public static boolean e(File file, String str) {
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            for (String str2 : file.list()) {
                e(new File(file, str2), str);
            }
        }
        if (!TextUtils.isEmpty(str) && file.getName().endsWith(str)) {
            return false;
        }
        return file.delete();
    }

    public static String f(double d) {
        return e08.t(0).format(d / 100.0d);
    }

    public static File g(Context context) {
        String parent;
        File filesDir = context.getFilesDir();
        String packageName = context.getPackageName();
        if (filesDir != null && filesDir.exists() && (parent = filesDir.getParent()) != null && parent.endsWith(packageName)) {
            return filesDir.getParentFile();
        }
        return null;
    }

    public static long h(Context context) {
        File[] listFiles;
        File g = g(context);
        long j = 0;
        if (g != null && g.exists() && g.isDirectory()) {
            for (File file : g.listFiles()) {
                if (file == null || !file.isDirectory() || !"lib".endsWith(file.getName())) {
                    j += n(file);
                }
            }
        }
        return j + l(context);
    }

    public static File[] i() {
        String externalContentDirectoryV30 = GlobalConfig.getExternalContentDirectoryV30(GlobalConfig.ContentDir.APP);
        if (TextUtils.isEmpty(externalContentDirectoryV30)) {
            return null;
        }
        File file = new File(externalContentDirectoryV30);
        if (!file.exists() || !file.isDirectory()) {
            return null;
        }
        return file.listFiles();
    }

    public static long j() {
        File[] i = i();
        long j = 0;
        if (i != null && i.length > 0) {
            for (File file : i) {
                if (file != null && file.isFile() && file.getName().endsWith(".apk")) {
                    j += file.length();
                }
            }
        }
        return j;
    }

    public static File k(Context context) {
        File file;
        String parent;
        if (Environment.getExternalStorageState().equals("mounted")) {
            file = context.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
        } else {
            file = null;
        }
        if (file == null || (parent = file.getParent()) == null || !parent.endsWith("files")) {
            return null;
        }
        return file.getParentFile();
    }

    public static long l(Context context) {
        long j;
        File k = k(context);
        if (k != null) {
            j = n(k);
        } else {
            j = 0;
        }
        return j + m(context);
    }

    public static long m(Context context) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            return n(di2.A(context));
        }
        return 0L;
    }

    public static long n(File file) {
        long length;
        long j = 0;
        if (file != null) {
            try {
                if (file.exists()) {
                    File[] listFiles = file.listFiles();
                    for (int i = 0; i < listFiles.length; i++) {
                        if (listFiles[i].exists()) {
                            if (listFiles[i].isDirectory()) {
                                length = n(listFiles[i]);
                            } else {
                                length = listFiles[i].length();
                            }
                            j += length;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return j;
    }

    public static String o(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return new BigDecimal(Double.toString(d2)).setScale(2, 4).toPlainString();
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return new BigDecimal(Double.toString(d3)).setScale(2, 4).toPlainString();
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            return new BigDecimal(Double.toString(d4)).setScale(2, 4).toPlainString();
        }
        return new BigDecimal(d5).setScale(2, 4).toPlainString();
    }

    public static String p(double d) {
        return q(d, 2);
    }

    public static String q(double d, int i) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return t(new BigDecimal(d2), 0, R.string.B);
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return t(new BigDecimal(Double.toString(d2)), i, R.string.KB);
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return t(new BigDecimal(Double.toString(d3)), i, R.string.MB);
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            return t(new BigDecimal(Double.toString(d4)), i, R.string.GB);
        }
        return t(new BigDecimal(d5), i, R.string.TB);
    }

    public static String r(double d, int i) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return t(new BigDecimal(d2), 0, R.string.B);
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return t(new BigDecimal(Double.toString(d2)), 0, R.string.KB);
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return t(new BigDecimal(Double.toString(d3)), 0, R.string.MB);
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            return t(new BigDecimal(Double.toString(d4)), i, R.string.GB);
        }
        return t(new BigDecimal(d5), i, R.string.TB);
    }

    public static String s(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return GlobalConfig.getAppContext().getString(R.string.KB);
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return GlobalConfig.getAppContext().getString(R.string.KB);
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            return GlobalConfig.getAppContext().getString(R.string.MB);
        }
        if (d4 / 1024.0d < 1.0d) {
            return GlobalConfig.getAppContext().getString(R.string.GB);
        }
        return GlobalConfig.getAppContext().getString(R.string.TB);
    }

    public static String t(BigDecimal bigDecimal, int i, int i2) {
        BigDecimal scale = bigDecimal.setScale(i, RoundingMode.HALF_UP);
        if (i == 0) {
            return e08.s(MBridgeConstans.ENDCARD_URL_TYPE_PL).format(scale.longValue()) + GlobalConfig.getAppContext().getString(i2);
        } else if (i == 1) {
            return e08.s("0.0").format(scale.longValue()) + GlobalConfig.getAppContext().getString(i2);
        } else {
            return e08.s("0.00").format(scale.floatValue()) + GlobalConfig.getAppContext().getString(i2);
        }
    }

    public static long u(Context context) {
        return n(context.getCacheDir()) + m(context);
    }
}
