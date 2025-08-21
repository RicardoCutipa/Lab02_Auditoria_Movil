package o;

import android.content.Context;
import android.util.Log;
import androidx.core.content.ContextCompat;
import o.s21;
/* loaded from: classes.dex */
public class mf1 implements t21 {
    @Override // o.t21
    public s21 a(Context context, s21.a aVar) {
        boolean z;
        String str;
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            z = true;
        } else {
            z = false;
        }
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            if (z) {
                str = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor";
            } else {
                str = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor";
            }
            Log.d("ConnectivityMonitor", str);
        }
        if (z) {
            return new lf1(context, aVar);
        }
        return new cc5();
    }
}
