package o;

import android.util.Log;
/* loaded from: classes2.dex */
public class cb4 {
    public static cb4 a;

    public static synchronized cb4 c() {
        cb4 cb4Var;
        synchronized (cb4.class) {
            try {
                if (a == null) {
                    a = new cb4();
                }
                cb4Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cb4Var;
    }

    public void a(String str) {
        Log.d("FirebasePerformance", str);
    }

    public void b(String str) {
        Log.e("FirebasePerformance", str);
    }

    public void d(String str) {
        Log.i("FirebasePerformance", str);
    }

    public void e(String str) {
        Log.w("FirebasePerformance", str);
    }
}
