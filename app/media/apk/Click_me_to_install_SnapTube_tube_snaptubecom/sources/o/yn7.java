package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.HashMap;
/* loaded from: classes4.dex */
public class yn7 {
    public static HashMap a = new HashMap();

    public static void a() {
        try {
            Context y = PhoenixApplication.y();
            a.put("from", "mobile");
            a.put("st_model", Build.MODEL);
            a.put("st_brand", Build.BRAND);
            a.put("st_sdk_int", String.valueOf(Build.VERSION.SDK_INT));
            a.put("st_dev_id", eb8.g(y));
            PackageInfo packageInfo = y.getPackageManager().getPackageInfo(y.getPackageName(), 0);
            a.put("st_ver_code", String.valueOf(packageInfo.versionCode));
            a.put("st_ver_name", packageInfo.versionName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
