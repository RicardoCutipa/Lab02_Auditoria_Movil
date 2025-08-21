package o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.AESUtil;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public abstract class vv7 {
    public static String d;
    public static String e;
    public static final String[] a = {"com.android.browser", "com.android.chrome"};
    public static String b = null;
    public static int c = 0;
    public static final Pattern f = Pattern.compile("^/storage/sdcard(\\d+)/*$");
    public static volatile Boolean g = null;
    public static int h = -1;

    public static String A(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getDeviceId();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String B(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getSubscriberId();
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String C(Context context) {
        String string;
        if (!TextUtils.isEmpty(d)) {
            return d;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(fk5.a, 0);
        try {
            String networkCountryIso = ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                string = networkCountryIso.toUpperCase();
                sharedPreferences.edit().putString("region", string).apply();
            } else {
                string = sharedPreferences.getString("region", "");
            }
        } catch (Exception unused) {
            string = sharedPreferences.getString("region", "");
        }
        d = string;
        return string;
    }

    public static PackageInfo D(Context context, String str, int i) {
        try {
            return context.getPackageManager().getPackageInfo(str, i);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (RuntimeException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static String E(Context context) {
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        String str = null;
        try {
            str = ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getSimCountryIso();
            if (!TextUtils.isEmpty(str)) {
                str = str.toUpperCase();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        e = str;
        return str;
    }

    public static SharedPreferences F() {
        return GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0);
    }

    public static ArrayList G() {
        return H(true);
    }

    public static ArrayList H(boolean z) {
        Matcher matcher;
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(Environment.getExternalStorageDirectory().getAbsolutePath());
        }
        List asList = Arrays.asList("vfat", "exfat", "sdcardfs", "fuse", "ntfs", "fat32", "ext3", "ext4", "esdfs");
        List singletonList = Collections.singletonList("tmpfs");
        String[] strArr = {"/mnt", "/Removable", "/storage"};
        String[] strArr2 = {"/mnt/secure", "/mnt/shell", "/mnt/asec", "/mnt/obb", "/mnt/media_rw/extSdCard", "/mnt/media_rw/sdcard", "/storage/emulated"};
        String[] strArr3 = {"/dev/block/vold", "/dev/fuse", "/mnt/media_rw"};
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/mounts"));
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    StringTokenizer stringTokenizer = new StringTokenizer(readLine, " ");
                    String nextToken = stringTokenizer.nextToken();
                    String nextToken2 = stringTokenizer.nextToken();
                    String nextToken3 = stringTokenizer.nextToken();
                    if (!arrayList.contains(nextToken2)) {
                        if (!singletonList.contains(nextToken3)) {
                            if (!k0(strArr2, nextToken2)) {
                                if (k0(strArr3, nextToken)) {
                                    if (!asList.contains(nextToken3) && !k0(strArr, nextToken2)) {
                                    }
                                    if (f.matcher(nextToken2).find()) {
                                        String str = "/storage/emulated/" + matcher.group(1);
                                        if (!arrayList.contains(str)) {
                                            if (arrayList.contains(str + "/")) {
                                            }
                                        }
                                    }
                                    int e2 = e(arrayList, di2.D(nextToken2));
                                    if (e2 > -1) {
                                        arrayList.remove(e2);
                                    }
                                    arrayList.add(nextToken2);
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                    bufferedReader = bufferedReader2;
                    jd3.b(bufferedReader);
                    return arrayList;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    jd3.b(bufferedReader);
                    throw th;
                }
            }
            jd3.b(bufferedReader2);
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return arrayList;
    }

    public static long I() {
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null && externalStorageDirectory.exists()) {
                StatFs statFs = new StatFs(externalStorageDirectory.getPath());
                return statFs.getBlockCount() * statFs.getBlockSize();
            }
            return 0L;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static long J() {
        return K(true);
    }

    public static long K(boolean z) {
        long j = 0;
        for (String str : H(z)) {
            j += L(str);
        }
        return j;
    }

    public static long L(String str) {
        try {
            if (!TextUtils.isEmpty(str) && di2.v(str)) {
                return new StatFs(str).getTotalBytes();
            }
            return 0L;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static String M(Context context) {
        String A = A(context);
        if (TextUtils.isEmpty(A)) {
            A = B(context);
        }
        if (TextUtils.isEmpty(A)) {
            A = N();
        }
        if (TextUtils.isEmpty(A)) {
            A = k(context);
        }
        if (TextUtils.isEmpty(A)) {
            return eb8.g(context);
        }
        return A;
    }

    public static String N() {
        try {
            return new UUID(("35" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.HOST.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10)).hashCode(), Build.SERIAL.hashCode()).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String O(Context context) {
        String M = M(context);
        if (!TextUtils.isEmpty(M)) {
            try {
                try {
                    return AESUtil.b(M, "353271b1dfa261cd3f7c997551d5f6c8dfda335c", 1);
                } catch (Exception unused) {
                    return M;
                }
            } catch (Exception unused2) {
                return ng4.e(M);
            }
        }
        return M;
    }

    public static int P(Context context) {
        int i = c;
        if (i != 0) {
            return i;
        }
        try {
            int i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            c = i2;
            return i2;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        } catch (RuntimeException e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    public static String Q(Context context) {
        if (b == null) {
            PackageInfo D = D(context, context.getPackageName(), 0);
            if (D != null) {
                b = D.versionName;
            } else {
                b = "";
            }
        }
        return b;
    }

    public static boolean R() {
        if (Build.VERSION.SDK_INT >= 24) {
            return true;
        }
        return false;
    }

    public static boolean S() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static boolean T() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public static boolean U(Context context) {
        Activity i = i(context);
        if (i == null || i.isFinishing() || i.isDestroyed()) {
            return false;
        }
        return true;
    }

    public static boolean V() {
        int i = Build.VERSION.SDK_INT;
        if (i != 26 && i != 27) {
            return false;
        }
        return true;
    }

    public static synchronized boolean W() {
        synchronized (vv7.class) {
            if (g != null) {
                return g.booleanValue();
            }
            try {
                g = Boolean.valueOf(Arrays.asList(h()).contains("arm64-v8a"));
                return g.booleanValue();
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public static boolean X() {
        if (Build.VERSION.SDK_INT < 24) {
            return true;
        }
        return false;
    }

    public static boolean Y() {
        return Z(Q(GlobalConfig.getAppContext()));
    }

    public static boolean Z(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        if (split.length < 3 || !TextUtils.equals(split[2], MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
            return true;
        }
        return false;
    }

    public static boolean a(int i) {
        if (l() >= i) {
            return true;
        }
        return false;
    }

    public static boolean a0(File file) {
        if (file != null && file.exists()) {
            try {
                return Environment.isExternalStorageRemovable(file);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging("SystemUtilException", new IllegalStateException("file path:" + file.getAbsolutePath(), e2));
            }
        }
        return false;
    }

    public static boolean b(long j) {
        long o2 = o();
        if (j < 0) {
            return true;
        }
        if (o2 > 0 && o2 >= j) {
            return true;
        }
        return false;
    }

    public static boolean b0() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "harmony".equals(cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean c(long j) {
        long s = s();
        if (j < 0) {
            return true;
        }
        if (s > 0 && s >= j) {
            return true;
        }
        return false;
    }

    public static boolean c0() {
        return pl6.k();
    }

    public static boolean d() {
        if (h == -1) {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                h = 1;
            } else {
                h = 0;
            }
        }
        if (h != 1) {
            return false;
        }
        return true;
    }

    public static boolean d0(File file) {
        if (file == null) {
            return false;
        }
        try {
            return d42.a(file).equals("mounted");
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", new RuntimeException("system api fail, path is: " + file.getAbsolutePath(), e2));
            return false;
        }
    }

    public static int e(List list, String str) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((String) list.get(size)).endsWith(str)) {
                return size;
            }
        }
        return -1;
    }

    public static boolean e0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return d0(new File(str));
    }

    public static String f(Context context, String str) {
        List<ResolveInfo> list;
        String[] strArr;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        PackageManager packageManager = context.getPackageManager();
        HashMap hashMap = new HashMap();
        try {
            list = packageManager.queryIntentActivities(intent, 65536);
        } catch (RuntimeException e2) {
            e2.printStackTrace();
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            for (ResolveInfo resolveInfo : list) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && !TextUtils.isEmpty(activityInfo.packageName) && !TextUtils.isEmpty(resolveInfo.activityInfo.name)) {
                    hashMap.put(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.packageName + "/" + resolveInfo.activityInfo.name);
                }
            }
            if (!hashMap.isEmpty()) {
                for (String str2 : a) {
                    if (hashMap.containsKey(str2)) {
                        return (String) hashMap.get(str2);
                    }
                }
                return (String) hashMap.values().iterator().next();
            }
        }
        return null;
    }

    public static boolean f0() {
        try {
            if (!new File("/system/bin/su").exists() && !new File("/system/xbin/su").exists()) {
                if (!new File("/data/bin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            ProductionEnv.logException("isRooted", e2);
            return false;
        }
    }

    public static String g(String str) {
        try {
            return e08.y(Arrays.asList(h()), str);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean g0() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static String[] h() {
        return Build.SUPPORTED_ABIS;
    }

    public static boolean h0(Context context) {
        ApplicationInfo applicationInfo;
        if (context == null || (applicationInfo = context.getApplicationInfo()) == null || applicationInfo.targetSdkVersion < 26) {
            return false;
        }
        return true;
    }

    public static Activity i(Context context) {
        boolean z;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            while (true) {
                z = context instanceof Activity;
                if (z || !(context instanceof ContextWrapper)) {
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (z) {
                return (Activity) context;
            }
            return null;
        }
        return null;
    }

    public static void i0() {
        h = 0;
    }

    public static Activity j(View view) {
        if (view != null && view.getContext() != null) {
            return i(view.getContext());
        }
        return null;
    }

    public static void j0() {
        h = 1;
    }

    public static String k(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                return "";
            }
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean k0(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static int l() {
        return Build.VERSION.SDK_INT;
    }

    public static Bitmap m(Context context, String str) {
        return gk3.e(n(context, str), new Bitmap.Config[0]);
    }

    public static Drawable n(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationIcon(str);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static long o() {
        try {
            return di2.y(Environment.getExternalStorageDirectory().getPath());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static long p() {
        return q(true);
    }

    public static long q(boolean z) {
        long j = 0;
        for (String str : H(z)) {
            j += r(str);
        }
        return j;
    }

    public static long r(String str) {
        try {
            return di2.y(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static long s() {
        try {
            return di2.y(Environment.getDataDirectory().getPath());
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static String t() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static String u() {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(fileReader, 1024);
                try {
                    String readLine = bufferedReader.readLine();
                    try {
                        bufferedReader.close();
                        fileReader.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (readLine == null) {
                        return "unknown";
                    }
                    return readLine.substring(readLine.indexOf(58) + 1).trim();
                } catch (IOException unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            return "unknown";
                        }
                    }
                    fileReader.close();
                    return "unknown";
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            throw th;
                        }
                    }
                    fileReader.close();
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (FileNotFoundException unused3) {
        }
    }

    public static AppCompatActivity v(Context context) {
        Activity i = i(context);
        if (i instanceof AppCompatActivity) {
            return (AppCompatActivity) i;
        }
        return null;
    }

    public static String w(Context context) {
        String string = context.getSharedPreferences(fk5.a, 0).getString("KEY_LOCATION_CODE", "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        return C(context);
    }

    public static File x() {
        try {
            return di2.A(GlobalConfig.getAppContext());
        } catch (ArrayIndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String y() {
        return z(GlobalConfig.getAppContext());
    }

    public static String z(Context context) {
        return Q(context) + "." + P(context);
    }
}
