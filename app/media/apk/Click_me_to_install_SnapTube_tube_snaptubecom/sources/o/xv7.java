package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.Locale;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes5.dex */
public class xv7 {
    public static String a;

    public static String a(Context context) {
        return Settings.System.getString(context.getContentResolver(), "android_id");
    }

    public static String b(Context context) {
        String networkCountryIso = ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getNetworkCountryIso();
        if (networkCountryIso == null) {
            return null;
        }
        String replace = networkCountryIso.trim().replace(RequestTimeModel.DELIMITER, "");
        if (replace.length() > 2) {
            replace = replace.substring(0, 2);
        }
        if (replace == null) {
            return null;
        }
        return replace.toUpperCase(Locale.US);
    }

    public static int c(Context context) {
        long longVersionCode;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            if (packageInfo != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    longVersionCode = packageInfo.getLongVersionCode();
                    return (int) longVersionCode;
                }
                return packageInfo.versionCode;
            }
            return 17455013;
        } catch (Exception e) {
            e.printStackTrace();
            return 17455013;
        }
    }

    public static NetworkInfo d(Context context) {
        return ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static String e(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String str = null;
        try {
            str = ((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getSimCountryIso();
            if (!TextUtils.isEmpty(str)) {
                str = str.toUpperCase();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        a = str;
        return str;
    }

    public static WifiInfo f(Context context) {
        return ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
    }

    public static String g(Context context) {
        return String.format("com.google.android.youtube/%s(Linux; U; Android %s; %s; %s Build/%s)", q01.b(context), Build.VERSION.RELEASE, Locale.getDefault(), Build.MODEL, Build.ID);
    }
}
