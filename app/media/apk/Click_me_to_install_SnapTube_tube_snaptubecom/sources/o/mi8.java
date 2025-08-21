package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Pair;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.snaptube.premium.configs.Config;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TreeMap;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import rx.c;
/* loaded from: classes4.dex */
public abstract class mi8 {

    /* loaded from: classes4.dex */
    public class a implements c.a {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            gn6.g("upgrade_3");
            try {
                String g = mi8.g(this.a);
                String string = Config.c0().getString("key.apk_md5_info", null);
                if (string != null) {
                    String[] split = string.split(":");
                    if (split.length == 4 && TextUtils.equals(split[3], g)) {
                        nr7Var.onNext(split);
                    }
                }
                nr7Var.onCompleted();
            } catch (PackageManager.NameNotFoundException e) {
                nr7Var.onError(e);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements c.a {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            gn6.g("upgrade_4");
            try {
                String g = mi8.g(this.a);
                String[] strArr = new String[3];
                String str = this.a.getApplicationInfo().sourceDir;
                try {
                    strArr[0] = mi8.d(str).toLowerCase();
                    Pair e = mi8.e(str);
                    strArr[1] = ((String) e.second).toLowerCase();
                    strArr[2] = ((String) e.first).toLowerCase();
                    SharedPreferences.Editor edit = Config.c0().edit();
                    edit.putString("key.apk_md5_info", strArr[0] + ":" + strArr[1] + ":" + strArr[2] + ":" + g).apply();
                    nr7Var.onNext(strArr);
                    nr7Var.onCompleted();
                } catch (IOException | NoSuchAlgorithmException e2) {
                    nr7Var.onError(e2);
                }
            } catch (PackageManager.NameNotFoundException e3) {
                nr7Var.onError(e3);
            }
        }
    }

    public static String d(String str) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            String d = ng4.d(fileInputStream);
            jd3.b(fileInputStream);
            return d;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                jd3.b(fileInputStream2);
            }
            throw th;
        }
    }

    public static Pair e(String str) {
        InputStream inputStream;
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(str);
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            ZipEntry entry = zipFile.getEntry("META-INF/MANIFEST.MF");
            if (entry != null) {
                InputStream inputStream2 = zipFile.getInputStream(entry);
                Pair h = h(new Manifest(inputStream2));
                try {
                    zipFile.close();
                } catch (Exception unused) {
                }
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (Exception unused2) {
                    }
                }
                return h;
            }
            throw new IOException("MANIFEST.MF not found");
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (Exception unused3) {
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
    }

    public static rx.c f(Context context) {
        return rx.c.j(rx.c.m(new a(context)).x0(pu6.d()), rx.c.m(new b(context)).x0(pu6.d())).D();
    }

    public static String g(Context context) {
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        return packageInfo.versionName + "." + String.valueOf(packageInfo.versionCode);
    }

    public static Pair h(Manifest manifest) {
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        TreeMap treeMap = new TreeMap(manifest.getEntries());
        String str = "";
        for (String str2 : treeMap.keySet()) {
            byte[] bytes = str2.getBytes();
            messageDigest.update(bytes, 0, bytes.length);
            String value = ((Attributes) treeMap.get(str2)).getValue("SHA1-Digest");
            if (!TextUtils.isEmpty(value)) {
                str = "SHA1-Digest";
            } else {
                value = ((Attributes) treeMap.get(str2)).getValue("SHA-256-Digest");
                str = "SHA-256-Digest";
            }
            if (!TextUtils.isEmpty(value)) {
                byte[] bytes2 = value.getBytes();
                messageDigest.update(bytes2, 0, bytes2.length);
            } else {
                throw new IOException("MANIFEST.MF error, invalid SHA-1 checksum and SHA-256 checksum");
            }
        }
        return new Pair(str, ng4.c(messageDigest.digest()));
    }
}
