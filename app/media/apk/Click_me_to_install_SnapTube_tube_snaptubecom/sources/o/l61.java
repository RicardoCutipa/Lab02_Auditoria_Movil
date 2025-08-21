package o;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
/* loaded from: classes3.dex */
public abstract class l61 {
    public static void a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                str2 = str + ": " + str2;
            }
            FirebaseCrashlytics.getInstance().log(str2);
        } catch (Exception e) {
            Log.e("CrashUtils", "log: ", e);
        }
    }
}
