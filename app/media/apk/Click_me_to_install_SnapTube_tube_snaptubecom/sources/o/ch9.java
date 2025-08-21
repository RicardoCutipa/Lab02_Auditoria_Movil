package o;

import android.text.TextUtils;
import android.util.Log;
/* loaded from: classes2.dex */
public abstract class ch9 {
    public static void a(String str) {
        if (re9.a.booleanValue() && !TextUtils.isEmpty(str)) {
            Log.i("OMIDLIB", str);
        }
    }

    public static void b(String str, Exception exc) {
        if ((re9.a.booleanValue() && !TextUtils.isEmpty(str)) || exc != null) {
            Log.e("OMIDLIB", str, exc);
        }
    }
}
