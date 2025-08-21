package o;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;
/* loaded from: classes4.dex */
public abstract class pl6 {
    public static final String[] a = {"huawei"};
    public static final String[] b = {"vivo"};
    public static final String[] c = {"xiaomi"};
    public static final String[] d = {"oppo", "realme"};
    public static final String[] e = {"leeco", "letv"};
    public static final String[] f = {"360", "qiku"};
    public static final String[] g = {"zte"};
    public static final String[] h = {"oneplus"};
    public static final String[] i = {"nubia"};
    public static final String[] j = {"coolpad", "yulong"};
    public static final String[] k = {"lg", "lge"};
    public static final String[] l = {"google"};
    public static final String[] m = {"samsung"};
    public static final String[] n = {"meizu"};

    /* renamed from: o  reason: collision with root package name */
    public static final String[] f632o = {"lenovo"};
    public static final String[] p = {"smartisan", "deltainno"};
    public static final String[] q = {"htc"};
    public static final String[] r = {"sony"};
    public static final String[] s = {"gionee", "amigo"};
    public static final String[] t = {"motorola"};
    public static final String[] u = {"infinix", "tecno", "itel"};
    public static a v = null;

    /* loaded from: classes4.dex */
    public static class a {
        public String a;
        public String b;

        public String toString() {
            return "RomInfo{name=" + this.a + ", version=" + this.b + "}";
        }
    }

    public static String a() {
        try {
            String str = Build.BRAND;
            if (!TextUtils.isEmpty(str)) {
                return str.toLowerCase();
            }
            return "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static String b() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                return str.toLowerCase();
            }
            return "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static a c() {
        a aVar = v;
        if (aVar != null) {
            return aVar;
        }
        v = new a();
        String a2 = a();
        String b2 = b();
        String[] strArr = m;
        if (m(a2, b2, strArr)) {
            v.a = strArr[0];
            v.b = d("");
            return v;
        }
        String[] strArr2 = t;
        if (m(a2, b2, strArr2)) {
            v.a = strArr2[0];
            v.b = d("");
            return v;
        }
        String[] strArr3 = u;
        if (m(a2, b2, strArr3)) {
            v.a = strArr3[0];
            v.b = d("");
            return v;
        }
        String[] strArr4 = c;
        if (m(a2, b2, strArr4)) {
            v.a = strArr4[0];
            v.b = d("ro.miui.ui.version.name");
            return v;
        }
        String[] strArr5 = b;
        if (m(a2, b2, strArr5)) {
            v.a = strArr5[0];
            v.b = d("ro.vivo.os.build.display.id");
            return v;
        }
        String[] strArr6 = d;
        if (m(a2, b2, strArr6)) {
            v.a = strArr6[0];
            v.b = d("ro.build.version.opporom");
            return v;
        }
        String[] strArr7 = a;
        if (m(a2, b2, strArr7)) {
            v.a = strArr7[0];
            String d2 = d("ro.build.version.emui");
            String[] split = d2.split("_");
            if (split.length <= 1) {
                v.b = d2;
            } else {
                v.b = split[1];
            }
            return v;
        }
        String[] strArr8 = e;
        if (m(a2, b2, strArr8)) {
            v.a = strArr8[0];
            v.b = d("ro.letv.release.version");
            return v;
        }
        String[] strArr9 = f;
        if (m(a2, b2, strArr9)) {
            v.a = strArr9[0];
            v.b = d("ro.build.uiversion");
            return v;
        }
        String[] strArr10 = g;
        if (m(a2, b2, strArr10)) {
            v.a = strArr10[0];
            v.b = d("ro.build.MiFavor_version");
            return v;
        }
        String[] strArr11 = h;
        if (m(a2, b2, strArr11)) {
            v.a = strArr11[0];
            String d3 = d("ro.build.version.opporom");
            if (TextUtils.isEmpty(d3)) {
                d3 = d("ro.rom.version");
            }
            v.b = d3;
            return v;
        }
        String[] strArr12 = i;
        if (m(a2, b2, strArr12)) {
            v.a = strArr12[0];
            v.b = d("ro.build.rom.id");
            return v;
        }
        String[] strArr13 = j;
        if (m(a2, b2, strArr13)) {
            v.a = strArr13[0];
        } else {
            String[] strArr14 = k;
            if (m(a2, b2, strArr14)) {
                v.a = strArr14[0];
            } else {
                String[] strArr15 = l;
                if (m(a2, b2, strArr15)) {
                    v.a = strArr15[0];
                } else {
                    String[] strArr16 = n;
                    if (m(a2, b2, strArr16)) {
                        v.a = strArr16[0];
                    } else {
                        String[] strArr17 = f632o;
                        if (m(a2, b2, strArr17)) {
                            v.a = strArr17[0];
                        } else {
                            String[] strArr18 = p;
                            if (m(a2, b2, strArr18)) {
                                v.a = strArr18[0];
                            } else {
                                String[] strArr19 = q;
                                if (m(a2, b2, strArr19)) {
                                    v.a = strArr19[0];
                                } else {
                                    String[] strArr20 = r;
                                    if (m(a2, b2, strArr20)) {
                                        v.a = strArr20[0];
                                    } else {
                                        String[] strArr21 = s;
                                        if (!m(a2, b2, strArr21)) {
                                            v.a = b2;
                                        } else {
                                            v.a = strArr21[0];
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        v.b = d("");
        return v;
    }

    public static String d(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            str2 = e(str);
        } else {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2) || str2.equals("unknown")) {
            try {
                String str3 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str3)) {
                    str2 = str3.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return "unknown";
        }
        return str2;
    }

    public static String e(String str) {
        String g2 = g(str);
        if (!TextUtils.isEmpty(g2)) {
            return g2;
        }
        String h2 = h(str);
        if (!TextUtils.isEmpty(h2)) {
            return h2;
        }
        if (Build.VERSION.SDK_INT < 28) {
            return f(str);
        }
        return h2;
    }

    public static String f(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(QuickDownloadConfigProvider.METHOD_GET, String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static String g(String str) {
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                Runtime runtime = Runtime.getRuntime();
                bufferedReader = new BufferedReader(new InputStreamReader(runtime.exec("getprop " + str).getInputStream()), 1024);
                try {
                    readLine = bufferedReader.readLine();
                } catch (IOException unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                        return "";
                    }
                    return "";
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
                return "";
            }
        } catch (IOException unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (readLine != null) {
            try {
                bufferedReader.close();
            } catch (IOException unused5) {
            }
            return readLine;
        }
        bufferedReader.close();
        return "";
    }

    public static String h(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean i() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            Object invoke = cls.getMethod("getOsBrand", null).invoke(cls, null);
            if (invoke == null) {
                return false;
            }
            return "harmony".equalsIgnoreCase(invoke.toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean j() {
        return a[0].equals(c().a);
    }

    public static boolean k() {
        String str = c().b;
        if (p() && !TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    public static boolean l() {
        return n[0].equals(c().a);
    }

    public static boolean m(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static boolean n() {
        return m[0].equals(c().a);
    }

    public static boolean o() {
        return b[0].equals(c().a);
    }

    public static boolean p() {
        return c[0].equals(c().a);
    }
}
