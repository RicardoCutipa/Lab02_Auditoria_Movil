package o;

import android.content.Context;
import android.util.Log;
/* loaded from: classes2.dex */
public class n47 {
    public static n47 c;
    public Boolean a = null;
    public Boolean b = null;

    public static synchronized n47 a() {
        n47 n47Var;
        synchronized (n47.class) {
            try {
                if (c == null) {
                    c = new n47();
                }
                n47Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n47Var;
    }

    public boolean b(Context context) {
        boolean z;
        if (this.b == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            this.b = Boolean.valueOf(z);
        }
        if (!this.a.booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.b.booleanValue();
    }

    public boolean c(Context context) {
        boolean z;
        if (this.a == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = Boolean.valueOf(z);
        }
        if (!this.a.booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.a.booleanValue();
    }
}
