package o;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import io.intercom.android.sdk.views.holder.AttributeType;
/* loaded from: classes2.dex */
public abstract class ol1 {
    public static String a;

    public static String a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE);
            if (TextUtils.isEmpty(telephonyManager.getNetworkCountryIso())) {
                return "";
            }
            return telephonyManager.getNetworkCountryIso().toUpperCase();
        } catch (Exception unused) {
            return "";
        }
    }

    public static synchronized String b(Context context) {
        String str;
        synchronized (ol1.class) {
            try {
                if (a == null) {
                    a = c(context);
                }
                str = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static synchronized String c(Context context) {
        String serial;
        synchronized (ol1.class) {
            if (Build.VERSION.SDK_INT >= 26) {
                if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                    serial = Build.getSerial();
                    return serial;
                }
                return "unknown";
            }
            return Build.SERIAL;
        }
    }
}
